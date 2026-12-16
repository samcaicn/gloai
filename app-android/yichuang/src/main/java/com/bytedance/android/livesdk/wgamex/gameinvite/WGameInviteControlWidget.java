package com.bytedance.android.livesdk.wgamex.gameinvite;

import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.livesdk.chatroom.wgamex.WGameCommonRetrofitApi;
import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteDialogFragment;
import com.bytedance.android.livesdk.wgamex.gameinvite.AudienceInviteDialogFragment;
import com.bytedance.android.livesdk.wgamex.gameinvite.IAnchorState;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.GameKind;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: WGameInviteControlWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001?B\u0005¢\u0006\u0002\u0010\u0005J\u001c\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u00020(2\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u00102\u001a\u00020(H\u0016J\b\u00103\u001a\u00020(H\u0016J\u0012\u00104\u001a\u00020(2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u00107\u001a\u00020(H\u0002J\b\u00108\u001a\u00020(H\u0002J\u001c\u00109\u001a\u00020(2\b\u0010:\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002J\u0010\u0010=\u001a\u00020(2\u0006\u00105\u001a\u00020 H\u0002J\f\u0010>\u001a\u00020\u0018*\u00020\tH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameInviteControlWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "anchorInviteDialog", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteDialogFragment;", "anchorStateSubscriber", "Lio/reactivex/disposables/Disposable;", "anchorViewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "getAnchorViewModel", "()Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "anchorViewModel$delegate", "Lkotlin/Lazy;", "audienceInviteDialog", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteDialogFragment;", "audienceViewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel;", "getAudienceViewModel", "()Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel;", "audienceViewModel$delegate", "enable", "", "getEnable", "()Z", "gameId", "", "isAnchor", "jsbRegisterDisposable", "mLastMessage", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "roomId", "switchID", "widgetTasks", "Lio/reactivex/disposables/CompositeDisposable;", "initViewModel", "", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "configExtra", "", "isSupportGameKind", "gameKind", "", "onChanged", "t", "onCreate", "onDestroy", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "reset", "showAnchorInviteDialog", "switchStatusChangeLogger", "from", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "to", "updateAudienceInviteState", "bindWidget", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WGameInviteControlWidget extends LiveWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c.g {
    public static final a a = new a(null);
    private CompositeDisposable b = new CompositeDisposable();
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private AnchorInviteDialogFragment e;
    private AudienceInviteDialogFragment f;
    private boolean g;
    private Disposable h;
    private Room i;
    private long j;
    private long k;
    private long l;
    private au m;
    private Disposable n;

    /* JADX INFO: Access modifiers changed from: private */
    public final AnchorInviteViewModel b() {
        return (AnchorInviteViewModel) ZeusTransformUtils.preCheckCast(this.c.a(), AnchorInviteViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudienceInviteViewModel c() {
        return (AudienceInviteViewModel) ZeusTransformUtils.preCheckCast(this.d.a(), AudienceInviteViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e<T> implements Consumer<n<? extends IAnchorState, ? extends IAnchorState>> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(n<? extends IAnchorState, ? extends IAnchorState> nVar) {
            IAnchorState iAnchorState = (IAnchorState) ZeusTransformUtils.preCheckCast(nVar.c(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IAnchorState iAnchorState2 = (IAnchorState) ZeusTransformUtils.preCheckCast(nVar.d(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.c.class)) {
                AnchorInviteDialogFragment anchorInviteDialogFragment = WGameInviteControlWidget.this.e;
                if (anchorInviteDialogFragment != null) {
                    if (anchorInviteDialogFragment.isShowing()) {
                        anchorInviteDialogFragment.dismissAllowingStateLoss();
                    }
                    WGameInviteControlWidget.this.e = (AnchorInviteDialogFragment) ZeusTransformUtils.preCheckCast((Object) null, AnchorInviteDialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (iAnchorState != null && !ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.c.class)) {
                    WGameInviteControlWidget.this.e();
                }
            } else if (!ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.c.class) && ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.c.class)) {
                WGameInviteControlWidget.this.dataCenter.c("cmd_refetch_broadcast_game_list", new Object());
            }
            WGameInviteControlWidget.this.a(iAnchorState, iAnchorState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "inviteItem", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$GameInvite;", "switch", "Lcom/bytedance/android/livesdk/message/model/GameInviteMessage$InvitationSwitch;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function2<au.a, au.b, ab> {
        h() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((au.a) ZeusTransformUtils.preCheckCast(obj, au.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (au.b) ZeusTransformUtils.preCheckCast(obj2, au.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(final au.a aVar, final au.b bVar) {
            if (WGameInviteControlWidget.this.isViewValid()) {
                IAnchorState a = AnchorInviteViewModel.a.a(aVar, bVar);
                if (bVar == null || ZeusTransformUtils.instanceOf(a, IAnchorState.c.class)) {
                    return;
                }
                WGameInviteControlWidget wGameInviteControlWidget = WGameInviteControlWidget.this;
                Disposable subscribe = ((WGameCommonRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(WGameCommonRetrofitApi.class), WGameCommonRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fetchConfigExtra(WGameInviteControlWidget.this.j, bVar.c, bVar.d).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.wgamex.a>>() { // from class: com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget.h.1
                    public /* synthetic */ void accept(Object obj) {
                        a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.wgamex.a> dVar) {
                        com.bytedance.android.livesdk.chatroom.wgamex.a aVar2;
                        String a2;
                        if (dVar == null || (aVar2 = (com.bytedance.android.livesdk.chatroom.wgamex.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.wgamex.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (a2 = aVar2.a()) == null) {
                            return;
                        }
                        WGameInviteControlWidget.this.a(bVar, a2);
                        if (WGameInviteControlWidget.this.a()) {
                            WGameInviteControlWidget.this.b().a(aVar, bVar);
                        }
                    }
                }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget.h.2
                    public /* synthetic */ void accept(Object obj) {
                        a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(Throwable th) {
                        String str;
                        WGameXInviteMonitor wGameXInviteMonitor = WGameXInviteMonitor.a;
                        long j = bVar.c;
                        long j2 = WGameInviteControlWidget.this.j;
                        long j3 = bVar.a;
                        au.a aVar2 = aVar;
                        if (aVar2 == null || (str = aVar2.a) == null) {
                            str = "";
                        }
                        String b = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
                        kotlin.jvm.internal.l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                        wGameXInviteMonitor.a(j, j2, j3, str, b, bVar.d, th);
                    }
                }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                kotlin.jvm.internal.l.b(subscribe, "LiveClient.get().getServ…                       })");
                WGameInviteControlWidget.a(wGameInviteControlWidget, subscribe);
            }
        }
    }

    public static final /* synthetic */ boolean a(WGameInviteControlWidget wGameInviteControlWidget, Disposable disposable) {
        return wGameInviteControlWidget.a((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameInviteControlWidget$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<AnchorInviteViewModel> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnchorInviteViewModel invoke() {
            Context context = WGameInviteControlWidget.this.context;
            if (context != null) {
                return (AnchorInviteViewModel) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(AnchorInviteViewModel.class), AnchorInviteViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
    }

    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<AudienceInviteViewModel> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AudienceInviteViewModel invoke() {
            Context context = WGameInviteControlWidget.this.context;
            if (context != null) {
                return (AudienceInviteViewModel) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(AudienceInviteViewModel.class), AudienceInviteViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
    }

    public final boolean a() {
        return this.k != 0;
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (String) null), com.ss.ugc.live.b.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar != null) {
            dVar.a(MessageType.GAME_INVITE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Disposable fromAction = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new g(dVar, this), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(fromAction, "Disposables.fromAction {…veMessageListener(this) }");
            a(fromAction);
        }
        Object b2 = this.dataCenter.b("data_is_anchor", (String) false);
        kotlin.jvm.internal.l.b(b2, "dataCenter.get<Boolean>(…nt.DATA_IS_ANCHOR, false)");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        Object b3 = this.dataCenter.b("data_room", (String) null);
        kotlin.jvm.internal.l.b(b3, "dataCenter.get<Room>(Wid…Constant.DATA_ROOM, null)");
        this.i = (Room) ZeusTransformUtils.preCheckCast(b3, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object b4 = this.dataCenter.b("data_room_id", (String) 0L);
        kotlin.jvm.internal.l.b(b4, "dataCenter.get<Long>(Wid…onstant.DATA_ROOM_ID, 0L)");
        this.j = ((Number) ZeusTransformUtils.preCheckCast(b4, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
        this.dataCenter.a("cmd_wgame_anchor_show_invite_dialog", (Observer<com.bytedance.ies.sdk.widgets.d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b("cmd_wgameinvite_refresh_status", (Observer<com.bytedance.ies.sdk.widgets.d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (this.g) {
            b().a(this.j, (Function2<? super au.a, ? super au.b, ab>) ZeusTransformUtils.preCheckCast(new h(), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/wgamex/gameinvite/WGameInviteControlWidget$onCreate$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g implements Action {
        final /* synthetic */ com.ss.ugc.live.b.a.c.d a;
        final /* synthetic */ WGameInviteControlWidget b;

        g(com.ss.ugc.live.b.a.c.d dVar, WGameInviteControlWidget wGameInviteControlWidget) {
            this.a = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = wGameInviteControlWidget;
        }

        public final void run() {
            this.a.a((com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this.b, com.ss.ugc.live.b.a.c.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        AnchorInviteDialogFragment anchorInviteDialogFragment = this.e;
        if (anchorInviteDialogFragment != null) {
            anchorInviteDialogFragment.dismissAllowingStateLoss();
        }
        AudienceInviteDialogFragment audienceInviteDialogFragment = this.f;
        if (audienceInviteDialogFragment != null) {
            audienceInviteDialogFragment.dismissAllowingStateLoss();
        }
        this.b.dispose();
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = new CompositeDisposable();
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(bVar2, au.class) && a(((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b.b)) {
            this.m = (au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b, ((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c);
            if (!a()) {
                Logger.d("GameInviteControlWidget", "onMessage, illegal state, gameId=0");
                return;
            }
            if (this.g) {
                if (((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b != null && ((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b.e == 1) {
                    this.l = ((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b.a;
                }
                if (((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b.e != 2) {
                    b().a(((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a, ((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b);
                    return;
                }
                if (this.l == ((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b.a) {
                    b().a(((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a, ((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b);
                    return;
                }
                au auVar = this.m;
                if (auVar != null) {
                    au.a aVar = auVar != null ? auVar.a : null;
                    au auVar2 = this.m;
                    au.b bVar3 = auVar2 != null ? auVar2.b : null;
                    if (bVar3 != null) {
                        bVar3.e = 1;
                    }
                    b().a(aVar, bVar3);
                    return;
                }
                return;
            }
            a((au) ZeusTransformUtils.preCheckCast(bVar2, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void a(au auVar) {
        String str;
        String str2;
        User owner;
        int a2 = c().a(auVar.a, auVar.b);
        if (a2 == 1 || a2 == 4) {
            AudienceInviteDialogFragment audienceInviteDialogFragment = this.f;
            if (audienceInviteDialogFragment == null || !audienceInviteDialogFragment.isShowing()) {
                Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", (String) true), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                AudienceInviteDialogFragment.a aVar = AudienceInviteDialogFragment.a;
                Context context = this.context;
                kotlin.jvm.internal.l.b(context, "context");
                com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
                kotlin.jvm.internal.l.b(aVar2, "dataCenter");
                AudienceInviteViewModel c2 = c();
                long j2 = this.j;
                long j3 = this.k;
                kotlin.jvm.internal.l.b(bool, "isPortrait");
                AudienceInviteDialogFragment a3 = aVar.a(context, aVar2, c2, j2, j3, bool.booleanValue(), (DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new j(), DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                Context context2 = this.context;
                if (context2 != null) {
                    a3.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSupportFragmentManager(), "WGameAudienceDialogFragment");
                    this.f = a3;
                    Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
                    Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str3 = "";
                    if (room == null || (owner = room.getOwner()) == null || (str = owner.getIdStr()) == null) {
                        str = "";
                    }
                    map.put("anchor_id", str);
                    if (room == null || (str2 = room.getIdStr()) == null) {
                        str2 = "";
                    }
                    map.put(IPerformanceManager.Params.room_id, str2);
                    au.b g2 = c().getG();
                    map.put("switch_id", String.valueOf(g2 != null ? Long.valueOf(g2.a) : null));
                    au.a d2 = c().getD();
                    map.put("invite_id", String.valueOf(d2 != null ? d2.a : null));
                    String b2 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
                    kotlin.jvm.internal.l.b(b2, "ServiceManager.getServic…ava).user().currentUserId");
                    map.put(Api.KEY_USER_ID, b2);
                    au.a d3 = c().getD();
                    Integer valueOf = d3 != null ? Integer.valueOf(d3.c) : null;
                    if (valueOf != null && valueOf.intValue() == 1) {
                        str3 = "1";
                    } else if (valueOf != null && valueOf.intValue() == 3) {
                        str3 = Room.USER_FROM_FOLLOW;
                    } else if (valueOf != null && valueOf.intValue() == 2) {
                        str3 = Room.USER_FROM_PROFILE;
                    }
                    map.put("process_type", str3);
                    a4.a("livesdk_wgame_invitation_page_show", map, new Object[0]);
                    if (a2 != 1 || auVar.a == null || auVar.b == null) {
                        return;
                    }
                    WGameXInviteMonitor wGameXInviteMonitor = WGameXInviteMonitor.a;
                    boolean z = auVar.a.c == 2;
                    long j4 = auVar.b.a;
                    String str4 = auVar.a.a;
                    kotlin.jvm.internal.l.b(str4, "message.inviteItem.id");
                    wGameXInviteMonitor.a(z, 200, j4, str4, this.j, this.k, auVar.b.d);
                    return;
                }
                throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements DialogInterface.OnDismissListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            WGameInviteControlWidget.this.f = (AudienceInviteDialogFragment) ZeusTransformUtils.preCheckCast((Object) null, AudienceInviteDialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            WGameInviteControlWidget.this.c().d().setValue(0);
            WGameInviteControlWidget.this.e();
        }
    }

    private final void d() {
        if (isViewValid() && !ZeusTransformUtils.instanceOf(b().getF(), IAnchorState.c.class) && this.e == null) {
            AnchorInviteDialogFragment.a aVar = AnchorInviteDialogFragment.a;
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar2, "dataCenter");
            AnchorInviteDialogFragment a2 = aVar.a(aVar2, b(), this.j, this.k, (DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new i(), DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Context context = this.context;
            if (context != null) {
                a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSupportFragmentManager(), "AnchorGameInvite");
                this.e = a2;
                return;
            }
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements DialogInterface.OnDismissListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            WGameInviteControlWidget.this.e = (AnchorInviteDialogFragment) ZeusTransformUtils.preCheckCast((Object) null, AnchorInviteDialogFragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(au.b bVar, String str) {
        k kVar;
        if (bVar == null || this.k == bVar.c) {
            return;
        }
        if (this.k != 0) {
            e();
        }
        try {
            kVar = (k) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, k.class), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            kVar = null;
        }
        k kVar2 = kVar;
        if (kVar2 == null) {
            Logger.d("GameInviteControlWidget", "not found config,gameid:" + this.k);
            return;
        }
        this.k = bVar.c;
        if (this.g) {
            b().a(this.k);
            b().a(kVar2);
            b().b(this.j);
            b().c(bVar.d);
            this.n = com.bytedance.android.live.core.rxutils.k.a(b().e()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.android.livesdk.chatroom.i a2 = com.bytedance.android.livesdk.chatroom.i.b.a(this.dataCenter, 0L);
            if (a2 != null) {
                a2.p().a((Function0) ZeusTransformUtils.preCheckCast(new d(a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.h = ((y) ZeusTransformUtils.preCheckCast(((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerExternalMethodFactory((com.bytedance.android.live.browser.jsbridge.c) ZeusTransformUtils.preCheckCast(new f(), com.bytedance.android.live.browser.jsbridge.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
            return;
        }
        AudienceInviteViewModel c2 = c();
        long j2 = this.k;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        c2.a(j2, kVar2, aVar, context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/WGameXInviteManager;", "invoke", "com/bytedance/android/livesdk/wgamex/gameinvite/WGameInviteControlWidget$initViewModel$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function0<WGameXInviteManager> {
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.bytedance.android.livesdk.chatroom.i iVar) {
            super(0);
            this.b = iVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WGameXInviteManager invoke() {
            return new WGameXInviteManager(WGameInviteControlWidget.this.b());
        }
    }

    /* compiled from: WGameInviteControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/wgamex/gameinvite/WGameInviteControlWidget$initViewModel$3", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "provideStatefulMethods", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends com.bytedance.android.live.browser.jsbridge.c {

        /* compiled from: WGameInviteControlWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/profile/WGameXInviteActionMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a implements e.b {
            a() {
            }

            @Override // com.bytedance.ies.web.jsbridge2.e.b
            public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
                return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public final com.bytedance.android.livesdk.jsbridge.methods.b.h a() {
                com.bytedance.ies.sdk.widgets.a aVar = WGameInviteControlWidget.this.dataCenter;
                kotlin.jvm.internal.l.b(aVar, "dataCenter");
                return new com.bytedance.android.livesdk.jsbridge.methods.b.h(aVar, WGameInviteControlWidget.this.b());
            }
        }

        f() {
        }

        public Map<String, e.b> c(com.bytedance.android.live.browser.jsbridge.d dVar) {
            kotlin.jvm.internal.l.d((com.bytedance.android.live.browser.jsbridge.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "manager");
            return ak.a(t.a("wgamexInviteAction", new a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IAnchorState iAnchorState, IAnchorState iAnchorState2) {
        int i2;
        if (ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.c.class) && (ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.CreatingState.class) || ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.InvitingState.class) || ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.b.class))) {
            i2 = 1;
        } else {
            i2 = ((ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.CreatingState.class) || ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.InvitingState.class) || ZeusTransformUtils.instanceOf(iAnchorState, IAnchorState.b.class)) && ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.c.class)) ? 2 : -1;
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (currentRoom != null) {
            kotlin.jvm.internal.l.b(currentRoom, "ServiceManager.getServic…va).currentRoom ?: return");
            if (i2 != -1) {
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("status", Room.USER_FROM_TIMELINE);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("action", String.valueOf(i2));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("switch_id", String.valueOf(this.l));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(IPerformanceManager.Params.room_id, String.valueOf(this.j));
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String ownerUserId = currentRoom.getOwnerUserId();
                kotlin.jvm.internal.l.b(ownerUserId, "mRoom.ownerUserId");
                map.put("anchor_id", ownerUserId);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("game_id", String.valueOf(this.k));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("play_kind", String.valueOf(b().getD()));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("event_type", "g_app_game");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_appgame_invite_switch_change_client", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new Object[0]);
            }
        }
    }

    private final boolean a(int i2) {
        return i2 == GameKind.WGAMEX.type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        this.k = 0L;
        if (this.g) {
            this.dataCenter.c("cmd_refetch_broadcast_game_list", new Object());
            Disposable disposable = this.n;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.h;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            b().g();
            this.l = 0L;
            this.m = (au) ZeusTransformUtils.preCheckCast((Object) null, au.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return;
        }
        c().g();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "cmd_wgame_anchor_show_invite_dialog")) {
            IAnchorState f2 = b().getF();
            if (ZeusTransformUtils.instanceOf(f2, IAnchorState.InvitingState.class)) {
                if (((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(f2, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().c != 1) {
                    com.bytedance.android.live.core.utils.au.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_not_finish, "string", "ttlive_wgame_invite_not_finish"));
                    return;
                } else {
                    d();
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(f2, IAnchorState.CreatingState.class)) {
                if (((IAnchorState.CreatingState) ZeusTransformUtils.preCheckCast(f2, IAnchorState.CreatingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInviteItem().c != 1) {
                    com.bytedance.android.live.core.utils.au.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_not_finish, "string", "ttlive_wgame_invite_not_finish"));
                    return;
                } else {
                    d();
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(f2, IAnchorState.b.class)) {
                d();
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(f2, IAnchorState.c.class)) {
                    Logger.e("GameInviteControlWidget", "on CMD_WGAME_ANCHOR_SHOW_INVITE_DIALOG,illegal state=" + f2);
                    return;
                }
                return;
            }
        }
        if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "cmd_wgameinvite_refresh_status") && this.g && a()) {
            b().j();
        }
    }

    private final boolean a(Disposable disposable) {
        return this.b.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
