package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.project.lease.common.constant.RedisConstant;
import com.project.lease.common.exception.LeaseException;
import com.project.lease.common.result.ResultCodeEnum;
import com.project.lease.common.utils.JwtUtil;
import com.project.lease.common.utils.NameGeneratorUtil;
import com.project.lease.model.entity.SystemUser;
import com.project.lease.model.entity.UserInfo;
import com.project.lease.model.enums.BaseStatus;
import com.project.lease.model.vo.login.AppLoginVo;
import com.project.lease.model.vo.login.CaptchaVo;
import com.project.lease.model.vo.login.LoginVo;
import com.project.lease.model.vo.system.user.SystemUserInfoVo;
import com.project.lease.model.vo.user.UserInfoVo;
import com.project.lease.web.common.mapper.SystemUserMapper;
import com.project.lease.web.common.mapper.UserInfoMapper;
import com.project.lease.web.common.service.LoginService;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.rmi.dgc.Lease;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
//    private RedisTemplate redisTemplate;
    private StringRedisTemplate redisTemplate;

    @Autowired
    private SystemUserMapper systemUserMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;
    @Override
    public CaptchaVo getCaptcha() {
        SpecCaptcha specCaptcha = new SpecCaptcha(130, 48, 5);
        String code = specCaptcha.text().toLowerCase();

        String key = RedisConstant.ADMIN_LOGIN_PREFIX + UUID.randomUUID();
        redisTemplate.opsForValue().set(key,code,RedisConstant.ADMIN_LOGIN_CAPTCHA_TTL_SEC, TimeUnit.SECONDS);

        return new CaptchaVo(specCaptcha.toBase64(), key);
    }

    @Override
    public String login(LoginVo loginVo) {
        // 1.判断captchaCode
        if(!StringUtils.hasText(loginVo.getCaptchaCode())){
           throw new LeaseException(ResultCodeEnum.APP_LOGIN_CODE_EMPTY);
        }
        // 2. 得到redis中存的code 如果是空，证明验证码失效
        String code = redisTemplate.opsForValue().get(loginVo.getCaptchaKey());
        if(code == null){
            throw new LeaseException(ResultCodeEnum.ADMIN_CAPTCHA_CODE_EXPIRED);
        }
        //3. 校验code 和输入的是否一致
        if(!code.equals(loginVo.getCaptchaCode().toLowerCase())){
            throw new LeaseException(ResultCodeEnum.ADMIN_CAPTCHA_CODE_ERROR);
        }
        //4. 判断用户是否存在
        SystemUser userInfo =  systemUserMapper.getUserByUsername(loginVo.getUsername());
        if(userInfo == null){
            throw new LeaseException(ResultCodeEnum.ADMIN_ACCOUNT_NOT_EXIST_ERROR);
        }
        // 5. 判断用户是否被禁
        if(userInfo.getStatus() == BaseStatus.DISABLE){
            throw new LeaseException(ResultCodeEnum.ADMIN_ACCOUNT_DISABLED_ERROR);
        }
        // 6.校验用户密码
        if(!userInfo.getPassword().equals(DigestUtils.md5Hex(loginVo.getPassword()))){
            throw new LeaseException(ResultCodeEnum.ADMIN_ACCOUNT_ERROR);
        }
        return JwtUtil.createToken(userInfo.getId(),userInfo.getUsername());
    }

    @Override
    public SystemUserInfoVo getUserInfoById(Long userId) {
        SystemUser systemUser = systemUserMapper.selectById(userId);
        SystemUserInfoVo systemUserInfoVo = new SystemUserInfoVo();
        systemUserInfoVo.setName(systemUser.getName());
        systemUserInfoVo.setAvatarUrl(systemUser.getAvatarUrl());
        return systemUserInfoVo;
    }

    @Override
    public CaptchaVo getSMSCode(String phone) {
        // 1.先判断手机号是否为空或者空字符串
        if(!StringUtils.hasText(phone)){
            throw new LeaseException(ResultCodeEnum.APP_LOGIN_PHONE_EMPTY);
        }
        // 2.检查用户有没有重复获取验证码
        String key = RedisConstant.APP_LOGIN_PREFIX + phone;
        Boolean hasKey = redisTemplate.hasKey(key);
        if(hasKey){
            // 如果有，提示相应验证码过于频繁
            throw new LeaseException(ResultCodeEnum.APP_SEND_SMS_TOO_OFTEN);
        }

        // 3. 生成验证码，并将验证码存到redis中
        SpecCaptcha specCaptcha = new SpecCaptcha(130, 48, 4);
        specCaptcha.setCharType(Captcha.TYPE_ONLY_NUMBER);
        String code = specCaptcha.text().toLowerCase();
        // 5分钟内有效。
        redisTemplate.opsForValue().set(key,code,RedisConstant.APP_LOGIN_CODE_TTL_SEC, TimeUnit.SECONDS);

        return new CaptchaVo(specCaptcha.toBase64(), key);
    }

    @Override
    public String appLogin(AppLoginVo loginVo) {
        System.out.println(loginVo);
        // 1.判断手机号和code是否为空
        if(!StringUtils.hasText(loginVo.getPhone())){
            throw new LeaseException(ResultCodeEnum.APP_LOGIN_PHONE_EMPTY);
        }
        if(!StringUtils.hasText(loginVo.getCode())){
            throw new LeaseException(ResultCodeEnum.APP_LOGIN_CODE_EMPTY);
        }
        // 2.判断数据库中有没有这个用户
        LambdaQueryWrapper<UserInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserInfo::getPhone,loginVo.getPhone());
        UserInfo userInfo = userInfoMapper.selectOne(lambdaQueryWrapper);
        if(userInfo == null){
            // 2.1如果为空，则新建用户。
            userInfo = new UserInfo();
            // 为了让用户名不重复，需要生成一次，向数据库判断一次，当然。你也可以让用户名重复，因为登录是靠手机号登录的。(这里写成不可重复，是为了之后项目的扩展性)
            String nickName="";
            Long count;
            do{
                nickName = "用户"+ NameGeneratorUtil.generateRandomNumber(6);
                LambdaQueryWrapper<UserInfo> queryWrapper = new LambdaQueryWrapper<>();
                queryWrapper.eq(UserInfo::getNickname,nickName);
                count = userInfoMapper.selectCount(queryWrapper);
            }while (count>0);
            // 设置属性值
            userInfo.setNickname(nickName);
            userInfo.setPhone(loginVo.getPhone());
            userInfo.setStatus(BaseStatus.ENABLE);
            userInfoMapper.insert(userInfo);
        }
        // 2.2 如果有就判断状态
        if(userInfo.getStatus().equals(BaseStatus.DISABLE)){
            // 如果被禁用了，则提示
            throw new LeaseException(ResultCodeEnum.APP_ACCOUNT_DISABLED_ERROR);
        }
        // 2.3 如果没有被禁用，则判断验证码
        // 从redis中获取验证码
        String key = RedisConstant.APP_LOGIN_PREFIX+loginVo.getPhone();
        String code = redisTemplate.opsForValue().get(key);
        // 2.4 如果code为空，则提示验证码过期
        if(code == null){
            throw new LeaseException(ResultCodeEnum.APP_LOGIN_CODE_EXPIRED);
        }
        // 2.5 如果不为空，则判断前端传的code和redis存的是否一致,不一致则提示验证码有误
        if(!loginVo.getCode().equals(code)){
            throw new LeaseException(ResultCodeEnum.APP_LOGIN_CODE_ERROR);
        }
        // 2.6一致，则创建token，并返回
        return JwtUtil.createToken(userInfo.getId(),userInfo.getPhone());
    }

    @Override
    public UserInfoVo getAppLoginUserInfoById(Long userId) {
        UserInfo userInfo = userInfoMapper.selectById(userId);
        UserInfoVo userInfoVo = new UserInfoVo(userInfo.getNickname(),userInfo.getAvatarUrl());
        return userInfoVo;
    }
//    @Override
//    public CaptchaVo getCaptcha() {
//        // 创建对象，并设置验证码图片的宽、高和字符个数
//        SpecCaptcha specCaptcha = new SpecCaptcha(130, 48, 5);
//        String code = specCaptcha.text().toLowerCase();
//        String key = "admin:login:"+ UUID.randomUUID();
//        // 存到 redis 中  key ,value , 时间，单位
//        redisTemplate.opsForValue().set(key,code,60, TimeUnit.SECONDS);
//
//        return new CaptchaVo(specCaptcha.toBase64(), key);
//    }
}
