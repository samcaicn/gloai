package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ToolbarDrawAndGuessBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\nH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarDrawAndGuessBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "item", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "(Lcom/bytedance/android/live/broadcast/api/model/InteractItem;)V", "gameItem", "getGameItem", "()Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "setGameItem", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "onClick", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "onLoad", "view", "dataCenter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ag, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarDrawAndGuessBehavior implements n.b {
    public com.bytedance.ies.sdk.widgets.a a;
    private com.bytedance.android.live.broadcast.api.model.InteractItem b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ToolbarDrawAndGuessBehavior() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarDrawAndGuessBehavior.<init>():void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(a aVar) {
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

    public ToolbarDrawAndGuessBehavior(com.bytedance.android.live.broadcast.api.model.InteractItem kVar) {
        this.b = kVar;
    }

    public /* synthetic */ ToolbarDrawAndGuessBehavior(com.bytedance.android.live.broadcast.api.model.InteractItem kVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (com.bytedance.android.live.broadcast.api.model.InteractItem) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.broadcast.api.model.InteractItem.class, "com.byted.broadcast.lite") : kVar);
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.live.broadcast.api.model.InteractItem getB() {
        return this.b;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        UIUtils.setViewVisibility(v != null ? v.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot")) : null, 8);
        IService a = com.bytedance.android.live.m.e.a(IKtvService.class);
        kotlin.jvm.internal.l.b(a, "ServiceManager.getService(IKtvService::class.java)");
        if (((IKtvService) ZeusTransformUtils.preCheckCast(a, IKtvService.class, "com.byted.broadcast.lite")).isInKtv()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_start_draw_in_ktv_hint, "string", "ttlive_start_draw_in_ktv_hint"));
            ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logInteractGamePreCheck(1, this.b, "101");
        } else {
            com.bytedance.ies.sdk.widgets.a aVar = this.a;
            if (aVar == null) {
                kotlin.jvm.internal.l.c("mDataCenter");
            }
            aVar.a("cmd_broadcast_draw_and_guess_click", 0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(view, "view");
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        this.a = aVar;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("mDataCenter");
        }
        aVar.a("data_draw_guess_game_item", this.b);
    }
}
