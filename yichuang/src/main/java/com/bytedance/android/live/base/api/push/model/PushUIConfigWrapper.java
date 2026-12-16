package com.bytedance.android.live.base.api.push.model;

import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PushUIConfigWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.model.PushUIConfig";
    public static final long dismissTime = 5000;
    private Object mBase;
    private Integer horizontalMargin = null;
    private Integer topMargin = null;
    private Integer textColor = null;
    private Integer liveColor = null;
    private Float borderRadiusWidth = null;
    private Integer bgColor = null;

    public PushUIConfigWrapper() {
    }

    public PushUIConfigWrapper(Object obj) {
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj != null) {
            return obj;
        }
        try {
            obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
            WrapperUtils.setField(obj, "horizontalMargin", this.horizontalMargin);
            WrapperUtils.setField(obj, "topMargin", this.topMargin);
            WrapperUtils.setField(obj, "textColor", this.textColor);
            WrapperUtils.setField(obj, "liveColor", this.liveColor);
            WrapperUtils.setField(obj, "borderRadiusWidth", this.borderRadiusWidth);
            WrapperUtils.setField(obj, "bgColor", this.bgColor);
            return obj;
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return obj;
        }
    }

    public Integer getHorizontalMargin() {
        Object obj = this.mBase;
        return obj == null ? this.horizontalMargin : (Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "horizontalMargin"), Integer.class, "com.byted.broadcast.lite");
    }

    public Integer getTopMargin() {
        Object obj = this.mBase;
        return obj == null ? this.topMargin : (Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "topMargin"), Integer.class, "com.byted.broadcast.lite");
    }

    public Integer getTextColor() {
        Object obj = this.mBase;
        return obj == null ? this.textColor : (Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "textColor"), Integer.class, "com.byted.broadcast.lite");
    }

    public Integer getLiveColor() {
        Object obj = this.mBase;
        return obj == null ? this.liveColor : (Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "liveColor"), Integer.class, "com.byted.broadcast.lite");
    }

    public Float getBorderRadiusWidth() {
        Object obj = this.mBase;
        return obj == null ? this.borderRadiusWidth : (Float) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "borderRadiusWidth"), Float.class, "com.byted.broadcast.lite");
    }

    public Integer getBgColor() {
        Object obj = this.mBase;
        return obj == null ? this.bgColor : (Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "bgColor"), Integer.class, "com.byted.broadcast.lite");
    }

    public void setHorizontalMargin(Integer num) {
        Object obj = this.mBase;
        if (obj == null) {
            this.horizontalMargin = num;
        } else {
            WrapperUtils.setField(obj, "horizontalMargin", num);
        }
    }

    public void setTopMargin(Integer num) {
        Object obj = this.mBase;
        if (obj == null) {
            this.topMargin = num;
        } else {
            WrapperUtils.setField(obj, "topMargin", num);
        }
    }

    public void setTextColor(Integer num) {
        Object obj = this.mBase;
        if (obj == null) {
            this.textColor = num;
        } else {
            WrapperUtils.setField(obj, "textColor", num);
        }
    }

    public void setLiveColor(Integer num) {
        Object obj = this.mBase;
        if (obj == null) {
            this.liveColor = num;
        } else {
            WrapperUtils.setField(obj, "liveColor", num);
        }
    }

    public void setBorderRadiusWidth(Float f) {
        Object obj = this.mBase;
        if (obj == null) {
            this.borderRadiusWidth = f;
        } else {
            WrapperUtils.setField(obj, "borderRadiusWidth", f);
        }
    }

    public void setBgColor(Integer num) {
        Object obj = this.mBase;
        if (obj == null) {
            this.bgColor = num;
        } else {
            WrapperUtils.setField(obj, "bgColor", num);
        }
    }
}
