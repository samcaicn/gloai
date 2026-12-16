package com.bytedance.frameworks.baselib.network.http.cronet;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.SsCronetHttpClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTAppStateManager {
    private static final String TAG = "TTAppStateManager";
    private static volatile AppStartState sAppStartState = AppStartState.NormalStart;
    private static volatile AppStartState sAppDelayState = AppStartState.Default;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum AppStartState {
        NormalStart(-1),
        ColdStart(0),
        HotStart(1),
        WarmStart(2),
        WeakNet(3),
        Default(4);

        final int state;

        AppStartState(int i) {
            this.state = i;
        }

        public static AppStartState valueOf(String str) {
            return (AppStartState) ZeusTransformUtils.preCheckCast(Enum.valueOf(AppStartState.class, str), AppStartState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static AppStartState getAppDelayState() {
        return sAppDelayState;
    }

    public static int getAppStartUpState() {
        return sAppStartState.state;
    }

    public static void setAppDelayState(AppStartState appStartState) {
        sAppDelayState = appStartState;
    }

    public static void setAppStartUpState(AppStartState appStartState) {
        try {
            sAppStartState = appStartState;
            ICronetClient cronetClient = SsCronetHttpClient.getCronetClient();
            if (cronetClient != null) {
                int i = appStartState.state;
                Logger.d(TAG, "Set app start-up state: " + i);
                if (i < 0 || i > 2) {
                    return;
                }
                Reflect.on(cronetClient).call("setAppStartUpState", new Class[]{Integer.TYPE}, Integer.valueOf(i)).get();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
