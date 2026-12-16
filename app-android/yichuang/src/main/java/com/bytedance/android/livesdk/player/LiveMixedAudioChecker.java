package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* compiled from: LiveMixedAudioChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002./B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J\u0014\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0012\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010,\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010-\u001a\u00020(2\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveMixedAudioChecker;", "Landroid/os/Handler$Callback;", "()V", "CHECK_MIXED_AUDIO", "", "CODE_MIXED_AUDIO_MUTE", "", "CODE_MIXED_AUDIO_UNMUTE", "CODE_UN_EXPECT_RELEASE", "EVENT_NAME", "PARAMS_CODE", "PARAMS_DESC", "PARAMS_EXTRA", "PARAMS_TYPE", "TYPE_MIX_AUDIO", "TYPE_UN_EXPECT_RELEASE", "checkClientList", "Ljava/util/HashSet;", "Lcom/bytedance/android/livesdk/player/LiveMixedAudioChecker$WeakClientReference;", "Lkotlin/collections/HashSet;", "msgHandler", "Landroid/os/Handler;", "getMsgHandler", "()Landroid/os/Handler;", "msgHandler$delegate", "Lkotlin/Lazy;", "playerConfig", "Lcom/bytedance/android/livesdkapi/model/PlayerConfig;", "getPlayerConfig", "()Lcom/bytedance/android/livesdkapi/model/PlayerConfig;", "playerConfig$delegate", "checkMixedAudio", "", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getViewKeyVisibleInfo", "Lcom/bytedance/android/livesdk/player/LiveMixedAudioChecker$ViewKeyVisibleInfo;", "view", "Landroid/view/View;", "handleMessage", "", "msg", "Landroid/os/Message;", "innerCheckMixedAudioEvent", "logMixedAudioClient", "noNeedCheck", "ViewKeyVisibleInfo", "WeakClientReference", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveMixedAudioChecker implements Handler.Callback {
    public static final LiveMixedAudioChecker a = new LiveMixedAudioChecker();
    private static final String b = "livesdk_room_core_exception_event";
    private static final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final HashSet<b> d = new HashSet<>();
    private static final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final PlayerConfig a() {
        return (PlayerConfig) ZeusTransformUtils.preCheckCast(c.a(), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final Handler b() {
        return (Handler) ZeusTransformUtils.preCheckCast(e.a(), Handler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private LiveMixedAudioChecker() {
    }

    /* compiled from: LiveMixedAudioChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/model/PlayerConfig;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<PlayerConfig> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlayerConfig invoke() {
            return (PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: LiveMixedAudioChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveMixedAudioChecker$WeakClientReference;", "", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "weakClient", "Ljava/lang/ref/WeakReference;", "equals", "", "other", "get", "hashCode", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        private final WeakReference<ILivePlayerClient> a;

        public b(ILivePlayerClient iLivePlayerClient) {
            this.a = new WeakReference<>((ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final ILivePlayerClient a() {
            return (ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public boolean equals(Object other) {
            if (((b) ZeusTransformUtils.preCheckCast(this, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == other) {
                return true;
            }
            if (!kotlin.jvm.internal.l.a(getClass(), other != null ? other.getClass() : null)) {
                return false;
            }
            Objects.requireNonNull(other, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.LiveMixedAudioChecker.WeakClientReference");
            return !(kotlin.jvm.internal.l.a((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ILivePlayerClient) ZeusTransformUtils.preCheckCast(((b) ZeusTransformUtils.preCheckCast(other, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.get(), ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) ^ true);
        }

        public int hashCode() {
            ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iLivePlayerClient != null) {
                return iLivePlayerClient.hashCode();
            }
            return 0;
        }
    }

    /* compiled from: LiveMixedAudioChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<Handler> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper(), (Handler.Callback) ZeusTransformUtils.preCheckCast(LiveMixedAudioChecker.a, Handler.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @JvmStatic
    public static final void a(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLivePlayerClient2 != null) {
            LiveMixedAudioChecker liveMixedAudioChecker = a;
            if (liveMixedAudioChecker.a().getEnableMixedAudioCheck()) {
                b bVar = new b(iLivePlayerClient2);
                if (liveMixedAudioChecker.c(iLivePlayerClient2)) {
                    return;
                }
                HashSet<b> hashSet = d;
                if (hashSet.contains(bVar)) {
                    liveMixedAudioChecker.b().removeMessages(1, bVar);
                }
                hashSet.add(bVar);
                liveMixedAudioChecker.b().sendMessageDelayed(Message.obtain(liveMixedAudioChecker.b(), 1, bVar), liveMixedAudioChecker.a().getMixedAudioCheckInterval() * 1000);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        ILivePlayerClient a2;
        if (msg != null) {
            if ((msg.what == 1 && ZeusTransformUtils.instanceOf(msg.obj, b.class) ? msg : null) != null) {
                Object obj = msg.obj;
                b bVar = (b) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj, b.class) ? obj : null, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (bVar != null && (a2 = bVar.a()) != null) {
                    a.b(a2);
                    Collection collection = (Collection) ZeusTransformUtils.preCheckCast(d, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Object obj2 = msg.obj;
                    Objects.requireNonNull(collection, "null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
                    kotlin.jvm.internal.aa.a(collection).remove(obj2);
                }
            }
        }
        return true;
    }

    private final void b(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c(iLivePlayerClient2)) {
            return;
        }
        IRenderView renderView = iLivePlayerClient2.getRenderView();
        View selfView = renderView != null ? renderView.getSelfView() : null;
        if (selfView == null) {
            d(iLivePlayerClient2);
        } else {
            if (selfView.getLocalVisibleRect(new Rect()) && selfView.isShown()) {
                return;
            }
            d(iLivePlayerClient2);
        }
    }

    private final boolean c(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!iLivePlayerClient2.isPlaying() || iLivePlayerClient2.isMute() || ZeusTransformUtils.instanceOf(iLivePlayerClient2.getCurrentState(), State.Background.class)) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(iLivePlayerClient2, LivePlayerClient.class)) {
            iLivePlayerClient2 = null;
        }
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(iLivePlayerClient2, LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null) {
            return false;
        }
        LiveRequest a2 = livePlayerClient.getPlayerContext().getA();
        LiveMode streamType = a2 != null ? a2.getStreamType() : null;
        return streamType == LiveMode.AUDIO || streamType == LiveMode.UNDEFINED;
    }

    private final void d(ILivePlayerClient iLivePlayerClient) {
        String str;
        Lifecycle lifecycle;
        View selfView;
        LivePlayerLogger livePlayerLogger;
        ILivePlayerUniformLogger uniformLogger;
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        if (iLivePlayerClient2.getRenderView() == null) {
            str = "render_view_not_bound";
        } else {
            IRenderView renderView = iLivePlayerClient2.getRenderView();
            if (ZeusTransformUtils.instanceOf(renderView != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(renderView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, FragmentActivity.class)) {
                IRenderView renderView2 = iLivePlayerClient2.getRenderView();
                a a2 = a(renderView2 != null ? renderView2.getSelfView() : null);
                if (a2 != null) {
                    IRenderView renderView3 = iLivePlayerClient2.getRenderView();
                    Context context = (renderView3 == null || (selfView = renderView3.getSelfView()) == null) ? null : (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(selfView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!ZeusTransformUtils.instanceOf(context, FragmentActivity.class)) {
                        context = null;
                    }
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("activity_status", String.valueOf((fragmentActivity == null || (lifecycle = fragmentActivity.getLifecycle()) == null) ? null : lifecycle.getCurrentState()));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("view_index", String.valueOf(a2.getB()));
                    if (a2.getC()) {
                        str = "view_is_gone";
                    } else if (a2.getD()) {
                        str = a2.getE() ? "view_parent_is_not_exist" : "detect_loop_end";
                    } else {
                        str = "view_is_invisible";
                    }
                } else {
                    str = MagicNumber.UNKNOWN;
                }
            } else {
                str = "view_context_not_FragmentActivity";
            }
        }
        String str2 = str;
        if (!ZeusTransformUtils.instanceOf(iLivePlayerClient2, LivePlayerClient.class)) {
            iLivePlayerClient2 = null;
        }
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(iLivePlayerClient2, LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) == null || (uniformLogger = livePlayerLogger.uniformLogger()) == null) {
            return;
        }
        ILivePlayerUniformLogger.DefaultImpls.logException$default(uniformLogger, "mixed_audio", str2, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 8, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        r9.b(false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.livesdk.player.LiveMixedAudioChecker.a a(android.view.View r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L6e
            com.bytedance.android.livesdk.player.d$a r9 = new com.bytedance.android.livesdk.player.d$a
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 28
            r8 = 0
            r1 = r9
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1 = 0
            r2 = 0
        L13:
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            boolean r3 = r11.getLocalVisibleRect(r3)
            int r4 = r11.getVisibility()
            r5 = 8
            r6 = 1
            if (r4 == r5) goto L2f
            int r4 = r11.getVisibility()
            r5 = 4
            if (r4 != r5) goto L2d
            goto L2f
        L2d:
            r4 = 0
            goto L30
        L2f:
            r4 = 1
        L30:
            android.view.ViewParent r11 = r11.getParent()
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            boolean r5 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r11, r5)
            if (r5 != 0) goto L3d
            r11 = r0
        L3d:
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.String r7 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r5, r7)
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            if (r3 == 0) goto L5c
            if (r4 != 0) goto L5c
            if (r11 != 0) goto L4e
            goto L5c
        L4e:
            java.lang.Class<android.view.View> r3 = android.view.View.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r3, r7)
            android.view.View r11 = (android.view.View) r11
            int r2 = r2 + r6
            r3 = 30
            if (r2 <= r3) goto L13
            goto L6d
        L5c:
            if (r3 != 0) goto L62
            r9.b(r1)
            goto L6d
        L62:
            if (r4 == 0) goto L68
            r9.a(r6)
            goto L6d
        L68:
            if (r11 != 0) goto L6d
            r9.c(r6)
        L6d:
            return r9
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LiveMixedAudioChecker.a(android.view.View):com.bytedance.android.livesdk.player.d$a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveMixedAudioChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0012\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveMixedAudioChecker$ViewKeyVisibleInfo;", "", "view", "Landroid/view/View;", "index", "", "isGone", "", "isVisible", "parentNotExist", "(Landroid/view/View;IZZZ)V", "getIndex", "()I", "setIndex", "(I)V", "()Z", "setGone", "(Z)V", "setVisible", "getParentNotExist", "setParentNotExist", "getView", "()Landroid/view/View;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private final View a;
        private int b;
        private boolean c;
        private boolean d;
        private boolean e;

        public a(View view, int i, boolean z, boolean z2, boolean z3) {
            kotlin.jvm.internal.l.e(view, "view");
            this.a = view;
            this.b = i;
            this.c = z;
            this.d = z2;
            this.e = z3;
        }

        public /* synthetic */ a(View view, int i, boolean z, boolean z2, boolean z3, int i2, kotlin.jvm.internal.g gVar) {
            this(view, i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? true : z2, (i2 & 16) != 0 ? false : z3);
        }

        /* renamed from: a, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void a(boolean z) {
            this.c = z;
        }

        public final void b(boolean z) {
            this.d = z;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getC() {
            return this.c;
        }

        public final void c(boolean z) {
            this.e = z;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getD() {
            return this.d;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getE() {
            return this.e;
        }
    }
}
