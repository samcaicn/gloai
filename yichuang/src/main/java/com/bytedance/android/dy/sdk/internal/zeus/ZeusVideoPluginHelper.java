package com.bytedance.android.dy.sdk.internal.zeus;

import android.app.Application;
import com.bytedance.android.dy.sdk.platform.PluginInitCallback;
import com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ZeusVideoPluginHelper {
    public static final String PLAYER_PLUGIN_PACKAGE_NAME = "com.byted.ttm.player";
    public static final String VIDEO_PLUGIN_PACKAGE_NAME = "com.byted.saas.video";

    public static void initZeus(Application application, boolean z) {
        if (application == null) {
            return;
        }
        ZeusPlatformUtils.initZeus(application);
        if (z) {
            ZeusPlatformUtils.fetchPlugin(VIDEO_PLUGIN_PACKAGE_NAME);
        }
    }

    public static void initZeusVideo(Application application, boolean z, PluginInitCallback pluginInitCallback) {
        initZeus(application, z);
        ZeusPlatformUtils.checkPluginInit(VIDEO_PLUGIN_PACKAGE_NAME, pluginInitCallback);
    }
}
