package com.bytedance.android.livesdk.wgamex.gameinvite;

import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.livesdk.wgamex.gameinvite.IAnchorState;
import com.bytedance.android.livesdk.wgamex.logger.WGameXLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.n;

/* compiled from: GameInviteViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 D2\u00020\u0001:\u0001DB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&JJ\u0010(\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u00142:\u0010)\u001a6\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0015\u0012\u0013\u0018\u00010/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020&0*J\u0010\u00101\u001a\u00020\u00142\u0006\u0010.\u001a\u00020+H\u0002J\u0006\u00102\u001a\u00020&J\u001c\u00103\u001a\b\u0012\u0004\u0012\u000205042\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u00106\u001a\u000207J(\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020:09042\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u00106\u001a\u000207J\b\u0010;\u001a\u00020&H\u0014J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00106\u001a\u000207J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u000205042\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u00106\u001a\u000207H\u0002J\u0006\u0010>\u001a\u00020&J\u0006\u0010?\u001a\u00020\u0004J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000404J\u001a\u0010A\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010+2\b\u00100\u001a\u0004\u0018\u00010/J\f\u0010B\u001a\u00020C*\u00020\fH\u0002R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"¨\u0006E"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "value", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "_state", "set_state", "(Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;)V", "_stateChange", "Lio/reactivex/subjects/BehaviorSubject;", "kotlin.jvm.PlatformType", "countDownCheckDisposable", "Lio/reactivex/disposables/Disposable;", "gameConfig", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteConfig;", "getGameConfig", "()Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteConfig;", "setGameConfig", "(Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteConfig;)V", "gameId", "", "getGameId", "()J", "setGameId", "(J)V", "playKind", "getPlayKind", "setPlayKind", "roomId", "getRoomId", "setRoomId", "viewModelTasks", "Lio/reactivex/disposables/CompositeDisposable;", "getViewModelTasks", "()Lio/reactivex/disposables/CompositeDisposable;", "viewModelTasks$delegate", "Lkotlin/Lazy;", "cancel", "", "checkStatus", "enterRoom", "action", "Lkotlin/Function2;", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "Lkotlin/ParameterName;", "name", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "switch", "getCheckStatusDelay", "inviteAll", "observeProfileInviteState", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/ProfileInviteState;", "userId", "", "observeProfileInviteStateSimply", "Lkotlin/Pair;", "", "onCleared", "profileInvite", "queryProfileInviteStatus", "reset", "state", "stateChanged", "updateState", "bindViewModel", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AnchorInviteViewModel extends ViewModel {
    public static final a a = new a(null);
    private long b;
    private long c;
    private long d;
    private k e;
    private IAnchorState f;
    private final BehaviorSubject<IAnchorState> g;
    private Disposable h;
    private final kotlin.g i;

    private final CompositeDisposable k() {
        return (CompositeDisposable) ZeusTransformUtils.preCheckCast(this.i.a(), CompositeDisposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameInviteResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<GameInviteResponse>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<GameInviteResponse> dVar) {
            GameInviteResponse gameInviteResponse;
            String str;
            if (dVar == null || (gameInviteResponse = (GameInviteResponse) ZeusTransformUtils.preCheckCast(dVar.data, GameInviteResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            AnchorInviteViewModel.this.a(gameInviteResponse.getInviteItem(), gameInviteResponse.getB());
            WGameXInviteMonitor wGameXInviteMonitor = WGameXInviteMonitor.a;
            au.b b = gameInviteResponse.getB();
            long j = b != null ? b.a : 0L;
            au.a inviteItem = gameInviteResponse.getInviteItem();
            if (inviteItem == null || (str = inviteItem.a) == null) {
                str = "";
            }
            wGameXInviteMonitor.a(true, 101, j, str, AnchorInviteViewModel.this.getC(), AnchorInviteViewModel.this.getB(), AnchorInviteViewModel.this.getD());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameStatusResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<GameStatusResponse>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<GameStatusResponse> dVar) {
            GameStatusResponse gameStatusResponse;
            if (dVar == null || (gameStatusResponse = (GameStatusResponse) ZeusTransformUtils.preCheckCast(dVar.data, GameStatusResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            AnchorInviteViewModel.this.a(gameStatusResponse.getInviteItem(), gameStatusResponse.getC());
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameStatusResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<GameStatusResponse>> {
        final /* synthetic */ Function2 a;

        d(Function2 function2) {
            this.a = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<GameStatusResponse> dVar) {
            GameStatusResponse gameStatusResponse;
            if (dVar == null || (gameStatusResponse = (GameStatusResponse) ZeusTransformUtils.preCheckCast(dVar.data, GameStatusResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            this.a.invoke(gameStatusResponse.getInviteItem(), gameStatusResponse.getC());
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameInviteResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<GameInviteResponse>> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<GameInviteResponse> dVar) {
            GameInviteResponse gameInviteResponse;
            String str;
            boolean z;
            if (dVar != null && (gameInviteResponse = (GameInviteResponse) ZeusTransformUtils.preCheckCast(dVar.data, GameInviteResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                IAnchorState a = AnchorInviteViewModel.this.a(gameInviteResponse.getInviteItem(), gameInviteResponse.getB());
                au.b b = gameInviteResponse.getB();
                long j = b != null ? b.a : 0L;
                if (ZeusTransformUtils.instanceOf(a, IAnchorState.InvitingState.class)) {
                    str = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(a, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().a;
                    kotlin.jvm.internal.l.b(str, "newState.inviteItem.id");
                    z = true;
                } else {
                    str = "";
                    z = false;
                }
                WGameXLogger.a.a(AnchorInviteViewModel.this.getB(), (int) AnchorInviteViewModel.this.getD(), j, str, z);
                WGameXInviteMonitor.a.a(false, 100, j, str, AnchorInviteViewModel.this.getC(), AnchorInviteViewModel.this.getB(), AnchorInviteViewModel.this.getD());
                if (gameInviteResponse != null) {
                    return;
                }
            }
            AnchorInviteViewModel anchorInviteViewModel = AnchorInviteViewModel.this;
            IAnchorState f = anchorInviteViewModel.getF();
            WGameXLogger.a.a(anchorInviteViewModel.getB(), (int) anchorInviteViewModel.getD(), ZeusTransformUtils.instanceOf(f, IAnchorState.b.class) ? ((IAnchorState.b) ZeusTransformUtils.preCheckCast(f, IAnchorState.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().a : 0L, "", false);
            ab abVar = ab.a;
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            IAnchorState f = AnchorInviteViewModel.this.getF();
            WGameXLogger.a.a(AnchorInviteViewModel.this.getB(), (int) AnchorInviteViewModel.this.getD(), ZeusTransformUtils.instanceOf(f, IAnchorState.b.class) ? ((IAnchorState.b) ZeusTransformUtils.preCheckCast(f, IAnchorState.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().a : 0L, "", false);
            if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.core.d.a.class) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return;
            }
            com.bytedance.android.live.core.utils.au.a(((com.bytedance.android.live.core.d.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.core.d.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c());
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/ProfileInviteState;", "kotlin.jvm.PlatformType", "state", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ String b;
        final /* synthetic */ long c;

        g(String str, long j) {
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((IAnchorState) ZeusTransformUtils.preCheckCast(obj, IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Observable<ProfileInviteState> a(IAnchorState iAnchorState) {
            kotlin.jvm.internal.l.d(iAnchorState, "state");
            if (ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.InvitingState.class)) {
                String userId = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUserId();
                if (userId == null || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(userId, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return AnchorInviteViewModel.this.b(this.c, this.b);
                }
                return Observable.just(AnchorInviteViewModel.a.a(iAnchorState, this.b, 1));
            }
            if (!ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.c.class)) {
                return AnchorInviteViewModel.this.b(this.c, this.b);
            }
            return Observable.just(new ProfileInviteState(this.b, 0));
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/ProfileInviteState;", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameInviteResponse;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h<T, R> implements Function<T, R> {
        final /* synthetic */ String b;

        h(String str) {
            this.b = str;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ProfileInviteState a(com.bytedance.android.live.network.response.d<GameInviteResponse> dVar) {
            String str;
            kotlin.jvm.internal.l.d(dVar, "response");
            GameInviteResponse gameInviteResponse = (GameInviteResponse) ZeusTransformUtils.preCheckCast(dVar.data, GameInviteResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (gameInviteResponse != null) {
                IAnchorState a = AnchorInviteViewModel.a.a(gameInviteResponse.getInviteItem(), gameInviteResponse.getB());
                au.b b = gameInviteResponse.getB();
                long j = b != null ? b.a : 0L;
                int i = 0;
                if (ZeusTransformUtils.instanceOf(a, IAnchorState.InvitingState.class)) {
                    ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(a, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.b);
                    String str2 = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(a, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().a;
                    kotlin.jvm.internal.l.b(str2, "newState.inviteItem.id");
                    str = str2;
                    i = 1;
                } else {
                    str = "";
                }
                AnchorInviteViewModel.this.a(a);
                WGameXLogger.a.a(AnchorInviteViewModel.this.getB(), (int) AnchorInviteViewModel.this.getD(), j, str, i);
                WGameXInviteMonitor.a.a(true, 100, j, str, AnchorInviteViewModel.this.getC(), AnchorInviteViewModel.this.getB(), AnchorInviteViewModel.this.getD());
                return AnchorInviteViewModel.a.a(a, this.b, i);
            }
            IAnchorState f = AnchorInviteViewModel.this.getF();
            WGameXLogger.a.a(AnchorInviteViewModel.this.getB(), (int) AnchorInviteViewModel.this.getD(), ZeusTransformUtils.instanceOf(f, IAnchorState.b.class) ? ((IAnchorState.b) ZeusTransformUtils.preCheckCast(f, IAnchorState.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().a : 0L, "", false);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/ProfileInviteState;", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/GameUserStatusResponse;", "kotlin.jvm.PlatformType", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i<T, R> implements Function<T, R> {
        final /* synthetic */ String a;

        i(String str) {
            this.a = str;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final ProfileInviteState a(com.bytedance.android.live.network.response.d<GameUserStatusResponse> dVar) {
            kotlin.jvm.internal.l.d(dVar, "it");
            GameUserStatusResponse gameUserStatusResponse = (GameUserStatusResponse) ZeusTransformUtils.preCheckCast(dVar.data, GameUserStatusResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((gameUserStatusResponse != null ? gameUserStatusResponse.getCandidate() : null) != null) {
                return AnchorInviteViewModel.a.a(AnchorInviteViewModel.a.a(gameUserStatusResponse.getInviteItem(), gameUserStatusResponse.getC()), this.a, gameUserStatusResponse.getCandidate().getStatus());
            }
            return new ProfileInviteState(this.a, 0);
        }
    }

    public AnchorInviteViewModel() {
        IAnchorState iAnchorState = (IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.c(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = iAnchorState;
        BehaviorSubject<IAnchorState> createDefault = BehaviorSubject.createDefault(iAnchorState);
        kotlin.jvm.internal.l.b(createDefault, "BehaviorSubject.createDefault(_state)");
        this.g = createDefault;
        this.i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Disposable subscribe = com.bytedance.android.live.core.rxutils.k.a(e()).observeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends IAnchorState, ? extends IAnchorState>>() { // from class: com.bytedance.android.livesdk.wgamex.gameinvite.b.1
            public /* synthetic */ void accept(Object obj) {
                a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void a(n<? extends IAnchorState, ? extends IAnchorState> nVar) {
                IAnchorState iAnchorState2 = (IAnchorState) ZeusTransformUtils.preCheckCast(nVar.c(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                IAnchorState iAnchorState3 = (IAnchorState) ZeusTransformUtils.preCheckCast(nVar.d(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Disposable disposable = AnchorInviteViewModel.this.h;
                if (disposable != null) {
                    disposable.dispose();
                }
                if (ZeusTransformUtils.instanceOf(iAnchorState3, IAnchorState.InvitingState.class)) {
                    if (!ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.InvitingState.class) && ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().c == 3) {
                        WGameXLogger wGameXLogger = WGameXLogger.a;
                        long j2 = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().c;
                        int i2 = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().d;
                        long j3 = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().a;
                        String str = ((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().a;
                        kotlin.jvm.internal.l.b(str, "to.inviteItem.id");
                        wGameXLogger.a(j2, i2, j3, str, true);
                    }
                    long a2 = AnchorInviteViewModel.this.a(((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem());
                    if (a2 < 1) {
                        return;
                    }
                    AnchorInviteViewModel.a(AnchorInviteViewModel.this, Observable.timer(a2, TimeUnit.SECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.wgamex.gameinvite.b.1.1
                        public /* synthetic */ void accept(Object obj) {
                            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }

                        public final void a(Long l) {
                            AnchorInviteViewModel.this.j();
                        }
                    }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    return;
                }
                if (ZeusTransformUtils.instanceOf(iAnchorState3, IAnchorState.CreatingState.class)) {
                    long a3 = AnchorInviteViewModel.this.a(((IAnchorState.CreatingState) ZeusTransformUtils.preCheckCast(iAnchorState3, IAnchorState.CreatingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem());
                    if (a3 < 1) {
                        return;
                    }
                    AnchorInviteViewModel.a(AnchorInviteViewModel.this, Observable.timer(a3, TimeUnit.SECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.wgamex.gameinvite.b.1.2
                        public /* synthetic */ void accept(Object obj) {
                            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }

                        public final void a(Long l) {
                            AnchorInviteViewModel.this.j();
                        }
                    }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
        }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(subscribe, "stateChanged().diff().ob…}\n            }\n        }");
        a(subscribe);
    }

    public static final /* synthetic */ void a(AnchorInviteViewModel anchorInviteViewModel, Disposable disposable) {
        anchorInviteViewModel.h = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: a, reason: from getter */
    public final long getB() {
        return this.b;
    }

    public final void a(long j2) {
        this.b = j2;
    }

    /* renamed from: b, reason: from getter */
    public final long getC() {
        return this.c;
    }

    public final void b(long j2) {
        this.c = j2;
    }

    /* renamed from: c, reason: from getter */
    public final long getD() {
        return this.d;
    }

    public final void c(long j2) {
        this.d = j2;
    }

    public final void a(k kVar) {
        this.e = kVar;
    }

    /* renamed from: d, reason: from getter */
    public final k getE() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IAnchorState iAnchorState) {
        this.f = iAnchorState;
        this.g.onNext(iAnchorState);
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lio/reactivex/disposables/CompositeDisposable;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<CompositeDisposable> {
        public static final j a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompositeDisposable invoke() {
            return new CompositeDisposable();
        }
    }

    /* compiled from: GameInviteViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel$Companion;", "", "()V", "TAG", "", "transformAnchorState", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "transformProfileInviteState", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/ProfileInviteState;", "state", "userId", "status", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final IAnchorState a(au.a aVar, au.b bVar) {
            Integer valueOf = bVar != null ? Integer.valueOf(bVar.e) : null;
            if (valueOf == null || valueOf.intValue() != 1) {
                if ((valueOf != null && valueOf.intValue() == 0) || (valueOf != null && valueOf.intValue() == 2)) {
                    new IAnchorState.c();
                }
                return (IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.c(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (aVar != null) {
                int i = aVar.g;
                if (i == 1) {
                    return (IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.CreatingState(bVar, aVar), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (i == 2) {
                    return (IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.InvitingState(bVar, aVar, null, 4, null), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                return (IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.b(bVar), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return (IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.b(bVar), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ProfileInviteState a(IAnchorState iAnchorState, String str, int i) {
            if (ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.InvitingState.class)) {
                if (i == 1) {
                    return new ProfileInviteState(str, 2);
                }
                if (((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().c == 2) {
                    return new ProfileInviteState(str, 1);
                }
                return new ProfileInviteState(str, 3);
            }
            if (!ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.CreatingState.class)) {
                return ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.b.class) ? new ProfileInviteState(str, 1) : new ProfileInviteState(str, 0);
            }
            if (i == 1) {
                return new ProfileInviteState(str, 2);
            }
            if (((IAnchorState.CreatingState) ZeusTransformUtils.preCheckCast(iAnchorState, IAnchorState.CreatingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().c == 2) {
                return new ProfileInviteState(str, 1);
            }
            return new ProfileInviteState(str, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long a(au.a aVar) {
        long j2 = aVar.f - aVar.e;
        if (j2 > 60) {
            return 60L;
        }
        return j2;
    }

    public final Observable<IAnchorState> e() {
        return (Observable) ZeusTransformUtils.preCheckCast(this.g, Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: f, reason: from getter */
    public final IAnchorState getF() {
        return this.f;
    }

    public final void g() {
        if (!ZeusTransformUtils.instanceOf(this.f, IAnchorState.c.class)) {
            a((IAnchorState) ZeusTransformUtils.preCheckCast(new IAnchorState.c(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        this.e = (k) ZeusTransformUtils.preCheckCast((Object) null, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0L;
        this.d = 0L;
    }

    public final IAnchorState a(au.a aVar, au.b bVar) {
        a(a.a(aVar, bVar));
        return this.f;
    }

    public final void h() {
        Disposable subscribe = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cancel(this.c).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.live.core.rxutils.j.b());
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…xUtil.getNoOpThrowable())");
        a(subscribe);
    }

    public final void i() {
        Disposable subscribe = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invite(this.c, 1, this.b).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…     }\n                })");
        a(subscribe);
    }

    public final Observable<ProfileInviteState> a(long j2, String str) {
        kotlin.jvm.internal.l.d(str, "userId");
        Observable<ProfileInviteState> flatMap = e().flatMap((Function) ZeusTransformUtils.preCheckCast(new g(str, j2), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(flatMap, "stateChanged()\n         …      }\n                }");
        return flatMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<ProfileInviteState> b(long j2, String str) {
        Observable<ProfileInviteState> map = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).userStatus(j2, str).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(new i(str), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(map, "LiveClient.get().getServ…      }\n                }");
        return map;
    }

    public final Observable<ProfileInviteState> a(String str) {
        kotlin.jvm.internal.l.d(str, "userId");
        Observable<ProfileInviteState> map = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invite(this.c, 2, str, this.b).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).map((Function) ZeusTransformUtils.preCheckCast(new h(str), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(map, "LiveClient.get().getServ…      }\n                }");
        return map;
    }

    public final void j() {
        Disposable subscribe = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).status(this.c, 0L, 0L).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.live.core.rxutils.j.b());
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…xUtil.getNoOpThrowable())");
        a(subscribe);
    }

    public final void a(long j2, Function2<? super au.a, ? super au.b, ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(function22, "action");
        Disposable subscribe = ((GameInviteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GameInviteRetrofitApi.class), GameInviteRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).status(j2, 0L, 0L).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(function22), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.live.core.rxutils.j.b());
        kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…xUtil.getNoOpThrowable())");
        a(subscribe);
    }

    public void onCleared() {
        super.onCleared();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        k().clear();
    }

    private final boolean a(Disposable disposable) {
        return k().add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
