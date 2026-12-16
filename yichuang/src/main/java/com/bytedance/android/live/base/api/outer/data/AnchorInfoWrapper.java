package com.bytedance.android.live.base.api.outer.data;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AnchorInfoWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.data.AnchorInfo";
    private String avatar;
    private long fansCount;
    private Object mBase;
    private String nickname;
    private String openId;

    public AnchorInfoWrapper(String str, String str2, String str3, long j) {
        this.fansCount = 0L;
        this.openId = str;
        this.nickname = str2;
        this.avatar = str3;
        this.fansCount = j;
    }

    public AnchorInfoWrapper(Object obj) {
        this.fansCount = 0L;
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj != null) {
            return obj;
        }
        try {
            obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
            WrapperUtils.setField(obj, "openId", this.openId);
            WrapperUtils.setField(obj, "nickname", this.nickname);
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_AVATAR, this.avatar);
            WrapperUtils.setField(obj, "fansCount", Long.valueOf(this.fansCount));
            return obj;
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return obj;
        }
    }

    public String getOpenId() {
        Object obj = this.mBase;
        return obj == null ? this.openId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "openId"), String.class, "com.byted.broadcast.lite");
    }

    public String getNickname() {
        Object obj = this.mBase;
        return obj == null ? this.nickname : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "nickname"), String.class, "com.byted.broadcast.lite");
    }

    public String getAvatar() {
        Object obj = this.mBase;
        return obj == null ? this.avatar : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, CJOuterPayManager.KEY_AVATAR), String.class, "com.byted.broadcast.lite");
    }

    public long getFansCount() {
        Object obj = this.mBase;
        return obj == null ? this.fansCount : ((Long) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "fansCount", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
    }

    public void setOpenId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.openId = str;
        } else {
            WrapperUtils.setField(obj, "openId", str);
        }
    }

    public void setNickname(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.nickname = str;
        } else {
            WrapperUtils.setField(obj, "nickname", str);
        }
    }

    public void setAvatar(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.avatar = str;
        } else {
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_AVATAR, str);
        }
    }

    public void setFansCount(long j) {
        Object obj = this.mBase;
        if (obj == null) {
            this.fansCount = j;
        } else {
            WrapperUtils.setField(obj, "fansCount", Long.valueOf(j));
        }
    }
}
