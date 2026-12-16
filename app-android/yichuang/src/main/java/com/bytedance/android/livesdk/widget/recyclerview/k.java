package com.bytedance.android.livesdk.widget.recyclerview;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinearSmoothScroller.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k extends LiveOuterRecyclerView.r {
    private final float a;
    protected final LinearInterpolator b;
    protected final DecelerateInterpolator c;
    protected PointF d;
    protected int e;
    protected int f;

    private int b(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
    public void a() {
    }

    public k(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new LinearInterpolator();
        this.c = new DecelerateInterpolator();
        this.e = 0;
        this.f = 0;
        this.a = a(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics());
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
    public void a(View view, LiveOuterRecyclerView.s sVar, LiveOuterRecyclerView.r.a aVar) {
        int b = b(view, c());
        int a = a(view, d());
        int b2 = b((int) Math.sqrt((b * b) + (a * a)));
        if (b2 > 0) {
            aVar.update(-b, -a, b2, this.c);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
    public void a(int i, int i2, LiveOuterRecyclerView.s sVar, LiveOuterRecyclerView.r.a aVar) {
        if (j() == 0) {
            f();
            return;
        }
        this.e = b(this.e, i);
        int b = b(this.f, i2);
        this.f = b;
        if (this.e == 0 && b == 0) {
            a(aVar);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.r
    public void b() {
        this.f = 0;
        this.e = 0;
        this.d = null;
    }

    public float a(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int b(int i) {
        return (int) Math.ceil(c(i) / 0.3356d);
    }

    public int c(int i) {
        return (int) Math.ceil(Math.abs(i) * this.a);
    }

    public int c() {
        PointF pointF = this.d;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.d.x > 0.0f ? 1 : -1;
    }

    public int d() {
        PointF pointF = this.d;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.d.y > 0.0f ? 1 : -1;
    }

    public void a(LiveOuterRecyclerView.r.a aVar) {
        PointF a = a(i());
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            aVar.a(i());
            f();
            return;
        }
        a(a);
        this.d = a;
        this.e = (int) (a.x * 10000.0f);
        this.f = (int) (a.y * 10000.0f);
        aVar.update((int) (this.e * 1.2f), (int) (this.f * 1.2f), (int) (c(10000) * 1.2f), this.b);
    }

    public int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int a(View view, int i) {
        LiveOuterRecyclerView.g e = e();
        if (e == null || !e.g()) {
            return 0;
        }
        LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return a(e.i(view) - hVar.topMargin, e.k(view) + hVar.bottomMargin, e.B(), e.z() - e.D(), i);
    }

    public int b(View view, int i) {
        LiveOuterRecyclerView.g e = e();
        if (e == null || !e.a()) {
            return 0;
        }
        LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return a(e.h(view) - hVar.leftMargin, e.j(view) + hVar.rightMargin, e.A(), e.y() - e.C(), i);
    }
}
