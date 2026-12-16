package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarDynamicItemBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarLinkMicEmojiItemBehavior;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.wminigame.WMiniGameUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ToolbarLiveInteractItemBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarLiveInteractItemBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "context", "Landroid/content/Context;", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "(Landroid/content/Context;Lcom/bytedance/android/live/broadcast/api/model/InteractItem;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "delegateBehavior", "toolbarManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarManager;", "getDelegateBehavior", "logGameIconClick", "", "onClick", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "onCommand", IHostShare.ShareType.COMMAND, "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "view", "onUnload", "UnSupportedBehavior", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.aj, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarLiveInteractItemBehavior implements n.b {
    private com.bytedance.ies.sdk.widgets.a a;
    private ak b;
    private n.b c;
    private final Context d;
    private final com.bytedance.android.live.broadcast.api.model.k e;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarLiveInteractItemBehavior(Context context, com.bytedance.android.live.broadcast.api.model.k kVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(kVar, "gameItem");
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = kVar;
        ak b = al.b();
        this.b = ZeusTransformUtils.instanceOf(b, ak.class) ? b : null;
        this.c = a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        kotlin.jvm.internal.l.d(v, com.bytedance.android.livesdk.chatroom.ui.v.a);
        WMiniGameUtil wMiniGameUtil = WMiniGameUtil.a;
        com.bytedance.ies.sdk.widgets.a aVar = this.a;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        wMiniGameUtil.b(aVar, this.e);
        a(this.e);
        ((com.bytedance.android.live.broadcast.api.game.interactgame.p) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.broadcast.api.game.interactgame.p.class), com.bytedance.android.live.broadcast.api.game.interactgame.p.class, "com.byted.broadcast.lite")).logInteractGameItemClick(0, this.e);
        n.b bVar = this.c;
        if (bVar != null) {
            bVar.onClick(v);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        kotlin.jvm.internal.l.d(aVar, IHostShare.ShareType.COMMAND);
        n.b.CC.$default$a(this, aVar);
        n.b bVar = this.c;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        this.a = aVar;
        n.b bVar = this.c;
        if (bVar != null) {
            bVar.a(view, aVar);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        n.b bVar = this.c;
        if (bVar != null) {
            bVar.b(view, aVar);
        }
    }

    private final n.b a() {
        int b = this.e.b();
        if (b == com.bytedance.android.live.broadcast.api.model.j.b.a()) {
            ak akVar = this.b;
            n.b c = akVar != null ? akVar.c(ToolbarButton.COMMENT) : null;
            if (c == null) {
                c = (n.b) ZeusTransformUtils.preCheckCast(new ToolbarCommentBehavior(), n.b.class, "com.byted.broadcast.lite");
                ak akVar2 = this.b;
                if (akVar2 != null) {
                    akVar2.a(ToolbarButton.COMMENT, c);
                }
            }
            return c;
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.d.a()) {
            ak akVar3 = this.b;
            n.b c2 = akVar3 != null ? akVar3.c(ToolbarButton.DRAW_AND_GUESS) : null;
            if (ZeusTransformUtils.instanceOf(c2, ToolbarDrawAndGuessBehavior.class) && ((ToolbarDrawAndGuessBehavior) ZeusTransformUtils.preCheckCast(c2, ToolbarDrawAndGuessBehavior.class, "com.byted.broadcast.lite")).getB() == null) {
                c2 = (n.b) ZeusTransformUtils.preCheckCast(new ToolbarDrawAndGuessBehavior(this.e), n.b.class, "com.byted.broadcast.lite");
                ak akVar4 = this.b;
                if (akVar4 != null) {
                    akVar4.a(ToolbarButton.DRAW_AND_GUESS, c2);
                }
            }
            return c2;
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.e.a()) {
            ak akVar5 = this.b;
            if (akVar5 != null) {
                return akVar5.c(ToolbarButton.KTV);
            }
            return null;
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.f.a()) {
            return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarLiveEffectGameBehavior(this.d, false, this.e), n.b.class, "com.byted.broadcast.lite");
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.h.a()) {
            return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarLiveEffectGameBehavior(this.d, true, this.e), n.b.class, "com.byted.broadcast.lite");
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.j.a()) {
            return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarWMiniGameBehavior(this.e), n.b.class, "com.byted.broadcast.lite");
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.l.a()) {
            return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarDynamicItemBehavior(this.d, this.e), n.b.class, "com.byted.broadcast.lite");
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.i.a()) {
            com.bytedance.android.live.broadcast.api.model.i a2 = this.e.a();
            return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarWGameInviteBehavior(a2 != null ? Long.valueOf(a2.d()) : null), n.b.class, "com.byted.broadcast.lite");
        }
        if (b == com.bytedance.android.live.broadcast.api.model.j.m.a()) {
            return (n.b) ZeusTransformUtils.preCheckCast(new ToolbarLinkMicEmojiItemBehavior(this.d), n.b.class, "com.byted.broadcast.lite");
        }
        return (n.b) ZeusTransformUtils.preCheckCast(new a(), n.b.class, "com.byted.broadcast.lite");
    }

    private final void a(com.bytedance.android.live.broadcast.api.model.k kVar) {
        com.bytedance.android.live.broadcast.api.model.i a2 = kVar.a();
        long d = a2 != null ? a2.d() : 0L;
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.android.livesdk.ao.c<kotlin.n<Boolean, String>> cVar = com.bytedance.android.livesdk.ao.b.ae;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PROMPT_GAME");
        Object b = ((kotlin.n) ZeusTransformUtils.preCheckCast(cVar.getValue(), kotlin.n.class, "com.byted.broadcast.lite")).b();
        kotlin.jvm.internal.l.b(b, "LivePluginProperties.LIVE_PROMPT_GAME.value.second");
        boolean z = currentTimeMillis - Long.parseLong((String) ZeusTransformUtils.preCheckCast(b, String.class, "com.byted.broadcast.lite")) < ((long) 5000);
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        long currentTimeMillis2 = System.currentTimeMillis();
        com.bytedance.android.livesdk.ao.c<Long> cVar2 = com.bytedance.android.livesdk.ao.b.ag;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIV…BROADCAST_PAGE_START_TIME");
        Long value = cVar2.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIV…AST_PAGE_START_TIME.value");
        map.put("time_from_start", String.valueOf((currentTimeMillis2 - ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue()) / 1000));
        map.put("game_id", String.valueOf(d));
        map.put("game_name", kVar.c());
        map.put("guide_type", z ? "yes" : "no");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_game_click", map, new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarLiveInteractItemBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarLiveInteractItemBehavior$UnSupportedBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "()V", "onClick", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.aj$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements n.b {
        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            n.b.CC.$default$a(this, view, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            n.b.CC.$default$a(this, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            n.b.CC.$default$b(this, view, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_game_no_supported, "string", "ttlive_game_no_supported"));
        }
    }
}
