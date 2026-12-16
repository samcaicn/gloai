package com.bytedance.android.livesdk.widget.recyclerview;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PagerSnapHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o extends t {
    private n b;
    private n c;

    @Override // com.bytedance.android.livesdk.widget.recyclerview.t
    public int[] a(LiveOuterRecyclerView.g gVar, View view) {
        int[] iArr = new int[2];
        if (gVar.a()) {
            iArr[0] = a(gVar, view, e(gVar));
        } else {
            iArr[0] = 0;
        }
        if (gVar.g()) {
            iArr[1] = a(gVar, view, d(gVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.t
    public View a(LiveOuterRecyclerView.g gVar) {
        if (gVar.g()) {
            return a(gVar, d(gVar));
        }
        if (gVar.a()) {
            return a(gVar, e(gVar));
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.t
    public int a(LiveOuterRecyclerView.g gVar, int i, int i2) {
        int d;
        PointF d2;
        int F = gVar.F();
        if (F == 0) {
            return -1;
        }
        View view = null;
        if (gVar.g()) {
            view = b(gVar, d(gVar));
        } else if (gVar.a()) {
            view = b(gVar, e(gVar));
        }
        if (view == null || (d = gVar.d(view)) == -1) {
            return -1;
        }
        boolean z = false;
        boolean z2 = !gVar.a() ? i2 <= 0 : i <= 0;
        if (ZeusTransformUtils.instanceOf(gVar, LiveOuterRecyclerView.r.b.class) && (d2 = ((LiveOuterRecyclerView.r.b) ZeusTransformUtils.preCheckCast(gVar, LiveOuterRecyclerView.r.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(F - 1)) != null && (d2.x < 0.0f || d2.y < 0.0f)) {
            z = true;
        }
        return z ? z2 ? d - 1 : d : z2 ? d + 1 : d;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.t
    public k b(LiveOuterRecyclerView.g gVar) {
        if (ZeusTransformUtils.instanceOf(gVar, LiveOuterRecyclerView.r.b.class)) {
            return new k(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.android.livesdk.widget.recyclerview.o.1
                final /* synthetic */ o a;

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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.o.AnonymousClass1.<init>(com.bytedance.android.livesdk.widget.recyclerview.o, android.content.Context):void");
                }

                @Override // com.bytedance.android.livesdk.widget.recyclerview.k, com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
                public void a(View view, LiveOuterRecyclerView.s sVar, LiveOuterRecyclerView.r.a aVar) {
                    o oVar = this.a;
                    int[] a = oVar.a(oVar.a.getLayoutManager(), view);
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

                @Override // com.bytedance.android.livesdk.widget.recyclerview.k
                public int c(int i) {
                    return Math.min(100, super.c(i));
                }
            };
        }
        return null;
    }

    private int a(LiveOuterRecyclerView.g gVar, View view, n nVar) {
        int e;
        int a = nVar.a(view) + (nVar.e(view) / 2);
        if (gVar.r()) {
            e = nVar.c() + (nVar.f() / 2);
        } else {
            e = nVar.e() / 2;
        }
        return a - e;
    }

    private View a(LiveOuterRecyclerView.g gVar, n nVar) {
        int e;
        int v = gVar.v();
        View view = null;
        if (v == 0) {
            return null;
        }
        if (gVar.r()) {
            e = nVar.c() + (nVar.f() / 2);
        } else {
            e = nVar.e() / 2;
        }
        int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        for (int i2 = 0; i2 < v; i2++) {
            View i3 = gVar.i(i2);
            int abs = Math.abs((nVar.a(i3) + (nVar.e(i3) / 2)) - e);
            if (abs < i) {
                view = i3;
                i = abs;
            }
        }
        return view;
    }

    private View b(LiveOuterRecyclerView.g gVar, n nVar) {
        int v = gVar.v();
        View view = null;
        if (v == 0) {
            return null;
        }
        int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        for (int i2 = 0; i2 < v; i2++) {
            View i3 = gVar.i(i2);
            int a = nVar.a(i3);
            if (a < i) {
                view = i3;
                i = a;
            }
        }
        return view;
    }

    private n d(LiveOuterRecyclerView.g gVar) {
        n nVar = this.b;
        if (nVar == null || nVar.a != gVar) {
            this.b = n.b(gVar);
        }
        return this.b;
    }

    private n e(LiveOuterRecyclerView.g gVar) {
        n nVar = this.c;
        if (nVar == null || nVar.a != gVar) {
            this.c = n.a(gVar);
        }
        return this.c;
    }
}
