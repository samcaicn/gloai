package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.wgamex.IWGameXInviteManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.wgamex.gameinvite.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;

/* compiled from: ToolbarWGameInviteBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\f\u0010\u0017\u001a\u00020\u0018*\u00020\u0019H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarWGameInviteBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "gameId", "", "(Ljava/lang/Long;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getGameId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "tasks", "Lio/reactivex/disposables/CompositeDisposable;", "toolbarView", "Landroid/view/View;", "onClick", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "onLoad", "view", "onUnload", "updateState", "state", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "bindLifeCycle", "", "Lio/reactivex/disposables/Disposable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.aq, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarWGameInviteBehavior implements n.b {
    private View a;
    private com.bytedance.ies.sdk.widgets.a b;
    private final CompositeDisposable c = new CompositeDisposable();
    private final Long d;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* compiled from: ToolbarWGameInviteBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarWGameInviteBehavior$onLoad$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.aq$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.livesdk.wgamex.gameinvite.i> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.wgamex.gameinvite.i) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.wgamex.gameinvite.i.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.wgamex.gameinvite.i iVar) {
            ToolbarWGameInviteBehavior.this.a(iVar);
        }
    }

    public ToolbarWGameInviteBehavior(Long l) {
        this.d = l;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        this.a = view;
        this.b = aVar;
        ay.a(view);
        com.bytedance.c.a.g a2 = com.bytedance.c.a.j.a(Integer.valueOf(aVar.hashCode()));
        if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
            a2 = null;
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.c.a.g) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.c.a.g.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null) {
            IWGameXInviteManager iWGameXInviteManager = (IWGameXInviteManager) ZeusTransformUtils.preCheckCast(roomContext.p().c(), IWGameXInviteManager.class, "com.byted.broadcast.lite");
            ViewModel a3 = iWGameXInviteManager != null ? iWGameXInviteManager.a() : null;
            com.bytedance.android.livesdk.wgamex.gameinvite.b bVar = (com.bytedance.android.livesdk.wgamex.gameinvite.b) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a3, com.bytedance.android.livesdk.wgamex.gameinvite.b.class) ? a3 : null, com.bytedance.android.livesdk.wgamex.gameinvite.b.class, "com.byted.broadcast.lite");
            if (bVar == null) {
                View view2 = this.a;
                if (view2 == null) {
                    kotlin.jvm.internal.l.c("toolbarView");
                }
                ay.a(view2);
                return;
            }
            Disposable subscribe = bVar.e().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(subscribe, "it.stateChanged().observ…te)\n                    }");
            a(subscribe);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        this.c.clear();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        IService a2 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_draw_quit_close, "string", "ttlive_game_draw_quit_close"));
            return;
        }
        IService a3 = com.bytedance.android.live.m.e.a(IKtvService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getService(IKtvService::class.java)");
        if (((IKtvService) ZeusTransformUtils.preCheckCast(a3, IKtvService.class, "com.byted.broadcast.lite")).isInKtv()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_ktv_quit_close, "string", "ttlive_game_ktv_quit_close"));
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        aVar.a("cmd_wgame_anchor_show_invite_dialog", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.wgamex.gameinvite.i iVar) {
        if (ZeusTransformUtils.instanceOf(iVar, i.a.class) || ZeusTransformUtils.instanceOf(iVar, i.d.class) || ZeusTransformUtils.instanceOf(iVar, i.b.class)) {
            View view = this.a;
            if (view == null) {
                kotlin.jvm.internal.l.c("toolbarView");
            }
            ay.c(view);
            return;
        }
        View view2 = this.a;
        if (view2 == null) {
            kotlin.jvm.internal.l.c("toolbarView");
        }
        ay.a(view2);
    }

    private final boolean a(Disposable disposable) {
        return this.c.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }
}
