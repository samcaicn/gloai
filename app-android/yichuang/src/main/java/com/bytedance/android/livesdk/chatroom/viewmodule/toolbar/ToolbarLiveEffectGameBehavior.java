package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.chatroom.helper.GameIntroductionAndCountDownHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ToolbarLiveEffectGameBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarLiveEffectGameBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "isNetworkGame", "", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "(Landroid/content/Context;ZLcom/bytedance/android/live/broadcast/api/model/InteractItem;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "gameIntroductionAndCountDownHelper", "Lcom/bytedance/android/livesdk/chatroom/helper/GameIntroductionAndCountDownHelper;", "onChanged", "", "t", "onClick", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "onLoad", "view", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ai, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarLiveEffectGameBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b {
    private com.bytedance.ies.sdk.widgets.a a;
    private GameIntroductionAndCountDownHelper b;
    private final Context c;
    private final boolean d;
    private final com.bytedance.android.live.broadcast.api.model.InteractItem e;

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

    public ToolbarLiveEffectGameBehavior(Context context, boolean z, com.bytedance.android.live.broadcast.api.model.InteractItem kVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = z;
        this.e = kVar;
    }

    public static final /* synthetic */ com.bytedance.ies.sdk.widgets.a d(ToolbarLiveEffectGameBehavior toolbarLiveEffectGameBehavior) {
        com.bytedance.ies.sdk.widgets.a aVar = toolbarLiveEffectGameBehavior.a;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        return aVar;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        kotlin.jvm.internal.l.d(v, com.bytedance.android.livesdk.chatroom.ui.v.a);
        Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(kotlin.collections.s.h(com.bytedance.android.live.effect.b.k.a.b().b(com.bytedance.android.live.effect.b.l.c)), Sticker.class, "com.byted.broadcast.lite");
        if (sticker != null && sticker.getGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_game_penal_live_game_tip, "string", "ttlive_live_game_penal_live_game_tip"));
            ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.e, "104");
            return;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
        if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_draw_quit_close, "string", "ttlive_game_draw_quit_close"));
            ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.e, "102");
            return;
        }
        IService a3 = com.bytedance.android.live.m.e.a(IKtvService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getService(IKtvService::class.java)");
        if (((IKtvService) ZeusTransformUtils.preCheckCast(a3, IKtvService.class, "com.byted.broadcast.lite")).isInKtv()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_ktv_quit_close, "string", "ttlive_game_ktv_quit_close"));
            ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.e, "101");
            return;
        }
        if (this.e != null && com.bytedance.android.live.broadcast.api.game.interactgame.r.a.a(this.e)) {
            IService a4 = com.bytedance.android.live.m.e.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a4, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).getPkState() == 1) {
                com.bytedance.ies.sdk.widgets.a aVar = this.a;
                if (aVar == null) {
                    kotlin.jvm.internal.l.c("dataCenter");
                }
                aVar.a("cmd_interact_two_player_game_startup_invite_show_intro", this.e);
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_two_anchor_in_pk_only, "string", "ttlive_game_two_anchor_in_pk_only"));
            ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.e, "112");
            return;
        }
        IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar2 = this.a;
        if (aVar2 == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        iInteractService.handleInteractState(aVar2, "small_game", (com.bytedance.android.live.liveinteract.api.b) ZeusTransformUtils.preCheckCast(new a(v), com.bytedance.android.live.liveinteract.api.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ToolbarLiveEffectGameBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarLiveEffectGameBehavior$onClick$1", "Lcom/bytedance/android/live/liveinteract/api/HandleInteractCallback;", "onFailed", "", "stateType", "", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ai$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements com.bytedance.android.live.liveinteract.api.b {
        final /* synthetic */ View b;

        a(View view) {
            this.b = view;
        }

        public void a() {
            UIUtils.setViewVisibility(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot")), 8);
            if (ToolbarLiveEffectGameBehavior.this.d) {
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar = ToolbarLiveEffectGameBehavior.this.e;
                if (kVar != null) {
                    GameIntroductionAndCountDownHelper gameIntroductionAndCountDownHelper = new GameIntroductionAndCountDownHelper((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ToolbarLiveEffectGameBehavior.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ToolbarLiveEffectGameBehavior.this.e, ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this), null, null, null, (Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0088a(kVar, this), Runnable.class, "com.byted.broadcast.lite"), 0, 128, null);
                    gameIntroductionAndCountDownHelper.a();
                    ToolbarLiveEffectGameBehavior.this.b = gameIntroductionAndCountDownHelper;
                    ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(0, ToolbarLiveEffectGameBehavior.this.e, "");
                    return;
                }
                return;
            }
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cX;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.DOUYIN_GAME_TIPS_SHOW");
            cVar.setValue(false);
            ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this).a("data_eyes_blinked_game_item", ToolbarLiveEffectGameBehavior.this.e);
            ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this).a("cmd_old_broadcast_game_click", 0);
            ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this).a("cmd_update_income_dot", 0);
            ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this).a("data_is_playing_network_game", false);
            ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(0, ToolbarLiveEffectGameBehavior.this.e, "");
        }

        /* compiled from: ToolbarLiveEffectGameBehavior.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarLiveEffectGameBehavior$onClick$1$onSuccess$1$dialogHelper$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ai$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class RunnableC0088a implements Runnable {
            final /* synthetic */ com.bytedance.android.live.broadcast.api.model.InteractItem a;
            final /* synthetic */ a b;

            RunnableC0088a(com.bytedance.android.live.broadcast.api.model.InteractItem kVar, a aVar) {
                this.a = kVar;
                this.b = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this).a("cmd_broadcast_game_click", new com.bytedance.android.live.broadcast.api.model.h(this.a, (com.bytedance.android.live.broadcast.api.model.d) null, 2, (kotlin.jvm.internal.g) null));
                ToolbarLiveEffectGameBehavior.d(ToolbarLiveEffectGameBehavior.this).a("data_is_playing_network_game", true);
            }
        }

        public void a(int i) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_pk_tips, "string", "ttlive_game_pk_tips"));
            if (i == 2) {
                ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, ToolbarLiveEffectGameBehavior.this.e, "103");
            } else if (i == 1) {
                ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, ToolbarLiveEffectGameBehavior.this.e, "108");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        if (!this.d) {
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cX;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.DOUYIN_GAME_TIPS_SHOW");
            Boolean value = cVar.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.DOUYIN_GAME_TIPS_SHOW.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                UIUtils.setViewVisibility(findViewById, 0);
            } else {
                UIUtils.setViewVisibility(findViewById, 4);
            }
        }
        this.a = aVar;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        if (aVar != null) {
            aVar.a("cmd_dismiss_dialog_end", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == -774172322 && a2.equals("cmd_dismiss_dialog_end")) {
            GameIntroductionAndCountDownHelper gameIntroductionAndCountDownHelper = this.b;
            if (gameIntroductionAndCountDownHelper != null) {
                gameIntroductionAndCountDownHelper.b();
            }
            this.b = (GameIntroductionAndCountDownHelper) ZeusTransformUtils.preCheckCast((Object) null, GameIntroductionAndCountDownHelper.class, "com.byted.broadcast.lite");
        }
    }
}
