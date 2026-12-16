package com.bytedance.android.livesdk.utils.config;

import android.content.Context;
import com.bytedance.android.live.core.b.b;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.depend.IHostAppConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.model.g;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveBackgroundOptUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/utils/config/LiveBackgroundOptUtils;", "", "()V", "LOG_TAG", "", "traceLogger", "com/bytedance/android/livesdk/utils/config/LiveBackgroundOptUtils$traceLogger$1", "Lcom/bytedance/android/livesdk/utils/config/LiveBackgroundOptUtils$traceLogger$1;", "enableBackgroundStopPlayer", "", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "enableTimeoutEndRoom", AppConstants.API_HOST_LOG_PREFIX, "", PlayerMonitorEvent.LEVEL_INFO, "timeoutDuration", "", "trace", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveBackgroundOptUtils {
    public static final LiveBackgroundOptUtils a = new LiveBackgroundOptUtils();
    private static final a b = new a();

    private LiveBackgroundOptUtils() {
    }

    /* compiled from: LiveBackgroundOptUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/utils/config/LiveBackgroundOptUtils$traceLogger$1", "Lcom/bytedance/android/live/core/log/TraceLogger;", "getCommonParams", "Lorg/json/JSONObject;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends b {
        a() {
        }

        public JSONObject a() {
            return new JSONObject();
        }
    }

    @JvmStatic
    public static final boolean a(LiveMode liveMode) {
        l.d(liveMode, "liveMode");
        SettingKey settingKey = LiveSettingKeys.LIVE_BACKGROUND_SWITCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_BACKGROUND_SWITCH");
        if (((g) ZeusTransformUtils.preCheckCast(settingKey.getValue(), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a() && liveMode != LiveMode.AUDIO && !NetworkUtils.isWifi((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            IHostAppConfig appConfig = TTLiveSDK.hostService().config().appConfig();
            l.b(appConfig, "TTLiveSDK.hostService().config().appConfig()");
            if (!appConfig.isFreeFlow()) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean b(LiveMode liveMode) {
        l.d(liveMode, "liveMode");
        SettingKey settingKey = LiveSettingKeys.LIVE_BACKGROUND_SWITCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_BACKGROUND_SWITCH");
        if (((g) ZeusTransformUtils.preCheckCast(settingKey.getValue(), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
            SettingKey settingKey2 = LiveSettingKeys.LIVE_BACKGROUND_SWITCH;
            l.b(settingKey2, "LiveSettingKeys.LIVE_BACKGROUND_SWITCH");
            if (((g) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() > 0 && liveMode != LiveMode.AUDIO) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final long a() {
        SettingKey settingKey = LiveSettingKeys.LIVE_BACKGROUND_SWITCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_BACKGROUND_SWITCH");
        return ((g) ZeusTransformUtils.preCheckCast(settingKey.getValue(), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() * 60000;
    }

    @JvmStatic
    public static final void a(String str) {
        l.d(str, PlayerMonitorEvent.LEVEL_INFO);
        a.b(str);
    }

    private final void b(String str) {
        b.a("LiveBackgroundOpt", str);
    }
}
