package com.bytedance.android.livesdk.player;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.IHostService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.depend.IHostAppConfig;
import com.bytedance.android.livesdk.effect.model.LiveEffectInfo;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: LivePlayerBaseHostService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0006\u0010\u0016\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u0001H\u001f\"\u0004\b\u0000\u0010\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001f0!¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u001bJ\u0006\u0010&\u001a\u00020\u001bJ\u0006\u0010'\u001a\u00020\u001bJ\u0006\u0010(\u001a\u00020)J\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120+J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u000200J\"\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020\u00122\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120+J\u0006\u00104\u001a\u00020\u0010R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerBaseHostService;", "", "()V", "alog", "Lcom/bytedance/android/livesdk/player/LivePlayerALog;", "getAlog", "()Lcom/bytedance/android/livesdk/player/LivePlayerALog;", "alog$delegate", "Lkotlin/Lazy;", "network", "Lcom/bytedance/android/livesdk/player/LivePlayerNetwork;", "getNetwork", "()Lcom/bytedance/android/livesdk/player/LivePlayerNetwork;", "network$delegate", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerALogger;", "appId", "", "appLogServerDeviceID", "", Api.KEY_CHANNEL, "context", "Landroid/content/Context;", "currentUserId", "dnsDelayLoadTime", "", "apiName", "enableLiveIO", "", "getColorWeakModelEffectInfo", "Lcom/bytedance/android/livesdk/effect/model/LiveEffectInfo;", "getConfig", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "hostFlavor", "Lcom/bytedance/android/livesdkapi/model/LivePlayerHostFlavor;", "isFreeFlow", "isLocalTest", "isPad", "livePlayerNetwork", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerNetwork;", "nqeParams", "", "slardarLog", "", "tag", PlayerMonitorEvent.LEVEL_INFO, "Lorg/json/JSONObject;", "teaLog", "eventName", Api.COL_PARAM, "updateVersionCode", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.player.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerBaseHostService {
    private final kotlin.g a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final LivePlayerALog p() {
        return (LivePlayerALog) ZeusTransformUtils.preCheckCast(this.a.a(), LivePlayerALog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final LivePlayerNetwork q() {
        return (LivePlayerNetwork) ZeusTransformUtils.preCheckCast(this.b.a(), LivePlayerNetwork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final long a(String str) {
        kotlin.jvm.internal.l.d(str, "apiName");
        return 0L;
    }

    public final boolean g() {
        return false;
    }

    public final LiveEffectInfo h() {
        return null;
    }

    public final boolean l() {
        return false;
    }

    /* compiled from: LivePlayerBaseHostService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/LivePlayerALog;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.player.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<LivePlayerALog> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LivePlayerALog invoke() {
            return new LivePlayerALog();
        }
    }

    /* compiled from: LivePlayerBaseHostService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/LivePlayerNetwork;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.player.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<LivePlayerNetwork> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LivePlayerNetwork invoke() {
            return new LivePlayerNetwork();
        }
    }

    public final ILivePlayerALogger a() {
        return (ILivePlayerALogger) ZeusTransformUtils.preCheckCast(p(), ILivePlayerALogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final int b() {
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHostContext != null) {
            return iHostContext.appId();
        }
        return 0;
    }

    public final String c() {
        String serverDeviceId;
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (iHostContext == null || (serverDeviceId = iHostContext.getServerDeviceId()) == null) ? "" : serverDeviceId;
    }

    public final String d() {
        String channel;
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (iHostContext == null || (channel = iHostContext.getChannel()) == null) ? "" : channel;
    }

    public final Context e() {
        Context context;
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHostContext == null || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iHostContext.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String f() {
        com.bytedance.android.livesdk.user.f user;
        String b2;
        String str;
        com.bytedance.android.live.user.b bVar = (com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (bVar == null || (user = bVar.user()) == null || (b2 = user.b()) == null || (str = b2.toString()) == null) ? "" : str;
    }

    public final LivePlayerHostFlavor i() {
        return LivePlayerHostFlavor.SAAS;
    }

    public final boolean j() {
        IHostConfig config;
        IHostAppConfig appConfig;
        IHostService hostService = TTLiveSDK.hostService();
        if (hostService == null || (config = hostService.config()) == null || (appConfig = config.appConfig()) == null) {
            return false;
        }
        return appConfig.isFreeFlow();
    }

    public final boolean k() {
        return com.bytedance.android.livesdk.utils.k.a();
    }

    public final ILivePlayerNetwork m() {
        return (ILivePlayerNetwork) ZeusTransformUtils.preCheckCast(q(), ILivePlayerNetwork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Map<String, String> n() {
        Map<String, String> nQEParams;
        IHostApp iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (iHostApp == null || (nQEParams = iHostApp.getNQEParams()) == null) ? (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : nQEParams;
    }

    public final void a(String str, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(str, "tag");
        kotlin.jvm.internal.l.d(jSONObject, PlayerMonitorEvent.LEVEL_INFO);
        com.bytedance.android.live.core.c.f.a(str, (String) null, jSONObject);
    }

    public final void a(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(str, "eventName");
        kotlin.jvm.internal.l.d(map2, Api.COL_PARAM);
        com.bytedance.android.livesdk.log.h.a().a(str, map2, new Object[0]);
    }

    public final int o() {
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        return ((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUpdateVersionCode();
    }
}
