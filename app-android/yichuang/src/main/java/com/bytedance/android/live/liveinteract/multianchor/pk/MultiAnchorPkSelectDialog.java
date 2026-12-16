package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorLinkInfoSelectPkView;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorPkSelectDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u001c\u001a\u00020\u00102\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eJ\b\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020#2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002J\u0012\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020#H\u0016J\u0016\u0010(\u001a\u00020#2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkSelectDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "hasApplicant", "", "hasInvitee", "infoCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "getInfoCenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "setInfoCenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;)V", "onlineAndWaitingList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "Lkotlin/collections/ArrayList;", "canStartPk", "anchorsUserId", "", "", "getLayoutId", "", "logStartPk", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onSelectedAnchorChanged", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorPkSelectDialog extends com.bytedance.android.livesdk.widget.c {
    private com.bytedance.android.live.liveinteract.multianchor.f.b a;
    private final CompositeDisposable b;
    private final ArrayList<com.bytedance.android.live.liveinteract.multianchor.g.e> c;
    private final b.a d;
    private boolean e;
    private boolean f;
    private com.bytedance.ies.sdk.widgets.a g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiAnchorPkSelectDialog(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4) {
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
            r2.g = r4
            com.bytedance.android.live.liveinteract.plantform.a.i$a r3 = com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService.f
            com.bytedance.android.live.liveinteract.plantform.a.i r3 = r3.a()
            if (r3 == 0) goto L26
            com.bytedance.android.live.liveinteract.multianchor.f.b r3 = r3.f()
            goto L27
        L26:
            r3 = 0
        L27:
            r2.a = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.b = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.c = r3
            com.bytedance.android.live.liveinteract.multianchor.pk.d$a r3 = new com.bytedance.android.live.liveinteract.multianchor.pk.d$a
            r3.<init>()
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.a.b$a> r4 = com.bytedance.android.live.liveinteract.plantform.a.b.a.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.liveinteract.plantform.a.b$a r3 = (com.bytedance.android.live.liveinteract.plantform.a.b.a) r3
            r2.d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkSelectDialog.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a):void");
    }

    public static final /* synthetic */ void a(MultiAnchorPkSelectDialog multiAnchorPkSelectDialog, List list) {
        multiAnchorPkSelectDialog.c((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getG() {
        return this.g;
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.live.liveinteract.multianchor.f.b getA() {
        return this.a;
    }

    /* compiled from: MultiAnchorPkSelectDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkSelectDialog$callback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "onOnlineAndWaitingListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "onUserLeaved", "userId", "", "interactId", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends b.a {
        a() {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.b.a, com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
        public void c(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            boolean z;
            List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list2;
            List<com.bytedance.android.live.liveinteract.multianchor.g.e> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list3, "list");
            super.c(list3);
            MultiAnchorPkSelectDialog.this.c.clear();
            MultiAnchorPkSelectDialog.this.c.addAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
            MultiAnchorLinkInfoSelectPkView multiAnchorLinkInfoSelectPkView = (MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite");
            if (multiAnchorLinkInfoSelectPkView != null) {
                com.bytedance.android.live.liveinteract.multianchor.f.b a = MultiAnchorPkSelectDialog.this.getA();
                if (a == null || (list2 = a.f()) == null) {
                    list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                }
                multiAnchorLinkInfoSelectPkView.update(list2, MultiAnchorPkSelectDialog.this.getG());
            }
            if (((MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite")) == null || ((MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite")).getShowingCount() != 0) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.c, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(next, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).d == 1) {
                        collection.add(next);
                    }
                }
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                boolean z2 = false;
                while (it2.hasNext()) {
                    if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).j == 4) {
                        z = true;
                    } else {
                        z2 = true;
                    }
                }
                MultiAnchorPkSelectDialog.this.e = z;
                MultiAnchorPkSelectDialog.this.f = z2;
                return;
            }
            MultiAnchorPkSelectDialog.this.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> f;
        MultiAnchorLinkInfoSelectPkView multiAnchorLinkInfoSelectPkView;
        super.onCreate(savedInstanceState);
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        if (bVar != null) {
            bVar.a((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this.d, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar2 = this.a;
        if (bVar2 != null && (f = bVar2.f()) != null && (multiAnchorLinkInfoSelectPkView = (MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite")) != null) {
            multiAnchorLinkInfoSelectPkView.update(f, this.g);
        }
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        a((List<String>) null);
        MultiAnchorLinkInfoSelectPkView multiAnchorLinkInfoSelectPkView2 = (MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite");
        if (multiAnchorLinkInfoSelectPkView2 != null) {
            multiAnchorLinkInfoSelectPkView2.setOnSelectedAnchorChangedListener((MultiAnchorLinkInfoSelectPkView.a) ZeusTransformUtils.preCheckCast(new c(), MultiAnchorLinkInfoSelectPkView.a.class, "com.byted.broadcast.lite"));
        }
        Button button = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
        if (button != null) {
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        MultiAnchorLinkInfoSelectPkView multiAnchorLinkInfoSelectPkView3 = (MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite");
        if (multiAnchorLinkInfoSelectPkView3 != null) {
            multiAnchorLinkInfoSelectPkView3.c();
        }
    }

    /* compiled from: MultiAnchorPkSelectDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiAnchorPkSelectDialog.this.dismiss();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorPkSelectDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            new MultiAnchorPkStartDialog(context, MultiAnchorPkSelectDialog.this.getG()).show();
        }
    }

    /* compiled from: MultiAnchorPkSelectDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkSelectDialog$onCreate$3", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorLinkInfoSelectPkView$OnSelectedAnchorChangedListener;", "onSelectedAnchorChanged", "", "anchorsUserId", "", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements MultiAnchorLinkInfoSelectPkView.a {
        c() {
        }

        @Override // com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorLinkInfoSelectPkView.a
        public void a(List<String> list) {
            List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            MultiAnchorPkSelectDialog.this.a(list2);
            if ((list2 != null ? list2.size() : 0) < 2) {
                ((Button) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_gray_btn_user, "drawable", "ttlive_bg_live_gray_btn_user"));
            } else {
                ((Button) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_pk_cancel, "drawable", "ttlive_bg_pk_cancel"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorPkSelectDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.pk.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        /* JADX WARN: Type inference failed for: r11v11, types: [android.app.Dialog, com.bytedance.android.live.liveinteract.multianchor.pk.d] */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!MultiAnchorPkSelectDialog.this.f) {
                if (MultiAnchorPkSelectDialog.this.e) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_start_pk_failed_for_applying, "string", "ttlive_interact_anchor_start_pk_failed_for_applying"));
                    return;
                }
                if (((MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite")).getSelectedAnchorsId().size() < 2) {
                    return;
                }
                ?? r11 = MultiAnchorPkSelectDialog.this;
                MultiAnchorPkSelectDialog.a((MultiAnchorPkSelectDialog) r11, ((MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(r11.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite")).getSelectedAnchorsId());
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = ((MultiAnchorLinkInfoSelectPkView) ZeusTransformUtils.preCheckCast(MultiAnchorPkSelectDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_view, "id", "anchor_view")), MultiAnchorLinkInfoSelectPkView.class, "com.byted.broadcast.lite")).getSelectedAnchorsId().iterator();
                while (it.hasNext()) {
                    sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                    sb.append(",");
                }
                String sb2 = sb.toString();
                l.b(sb2, "stringBuilder.toString()");
                MultiAnchorPkApi multiAnchorPkApi = (MultiAnchorPkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(MultiAnchorPkApi.class), MultiAnchorPkApi.class, "com.byted.broadcast.lite");
                long j = com.bytedance.android.live.linkpk.c.h().c;
                String obj = sb2.subSequence(0, sb2.length() - 1).toString();
                l.b(com.bytedance.android.livesdk.ao.b.bj, "LivePluginProperties.LIVE_INTERACT_PK_DURATION");
                MultiAnchorPkSelectDialog.this.b.add(multiAnchorPkApi.battleOpen(j, obj, ((Number) ZeusTransformUtils.preCheckCast(r11.getValue(), Number.class, "com.byted.broadcast.lite")).intValue()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Void>>() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.d.d.1
                    public /* synthetic */ void accept(Object obj2) {
                        a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                        MultiAnchorPkSelectDialog.this.dismiss();
                    }
                }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.d.d.2
                    public /* synthetic */ void accept(Object obj2) {
                        a((Throwable) ZeusTransformUtils.preCheckCast(obj2, Throwable.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(Throwable th) {
                        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorPkSelectDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
                        MultiAnchorPkSelectDialog.this.dismiss();
                    }
                }, Consumer.class, "com.byted.broadcast.lite")));
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_start_pk_failed_for_inviting, "string", "ttlive_interact_anchor_start_pk_failed_for_inviting"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(List<String> list) {
        int i;
        String str;
        boolean b2 = b((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        Button button = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
        if (button != null) {
            button.setEnabled(b2);
        }
        Button button2 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.start_pk, "id", "start_pk")), Button.class, "com.byted.broadcast.lite");
        if (button2 != null) {
            if (b2) {
                i = R.drawable.ttlive_bg_pk_cancel;
                str = "ttlive_bg_pk_cancel";
            } else {
                i = R.drawable.ttlive_bg_pk_disable;
                str = "ttlive_bg_pk_disable";
            }
            button2.setBackgroundResource(ZeusTransformUtils.mapRes(i, "drawable", str));
        }
    }

    public final boolean b(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return (list2 != null ? list2.size() : 0) >= 2;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.dispose();
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        if (bVar != null) {
            bVar.b((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this.d, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c(List<String> list) {
        List f;
        List f2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_anchor_cnt", String.valueOf(list2 != null ? list2.size() : 0));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar = this.a;
        map.put("connection_anchor_cnt", String.valueOf((bVar == null || (f2 = bVar.f()) == null) ? 0 : f2.size()));
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Integer num = null;
        Integer valueOf = list2 != null ? Integer.valueOf(list2.size()) : null;
        com.bytedance.android.live.liveinteract.multianchor.f.b bVar2 = this.a;
        if (bVar2 != null && (f = bVar2.f()) != null) {
            num = Integer.valueOf(f.size());
        }
        map2.put("guest_in", l.a(valueOf, num) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        com.bytedance.android.livesdk.u.h.a().a("livesdk_start_pk_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_multi_anchor_select_pk, "layout", "ttlive_multi_anchor_select_pk");
    }
}
