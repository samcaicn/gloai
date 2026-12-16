package com.bytedance.android.livesdk.performance;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveSdkInitHelper {
    public static final String LIVE_SDK_INIT_DURATION_OPT = "live_sdk_init_duration_opt";
    public static final String LIVE_SDK_INIT_SP = "ttlive_open_sdk_init_shared_pref_cache";
    public static final String LIVE_SDK_SETTINGS_SP = "ttlive_open_sdk_shared_pref_cache";
    private static JSONObject initConfig = null;
    private static SharedPreferences initSharedPreferences = null;
    private static boolean isLocalTest = false;
    private static final Executor liveExecutor = PThreadExecutorsUtils.newSingleThreadExecutor(new DefaultThreadFactory("LiveSdkInitHelper"));
    private static CountDownLatch liveFeedProtoDecodersLock;
    private static SharedPreferences localSharedPreferences;

    public static boolean isEnableLauncherOpt() {
        return true;
    }

    public static boolean isEnableServiceOpt() {
        return true;
    }

    public static boolean isEnableSettingOpt() {
        return true;
    }

    private static JSONObject getInitConfig(Context context) {
        String string;
        if (initConfig == null) {
            synchronized (LiveSdkInitHelper.class) {
                if (initConfig == null) {
                    try {
                        if (isLocalTest && getLocalSharedPreferences().contains(LIVE_SDK_INIT_DURATION_OPT)) {
                            string = getLocalSharedPreferences().getString(LIVE_SDK_INIT_DURATION_OPT, "{}");
                        } else {
                            string = getInitSharedPreferences().getString(LIVE_SDK_INIT_DURATION_OPT, "{}");
                        }
                        initConfig = new JSONObject(string);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return initConfig;
    }

    public static Context getContext() {
        if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplicationUsingReflection(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private static Application getApplicationUsingReflection() {
        try {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("android.app.ActivityThread", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("currentApplication", new Class[0]).invoke(null, (Object[]) null), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return null;
        }
    }

    public static SharedPreferences getInitSharedPreferences() {
        if (initSharedPreferences == null) {
            initSharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(LIVE_SDK_INIT_SP, 0);
        }
        return initSharedPreferences;
    }

    public static SharedPreferences getLocalSharedPreferences() {
        if (localSharedPreferences == null) {
            localSharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(LIVE_SDK_SETTINGS_SP, 0);
        }
        return localSharedPreferences;
    }

    public static void setLocalTest(boolean z) {
        isLocalTest = z;
    }

    public static Executor getLiveExecutor() {
        return liveExecutor;
    }

    public static CountDownLatch getLiveFeedProtoDecodersLock() {
        return liveFeedProtoDecodersLock;
    }

    public static void setLiveFeedProtoDecodersLock(CountDownLatch countDownLatch) {
        liveFeedProtoDecodersLock = countDownLatch;
    }
}
