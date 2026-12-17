package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveAnchorOneOffKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: ToolbarAnchorResolutionBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarAnchorResolutionBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "()V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "observer", "Landroidx/lifecycle/Observer;", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isPkOrInteract", "", "logEvent", "", "eventName", "onClick", v.a, "Landroid/view/View;", "onLoad", "view", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarAnchorResolutionBehavior implements n.b {
    private Observer<String> a;
    private com.bytedance.ies.sdk.widgets.a b;
    private Room c;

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

    /* compiled from: ToolbarAnchorResolutionBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Observer<String> {
        final /* synthetic */ View a;

        a(View view) {
            this.a = view;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                al.b().b(ToolbarButton.IN_ROOM_RESOLUTION.extended());
                return;
            }
            View findViewById = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
            if (!ZeusTransformUtils.instanceOf(findViewById, View.class)) {
                findViewById = null;
            }
            if (findViewById != null) {
                findViewById.setBackgroundResource(b.b.a());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.b = aVar;
        this.c = com.bytedance.android.live.core.utils.l.a(aVar).a();
        this.a = (Observer) ZeusTransformUtils.preCheckCast(new a(view), Observer.class, "com.byted.broadcast.lite");
        MutableLiveData mutableLiveData = b.a;
        Observer<String> observer = this.a;
        if (observer == null) {
            l.c("observer");
        }
        mutableLiveData.observeForever(observer);
        if (a()) {
            al.b().a(ToolbarButton.IN_ROOM_RESOLUTION.extended(), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_cannot_switch, "string", "ttlive_live_cannot_switch")));
        }
        a("livesdk_anchor_definition_setting_button_show");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == null || a()) {
            return;
        }
        c<LiveAnchorOneOffKeys> cVar = com.bytedance.android.livesdk.ao.b.fE;
        cVar.setValue(LiveAnchorOneOffKeys.copy$default((LiveAnchorOneOffKeys) ZeusTransformUtils.preCheckCast(cVar.getValue(), LiveAnchorOneOffKeys.class, "com.byted.broadcast.lite"), false, true, false, 5, null));
        a("livesdk_anchor_definition_setting_button");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(v.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "v.context");
        b.a(context, this.c);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        al.b().c(ToolbarButton.IN_ROOM_RESOLUTION.extended());
        MutableLiveData mutableLiveData = b.a;
        Observer<String> observer = this.a;
        if (observer == null) {
            l.c("observer");
        }
        mutableLiveData.removeObserver(observer);
    }

    private final boolean a() {
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (aVar == null) {
            l.c("dataCenter");
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
        l.b(num, "linkState");
        boolean b = com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 4);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        boolean isClientStreamMix = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).isClientStreamMix();
        boolean b2 = com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 64);
        IService a3 = e.a(IInteractService.class);
        l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getMultiAnchorLinkNum();
        com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 2);
        IService a4 = e.a(IInteractService.class);
        l.b(a4, "ServiceManager.getServic…eractService::class.java)");
        com.bytedance.android.live.liveinteract.api.e interactAudienceService = ((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService();
        l.b(interactAudienceService, "ServiceManager.getServic…).interactAudienceService");
        return b || isClientStreamMix || b2 || interactAudienceService.a() || (com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 32) || com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 8));
    }

    private final void a(String str) {
        h a2 = h.a();
        kotlin.n[] nVarArr = new kotlin.n[4];
        ar arVar = ar.a;
        Room room = this.c;
        nVarArr[0] = t.a("live_type", arVar.a(room != null ? room.getStreamType() : null));
        Room room2 = this.c;
        nVarArr[1] = t.a("anchor_id", room2 != null ? room2.getOwnerUserId() : null);
        nVarArr[2] = t.a("event_page", "live_take_detail");
        nVarArr[3] = t.a("show_type", "icon");
        a2.a(str, ak.a(nVarArr), new Object[]{Room.class});
    }
}
