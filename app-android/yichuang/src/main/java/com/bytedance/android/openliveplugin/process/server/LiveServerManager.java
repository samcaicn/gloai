package com.bytedance.android.openliveplugin.process.server;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.dy.sdk.platform.ZeusPlatformServerManager;
import com.bytedance.android.dy.sdk.platform.ZeusPlatformUtils;
import com.bytedance.android.openliveplugin.LivePluginHelper;
import com.bytedance.android.openliveplugin.stub.logger.TTLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class LiveServerManager extends ZeusPlatformServerManager {
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreate() {
        TTLogger.d("LiveServerManager onCreate");
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            TTLogger.d("LiveServerManager initZeus");
            ZeusPlatformUtils.initZeus((Application) applicationContext, true, LivePluginHelper.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return super.onCreate();
    }
}
