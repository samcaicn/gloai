package com.bytedance.android.live.base.api.push.model;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PushDataWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.model.PushData";
    private String anchorOpenId;
    private String avatar;
    private String infoText;
    private String logPb;
    private Object mBase;
    private String nickName;
    private String openRoomId;
    private String requestId;
    private Long roomId;

    public PushDataWrapper() {
    }

    public PushDataWrapper(Object obj) {
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj != null) {
            return obj;
        }
        try {
            obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_AVATAR, this.avatar);
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_NICKNAME, this.nickName);
            WrapperUtils.setField(obj, "infoText", this.infoText);
            WrapperUtils.setField(obj, "anchorOpenId", this.anchorOpenId);
            WrapperUtils.setField(obj, "roomId", this.roomId);
            WrapperUtils.setField(obj, "openRoomId", this.openRoomId);
            WrapperUtils.setField(obj, "requestId", this.requestId);
            WrapperUtils.setField(obj, "logPb", this.logPb);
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

    public String getInfoText() {
        Object obj = this.mBase;
        return obj == null ? this.infoText : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "infoText"), String.class, "com.byted.broadcast.lite");
    }

    public String getAnchorOpenId() {
        Object obj = this.mBase;
        return obj == null ? this.anchorOpenId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "anchorOpenId"), String.class, "com.byted.broadcast.lite");
    }

    public Long getRoomId() {
        Object obj = this.mBase;
        return obj == null ? this.roomId : (Long) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "roomId", 0L), Long.class, "com.byted.broadcast.lite");
    }

    public String getOpenRoomId() {
        Object obj = this.mBase;
        return obj == null ? this.openRoomId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "openRoomId", ""), String.class, "com.byted.broadcast.lite");
    }

    public String getRequestId() {
        Object obj = this.mBase;
        return obj == null ? this.requestId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "requestId"), String.class, "com.byted.broadcast.lite");
    }

    public String getLogPb() {
        Object obj = this.mBase;
        return obj == null ? this.logPb : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "logPb"), String.class, "com.byted.broadcast.lite");
    }

    public void setAvatar(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.avatar = str;
        } else {
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_AVATAR, str);
        }
    }

    public void setNickName(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.nickName = str;
        } else {
            WrapperUtils.setField(obj, CJOuterPayManager.KEY_NICKNAME, str);
        }
    }

    public void setInfoText(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.infoText = str;
        } else {
            WrapperUtils.setField(obj, "infoText", str);
        }
    }

    public void setAnchorOpenId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.anchorOpenId = str;
        } else {
            WrapperUtils.setField(obj, "anchorOpenId", str);
        }
    }

    public void setRoomId(Long l) {
        Object obj = this.mBase;
        if (obj == null) {
            this.roomId = l;
        } else {
            WrapperUtils.setField(obj, "roomId", l);
        }
    }

    public void setOpenRoomId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.openRoomId = str;
        } else {
            WrapperUtils.setField(obj, "openRoomId", str);
        }
    }

    public void setRequestId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.requestId = str;
        } else {
            WrapperUtils.setField(obj, "requestId", str);
        }
    }

    public void setLogPb(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.logPb = str;
        } else {
            WrapperUtils.setField(obj, "logPb", str);
        }
    }
}
