package com.bytedance.android.livesdk.widget.recyclerview;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SnapHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class t extends LiveOuterRecyclerView.j {
    LiveOuterRecyclerView a;
    private Scroller b;
    private final LiveOuterRecyclerView.l c = new LiveOuterRecyclerView.l() { // from class: com.bytedance.android.livesdk.widget.recyclerview.t.1
        boolean a = false;

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.l
        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i) {
            super.a(liveOuterRecyclerView, i);
            if (i == 0 && this.a) {
                this.a = false;
                t.this.a();
            }
        }

        @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.l
        public void a(LiveOuterRecyclerView liveOuterRecyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.a = true;
        }
    };

    public abstract int a(LiveOuterRecyclerView.g gVar, int i, int i2);

    public abstract View a(LiveOuterRecyclerView.g gVar);

    public abstract int[] a(LiveOuterRecyclerView.g gVar, View view);

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.j
    public boolean a(int i, int i2) {
        LiveOuterRecyclerView.g layoutManager = this.a.getLayoutManager();
        if (layoutManager == null || this.a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && b(layoutManager, i, i2);
    }

    public void a(LiveOuterRecyclerView liveOuterRecyclerView) throws IllegalStateException {
        LiveOuterRecyclerView liveOuterRecyclerView2 = this.a;
        if (liveOuterRecyclerView2 == liveOuterRecyclerView) {
            return;
        }
        if (liveOuterRecyclerView2 != null) {
            c();
        }
        this.a = liveOuterRecyclerView;
        if (liveOuterRecyclerView != null) {
            b();
            this.b = new Scroller((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new DecelerateInterpolator());
            a();
        }
    }

    private void b() throws IllegalStateException {
        if (this.a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.a.a(this.c);
        this.a.setOnFlingListener(this);
    }

    private void c() {
        this.a.b(this.c);
        this.a.setOnFlingListener(null);
    }

    private boolean b(LiveOuterRecyclerView.g gVar, int i, int i2) {
        LiveOuterRecyclerView.r c;
        int a;
        if (!ZeusTransformUtils.instanceOf(gVar, LiveOuterRecyclerView.r.b.class) || (c = c(gVar)) == null || (a = a(gVar, i, i2)) == -1) {
            return false;
        }
        c.d(a);
        gVar.a(c);
        return true;
    }

    void a() {
        LiveOuterRecyclerView.g layoutManager;
        View a;
        LiveOuterRecyclerView liveOuterRecyclerView = this.a;
        if (liveOuterRecyclerView == null || (layoutManager = liveOuterRecyclerView.getLayoutManager()) == null || (a = a(layoutManager)) == null) {
            return;
        }
        int[] a2 = a(layoutManager, a);
        if (a2[0] == 0 && a2[1] == 0) {
            return;
        }
        this.a.a(a2[0], a2[1]);
    }

    public LiveOuterRecyclerView.r c(LiveOuterRecyclerView.g gVar) {
        return b(gVar);
    }

    @Deprecated
    public k b(LiveOuterRecyclerView.g gVar) {
        if (ZeusTransformUtils.instanceOf(gVar, LiveOuterRecyclerView.r.b.class)) {
            return new k(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.widget.recyclerview.t.2
                final /* synthetic */ t a;

                /* JADX WARN: Illegal instructions before constructor call */
                {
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.t.AnonymousClass2.<init>(com.bytedance.android.livesdk.widget.recyclerview.t, android.content.Context):void");
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.k, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
                public void a(View view, LiveOuterRecyclerView.s sVar, LiveOuterRecyclerView.r.a aVar) {
                    if (this.a.a == null) {
                        return;
                    }
                    t tVar = this.a;
                    int[] a = tVar.a(tVar.a.getLayoutManager(), view);
                    int i = a[0];
                    int i2 = a[1];
                    int b = b(Math.max(Math.abs(i), Math.abs(i2)));
                    if (b > 0) {
                        aVar.update(i, i2, b, this.c);
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.k
                public float a(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }
}
