package oplus.util;

import android.os.SystemProperties;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusGcSupressionExtImpl implements IOplusGcSupressionExt {
    private static Method sDesupressionGC;
    private static Method sGetRuntime;
    private static volatile OplusGcSupressionExtImpl sInstance = null;
    private static boolean sIsSupressionFeatureEnabled;
    private static Object sObj;
    private static Method sSupressionGC;
    private static Class sVmRuntime;

    static {
        sIsSupressionFeatureEnabled = false;
        sVmRuntime = null;
        sGetRuntime = null;
        sObj = null;
        sSupressionGC = null;
        sDesupressionGC = null;
        if (SystemProperties.getInt("sys.gcsupression.optimize.enable", 1) != 0) {
            sIsSupressionFeatureEnabled = true;
        }
        try {
            if (sVmRuntime == null) {
                sVmRuntime = Class.forName("dalvik.system.VMRuntime");
                sGetRuntime = sVmRuntime.getMethod("getRuntime", null);
                sObj = sGetRuntime.invoke(null, null);
                sSupressionGC = sVmRuntime.getMethod("SupressionGC", Integer.TYPE, Integer.TYPE);
                sDesupressionGC = sVmRuntime.getMethod("DesupressionGC", Integer.TYPE);
            }
        } catch (NoSuchMethodException e) {
            Log.d("OplusActivityThreadExtImpl", e.toString());
        } catch (Exception e2) {
            Log.d("OplusActivityThreadExtImpl", e2.toString());
        }
    }

    public OplusGcSupressionExtImpl(Object obj) {
    }

    public static OplusGcSupressionExtImpl getInstance(Object obj) {
        if (sInstance == null) {
            synchronized (OplusGcSupressionExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new OplusGcSupressionExtImpl(obj);
                }
            }
        }
        return sInstance;
    }

    public void callGcSupression(int type, int time) {
        if (sIsSupressionFeatureEnabled) {
            try {
                sSupressionGC.invoke(sObj, Integer.valueOf(type), Integer.valueOf(time));
            } catch (Exception e) {
                Log.d("callGcSupression", e.toString());
            }
        }
    }

    public void callGcDesupression(int type) {
        if (sIsSupressionFeatureEnabled) {
            try {
                sDesupressionGC.invoke(sObj, Integer.valueOf(type));
            } catch (Exception e) {
                Log.d("callGcDesupression", e.toString());
            }
        }
    }
}
