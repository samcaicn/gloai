package com.bytedance.ies.xelement;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: RecyclerItemStatusHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0003\u0016\u0017\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper;", "", "()V", "globalScrolledListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "lastEnd", "", "lastStart", "recyclerScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "scrollsStatusListener", "Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper$OnScrollStatusListener;", "addGlobalScrolledListener", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "clearGlobalScrolledListener", "dealScrollEvent", "firstVisible", "lastVisible", "setOnScrollStatusListener", "setRecyclerScrollListener", "Companion", "InnerOnScrollChangedListener", "OnScrollStatusListener", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RecyclerItemStatusHelper {
    public static final a a = new a(null);
    private int c;
    private ViewTreeObserver.OnScrollChangedListener d;
    private c e;
    private int b = -1;
    private final RecyclerView.OnScrollListener f = (RecyclerView.OnScrollListener) ZeusTransformUtils.preCheckCast(new d(), RecyclerView.OnScrollListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    /* compiled from: RecyclerItemStatusHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper$OnScrollStatusListener;", "", "onSelectEnterPosition", "", "position", "", "onSelectExitPosition", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a(int i);

        void b(int i);
    }

    /* compiled from: RecyclerItemStatusHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/ies/xelement/RecyclerItemStatusHelper$recyclerScrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrolled", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "", "dy", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends RecyclerView.OnScrollListener {
        d() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            LinearLayoutManager linearLayoutManager;
            l.d(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, dx, dy);
            if (RecyclerItemStatusHelper.a.a((View) ZeusTransformUtils.preCheckCast(recyclerView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(recyclerView.getLayoutManager(), LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition - findFirstVisibleItemPosition < 0) {
                    return;
                }
                RecyclerItemStatusHelper.this.a(findFirstVisibleItemPosition, findLastVisibleItemPosition);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        if (i2 - i >= 0) {
            int i3 = this.b;
            if (i3 == -1) {
                this.b = i;
                this.c = i2;
                int i4 = i2 + 1;
                while (i < i4) {
                    c cVar = this.e;
                    if (cVar != null) {
                        cVar.a(i);
                    }
                    i++;
                }
                return;
            }
            if (i != i3) {
                if (i > i3) {
                    while (i3 < i) {
                        c cVar2 = this.e;
                        if (cVar2 != null) {
                            cVar2.b(i3);
                        }
                        i3++;
                    }
                } else {
                    for (int i5 = i; i5 < i3; i5++) {
                        c cVar3 = this.e;
                        if (cVar3 != null) {
                            cVar3.a(i5);
                        }
                    }
                }
                this.b = i;
            }
            int i6 = this.c;
            if (i2 != i6) {
                if (i2 > i6) {
                    while (i6 < i2) {
                        c cVar4 = this.e;
                        if (cVar4 != null) {
                            cVar4.a(i6 + 1);
                        }
                        i6++;
                    }
                } else {
                    for (int i7 = i2; i7 < i6; i7++) {
                        c cVar5 = this.e;
                        if (cVar5 != null) {
                            cVar5.b(i7 + 1);
                        }
                    }
                }
                this.c = i2;
            }
        }
    }

    public final void a(RecyclerView recyclerView) {
        l.d(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(this.f);
    }

    public final void b(RecyclerView recyclerView) {
        l.d(recyclerView, "recyclerView");
        this.d = (ViewTreeObserver.OnScrollChangedListener) ZeusTransformUtils.preCheckCast(new b(recyclerView, this), ViewTreeObserver.OnScrollChangedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ViewTreeObserver viewTreeObserver = recyclerView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnScrollChangedListener(this.d);
        }
    }

    public final void c(RecyclerView recyclerView) {
        l.d(recyclerView, "recyclerView");
        ViewTreeObserver viewTreeObserver = recyclerView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnScrollChangedListener(this.d);
        }
        this.d = (ViewTreeObserver.OnScrollChangedListener) ZeusTransformUtils.preCheckCast((Object) null, ViewTreeObserver.OnScrollChangedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: RecyclerItemStatusHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper$InnerOnScrollChangedListener;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "helper", "Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper;", "(Landroid/support/v7/widget/RecyclerView;Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper;)V", "getHelper", "()Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper;", "getRecyclerView", "()Landroid/support/v7/widget/RecyclerView;", "onScrollChanged", "", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class b implements ViewTreeObserver.OnScrollChangedListener {
        private final RecyclerView a;
        private final RecyclerItemStatusHelper b;

        public b(RecyclerView recyclerView, RecyclerItemStatusHelper recyclerItemStatusHelper) {
            l.d(recyclerView, "recyclerView");
            l.d(recyclerItemStatusHelper, "helper");
            this.a = recyclerView;
            this.b = recyclerItemStatusHelper;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (RecyclerItemStatusHelper.a.a((View) ZeusTransformUtils.preCheckCast(this.a, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
                if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                    layoutManager = null;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (linearLayoutManager != null) {
                    int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    if (findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition - findFirstVisibleItemPosition < 0) {
                        return;
                    }
                    this.b.a(findFirstVisibleItemPosition, findLastVisibleItemPosition);
                }
            }
        }
    }

    /* compiled from: RecyclerItemStatusHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0003¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xelement/RecyclerItemStatusHelper$Companion;", "", "()V", "computeInsideScreen", "", "view", "Landroid/view/View;", "x-element-scroll_newelement"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xelement.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final boolean a(View view) {
            if (view == null || view.getVisibility() != 0) {
                return false;
            }
            return view.getGlobalVisibleRect(new Rect());
        }
    }
}
