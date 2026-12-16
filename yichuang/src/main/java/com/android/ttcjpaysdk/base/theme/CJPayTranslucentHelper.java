package com.android.ttcjpaysdk.base.theme;

import android.app.Activity;
import android.app.ActivityOptions;
import android.os.Build;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTranslucentHelper {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface TranslucentListener {
        void onTranslucent();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class MyInvocationHandler implements InvocationHandler {
        private TranslucentListener listener;

        MyInvocationHandler(TranslucentListener translucentListener) {
            this.listener = (TranslucentListener) ZeusTransformUtils.wrapperContextForParams(translucentListener, TranslucentListener.class, "com.byted.broadcast.lite");
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            TranslucentListener translucentListener;
            try {
                if (!((Boolean) ZeusTransformUtils.preCheckCast(objArr[0], Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (translucentListener = this.listener) == null) {
                    return null;
                }
                translucentListener.onTranslucent();
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static boolean cancelTranslucent(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (!checkTranslucent(activity2)) {
            return false;
        }
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activity2, new Object[0]);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean setTranslucent(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (!checkCancelTranslucent(activity2)) {
            return false;
        }
        try {
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Object newProxyInstance = Proxy.newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls}, new MyInvocationHandler(null));
            if (Build.VERSION.SDK_INT >= 21) {
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(activity2, new Object[0]);
                Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(activity2, newProxyInstance, invoke);
            } else {
                Method declaredMethod3 = Activity.class.getDeclaredMethod("convertToTranslucent", cls);
                declaredMethod3.setAccessible(true);
                declaredMethod3.invoke(activity2, newProxyInstance);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean checkCancelTranslucent(Activity activity) {
        try {
            Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean checkTranslucent(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        try {
            Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            if (Build.VERSION.SDK_INT >= 21) {
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(activity2, new Object[0]);
                Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            } else {
                Activity.class.getDeclaredMethod("convertToTranslucent", cls);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
