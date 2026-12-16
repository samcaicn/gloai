package com.ttnet.org.chromium.base;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Process;
import android.preference.PreferenceManager;
import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class ContextUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ContextUtils";
    private static Context sApplicationContext;
    private static String sProcessName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class Holder {
        private static SharedPreferences sSharedPreferences = ContextUtils.access$000();

        private Holder() {
        }

        static /* synthetic */ SharedPreferences access$102(SharedPreferences sharedPreferences) {
            SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
            sSharedPreferences = sharedPreferences2;
            return sharedPreferences2;
        }
    }

    static /* synthetic */ SharedPreferences access$000() {
        return fetchAppSharedPreferences();
    }

    private static SharedPreferences fetchAppSharedPreferences() {
        return PreferenceManager.getDefaultSharedPreferences(sApplicationContext);
    }

    public static SharedPreferences getAppSharedPreferences() {
        return Holder.sSharedPreferences;
    }

    public static AssetManager getApplicationAssets() {
        Context applicationContext = getApplicationContext();
        while (true) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(applicationContext, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(context, ContextWrapper.class)) {
                return context.getAssets();
            }
            applicationContext = ((ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext();
        }
    }

    public static Context getApplicationContext() {
        return sApplicationContext;
    }

    public static String getProcessName() {
        String str = sProcessName;
        if (str != null) {
            return str;
        }
        try {
            Class forName = ZeusTransformUtils.forName("android.app.ActivityThread", "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(forName.getMethod("getProcessName", new Class[0]).invoke(forName.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]), String.class, "com.byted.broadcast.lite");
            sProcessName = str2;
            return str2;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void initApplicationContext(Context context) {
        initJavaSideApplicationContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public static void initApplicationContextForTests(Context context) {
        initJavaSideApplicationContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        Holder.access$102(fetchAppSharedPreferences());
    }

    private static void initJavaSideApplicationContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (BuildConfig.DCHECK_IS_ON && ZeusTransformUtils.instanceOf(context2, Application.class)) {
            context2 = new ContextWrapper(context2);
        }
        sApplicationContext = context2;
    }

    public static boolean isIsolatedProcess() {
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(Process.class.getMethod("isIsolated", new Class[0]).invoke(null, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
