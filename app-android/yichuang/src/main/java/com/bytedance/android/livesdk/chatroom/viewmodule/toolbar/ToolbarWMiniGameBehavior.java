package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import kotlin.Metadata;

/* compiled from: ToolbarWMiniGameBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarWMiniGameBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "(Lcom/bytedance/android/live/broadcast/api/model/InteractItem;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getGameItem", "()Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "onClick", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "onLoad", "view", "onProcessWMiniGame", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ar, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarWMiniGameBehavior implements n.b {
    private com.bytedance.ies.sdk.widgets.a a;
    private final com.bytedance.android.live.broadcast.api.model.k b;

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

    public ToolbarWMiniGameBehavior(com.bytedance.android.live.broadcast.api.model.k kVar) {
        kotlin.jvm.internal.l.d(kVar, "gameItem");
        this.b = kVar;
    }

    public static final /* synthetic */ com.bytedance.ies.sdk.widgets.a a(ToolbarWMiniGameBehavior toolbarWMiniGameBehavior) {
        com.bytedance.ies.sdk.widgets.a aVar = toolbarWMiniGameBehavior.a;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        return aVar;
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.live.broadcast.api.model.k getB() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.a = aVar;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        b();
    }

    private final void b() {
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.b.k.a.b().b(com.bytedance.android.live.effect.b.l.c), Collection.class, "com.byted.broadcast.lite");
        if (!(collection == null || collection.isEmpty())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_game_penal_live_game_tip, "string", "ttlive_live_game_penal_live_game_tip"));
            ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.b, "104");
            return;
        }
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.b.k.a.b().b(com.bytedance.android.live.effect.b.l.b), Collection.class, "com.byted.broadcast.lite");
        if (!(collection2 == null || collection2.isEmpty())) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_not_compatible_with_gesture_tips, "string", "ttlive_game_not_compatible_with_gesture_tips"));
            ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.b, "105");
            return;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_draw_quit_close, "string", "ttlive_game_draw_quit_close"));
            ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.b, "102");
            return;
        }
        IService a3 = com.bytedance.android.live.m.e.a(IKtvService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getService(IKtvService::class.java)");
        if (((IKtvService) ZeusTransformUtils.preCheckCast(a3, IKtvService.class, "com.byted.broadcast.lite")).isInKtv()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_ktv_quit_close, "string", "ttlive_game_ktv_quit_close"));
            ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.b, "101");
        } else {
            if (com.bytedance.android.live.broadcast.api.game.interactgame.r.a.a(this.b)) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_not_supported_current_version, "string", "ttlive_game_not_supported_current_version"));
                ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.b, "110");
                return;
            }
            IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
            com.bytedance.ies.sdk.widgets.a aVar = this.a;
            if (aVar == null) {
                kotlin.jvm.internal.l.c("dataCenter");
            }
            iInteractService.handleInteractState(aVar, "small_game", (com.bytedance.android.live.liveinteract.api.b) ZeusTransformUtils.preCheckCast(new a(), com.bytedance.android.live.liveinteract.api.b.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ToolbarWMiniGameBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarWMiniGameBehavior$onProcessWMiniGame$1", "Lcom/bytedance/android/live/liveinteract/api/HandleInteractCallback;", "onFailed", "", "stateType", "", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ar$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements com.bytedance.android.live.liveinteract.api.b {
        a() {
        }

        public void a() {
            ToolbarWMiniGameBehavior.a(ToolbarWMiniGameBehavior.this).a("cmd_wmini_game_item_start_up", ToolbarWMiniGameBehavior.this.getB());
        }

        public void a(int i) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_pk_tips, "string", "ttlive_game_pk_tips"));
            if (i == 2) {
                ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, ToolbarWMiniGameBehavior.this.getB(), "103");
            } else if (i == 1) {
                ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, ToolbarWMiniGameBehavior.this.getB(), "108");
            }
        }
    }
}
