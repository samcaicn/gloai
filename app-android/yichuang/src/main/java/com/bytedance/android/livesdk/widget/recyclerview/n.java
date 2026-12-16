package com.bytedance.android.livesdk.widget.recyclerview;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OrientationHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class n {
    protected final LiveOuterRecyclerView.g a;
    final Rect b;
    private int c;

    public abstract int a(View view);

    public abstract void a(int i);

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    public abstract int d();

    public abstract int d(View view);

    public abstract int e();

    public abstract int e(View view);

    public abstract int f();

    public abstract int f(View view);

    public abstract int g();

    public abstract int h();

    public abstract int i();

    private n(LiveOuterRecyclerView.g gVar) {
        this.c = Integer.MIN_VALUE;
        this.b = new Rect();
        this.a = gVar;
    }

    public void a() {
        this.c = f();
    }

    public int b() {
        if (Integer.MIN_VALUE == this.c) {
            return 0;
        }
        return f() - this.c;
    }

    public static n a(LiveOuterRecyclerView.g gVar, int i) {
        if (i == 0) {
            return a(gVar);
        }
        if (i == 1) {
            return b(gVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static n a(LiveOuterRecyclerView.g gVar) {
        return new n(gVar) { // from class: com.bytedance.android.livesdk.widget.recyclerview.n.1
            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int d() {
                return this.a.y() - this.a.C();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int e() {
                return this.a.y();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public void a(int i) {
                this.a.j(i);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int c() {
                return this.a.A();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int e(View view) {
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return this.a.f(view) + hVar.leftMargin + hVar.rightMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int f(View view) {
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return this.a.g(view) + hVar.topMargin + hVar.bottomMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int b(View view) {
                return this.a.j(view) + ((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).rightMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int a(View view) {
                return this.a.h(view) - ((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).leftMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int c(View view) {
                this.a.a(view, true, this.b);
                return this.b.right;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int d(View view) {
                this.a.a(view, true, this.b);
                return this.b.left;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int f() {
                return (this.a.y() - this.a.A()) - this.a.C();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int g() {
                return this.a.C();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int h() {
                return this.a.w();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int i() {
                return this.a.x();
            }
        };
    }

    public static n b(LiveOuterRecyclerView.g gVar) {
        return new n(gVar) { // from class: com.bytedance.android.livesdk.widget.recyclerview.n.2
            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int d() {
                return this.a.z() - this.a.D();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int e() {
                return this.a.z();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public void a(int i) {
                this.a.k(i);
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int c() {
                return this.a.B();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int e(View view) {
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return this.a.g(view) + hVar.topMargin + hVar.bottomMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int f(View view) {
                LiveOuterRecyclerView.h hVar = (LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return this.a.f(view) + hVar.leftMargin + hVar.rightMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int b(View view) {
                return this.a.k(view) + ((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).bottomMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int a(View view) {
                return this.a.i(view) - ((LiveOuterRecyclerView.h) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), LiveOuterRecyclerView.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).topMargin;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int c(View view) {
                this.a.a(view, true, this.b);
                return this.b.bottom;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int d(View view) {
                this.a.a(view, true, this.b);
                return this.b.top;
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int f() {
                return (this.a.z() - this.a.B()) - this.a.D();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int g() {
                return this.a.D();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int h() {
                return this.a.x();
            }

            @Override // com.bytedance.android.livesdk.widget.recyclerview.n
            public int i() {
                return this.a.w();
            }
        };
    }
}
