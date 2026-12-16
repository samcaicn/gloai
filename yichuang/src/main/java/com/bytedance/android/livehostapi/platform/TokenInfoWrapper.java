package com.bytedance.android.livehostapi.platform;

import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TokenInfoWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.livehostapi.platform.TokenInfo";
    private String accessToken;
    private long expireAt;
    private Object mBase;
    private String name;
    private String openId;

    public TokenInfoWrapper(String str, String str2, String str3, long j) {
        this.accessToken = "";
        this.expireAt = 0L;
        this.name = str;
        this.openId = str2;
        this.accessToken = str3;
        this.expireAt = j;
    }

    public TokenInfoWrapper(Object obj) {
        this.accessToken = "";
        this.expireAt = 0L;
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj != null) {
            return obj;
        }
        try {
            obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
            WrapperUtils.setField(obj, "name", this.name);
            WrapperUtils.setField(obj, "openId", this.openId);
            WrapperUtils.setField(obj, "accessToken", this.accessToken);
            WrapperUtils.setField(obj, "expireAt", Long.valueOf(this.expireAt));
            return obj;
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return obj;
        }
    }

    public String getName() {
        Object obj = this.mBase;
        return obj == null ? this.name : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "name"), String.class, "com.byted.broadcast.lite");
    }

    public String getOpenId() {
        Object obj = this.mBase;
        return obj == null ? this.openId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "openId"), String.class, "com.byted.broadcast.lite");
    }

    public String getAccessToken() {
        Object obj = this.mBase;
        return obj == null ? this.accessToken : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "accessToken", ""), String.class, "com.byted.broadcast.lite");
    }

    public long getExpireAt() {
        Object obj = this.mBase;
        return obj == null ? this.expireAt : ((Long) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "expireAt", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
    }

    public void setName(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.name = str;
        } else {
            WrapperUtils.setField(obj, "name", str);
        }
    }

    public void setOpenId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.openId = str;
        } else {
            WrapperUtils.setField(obj, "openId", str);
        }
    }

    public void setAccessToken(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.accessToken = str;
        } else {
            WrapperUtils.setField(obj, "accessToken", str);
        }
    }

    public void setExpireAt(long j) {
        Object obj = this.mBase;
        if (obj == null) {
            this.expireAt = j;
        } else {
            WrapperUtils.setField(obj, "expireAt", Long.valueOf(j));
        }
    }
}
