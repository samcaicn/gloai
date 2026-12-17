package com.bytedance.android.livesdk.widget.recyclerview;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ViewTypeAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003:\u0005\u0013\u0014\u0015\u0016\u0017B\u0005¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\nJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nJ\u001d\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH&¢\u0006\u0002\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter;", "VTH", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "onBindViewTypeHolder", "(Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;I)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onCreateViewTypeHolder", "(Landroid/view/ViewGroup;I)Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "DataViewTypeHolder", "SimpleTypeViewTypeHolder", "SimpleViewTypeHolder", "ViewTypeHolder", "ViewTypeViewHolder", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ViewTypeAdapter<VTH extends b> extends LiveOuterRecyclerView.a<c<VTH>> {
    public abstract VTH a(ViewGroup viewGroup, int i);

    public abstract void a(VTH vth, int i);

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a
    public /* synthetic */ void a(LiveOuterRecyclerView.ViewTypeAdapter vVar, int i) {
        a((c) ZeusTransformUtils.preCheckCast(vVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.a
    public /* synthetic */ LiveOuterRecyclerView.ViewTypeAdapter b(ViewGroup viewGroup, int i) {
        return (LiveOuterRecyclerView.ViewTypeAdapter) ZeusTransformUtils.preCheckCast(d(viewGroup, i), LiveOuterRecyclerView.ViewTypeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final c<VTH> d(ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.l.d(viewGroup, "parent");
        return new c<>(a(viewGroup, i));
    }

    public final void a(c<VTH> cVar, int i) {
        kotlin.jvm.internal.l.d(cVar, "holder");
        a((ViewTypeAdapter<VTH>) cVar.A(), i);
    }

    /* compiled from: ViewTypeAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0004\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeViewHolder;", "VTH", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;", "viewTypeHolder", "(Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;)V", "getViewTypeHolder", "()Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<VTH extends b> extends LiveOuterRecyclerView.ViewTypeAdapter {
        private final VTH q;

        public final VTH A() {
            return this.q;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(VTH vth) {
            super(vth.getA());
            kotlin.jvm.internal.l.d(vth, "viewTypeHolder");
            this.q = vth;
            vth.a((LiveOuterRecyclerView.ViewTypeAdapter) ZeusTransformUtils.preCheckCast(this, LiveOuterRecyclerView.ViewTypeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: ViewTypeAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "", "()V", "realViewHolder", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;", "getRealViewHolder", "()Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;", "setRealViewHolder", "(Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;)V", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class b {
        public LiveOuterRecyclerView.ViewTypeAdapter b;

        /* renamed from: a */
        public abstract View getA();

        public final void a(LiveOuterRecyclerView.ViewTypeAdapter vVar) {
            kotlin.jvm.internal.l.d(vVar, "<set-?>");
            this.b = vVar;
        }
    }

    /* compiled from: ViewTypeAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\tB\r\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$SimpleViewTypeHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/ViewTypeAdapter$ViewTypeHolder;", "context", "Landroid/content/Context;", "layoutId", "", "(Landroid/content/Context;I)V", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;I)V", "rootView", "Landroid/view/View;", "(Landroid/view/View;)V", "getRootView", "()Landroid/view/View;", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends b {
        private final View a;

        public a(View view) {
            kotlin.jvm.internal.l.d(view, "rootView");
            this.a = view;
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter.b
        /* renamed from: a, reason: from getter */
        public View getA() {
            return this.a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r3, int r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r3, r0)
                android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
                r0 = 0
                android.view.View r3 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r0, r1)
                java.lang.String r4 = "LayoutInflater.from(cont…).inflate(layoutId, null)"
                kotlin.jvm.internal.l.b(r3, r4)
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.ViewTypeAdapter.a.<init>(android.content.Context, int):void");
        }
    }
}
