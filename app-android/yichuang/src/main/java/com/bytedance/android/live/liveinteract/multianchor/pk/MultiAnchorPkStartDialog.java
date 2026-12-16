package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorLinkInfoStartPkView;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorLinkInfoTopSubView;
import com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorPkStartDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\u0012\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020\u001dH\u0016J\u0012\u0010)\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020\u001dH\u0002J\b\u0010-\u001a\u00020\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkStartDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "hasWaiting", "", "infoCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "getInfoCenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "setInfoCenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;)V", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "onlineAndWaitingList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "Lkotlin/collections/ArrayList;", "clearUIWaittingStatus", "", "userId", "", "getLayoutId", "", "logInviteMore", "logQuit", "logShow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "statClick", "updateWaitingState", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorPkStartDialog extends com.bytedance.android.livesdk.widget.c implements com.ss.ugc.live.b.a.c.g {
    private com.bytedance.android.live.liveinteract.multianchor.f.b a;
    private boolean b;
    private com.ss.ugc.live.b.a.c.d c;
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.e> d;
    private final b.a e;
    private com.bytedance.ies.sdk.widgets.a f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiAnchorPkStartDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.f = r4
            com.bytedance.android.live.liveinteract.plantform.a.i$a r3 = com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService.f
            com.bytedance.android.live.liveinteract.plantform.a.i r3 = r3.a()
            if (r3 == 0) goto L26
            com.bytedance.android.live.liveinteract.multianchor.f.b r3 = r3.f()
            goto L27
        L26:
            r3 = 0
        L27:
            r2.a = r3
            com.bytedance.ies.sdk.widgets.a r3 = r2.f
            java.lang.String r4 = "data_message_manager"
            java.lang.Object r3 = r3.e(r4)
            java.lang.Class<com.ss.ugc.live.b.a.c.d> r4 = com.ss.ugc.live.b.a.c.d.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.ss.ugc.live.b.a.c.d r3 = (com.ss.ugc.live.b.a.c.d) r3
            r2.c = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.d = r3
            com.bytedance.android.live.liveinteract.multianchor.pk.e$a r3 = new com.bytedance.android.live.liveinteract.multianchor.pk.e$a
            r3.<init>()
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.a.b$a> r4 = com.bytedance.android.live.liveinteract.plantform.a.b.a.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.liveinteract.plantform.a.b$a r3 = (com.bytedance.android.live.liveinteract.plantform.a.b.a) r3
            r2.e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkStartDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a):void");
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getF() {
        return this.f;
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.live.liveinteract.multianchor.f.b getA() {
        return this.a;
    }

    /* compiled from: MultiAnchorPkStartDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkStartDialog$callback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "onOnlineAndWaitingListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends b.a {
        a() {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.b.a, com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
        public void c(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            List<com.bytedance.android.live.liveinteract.multianchor.g.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "list");
            super.c(list2);
            MultiAnchorPkStartDialog.this.d.clear();
            MultiAnchorPkStartDialog.this.d.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
            MultiAnchorLinkInfoStartPkView multiAnchorLinkInfoStartPkView = (MultiAnchorLinkInfoStartPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkStartDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoStartPkView.class, "com.byted.broadcast.lite");
            if (multiAnchorLinkInfoStartPkView != null) {
                multiAnchorLinkInfoStartPkView.update((List) ZeusTransformUtils.preCheckCast(MultiAnchorPkStartDialog.this.d, List.class, "com.byted.broadcast.lite"), MultiAnchorPkStartDialog.this.getF());
            }
            MultiAnchorPkStartDialog.this.g();
            if (((MultiAnchorLinkInfoStartPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkStartDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoStartPkView.class, "com.byted.broadcast.lite")) == null || ((MultiAnchorLinkInfoStartPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkStartDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoStartPkView.class, "com.byted.broadcast.lite")).getShowingCount() != 0) {
                return;
            }
            MultiAnchorPkStartDialog.this.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> n;
        super.onCreate(savedInstanceState);
        com.ss.ugc.live.b.a.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        if (bVar != null) {
            bVar.a((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this.e, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar2 = this.a;
        if (bVar2 != null && (n = bVar2.n()) != null) {
            this.d.clear();
            this.d.addAll((Collection) ZeusTransformUtils.preCheckCast(n, Collection.class, "com.byted.broadcast.lite"));
            g();
            MultiAnchorLinkInfoStartPkView multiAnchorLinkInfoStartPkView = (MultiAnchorLinkInfoStartPkView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoStartPkView.class, "com.byted.broadcast.lite");
            if (multiAnchorLinkInfoStartPkView != null) {
                multiAnchorLinkInfoStartPkView.update(n, this.f);
            }
        }
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar3 = this.a;
        if (bVar3 != null) {
            bVar3.a(4, "show_link_list_dialog");
        }
        ((Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.quit, "id", "quit")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        MultiAnchorLinkInfoStartPkView multiAnchorLinkInfoStartPkView2 = (MultiAnchorLinkInfoStartPkView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoStartPkView.class, "com.byted.broadcast.lite");
        if (multiAnchorLinkInfoStartPkView2 != null) {
            multiAnchorLinkInfoStartPkView2.setTopSubViewClickListener((MultiAnchorLinkInfoStartPkView.a) ZeusTransformUtils.preCheckCast(new c(), MultiAnchorLinkInfoStartPkView.a.class, "com.byted.broadcast.lite"));
        }
        ((Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        f();
    }

    /* compiled from: MultiAnchorPkStartDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiAnchorPkStartDialog.this.e();
            com.bytedance.ies.sdk.widgets.a f = MultiAnchorPkStartDialog.this.getF();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorPkStartDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            new com.bytedance.android.live.liveinteract.multianchor.c.d(3, f, context, (User) null).show();
            MultiAnchorPkStartDialog.this.dismiss();
        }
    }

    /* compiled from: MultiAnchorPkStartDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorLinkInfoTopSubView;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements MultiAnchorLinkInfoStartPkView.a {
        c() {
        }

        @Override // com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorLinkInfoStartPkView.a
        public final void a(MultiAnchorLinkInfoTopSubView multiAnchorLinkInfoTopSubView) {
            l.b(multiAnchorLinkInfoTopSubView, "it");
            if (multiAnchorLinkInfoTopSubView.b() && multiAnchorLinkInfoTopSubView.c()) {
                MultiAnchorPkStartDialog.this.c();
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.browser.jsbridge.event.g(false, true));
                MultiAnchorPkStartDialog.this.dismiss();
            }
        }
    }

    /* compiled from: MultiAnchorPkStartDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            List f;
            if (MultiAnchorPkStartDialog.this.b) {
                return;
            }
            MultiAnchorPkStartDialog.this.d();
            if (!com.bytedance.android.livesdk.config.link.a.a()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_multi_pk_ban, "string", "ttlive_interact_multi_pk_ban"));
                return;
            }
            com.bytedance.android.live.liveinteract.multianchor.f.b a = MultiAnchorPkStartDialog.this.getA();
            if (a != null && (f = a.f()) != null && f.size() == 2) {
                IMultiAnchorService a2 = IMultiAnchorService.f.a();
                if (a2 != null) {
                    a2.c();
                }
                MultiAnchorPkStartDialog.this.dismiss();
                return;
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorPkStartDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            new MultiAnchorPkSelectDialog(context, MultiAnchorPkStartDialog.this.getF()).show();
            MultiAnchorPkStartDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        List f;
        w<Room> a2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.b.a(this.f, 0L);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        map.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        map.put("anchor_cnt", String.valueOf((bVar == null || (f = bVar.f()) == null) ? 0 : f.size()));
        if (room != null) {
            com.bytedance.android.livesdk.u.h.a().a("livesdk_invite_icon_click", map, new Object[]{room});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        List f;
        List f2;
        w<Room> a2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.b.a(this.f, 0L);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        map.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        map.put("anchor_cnt", String.valueOf((bVar == null || (f2 = bVar.f()) == null) ? 0 : f2.size()));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar2 = this.a;
        map.put("pk_type", (bVar2 == null || (f = bVar2.f()) == null || f.size() != 2) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (room != null) {
            com.bytedance.android.livesdk.u.h.a().a("livesdk_prestart_pk_click", map, new Object[]{room});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        List f;
        List f2;
        w<Room> a2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.b.a(this.f, 0L);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        map.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        map.put("anchor_cnt", String.valueOf((bVar == null || (f2 = bVar.f()) == null) ? 0 : f2.size()));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar2 = this.a;
        map.put("pk_type", (bVar2 == null || (f = bVar2.f()) == null || f.size() != 2) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (room != null) {
            com.bytedance.android.livesdk.u.h.a().a("livesdk_connection_banner_quit", map, new Object[]{room});
        }
    }

    private final void f() {
        List f;
        List f2;
        w<Room> a2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.b.a(this.f, 0L);
        Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        map.put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        map.put("anchor_cnt", String.valueOf((bVar == null || (f2 = bVar.f()) == null) ? 0 : f2.size()));
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar2 = this.a;
        map.put("pk_type", (bVar2 == null || (f = bVar2.f()) == null || f.size() != 2) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (room != null) {
            com.bytedance.android.livesdk.u.h.a().a("livesdk_connection_banner_show", map, new Object[]{room});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        boolean z;
        Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = this.d.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).d == 1) {
                break;
            }
        }
        if (z) {
            Button button = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
            if (button != null) {
                button.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_wait_start_pk, "string", "ttlive_interact_anchor_wait_start_pk")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
            if (button2 != null) {
                button2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_disable, "drawable", "ttlive_bg_pk_disable"));
            }
        } else {
            Button button3 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
            if (button3 != null) {
                button3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_start_pk, "string", "ttlive_interact_anchor_start_pk")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            Button button4 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
            if (button4 != null) {
                button4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_cancel, "drawable", "ttlive_bg_pk_cancel"));
            }
        }
        this.b = z;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.ss.ugc.live.b.a.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        if (bVar != null) {
            bVar.b((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this.e, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_multi_anchor_start_pk, "layout", "ttlive_multi_anchor_start_pk");
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        w<Room> a2;
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            if ((((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 7 || ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 2) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e != null) {
                RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
                Room room = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(room != null ? room.getOwnerUserId() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e.fromUserId, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(room != null ? room.getOwnerUserId() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e.toUserId, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                int i = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a;
                if (i == 5) {
                    if (((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e.replyStatus != 1) {
                        String str = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e.toUserId;
                        l.b(str, "message.mReply.toUserId");
                        a(str);
                        return;
                    }
                    return;
                }
                if (i == 8 && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e.replyStatus != 1) {
                    String str2 = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).e.fromUserId;
                    l.b(str2, "message.mReply.fromUserId");
                    a(str2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a(String str) {
        Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = this.d.iterator();
        l.b(it, "onlineAndWaitingList.iterator()");
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.multianchor.g.e next = it.next();
            l.b(next, "mIterator.next()");
            User a2 = ((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).a();
            l.b(a2, "next.user");
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(a2.getId(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                it.remove();
            }
        }
        MultiAnchorLinkInfoStartPkView multiAnchorLinkInfoStartPkView = (MultiAnchorLinkInfoStartPkView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoStartPkView.class, "com.byted.broadcast.lite");
        if (multiAnchorLinkInfoStartPkView != null) {
            multiAnchorLinkInfoStartPkView.update((List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite"), this.f);
        }
    }
}
