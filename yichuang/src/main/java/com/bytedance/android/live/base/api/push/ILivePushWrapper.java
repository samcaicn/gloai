package com.bytedance.android.live.base.api.push;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.push.model.PushDataWrapper;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ILivePushWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.ILivePush";
    public static final String TAG = "livePush";

    void addPushInterceptor(PushInterceptorWrapper pushInterceptorWrapper);

    void clickPush(PushDataWrapper pushDataWrapper, Context context);

    void dismiss();

    void enterRoom(Context context, PushDataWrapper pushDataWrapper);

    boolean isShowing();

    void removePushInterceptor(PushInterceptorWrapper pushInterceptorWrapper);

    void reportPushClick(PushDataWrapper pushDataWrapper, ClickTypeWrapper clickTypeWrapper);

    void reportShow(PushDataWrapper pushDataWrapper);

    void requestPush(PushCallbackWrapper pushCallbackWrapper);

    void requestPushAndShow(boolean z, Activity activity, PushTypeWrapper pushTypeWrapper, PushCallbackWrapper pushCallbackWrapper, PushUIConfigWrapper pushUIConfigWrapper);

    void requestPushAndShow(boolean z, Activity activity, PushTypeWrapper pushTypeWrapper, PushCallbackWrapper pushCallbackWrapper, PushUIConfigWrapper pushUIConfigWrapper, Bundle bundle);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class PushTypeWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.ILivePush$PushType";
        public static final int CLOD_LAUNCH = 2;
        public static final int SELF_DRIVING = 1;
        public static final int VIDEO = 3;
        private Object mBase;
        private int value;

        public PushTypeWrapper() {
        }

        public PushTypeWrapper(int i) {
            this.value = i;
        }

        public PushTypeWrapper(Object obj) {
            this.mBase = obj;
        }

        public Object convertToBase() {
            Object obj = this.mBase;
            if (obj != null) {
                return obj;
            }
            try {
                obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                WrapperUtils.setField(obj, "value", Integer.valueOf(this.value));
                return obj;
            } catch (Reflector.ReflectedException e) {
                e.printStackTrace();
                return obj;
            }
        }

        public final int getValue() {
            Object obj = this.mBase;
            return obj == null ? this.value : ((Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "value"), Integer.class, "com.byted.broadcast.lite")).intValue();
        }

        public void setValue(int i) {
            Object obj = this.mBase;
            if (obj == null) {
                this.value = i;
            } else {
                WrapperUtils.setField(obj, "value", Integer.valueOf(i));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class ClickTypeWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.push.ILivePush$ClickType";
        public static final String CLOSE = "close";
        public static final String LIVE = "live";
        private Object mBase;
        private String value;

        public ClickTypeWrapper() {
        }

        public ClickTypeWrapper(String str) {
            this.value = str;
        }

        public ClickTypeWrapper(Object obj) {
            this.mBase = obj;
        }

        public Object convertToBase() {
            Object obj = this.mBase;
            if (obj != null) {
                return obj;
            }
            try {
                obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                WrapperUtils.setField(obj, "value", this.value);
                return obj;
            } catch (Reflector.ReflectedException e) {
                e.printStackTrace();
                return obj;
            }
        }

        public final String getValue() {
            return this.value;
        }

        public void setValue(String str) {
            Object obj = this.mBase;
            if (obj == null) {
                this.value = str;
            } else {
                WrapperUtils.setField(obj, "value", str);
            }
        }
    }
}
