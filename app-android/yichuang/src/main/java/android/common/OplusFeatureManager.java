package android.common;

import android.common.OplusFeatureList;
import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class OplusFeatureManager {
    private static final String TAG = "OplusFeatureManager";
    private static OplusFeatureManager sInstance = null;
    private static final HashMap<String, Boolean> sFeatureSwitchMap = new HashMap<>();
    private static final HashMap<String, Boolean> sFeatureTraceMap = new HashMap<>();
    private static final boolean[] mFeatureDisable = new boolean[OplusFeatureList.OplusIndex.End.ordinal()];
    private static final boolean[] mFeatureTraing = new boolean[OplusFeatureList.OplusIndex.End.ordinal()];

    public OplusFeatureManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusFeatureManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusFeatureManager();
                }
            }
        }
        return sInstance;
    }

    public static void init(Context context) {
    }

    public static <T extends IOplusCommonFeature> boolean isSupport(T def) {
        int index = getIndex(def);
        boolean disable = mFeatureDisable[index];
        if (disable) {
            synchronized (def.getDefault()) {
                disable = mFeatureDisable[index];
            }
        }
        return !disable;
    }

    public static <T extends IOplusCommonFeature> boolean isTracing(T def) {
        int index = getIndex(def);
        boolean enable = mFeatureTraing[index];
        if (enable) {
            synchronized (def.getDefault()) {
                enable = mFeatureTraing[index];
            }
        }
        return enable;
    }

    public static boolean isSupport(String name) {
        synchronized (sFeatureSwitchMap) {
        }
        return true;
    }

    public static boolean isTracing(String name) {
        synchronized (sFeatureTraceMap) {
        }
        return false;
    }

    public static <T extends IOplusCommonFeature> T getTraceMonitor(T real) {
        if (real == null) {
            throw new IllegalArgumentException("params must not be null");
        }
        OplusFeatureList.OplusIndex index = real.index();
        if (isTracing(real)) {
            DynamicProxy handler = new DynamicProxy(real, index.name());
            Class<T> cls = (Class) real.getDefault().getClass().getGenericInterfaces()[0];
            return (T) Proxy.newProxyInstance(handler.getClass().getClassLoader(), new Class[]{cls}, handler);
        }
        return real;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class DynamicProxy implements InvocationHandler {
        private String feature;
        private Object realObj;

        public DynamicProxy(Object object, String f) {
            this.realObj = object;
            this.feature = f;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object o, Method method, Object[] objects) throws Throwable {
            Object result = method.invoke(this.realObj, objects);
            return result;
        }
    }

    private static <T extends IOplusCommonFeature> int getIndex(T service) {
        if (service == null) {
            throw new IllegalArgumentException("dummy must not be null");
        }
        int index = service.index().ordinal();
        if (index >= mFeatureDisable.length) {
            throw new IllegalAccessError("index = " + index + " size = " + mFeatureDisable.length);
        }
        return index;
    }
}
