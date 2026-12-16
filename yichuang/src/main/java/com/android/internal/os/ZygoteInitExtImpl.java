package com.android.internal.os;

import android.app.IOplusCommonInjector;
import android.common.OplusFeatureCache;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Slog;
import com.oplus.phoenix.Phoenix;
import dalvik.system.ZygoteHooks;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ZygoteInitExtImpl implements IZygoteInitExt {
    private static final String PROP_OCOMPILER = "persist.oplus.ocompiler";
    private static final String PROP_SYSTEM_ABNORMAL_BOOT = "persist.sys.system.abnormalboot";
    private static final String PROP_SYSTEM_PROFILE = "persist.sys.oplus.profile";
    private static final String PROP_SYSTEM_START_COUNT = "sys.system_server.start_count";
    private static final String TAG = "ZygoteInitExtImpl";
    private static final String PROP_OCOMPILER_DEBUG = "persist.oplus.ocompiler.debug";
    private static final boolean DEBUG_OCOMPILER = SystemProperties.getBoolean(PROP_OCOMPILER_DEBUG, false);

    public ZygoteInitExtImpl(Object base) {
    }

    public void hookPreloadResources(Resources resources, String tag) {
        ((IOplusCommonInjector) OplusFeatureCache.getOrCreate(IOplusCommonInjector.DEFAULT, new Object[0])).hookPreloadResources(resources, tag);
    }

    public void beginHookPreload() {
        Phoenix.setBootstage(Phoenix.ANDROID_ZYGOTE_PRELOAD_START);
    }

    public void endHookPreload() {
        Phoenix.setBootstage(Phoenix.ANDROID_ZYGOTE_PRELOAD_END);
        com.oplus.content.OplusFeatureCache.init();
    }

    public void beginHookGcAndFinalize(boolean enableLazyPreload) {
        if (!enableLazyPreload) {
            Phoenix.setBootstage(Phoenix.ANDROID_ZYGOTE_GC_INIT_START);
        }
    }

    public void endHookGcAndFinalize(boolean enableLazyPreload) {
        if (!enableLazyPreload) {
            Phoenix.setBootstage(Phoenix.ANDROID_ZYGOTE_GC_INIT_END);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x001d -> B:6:0x003d). Please report as a decompilation issue!!! */
    public void addBootEvent(String bootevent) {
        FileOutputStream fbp = null;
        try {
            try {
                try {
                    fbp = new FileOutputStream("/proc/bootprof");
                    fbp.write(bootevent.getBytes());
                    fbp.flush();
                    fbp.close();
                } catch (Throwable th) {
                    if (fbp != null) {
                        try {
                            fbp.close();
                        } catch (IOException e) {
                            Slog.e("BOOTPROF", "Failure close /proc/bootprof entry", e);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                Slog.e("BOOTPROF", "Failure open /proc/bootprof, not found!", e2);
                if (fbp != null) {
                    fbp.close();
                }
            } catch (IOException e3) {
                Slog.e("BOOTPROF", "Failure open /proc/bootprof entry", e3);
                if (fbp != null) {
                    fbp.close();
                }
            }
        } catch (IOException e4) {
            Slog.e("BOOTPROF", "Failure close /proc/bootprof entry", e4);
        }
    }

    private void checkSystemBootReason() {
        int startCount = SystemProperties.getInt(PROP_SYSTEM_START_COUNT, 0);
        String abnormalBoot = SystemProperties.get(PROP_SYSTEM_ABNORMAL_BOOT);
        if (DEBUG_OCOMPILER) {
            Slog.d(TAG, "checkSystemBootReason startCount=" + startCount + ", abnormalBoot=" + abnormalBoot);
        }
        if (startCount > 0 && !TextUtils.isEmpty(abnormalBoot) && SystemProperties.getBoolean(PROP_OCOMPILER, false)) {
            Slog.i(TAG, "Set property persist.oplus.ocompiler=false");
            SystemProperties.set(PROP_OCOMPILER, Boolean.toString(false));
        }
    }

    public void hookStartSystemServer() {
        checkSystemBootReason();
    }

    public ZygoteServer createOcompZygote(String zygoteSocketName) {
        Slog.i(TAG, "Create ZygoteServer for zygote_ocomp, zygoteSocketName=" + zygoteSocketName);
        if (!zygoteSocketName.equals("zygote_ocomp")) {
            return null;
        }
        Zygote.initNativeState(false);
        ZygoteHooks.stopZygoteNoThreadCreation();
        ZygoteServer zygoteServer = new ZygoteServer(zygoteSocketName, "usap_pool_ocomp");
        return zygoteServer;
    }

    public boolean hookProfileSystemServer() {
        return SystemProperties.getBoolean(PROP_SYSTEM_PROFILE, false);
    }
}
