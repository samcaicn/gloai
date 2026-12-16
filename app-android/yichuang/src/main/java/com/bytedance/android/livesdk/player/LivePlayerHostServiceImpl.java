package com.bytedance.android.livesdk.player;

import android.content.Context;
import com.bytedance.android.live.base.sp.TTOpenLiveSettingUtil;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.business.IHostLivePlayerContext;
import com.bytedance.android.livesdk.config.BroadcastPauseConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.effect.model.LiveEffectInfo;
import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerDnsOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerNetAdapterConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerBusiness;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: LivePlayerHostServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u001bH\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001bH\u0016J\b\u0010(\u001a\u00020)H\u0016J:\u0010*\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u0002H+0\u000b\u0012\u0004\u0012\u0002H+0\nj\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H+0\u000b\u0012\u0004\u0012\u0002H+`\r\"\b\b\u0000\u0010+*\u00020\fH\u0016J\n\u0010,\u001a\u0004\u0018\u00010-H\u0016J#\u0010.\u001a\u0004\u0018\u0001H+\"\u0004\b\u0000\u0010+2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H+0\u000bH\u0016¢\u0006\u0002\u00100J(\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u000203\u0018\u0001022\u0006\u00104\u001a\u00020!2\u0006\u00105\u001a\u00020)H\u0016J\u0010\u00106\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u000209H\u0016J(\u0010:\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020&\u0018\u0001022\u0006\u0010;\u001a\u00020)2\u0006\u00105\u001a\u00020)H\u0016J)\u0010<\u001a\u0004\u0018\u0001H+\"\b\b\u0000\u0010+*\u00020\u00102\u0006\u00108\u001a\u00020\u001b2\u0006\u0010=\u001a\u0002H+H\u0016¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020)H\u0016J\b\u0010B\u001a\u00020)H\u0016J\b\u0010C\u001a\u00020)H\u0016J\b\u0010D\u001a\u00020)H\u0016J\n\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0010\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u001bH\u0016J\b\u0010I\u001a\u00020JH\u0002J\u0014\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b02H\u0016J\u0010\u0010L\u001a\u00020J2\u0006\u0010M\u001a\u00020\u0010H\u0016J\u0010\u0010N\u001a\u00020J2\u0006\u0010O\u001a\u00020PH\u0016J\u0018\u0010Q\u001a\u00020J2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020PH\u0016J$\u0010T\u001a\u00020J2\u0006\u0010U\u001a\u00020\u001b2\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b02H\u0016J\b\u0010W\u001a\u00020\u001bH\u0016J\b\u0010X\u001a\u00020JH\u0016J\b\u0010Y\u001a\u00020\u0019H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R:\u0010\t\u001a.\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\nj\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014¨\u0006Z"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerHostServiceImpl;", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "()V", "basePlayerService", "Lcom/bytedance/android/livesdk/player/LivePlayerBaseHostService;", "getBasePlayerService", "()Lcom/bytedance/android/livesdk/player/LivePlayerBaseHostService;", "basePlayerService$delegate", "Lkotlin/Lazy;", "businesses", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", "Lkotlin/collections/HashMap;", "cachedSetting", "Ljava/util/concurrent/ConcurrentHashMap;", "", "monitorService", "Lcom/bytedance/android/livesdk/player/LivePlayerMonitorService;", "getMonitorService", "()Lcom/bytedance/android/livesdk/player/LivePlayerMonitorService;", "monitorService$delegate", "alog", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerALogger;", "appId", "", "appLogServerDeviceID", "", "appName", "appRegion", "audienceCount", Api.KEY_CHANNEL, "context", "Landroid/content/Context;", "currentUserId", "deviceScore", "", "dnsDelayLoadTime", "", "apiName", "enableLiveIO", "", "getBusiness", "T", "getColorWeakModelEffectInfo", "Lcom/bytedance/android/livesdk/effect/model/LiveEffectInfo;", "getConfig", "type", "(Ljava/lang/Class;)Ljava/lang/Object;", "getCpuRateAndSpeed", "", "", "appContext", "isImmediately", "getDalvikPss", "getHostData", Api.KEY_ENCRYPT_RESP_KEY, "Lcom/bytedance/android/livesdkapi/host/HostDataKey;", "getPssInfo", "isFirst", "getSettingsValueForKey", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "hostFlavor", "Lcom/bytedance/android/livesdkapi/model/LivePlayerHostFlavor;", "isFoldScreen", "isFreeFlow", "isLocalTest", "isPad", "livePlayerNetwork", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerNetwork;", "loadLibrary", "shortName", "loadSetting", "", "nqeParams", "postRxBusEvent", "any", "reportDataToDiagnoseDataManager", "data", "Lorg/json/JSONObject;", "slardarLog", "tag", PlayerMonitorEvent.LEVEL_INFO, "teaLog", "eventName", Api.COL_PARAM, "tobLicenseDir", "updateSetting", "updateVersionCode", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.player.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerHostServiceImpl implements ILivePlayerHostService {
    private final kotlin.g a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final ConcurrentHashMap<Class<?>, Object> c = new ConcurrentHashMap<>();
    private final HashMap<Class<? extends IPlayerBusiness>, IPlayerBusiness> d = new HashMap<>();

    private final LivePlayerMonitorService a() {
        return (LivePlayerMonitorService) ZeusTransformUtils.preCheckCast(this.a.a(), LivePlayerMonitorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final LivePlayerBaseHostService b() {
        return (LivePlayerBaseHostService) ZeusTransformUtils.preCheckCast(this.b.a(), LivePlayerBaseHostService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appName() {
        return "live_sdk_saas";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appRegion() {
        return "cn";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int audienceCount() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isFoldScreen() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int loadLibrary(String shortName) {
        kotlin.jvm.internal.l.d(shortName, "shortName");
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void reportDataToDiagnoseDataManager(JSONObject data) {
        kotlin.jvm.internal.l.d(data, "data");
    }

    /* compiled from: LivePlayerHostServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.player.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Consumer<Boolean> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            LivePlayerHostServiceImpl.this.updateSetting();
        }
    }

    /* compiled from: LivePlayerHostServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.player.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.b("live_player_middle", "update setting error : " + th.getMessage());
        }
    }

    public LivePlayerHostServiceImpl() {
        TTOpenLiveSettingUtil.update.subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LivePlayerHostServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/LivePlayerMonitorService;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.player.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<LivePlayerMonitorService> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LivePlayerMonitorService invoke() {
            return new LivePlayerMonitorService();
        }
    }

    /* compiled from: LivePlayerHostServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/LivePlayerBaseHostService;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.player.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<LivePlayerBaseHostService> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LivePlayerBaseHostService invoke() {
            return new LivePlayerBaseHostService();
        }
    }

    private final void c() {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = this.c;
        SettingKey settingKey = LiveSettingKeys.LIVE_PLAYER_MONITOR_LOG;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PLAYER_MONITOR_LOG");
        concurrentHashMap.put(PlayerMonitorConfig.class, settingKey.getValue());
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap2 = this.c;
        SettingKey settingKey2 = LiveSettingKeys.PLAYER_CONFIG;
        kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.PLAYER_CONFIG");
        concurrentHashMap2.put(PlayerConfig.class, settingKey2.getValue());
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap3 = this.c;
        SettingKey settingKey3 = LiveSettingKeys.PLAYER_MODULARIZATION_CONFIG;
        kotlin.jvm.internal.l.b(settingKey3, "LiveSettingKeys.PLAYER_MODULARIZATION_CONFIG");
        concurrentHashMap3.put(PlayerModularizationConfig.class, settingKey3.getValue());
        this.c.put(PlayerShareConfig.class, LiveInitSettingKeys.get_LIVE_PLAYER_SHARE_CONFIG());
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap4 = this.c;
        SettingKey settingKey4 = LiveSettingKeys.PLAYER_SPM_LOGGER;
        kotlin.jvm.internal.l.b(settingKey4, "LiveSettingKeys.PLAYER_SPM_LOGGER");
        concurrentHashMap4.put(PlayerSpmLoggerConfig.class, settingKey4.getValue());
        com.bytedance.android.live.core.setting.q qVar = com.bytedance.android.live.core.setting.q.a;
        Class cls = Integer.TYPE;
        if (cls == null) {
            kotlin.jvm.internal.l.a();
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(qVar.a("TT_APP_SETTING", "dns_opt_method", (Type) ZeusTransformUtils.preCheckCast(cls, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -1), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        if (intValue == -1) {
            intValue = LiveInitSettingKeys.get_DNS_OPT_METHOD();
        }
        this.c.put(PlayerDnsOptimizeConfig.class, new PlayerDnsOptimizeConfig(intValue == 1, LiveInitSettingKeys.get_DNS_OPT_FREE_FLOW_ENABLE()));
        SettingKey settingKey5 = LiveSettingKeys.LIVE_HARDWARD_DECODE_H264_ENABLE;
        kotlin.jvm.internal.l.b(settingKey5, "LiveSettingKeys.LIVE_HARDWARD_DECODE_H264_ENABLE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey5.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = num != null && num.intValue() == 1;
        SettingKey settingKey6 = LiveSettingKeys.LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE;
        kotlin.jvm.internal.l.b(settingKey6, "LiveSettingKeys.LIVE_HAR…ARD_DECODE_BYTEVC1_ENABLE");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey6.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z2 = num2 != null && num2.intValue() == 1;
        SettingKey settingKey7 = LiveSettingKeys.LIVE_SDK_NTP_ENABLE;
        kotlin.jvm.internal.l.b(settingKey7, "LiveSettingKeys.LIVE_SDK_NTP_ENABLE");
        Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(settingKey7.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z3 = num3 != null && num3.intValue() == 1;
        SettingKey settingKey8 = LiveSettingKeys.LIVE_SDK_FAST_OPEN_DISABLE;
        kotlin.jvm.internal.l.b(settingKey8, "LiveSettingKeys.LIVE_SDK_FAST_OPEN_DISABLE");
        Integer num4 = (Integer) ZeusTransformUtils.preCheckCast(settingKey8.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z4 = num4 != null && num4.intValue() == 0;
        SettingKey settingKey9 = LiveSettingKeys.ENABLE_LIVE_HTTPK_DEGRADE;
        kotlin.jvm.internal.l.b(settingKey9, "LiveSettingKeys.ENABLE_LIVE_HTTPK_DEGRADE");
        Object value = settingKey9.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.ENABLE_LIVE_HTTPK_DEGRADE.value");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        SettingKey settingKey10 = LiveConfigSettingKeys.LIVE_SDK_TFO_PRECONNECT_ENABLE;
        kotlin.jvm.internal.l.b(settingKey10, "LiveConfigSettingKeys.LI…SDK_TFO_PRECONNECT_ENABLE");
        Object value2 = settingKey10.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveConfigSettingKeys.LI…O_PRECONNECT_ENABLE.value");
        this.c.put(PlayerLivePlayerConfig.class, new PlayerLivePlayerConfig(z, z2, z3, z4, false, booleanValue, false, false, ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue(), 0, 0, 1728, null));
        SettingKey settingKey11 = LiveSettingKeys.LIVE_NET_ADAPTIVE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey11, "LiveSettingKeys.LIVE_NET_ADAPTIVE_ENABLE");
        Object value3 = settingKey11.getValue();
        kotlin.jvm.internal.l.b(value3, "LiveSettingKeys.LIVE_NET_ADAPTIVE_ENABLE.value");
        boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        SettingKey settingKey12 = LiveSettingKeys.LIVE_NET_ADAPTIVE_HURRY_SPEED;
        kotlin.jvm.internal.l.b(settingKey12, "LiveSettingKeys.LIVE_NET_ADAPTIVE_HURRY_SPEED");
        Object value4 = settingKey12.getValue();
        kotlin.jvm.internal.l.b(value4, "LiveSettingKeys.LIVE_NET…DAPTIVE_HURRY_SPEED.value");
        float floatValue = ((Number) ZeusTransformUtils.preCheckCast(value4, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
        SettingKey settingKey13 = LiveSettingKeys.LIVE_NET_ADAPTIVE_HURRY_TIME;
        kotlin.jvm.internal.l.b(settingKey13, "LiveSettingKeys.LIVE_NET_ADAPTIVE_HURRY_TIME");
        Object value5 = settingKey13.getValue();
        kotlin.jvm.internal.l.b(value5, "LiveSettingKeys.LIVE_NET_ADAPTIVE_HURRY_TIME.value");
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(value5, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        SettingKey settingKey14 = LiveSettingKeys.LIVE_NET_ADAPTIVE_SLOW_SPEED;
        kotlin.jvm.internal.l.b(settingKey14, "LiveSettingKeys.LIVE_NET_ADAPTIVE_SLOW_SPEED");
        Object value6 = settingKey14.getValue();
        kotlin.jvm.internal.l.b(value6, "LiveSettingKeys.LIVE_NET_ADAPTIVE_SLOW_SPEED.value");
        float floatValue2 = ((Number) ZeusTransformUtils.preCheckCast(value6, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
        SettingKey settingKey15 = LiveSettingKeys.LIVE_NET_ADAPTIVE_SLOW_TIME;
        kotlin.jvm.internal.l.b(settingKey15, "LiveSettingKeys.LIVE_NET_ADAPTIVE_SLOW_TIME");
        Object value7 = settingKey15.getValue();
        kotlin.jvm.internal.l.b(value7, "LiveSettingKeys.LIVE_NET_ADAPTIVE_SLOW_TIME.value");
        this.c.put(PlayerNetAdapterConfig.class, new PlayerNetAdapterConfig(booleanValue2, floatValue, intValue2, floatValue2, ((Number) ZeusTransformUtils.preCheckCast(value7, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap5 = this.c;
        SettingKey settingKey16 = LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE;
        kotlin.jvm.internal.l.b(settingKey16, "LiveConfigSettingKeys.LI…BROADCAST_PAUSE_NEW_STYLE");
        concurrentHashMap5.put(BroadcastPauseConfig.class, settingKey16.getValue());
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void slardarLog(String tag, JSONObject info) {
        kotlin.jvm.internal.l.d(tag, "tag");
        kotlin.jvm.internal.l.d(info, PlayerMonitorEvent.LEVEL_INFO);
        b().a(tag, info);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void teaLog(String eventName, Map<String, String> params) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(eventName, "eventName");
        kotlin.jvm.internal.l.d(map, Api.COL_PARAM);
        b().a(eventName, map);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void updateSetting() {
        com.bytedance.android.live.core.b.a.b("live_player_middle", "update setting");
        c();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int updateVersionCode() {
        return b().o();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void postRxBusEvent(Object any) {
        kotlin.jvm.internal.l.d(any, "any");
        com.bytedance.android.livesdk.ak.a.a().a(any);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T> T getConfig(Class<T> type) {
        kotlin.jvm.internal.l.d(type, "type");
        if (this.c.isEmpty()) {
            c();
        }
        T t = (T) this.c.get(type);
        if (ZeusTransformUtils.instanceOf(t, Object.class)) {
            return t;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, Double> getCpuRateAndSpeed(Context appContext, boolean isImmediately) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(appContext, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context, "appContext");
        return a().a(context, isImmediately);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int getDalvikPss(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        return a().a(context2);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Object getHostData(HostDataKey key) {
        kotlin.jvm.internal.l.d(key, Api.KEY_ENCRYPT_RESP_KEY);
        return new Object();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, Long> getPssInfo(boolean isFirst, boolean isImmediately) {
        return a().a(isFirst, isImmediately);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T> T getSettingsValueForKey(String key, T defaultValue) {
        kotlin.jvm.internal.l.d(key, Api.KEY_ENCRYPT_RESP_KEY);
        kotlin.jvm.internal.l.d(defaultValue, "defaultValue");
        T t = (T) com.bytedance.android.live.core.setting.q.a.a("TT_APP_SETTING", key, (Type) ZeusTransformUtils.preCheckCast(defaultValue.getClass(), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), defaultValue);
        return kotlin.jvm.internal.l.a(t, defaultValue) ^ true ? t : (T) com.bytedance.android.live.core.setting.n.a("key_ttlive_sdk_setting", key, (Type) ZeusTransformUtils.preCheckCast(defaultValue.getClass(), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), defaultValue);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public LivePlayerHostFlavor hostFlavor() {
        return b().i();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isFreeFlow() {
        return b().j();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isLocalTest() {
        return b().k();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isPad() {
        return b().l();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public ILivePlayerNetwork livePlayerNetwork() {
        return b().m();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public ILivePlayerALogger alog() {
        return b().a();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int appId() {
        return b().b();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appLogServerDeviceID() {
        return b().c();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String tobLicenseDir() {
        IHostLivePlayerContext iHostLivePlayerContext = (IHostLivePlayerContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostLivePlayerContext.class), IHostLivePlayerContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return iHostLivePlayerContext != null ? iHostLivePlayerContext.getLicenseDir() : "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String channel() {
        return b().d();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Context context() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b().e(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String currentUserId() {
        return b().f();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public float deviceScore() {
        return com.bytedance.android.livesdk.utils.q.a(false);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public long dnsDelayLoadTime(String apiName) {
        kotlin.jvm.internal.l.d(apiName, "apiName");
        return b().a(apiName);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean enableLiveIO() {
        return b().g();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, String> nqeParams() {
        return b().n();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T extends IPlayerBusiness> HashMap<Class<T>, T> getBusiness() {
        HashMap<Class<T>, T> hashMap = (HashMap<Class<T>, T>) this.d;
        if (hashMap != null) {
            return hashMap;
        }
        throw new kotlin.u("null cannot be cast to non-null type kotlin.collections.HashMap<java.lang.Class<T>, T> /* = java.util.HashMap<java.lang.Class<T>, T> */");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public LiveEffectInfo getColorWeakModelEffectInfo() {
        return b().h();
    }
}
