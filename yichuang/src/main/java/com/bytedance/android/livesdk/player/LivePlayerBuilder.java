package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.bytedance.android.livesdk.effect.model.LiveEffectInfo;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.api.ITTLivePlayerEventNotifier;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.utils.ntp.ByteLiveNtpUtil;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerDnsOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: LivePlayerBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0019\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u00020\u0010H\u0002J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0010J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"J\u0016\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\nJ\u0010\u0010)\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010&R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00064"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;", "", "context", "Landroid/content/Context;", "playerContext", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/player/LivePlayerContext;Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "RETRY_TIME_LIMIT", "", "TAG", "", "blurStrength", "", "enableMultiProcess", "", "getEnableMultiProcess", "()Z", "setEnableMultiProcess", "(Z)V", "enableSEI", "getEnableSEI", "setEnableSEI", "eventNotifier", "com/bytedance/android/livesdk/player/LivePlayerBuilder$eventNotifier$1", "Lcom/bytedance/android/livesdk/player/LivePlayerBuilder$eventNotifier$1;", "intOptions", "Landroid/util/SparseIntArray;", "getIntOptions", "()Landroid/util/SparseIntArray;", "setIntOptions", "(Landroid/util/SparseIntArray;)V", "listener", "Lcom/ss/videoarch/liveplayer/ILiveListener;", "getPlayerContext", "()Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "workThread", "Landroid/os/HandlerThread;", "getWorkThread", "()Landroid/os/HandlerThread;", "setWorkThread", "(Landroid/os/HandlerThread;)V", "build", "Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer;", "createLivePlayer", "Lcom/ss/videoarch/liveplayer/VideoLiveManager;", "disableTextureRender", "enable", "setIntOption", Api.KEY_ENCRYPT_RESP_KEY, "value", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerBuilder {
    private boolean a;
    private boolean b;
    private float c;
    private SparseIntArray d;
    private com.ss.videoarch.a.b e;
    private final int f;
    private final String g;
    private final b h;
    private final Context i;
    private final LivePlayerContext j;
    private final ILivePlayerClient k;

    public LivePlayerBuilder(Context context, LivePlayerContext livePlayerContext, ILivePlayerClient iLivePlayerClient) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(livePlayerContext, "playerContext");
        kotlin.jvm.internal.l.e(iLivePlayerClient2, "client");
        this.i = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = livePlayerContext;
        this.k = iLivePlayerClient2;
        this.b = true;
        this.c = 20.0f;
        this.d = new SparseIntArray();
        this.f = 300000;
        this.g = "player_builder";
        this.h = new b();
    }

    /* renamed from: c, reason: from getter */
    public final LivePlayerContext getJ() {
        return this.j;
    }

    /* compiled from: LivePlayerBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerBuilder$eventNotifier$1", "Lcom/bytedance/android/livesdk/player/api/ITTLivePlayerEventNotifier;", "onSwitchResolutionError", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements ITTLivePlayerEventNotifier {

        /* compiled from: LivePlayerBuilder.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
        /* renamed from: com.bytedance.android.livesdk.player.i$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
            a() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return kotlin.ab.a;
            }

            public final void a() {
                com.bytedance.ies.sdk.widgets.e<Boolean> q;
                IRoomEventHub eventHub = LivePlayerBuilder.this.k.getEventHub();
                if (!ZeusTransformUtils.instanceOf(eventHub, PlayerEventHub.class)) {
                    eventHub = null;
                }
                PlayerEventHub playerEventHub = (PlayerEventHub) ZeusTransformUtils.preCheckCast(eventHub, PlayerEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (playerEventHub == null || (q = playerEventHub.q()) == null) {
                    return;
                }
                q.setValue(true);
            }
        }

        b() {
        }

        @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayerEventNotifier
        public void a() {
            com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        }
    }

    public final LivePlayerBuilder a(com.ss.videoarch.a.b bVar) {
        com.ss.videoarch.a.b bVar2 = (com.ss.videoarch.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.videoarch.a.b_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(bVar2, "listener");
        ((LivePlayerBuilder) ZeusTransformUtils.preCheckCast(this, LivePlayerBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e = bVar2;
        return (LivePlayerBuilder) ZeusTransformUtils.preCheckCast(this, LivePlayerBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        LiveStreamData t;
        LiveRequest a2 = this.j.getA();
        return (a2 == null || !a2.getDisableTextureRender() || (t = this.j.getT()) == null || t.b()) ? false : true;
    }

    public final ITTLivePlayer a() {
        return (ITTLivePlayer) ZeusTransformUtils.preCheckCast(new TTLivePlayer(this, (ITTLivePlayerEventNotifier) ZeusTransformUtils.preCheckCast(this.h, ITTLivePlayerEventNotifier.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.j), ITTLivePlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v24 */
    public final com.ss.videoarch.a.i b() {
        LiveEffectInfo colorWeakModelEffectInfo;
        List lutBitmap;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.j.getW(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = 0;
        com.ss.videoarch.a.i a2 = com.ss.videoarch.a.i.a(context != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null).b(this.f).a((com.ss.videoarch.a.d) ZeusTransformUtils.preCheckCast(new an(), com.ss.videoarch.a.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(false).b(false).a(this.a ? 2 : 1).a(this.e).a((com.ss.videoarch.a.c) ZeusTransformUtils.preCheckCast(new a(), com.ss.videoarch.a.c_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        if (((PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableUploadTimeLine()) {
            a2.f();
        }
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        var isFreeFlow = hostService != null ? hostService.isFreeFlow() : 0;
        PlayerDnsOptimizeConfig playerDnsOptimizeConfig = (PlayerDnsOptimizeConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerDnsOptimizeConfig.class), PlayerDnsOptimizeConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerDnsOptimizeConfig.getEnable() && (isFreeFlow == 0 || playerDnsOptimizeConfig.getFreeFlowEnable() || com.bytedance.android.livesdk.player.utils.g.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.j.getW(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
            a2.a(LivePlayerService.INSTANCE.dnsOptimizer().getIDns());
        }
        if (((PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableHttpkDegrade()) {
            a2.a(39, 1);
        }
        if (((PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableBlurEffect()) {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 21);
            bundle.putInt("effect_type", 10);
            bundle.putInt("use_effect", 0);
            bundle.putFloat("strength", this.c);
            a2.a(bundle);
        }
        if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getExtraSurface()) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("action", 21);
            bundle2.putInt("use_effect", 1);
            bundle2.putInt("effect_type", 11);
            bundle2.putFloat("x", 0.0f);
            bundle2.putFloat("y", 0.0f);
            bundle2.putFloat("width", 1.0f);
            bundle2.putFloat("height", 1.0f);
            a2.a(bundle2);
        }
        a2.a(85, (int) isFreeFlow);
        ILivePlayerHostService hostService2 = LivePlayerService.INSTANCE.hostService();
        if (hostService2 != null && (colorWeakModelEffectInfo = hostService2.getColorWeakModelEffectInfo()) != null) {
            LiveEffectInfo liveEffectInfo = colorWeakModelEffectInfo.isUseEffect() && (lutBitmap = colorWeakModelEffectInfo.getLutBitmap()) != null && !lutBitmap.isEmpty() ? colorWeakModelEffectInfo : null;
            if (liveEffectInfo != null) {
                a2.a(94, 1);
                Bundle bundle3 = new Bundle();
                bundle3.putInt("action", 21);
                bundle3.putInt("effect_type", 2);
                bundle3.putInt("use_effect", 1);
                HashMap hashMap = new HashMap();
                List lutBitmap2 = liveEffectInfo.getLutBitmap();
                if (lutBitmap2 != null) {
                    int i2 = 0;
                    for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(lutBitmap2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            kotlin.collections.s.b();
                        }
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(Integer.valueOf(i2), (Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        i2 = i3;
                    }
                }
                HashMap hashMap2 = new HashMap();
                List effectValue = liveEffectInfo.getEffectValue();
                if (effectValue != null) {
                    for (Object obj2 : (Iterable) ZeusTransformUtils.preCheckCast(effectValue, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
                        int i4 = i + 1;
                        if (i < 0) {
                            kotlin.collections.s.b();
                        }
                        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(Integer.valueOf(i), Float.valueOf(((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue()));
                        i = i4;
                    }
                }
                bundle3.putSerializable("lut_bitmap_multi", (Serializable) ZeusTransformUtils.preCheckCast(hashMap, Serializable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                bundle3.putSerializable("strength_multi", (Serializable) ZeusTransformUtils.preCheckCast(hashMap2, Serializable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a2.a(bundle3);
                this.j.a("enable colorWeakModel -> bitmap size : " + hashMap.size() + " , strengthMap : " + hashMap2);
            }
        }
        kotlin.jvm.internal.l.c(a2, "player");
        return a2;
    }

    /* compiled from: LivePlayerBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerBuilder$createLivePlayer$player$1", "Lcom/ss/videoarch/liveplayer/ILiveSettingBundle;", "getSettingsValueForKey", "T", "", Api.KEY_ENCRYPT_RESP_KEY, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements com.ss.videoarch.a.c {
        a() {
        }

        public <T> T a(String str, T t) {
            T t2;
            Context context;
            kotlin.jvm.internal.l.e(str, Api.KEY_ENCRYPT_RESP_KEY);
            kotlin.jvm.internal.l.e(t, "defaultValue");
            if (kotlin.jvm.internal.l.a(str, ByteLiveNtpUtil.PULL_STREAM_NTP_DIFF_KEY)) {
                Long valueOf = Long.valueOf(ByteLiveNtpUtil.INSTANCE.getNtp_diff());
                T t3 = (T) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(valueOf, Object.class) ? valueOf : null, Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return t3 != null ? t3 : t;
            }
            if (!kotlin.jvm.internal.l.a(str, "network_type") || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LivePlayerBuilder.this.i, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                if (LivePlayerBuilder.this.d() && kotlin.jvm.internal.l.a(str, "live_sdk_texture_render_enable")) {
                    T t4 = (T) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(0, Object.class) ? 0 : null, Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    return t4 != null ? t4 : t;
                }
                ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
                return (hostService == null || (t2 = (T) hostService.getSettingsValueForKey(str, t)) == null) ? t : t2;
            }
            String d = com.bytedance.android.livesdk.player.utils.g.d(context);
            T t5 = (T) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(d, Object.class) ? d : null, Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return t5 != null ? t5 : t;
        }
    }
}
