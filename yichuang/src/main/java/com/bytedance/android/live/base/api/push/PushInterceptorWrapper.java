package com.bytedance.android.live.base.api.push;

import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface PushInterceptorWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.PushInterceptor";

    InterceptResultWrapper intercept();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class InterceptResultWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.PushInterceptor$InterceptResult";
        public boolean intercept;
        public String interceptReason;
        private Object mBase;

        public InterceptResultWrapper(boolean z) {
            this(z, "");
        }

        public InterceptResultWrapper() {
            this.intercept = false;
            this.interceptReason = "";
        }

        public InterceptResultWrapper(boolean z, String str) {
            this.intercept = false;
            this.interceptReason = "";
            this.intercept = z;
            this.interceptReason = "";
        }

        public InterceptResultWrapper(Object obj) {
            this.intercept = false;
            this.interceptReason = "";
            this.mBase = obj;
        }

        public Object convertToBase() {
            Object obj = this.mBase;
            if (obj != null) {
                return obj;
            }
            try {
                obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                WrapperUtils.setField(obj, "intercept", Boolean.valueOf(this.intercept));
                WrapperUtils.setField(obj, "interceptReason", this.interceptReason);
                return obj;
            } catch (Reflector.ReflectedException e) {
                e.printStackTrace();
                return obj;
            }
        }

        public boolean getIntercept() {
            Object obj = this.mBase;
            return obj == null ? this.intercept : ((Boolean) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "intercept", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }

        public String getInterceptReason() {
            Object obj = this.mBase;
            return obj == null ? this.interceptReason : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "interceptReason", ""), String.class, "com.byted.broadcast.lite");
        }

        public void setIntercept(boolean z) {
            Object obj = this.mBase;
            if (obj == null) {
                this.intercept = z;
            } else {
                WrapperUtils.setField(obj, "intercept", Boolean.valueOf(z));
            }
        }

        public void setInterceptReason(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.interceptReason = str;
            } else {
                WrapperUtils.setField(obj, "interceptReason", str);
            }
        }
    }
}
