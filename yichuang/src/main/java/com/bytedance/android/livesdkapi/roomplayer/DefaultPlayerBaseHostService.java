package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import com.bytedance.android.livesdk.config.BroadcastPauseConfig;
import com.bytedance.android.livesdk.effect.model.LiveEffectInfo;
import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LiveDynamicSRConfig;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerDnsOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerNetAdapterConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.model.PlayerStallMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.model.PlayerTrafficMonitorConfig;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.utils.GeckoSDK;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: DefaultPlayerBaseHostService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J:\u0010\u0017\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u0019\u0012\u0004\u0012\u0002H\u001a0\u0018j\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u0019\u0012\u0004\u0012\u0002H\u001a`\u001b\"\b\b\u0000\u0010\u001a*\u00020\u001cH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J!\u0010\u001f\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001a0\u0019H\u0016¢\u0006\u0002\u0010!J(\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020$\u0018\u00010#2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0016H\u0016J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J(\u0010,\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0013\u0018\u00010#2\u0006\u0010-\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0016H\u0016J)\u0010.\u001a\u0004\u0018\u0001H\u001a\"\b\b\u0000\u0010\u001a*\u00020)2\u0006\u0010*\u001a\u00020\b2\u0006\u0010/\u001a\u0002H\u001aH\u0016¢\u0006\u0002\u00100J\b\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020\u0016H\u0016J\b\u00104\u001a\u00020\u0016H\u0016J\b\u00105\u001a\u00020\u0016H\u0016J\b\u00106\u001a\u00020\u0016H\u0016J\n\u00107\u001a\u0004\u0018\u000108H\u0016J\u0010\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\bH\u0016J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0#H\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020)H\u0016J\u0010\u0010?\u001a\u00020=2\u0006\u0010@\u001a\u00020AH\u0016J\u0018\u0010B\u001a\u00020=2\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020AH\u0016J$\u0010E\u001a\u00020=2\u0006\u0010F\u001a\u00020\b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0#H\u0016J\b\u0010H\u001a\u00020\bH\u0016J\b\u0010I\u001a\u00020=H\u0016J\b\u0010J\u001a\u00020\u0006H\u0016¨\u0006K"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/DefaultPlayerBaseHostService;", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "()V", "alog", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerALogger;", "appId", "", "appLogServerDeviceID", "", "appName", "appRegion", "audienceCount", Api.KEY_CHANNEL, "context", "Landroid/content/Context;", "currentUserId", "deviceScore", "", "dnsDelayLoadTime", "", "apiName", "enableLiveIO", "", "getBusiness", "Ljava/util/HashMap;", "Ljava/lang/Class;", "T", "Lkotlin/collections/HashMap;", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", "getColorWeakModelEffectInfo", "Lcom/bytedance/android/livesdk/effect/model/LiveEffectInfo;", "getConfig", "type", "(Ljava/lang/Class;)Ljava/lang/Object;", "getCpuRateAndSpeed", "", "", "appContext", "isImmediately", "getDalvikPss", "getHostData", "", Api.KEY_ENCRYPT_RESP_KEY, "Lcom/bytedance/android/livesdkapi/host/HostDataKey;", "getPssInfo", "isFirst", "getSettingsValueForKey", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "hostFlavor", "Lcom/bytedance/android/livesdkapi/model/LivePlayerHostFlavor;", "isFoldScreen", "isFreeFlow", "isLocalTest", "isPad", "livePlayerNetwork", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerNetwork;", "loadLibrary", "shortName", "nqeParams", "postRxBusEvent", "", "any", "reportDataToDiagnoseDataManager", "data", "Lorg/json/JSONObject;", "slardarLog", "tag", PlayerMonitorEvent.LEVEL_INFO, "teaLog", "eventName", Api.COL_PARAM, "tobLicenseDir", "updateSetting", "updateVersionCode", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DefaultPlayerBaseHostService implements ILivePlayerHostService {
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public ILivePlayerALogger alog() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int appId() {
        return 1128;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appLogServerDeviceID() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appName() {
        return "undefine";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appRegion() {
        return "undefine";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int audienceCount() {
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String channel() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Context context() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String currentUserId() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public float deviceScore() {
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public long dnsDelayLoadTime(String apiName) {
        l.e(apiName, "apiName");
        return 5L;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean enableLiveIO() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public LiveEffectInfo getColorWeakModelEffectInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int getDalvikPss(Context context) {
        l.e((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Object getHostData(HostDataKey key) {
        l.e(key, Api.KEY_ENCRYPT_RESP_KEY);
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, Long> getPssInfo(boolean isFirst, boolean isImmediately) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T> T getSettingsValueForKey(String key, T defaultValue) {
        l.e(key, Api.KEY_ENCRYPT_RESP_KEY);
        l.e(defaultValue, "defaultValue");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isFoldScreen() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isFreeFlow() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isLocalTest() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isPad() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public ILivePlayerNetwork livePlayerNetwork() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int loadLibrary(String shortName) {
        l.e(shortName, "shortName");
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void postRxBusEvent(Object any) {
        l.e(any, "any");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void reportDataToDiagnoseDataManager(JSONObject data) {
        l.e(data, "data");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void slardarLog(String tag, JSONObject info) {
        l.e(tag, "tag");
        l.e(info, PlayerMonitorEvent.LEVEL_INFO);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void teaLog(String eventName, Map<String, String> params) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(eventName, "eventName");
        l.e(map, Api.COL_PARAM);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String tobLicenseDir() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void updateSetting() {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int updateVersionCode() {
        return GeckoSDK.GECKO_AID;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T> T getConfig(Class<T> type) {
        l.e(type, "type");
        if (l.a(type, PlayerMonitorConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerMonitorConfig(true, false, false, false, false, false, false, false, false, false, false, false, false, 8190, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerBlackScreenMonitorConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerBlackScreenMonitorConfig(0, 0L, 0L, 7, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerTrafficMonitorConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerTrafficMonitorConfig(false, 0L, 0L, 7, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerStallMonitorConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerStallMonitorConfig(0, 1, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerConfig(false, false, false, false, false, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 4194303, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerModularizationConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerModularizationConfig(false, false, 3, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerShareConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerShareConfig(false, 0, null, 0L, false, null, null, false, null, false, false, 2047, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerDnsOptimizeConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerDnsOptimizeConfig(false, false, 3, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerLivePlayerConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerLivePlayerConfig(false, false, false, false, false, false, false, false, false, 0, 0, 2047, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerSpmLoggerConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerSpmLoggerConfig(false, false, false, false, 15, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerNetAdapterConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerNetAdapterConfig(false, 0.0f, 0, 0.0f, 0, 31, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, PlayerSurfaceRenderConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new PlayerSurfaceRenderConfig(false, false, false, 7, null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, BroadcastPauseConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new BroadcastPauseConfig(false, (String) null, (String) null, 7, (g) null), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (l.a(type, LiveDynamicSRConfig.class)) {
            return (T) ZeusTransformUtils.preCheckCast(new LiveDynamicSRConfig(), Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("unSupport Player Config " + type.getSimpleName()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, String> nqeParams() {
        return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public LivePlayerHostFlavor hostFlavor() {
        return LivePlayerHostFlavor.DEFAULT;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T extends IPlayerBusiness> HashMap<Class<T>, T> getBusiness() {
        return new HashMap<>();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, Double> getCpuRateAndSpeed(Context appContext, boolean isImmediately) {
        l.e((Context) ZeusTransformUtils.wrapperContextForParams(appContext, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "appContext");
        return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
