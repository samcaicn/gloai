package com.lynx.tasm.behavior.ui.list;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ListStickyManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends RecyclerView.OnScrollListener implements View.OnAttachStateChangeListener {
    private UIList a;
    private a b;
    private int d = 0;
    private int c = -1;
    private int e = -1;
    private b f = new b();
    private b g = new b();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(UIList uIList) {
        this.a = uIList;
        this.b = new a(this, (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(uIList.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        uIList.b().addOnScrollListener(this);
        uIList.b().addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (this.b.indexOfChild(view) >= 0) {
            return;
        }
        this.b.a(view);
    }

    public void onScrolled(final RecyclerView recyclerView, int i, int i2) {
        if (i2 == 0) {
            recyclerView.post(new Runnable() { // from class: com.lynx.tasm.behavior.ui.list.g.1
                @Override // java.lang.Runnable
                public void run() {
                    g.this.a(recyclerView, 0);
                }
            });
        } else {
            a(recyclerView, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        this.d = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(RecyclerView recyclerView, int i) {
        if (i > 0) {
            a(this.g, false);
        } else if (i < 0) {
            a(this.f, true);
        }
        a(recyclerView);
        a(this.f, this.c, true);
        a(this.g, this.e, false);
        d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.f.b != -1) {
            b(this.f);
        }
        if (this.g.b != -1) {
            b(this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewGroup b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.lynx.tasm.behavior.a.a a(int i, int i2) {
        if (this.f.a != null) {
            Rect rect = new Rect();
            ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.f.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHitRect(rect);
            if (rect.contains(i, i2)) {
                return this.f.a.hitTest(i - ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.f.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft(), i2 - ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.f.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop());
            }
        }
        if (this.g.a == null) {
            return null;
        }
        Rect rect2 = new Rect();
        ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.g.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHitRect(rect2);
        if (rect2.contains(i, i2)) {
            return this.g.a.hitTest(i - ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.g.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLeft(), i2 - ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.g.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        a(this.g);
        a(this.f);
    }

    private void a(b bVar) {
        if (bVar.b != -1) {
            if (!this.a.c().a) {
                this.a.a(bVar.a, bVar.b, this.a.c().b());
            } else {
                this.a.b(bVar.b, this.a.c().b());
            }
        }
    }

    private static ViewGroup a(View view) {
        ViewParent parent = view.getParent();
        if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(view);
        }
        return (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private void a(RecyclerView recyclerView) {
        int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < recyclerView.getChildCount(); i3++) {
            View childAt = recyclerView.getChildAt(i3);
            if (childAt.getTop() <= this.d && childAt.getBottom() > this.d) {
                i = ((h) ZeusTransformUtils.preCheckCast(recyclerView.getChildViewHolder(childAt), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAdapterPosition();
            }
            if (childAt.getTop() < recyclerView.getHeight() - this.d && childAt.getBottom() >= recyclerView.getHeight() - this.d) {
                i2 = ((h) ZeusTransformUtils.preCheckCast(recyclerView.getChildViewHolder(childAt), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAdapterPosition();
            }
        }
        int d = this.a.c().d(i);
        int e = this.a.c().e(i2);
        if (this.a.c().b(d)) {
            if (this.c != d) {
                this.c = d;
                if (UIList.f) {
                    LLog.c("UIList", String.format("new sticky-top position %d", Integer.valueOf(this.c)));
                }
            }
        } else {
            this.c = -1;
        }
        if (this.a.c().c(e)) {
            if (this.e != e) {
                this.e = e;
                if (UIList.f) {
                    LLog.c("UIList", String.format("new sticky-bottom position %d", Integer.valueOf(this.e)));
                }
            }
        } else {
            this.e = -1;
        }
        if (this.f.b != -1 && this.c != -1 && this.f.b != this.c) {
            b(this.f);
        }
        if (this.g.b == -1 || this.e == -1 || this.g.b == this.e) {
            return;
        }
        b(this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    private void a(b bVar, int i, boolean z) {
        UIComponent b2;
        if (i == -1 || i == bVar.b) {
            return;
        }
        RecyclerView b3 = this.a.b();
        h hVar = (h) ZeusTransformUtils.preCheckCast(b3.findViewHolderForAdapterPosition(i), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z2 = true;
        if (hVar == null) {
            hVar = (h) ZeusTransformUtils.preCheckCast(b3.getAdapter().createViewHolder(b3, b3.getAdapter().getItemViewType(i)), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (this.a.c().a) {
                this.a.c().b(hVar, i);
            } else {
                this.a.c().bindViewHolder(hVar, i);
            }
        } else {
            boolean z3 = z && hVar.a.getTop() < this.d;
            boolean z4 = !z && hVar.a.getBottom() > this.b.getHeight() - this.d;
            if (!z3 && !z4) {
                z2 = false;
            }
        }
        if (!z2 || (b2 = hVar.b()) == null) {
            return;
        }
        hVar.a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, z ? 48 : 80);
        layoutParams.topMargin = z ? this.d : 0;
        layoutParams.bottomMargin = z ? 0 : this.d;
        this.b.addView((View) b2.getView(), layoutParams);
        bVar.a = b2;
        bVar.b = i;
        if (UIList.f) {
            LLog.c("UIList", "finish moveSticky " + i);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.View] */
    private void a(b bVar, boolean z) {
        h hVar;
        if (bVar.b == -1 || (hVar = (h) ZeusTransformUtils.preCheckCast(this.a.b().findViewHolderForAdapterPosition(bVar.b), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        int top = hVar.a.getTop();
        ?? view = bVar.a.getView();
        if ((z && top > view.getTop()) || (!z && top < view.getTop())) {
            if (UIList.f) {
                LLog.c("UIList", "restoreToHolderIfNeed stickyItem position" + bVar.b);
            }
            a((View) bVar.a.getView());
            if (hVar.b() != null) {
                if (this.a.c().a) {
                    this.a.b(hVar.b());
                }
                hVar.a();
            }
            hVar.a(bVar.a);
            bVar.b = -1;
            bVar.a = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    private void b(b bVar) {
        if (UIList.f) {
            LLog.b("UIList", "cleanOldStickyItem position " + bVar.b);
        }
        a((View) bVar.a.getView());
        if (this.a.c().a) {
            this.a.b(bVar.a);
        } else {
            this.a.a(bVar.a);
        }
        bVar.b = -1;
        bVar.a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        int d;
        int e;
        if (this.f.b != -1 && (e = this.a.c().e(this.f.b + 1)) != -1) {
            h hVar = (h) ZeusTransformUtils.preCheckCast(this.a.b().findViewHolderForAdapterPosition(e), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int min = hVar != null ? Math.min(0, hVar.itemView.getTop() - ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.f.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBottom()) : 0;
            ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.f.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTranslationY(min);
            if (((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.f.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBottom() + min < 0) {
                b(this.f);
            }
        }
        if (this.g.b == -1 || (d = this.a.c().d(this.g.b - 1)) == -1) {
            return;
        }
        RecyclerView b2 = this.a.b();
        h hVar2 = (h) ZeusTransformUtils.preCheckCast(b2.findViewHolderForAdapterPosition(d), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int max = hVar2 != null ? Math.max(0, hVar2.itemView.getBottom() - ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.g.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop()) : 0;
        ((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.g.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTranslationY(max);
        if (((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(this.g.a.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTop() + max > b2.getHeight()) {
            b(this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListStickyManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends FrameLayout {
        final /* synthetic */ g a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.lynx.tasm.behavior.ui.list.g r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r2.a = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.g.a.<init>(com.lynx.tasm.behavior.ui.list.g, android.content.Context):void");
        }

        void a(View view) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view.getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int indexOfChild = viewGroup.indexOfChild(view);
            viewGroup.removeViewAt(indexOfChild);
            addView(view, new FrameLayout.LayoutParams(-1, -1));
            viewGroup.addView(this, indexOfChild);
        }

        @Override // android.view.ViewGroup
        public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
            if (ZeusTransformUtils.instanceOf(view, com.lynx.tasm.behavior.ui.view.b.class)) {
                view.measure(view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                super.measureChildWithMargins(view, i, i2, i3, i4);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            this.a.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListStickyManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private UIComponent a = null;
        private int b = -1;
    }
}
