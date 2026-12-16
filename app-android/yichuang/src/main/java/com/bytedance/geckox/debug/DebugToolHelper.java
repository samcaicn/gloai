package com.bytedance.geckox.debug;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DebugToolHelper {
    public static void debug(GeckoClient geckoClient, GeckoConfig geckoConfig) {
        try {
            Method declaredMethod = ZeusTransformUtils.forName("com.bytedance.geckox.debugtool.GeckoDebugTool", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredMethod("debug", GeckoClient.class, GeckoConfig.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, geckoClient, geckoConfig);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
