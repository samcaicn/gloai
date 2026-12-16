package com.ttnet.org.chromium.base;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CommandLineInitUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String COMMAND_LINE_FILE_PATH = "/data/local";
    private static final String COMMAND_LINE_FILE_PATH_DEBUG_APP = "/data/local/tmp";

    private CommandLineInitUtil() {
    }

    private static String getDebugAppJBMR1(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Settings.Global.getInt(context2.getContentResolver(), "adb_enabled", 0) == 1) {
            return Settings.Global.getString(context2.getContentResolver(), "debug_app");
        }
        return null;
    }

    private static String getDebugAppPreJBMR1(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Settings.System.getInt(context2.getContentResolver(), "adb_enabled", 0) == 1) {
            return Settings.System.getString(context2.getContentResolver(), "debug_app");
        }
        return null;
    }

    public static void initCommandLine(String str) {
        initCommandLine(str, null);
    }

    public static void initCommandLine(String str, Supplier<Boolean> supplier) {
        Supplier supplier2 = (Supplier) ZeusTransformUtils.wrapperContextForParams(supplier, Supplier.class, "com.byted.broadcast.lite");
        File file = new File(COMMAND_LINE_FILE_PATH_DEBUG_APP, str);
        if (!file.exists() || !shouldUseDebugCommandLine(supplier2)) {
            file = new File(COMMAND_LINE_FILE_PATH, str);
        }
        CommandLine.initFromFile(file.getPath());
    }

    private static boolean shouldUseDebugCommandLine(Supplier<Boolean> supplier) {
        Supplier supplier2 = (Supplier) ZeusTransformUtils.wrapperContextForParams(supplier, Supplier.class, "com.byted.broadcast.lite");
        if (supplier2 != null && ((Boolean) ZeusTransformUtils.preCheckCast(supplier2.get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return true;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        return context.getPackageName().equals(Build.VERSION.SDK_INT < 17 ? getDebugAppPreJBMR1(context) : getDebugAppJBMR1(context)) || BuildInfo.isDebugAndroid();
    }
}
