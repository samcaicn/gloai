package com.bytedance.android.live.base.api.outer.data;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class OpenUserInfoWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.data.OpenUserInfo";
    private String avatar;
    private Object mBase;
    private String nickName;

    public OpenUserInfoWrapper(String str, String str2) {
        this.nickName = str;
        this.avatar = str2;
    }

    public OpenUserInfoWrapper(Object obj) {
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj != null) {
            return obj;
        }
        try {
            obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_NICKNAME, this.nickName);
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_AVATAR, this.avatar);
            return obj;
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return obj;
        }
    }

    public String getAvatar() {
        Object obj = this.mBase;
        return obj == null ? this.avatar : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, CJOuterPayManager.KEY_AVATAR), String.class, "com.byted.broadcast.lite");
    }

    public String getNickName() {
        Object obj = this.mBase;
        return obj == null ? this.nickName : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, CJOuterPayManager.KEY_NICKNAME), String.class, "com.byted.broadcast.lite");
    }
}
