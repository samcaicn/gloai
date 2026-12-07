package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper implements com.yunke.home.view.i {
    public static final com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$Companion Companion;
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public com.lansosdk.box.LSOLayerRender b;
    public final android.content.Context c;
    public final com.yunke.home.databinding.FragmentStudioLiveBinding d;
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel e;
    public java.util.List f;
    public final java.util.concurrent.atomic.AtomicBoolean g;
    public kotlinx.coroutines.u1 h;
    public com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe i;
    public int j;
    public final java.util.List k;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter l;
    public final java.util.Map m;
    public com.LanSongSDK.box.LSOCamLayer n;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog o;
    public boolean p;
    public final java.util.Map q;
    public final java.util.Map r;

    static StudioLayerUIHelper()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.Companion = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$Companion(0);
        return;
    }

    public StudioLayerUIHelper(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fragment");
        this.a = p3;
        int v0_4 = p3.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
        this.c = v0_4;
        this.d = ((com.yunke.home.databinding.FragmentStudioLiveBinding) p3.getVb());
        this.e = p3.a2();
        this.f = new java.util.ArrayList();
        this.g = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.k = new java.util.ArrayList();
        this.l = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter();
        this.m = new java.util.LinkedHashMap();
        this.q = new java.util.LinkedHashMap();
        this.r = new java.util.LinkedHashMap();
        return;
    }

    public static final synthetic void A(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.BaseComponentEditDialog p1)
    {
        p0.o = p1;
        return;
    }

    public static final synthetic void B(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, String p1, j4.a p2)
    {
        p0.y0(p1, p2);
        return;
    }

    public static final void C0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, int p2, j4.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$onInited");
        p1.B0(p2, p3);
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.home.ui.liveStream.quicklive.studio.view.a p1)
    {
        p0.A0(p1);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        p0.F0();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        p0.I0();
        return;
    }

    public static final void H0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.G0();
        return;
    }

    public static synthetic void J(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.I(p1, p2);
        return;
    }

    public static final void M(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "this$0");
        int v0_2 = p14.d.btnBack;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "btnBack");
        String v1_2 = p14.d.layoutLayerList;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "layoutLayerList");
        int v2_4 = p14.d.layoutToolsLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "layoutToolsLeft");
        Integer v3_3 = p14.d.layoutToolsLeft2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "layoutToolsLeft2");
        androidx.appcompat.widget.LinearLayoutCompat v4_2 = p14.d.layoutToolsRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "layoutToolsRight");
        androidx.appcompat.widget.LinearLayoutCompat v5_2 = p14.d.layoutToolsRight2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "layoutToolsRight2");
        android.widget.TextView v6_2 = p14.d.btnSave;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "btnSave");
        android.widget.TextView v7_2 = p14.d.layoutSafeAreaLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "layoutSafeAreaLeft");
        android.widget.TextView v8_2 = p14.d.layoutSafeAreaRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "layoutSafeAreaRight");
        androidx.appcompat.widget.LinearLayoutCompat v9_2 = p14.d.layoutToolsLeft3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "layoutToolsLeft3");
        androidx.appcompat.widget.LinearLayoutCompat v10_2 = p14.d.layoutToolsShowSafeArea;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "layoutToolsShowSafeArea");
        androidx.appcompat.widget.LinearLayoutCompat v11_2 = p14.d.layoutToolsMic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "layoutToolsMic");
        android.view.View[] v12_2 = new android.view.View[12];
        v12_2[0] = v0_2;
        v12_2[1] = v1_2;
        v12_2[2] = v2_4;
        v12_2[3] = v3_3;
        v12_2[4] = v4_2;
        v12_2[5] = v5_2;
        v12_2[6] = v6_2;
        v12_2[7] = v7_2;
        v12_2[8] = v8_2;
        v12_2[9] = v9_2;
        v12_2[10] = v10_2;
        v12_2[11] = v11_2;
        int v0_15 = kotlin.collections.o.m(v12_2).iterator();
        while (v0_15.hasNext()) {
            int v2_3;
            String v1_6 = ((android.view.View) v0_15.next());
            int v2_2 = ((Integer) p14.r.get(Integer.valueOf(v1_6.getId())));
            if (v2_2 == 0) {
                v2_3 = 0;
            } else {
                v2_3 = v2_2.intValue();
            }
            v1_6.setVisibility(v2_3);
        }
        p14.r.clear();
        p14.d.tvToolsClearScreen.setText("清屏");
        p14.d.ivToolsClearScreen.setImageResource(com.yunke.home.R$drawable.icon_tools_clear_screen);
        return;
    }

    public static final void Q(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "this$0");
        int v0_2 = p14.d.btnBack;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "btnBack");
        String v1_6 = p14.d.layoutLayerList;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "layoutLayerList");
        android.view.View v2_1 = p14.d.layoutToolsLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "layoutToolsLeft");
        java.util.Map v3_2 = p14.d.layoutToolsLeft2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "layoutToolsLeft2");
        Integer v4_2 = p14.d.layoutToolsRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "layoutToolsRight");
        Integer v5_4 = p14.d.layoutToolsRight2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "layoutToolsRight2");
        android.widget.TextView v6_2 = p14.d.btnSave;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "btnSave");
        android.widget.TextView v7_2 = p14.d.layoutSafeAreaLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "layoutSafeAreaLeft");
        android.widget.TextView v8_2 = p14.d.layoutSafeAreaRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "layoutSafeAreaRight");
        androidx.appcompat.widget.LinearLayoutCompat v9_2 = p14.d.layoutToolsLeft3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "layoutToolsLeft3");
        androidx.appcompat.widget.LinearLayoutCompat v10_2 = p14.d.layoutToolsShowSafeArea;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "layoutToolsShowSafeArea");
        androidx.appcompat.widget.LinearLayoutCompat v11_2 = p14.d.layoutToolsMic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "layoutToolsMic");
        android.view.View[] v12_2 = new android.view.View[12];
        v12_2[0] = v0_2;
        v12_2[1] = v1_6;
        v12_2[2] = v2_1;
        v12_2[3] = v3_2;
        v12_2[4] = v4_2;
        v12_2[5] = v5_4;
        v12_2[6] = v6_2;
        v12_2[7] = v7_2;
        v12_2[8] = v8_2;
        v12_2[9] = v9_2;
        v12_2[10] = v10_2;
        v12_2[11] = v11_2;
        String v1_11 = kotlin.collections.o.m(v12_2).iterator();
        while (v1_11.hasNext()) {
            android.view.View v2_5 = ((android.view.View) v1_11.next());
            p14.r.put(Integer.valueOf(v2_5.getId()), Integer.valueOf(v2_5.getVisibility()));
            v2_5.setVisibility(4);
        }
        p14.d.tvToolsClearScreen.setText("取消");
        p14.d.ivToolsClearScreen.setImageResource(com.yunke.home.R$drawable.icon_tools_cancel_clear_screen);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, int p1, j4.a p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.C0(p0, p1, p2);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.BaseComponent p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.g0(p0, p1, p2);
        return;
    }

    public static synthetic void d(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.H0(p0);
        return;
    }

    public static synthetic void e(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, boolean p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.n0(p0, p1);
        return;
    }

    public static synthetic void e0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.ComponentType p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.d0(p1, p2);
        return;
    }

    public static synthetic void f(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.M(p0);
        return;
    }

    public static synthetic void g(j4.a p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.z0(p0);
        return;
    }

    public static final void g0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p4, com.yunke.api.studio.model.BaseComponent p5, com.LanSongSDK.box.LSOCamLayer p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$newComponent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$layer");
        p4.m.put(p5.getId(), p6);
        if (p4.p) {
            p5.setVisible(0);
            p4.e.R(p5);
            java.util.Iterator v0_3 = p4.k.iterator();
            do {
                Object v2_0 = 0;
                if (v0_3.hasNext()) {
                    Object v1_1 = v0_3.next();
                    String v3_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_1).c();
                    if (v3_2 != null) {
                        v2_0 = v3_2.getId();
                    }
                }
                Object v2_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_0);
                if (v2_2 != null) {
                    v2_2.o(0);
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, p5.getId()));
            v2_0 = v1_1;
        }
        p4.F0();
        p4.G0();
        return;
    }

    public static synthetic void h(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.Q(p0);
        return;
    }

    public static synthetic void i(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, java.util.List p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.t0(p0, p1);
        return;
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p2, com.yunke.api.studio.model.BaseComponent p3, com.LanSongSDK.box.LSOCamLayer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$layer");
        p2.m.put(p3.getId(), p4);
        p2.r0(p3, p4);
        p2.F0();
        return;
    }

    public static synthetic void j(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.BaseComponent p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.i0(p0, p1, p2);
        return;
    }

    public static final synthetic void k(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        p0.K();
        return;
    }

    public static final synthetic String l(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.LanSongSDK.box.LSOCamLayer p1)
    {
        return p0.U(p1);
    }

    public static final synthetic android.content.Context m(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.c;
    }

    public static final synthetic com.LanSongSDK.box.LSOCamLayer n(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.n;
    }

    public static final void n0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.m0(p2);
        return;
    }

    public static final synthetic int o(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter q(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.l;
    }

    public static final synthetic com.yunke.home.databinding.FragmentStudioLiveBinding r(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel s(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        return p0.e;
    }

    public static final synthetic void t(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        p0.b0();
        return;
    }

    public static final void t0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$components");
        p1.s0(p2);
        return;
    }

    public static final synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0)
    {
        p0.c0();
        return;
    }

    public static final synthetic void v(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.BaseComponent p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        p0.f0(p1, p2);
        return;
    }

    public static final synthetic void w(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.BaseComponent p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        p0.h0(p1, p2);
        return;
    }

    public static final synthetic void x(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, boolean p1)
    {
        p0.m0(p1);
        return;
    }

    public static final synthetic Object y(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.BaseComponent p1, kotlin.coroutines.c p2)
    {
        return p0.q0(p1, p2);
    }

    public static final synthetic Object z(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p0, com.yunke.api.studio.model.DigitalPersonComponent p1, kotlin.coroutines.c p2)
    {
        return p0.u0(p1, p2);
    }

    public static final void z0(j4.a p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$onConfirm");
        p1.invoke();
        return;
    }

    public final void A0(com.yunke.home.ui.liveStream.quicklive.studio.view.a p3)
    {
        if (p3 == 0) {
            com.android.lib.base.utils.l.a.d(this.c, "该组件暂不支持编辑");
            this.o = 0;
            return;
        } else {
            int v3_3 = p3.n();
            this.o = v3_3;
            if (v3_3 != 0) {
                v3_3.setEditDialogListener(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$h(this));
            }
            this.d.touchView.e();
            return;
        }
    }

    public final void B0(int p5, j4.a p6)
    {
        if ((this.a.isAdded()) && (p5 == this.j)) {
            com.lansosdk.box.LSOLayerDisplayView v0_13 = this.a;
            if (v0_13.v1(v0_13.U1(), this.a.S1())) {
                com.lansosdk.box.LSOLayerDisplayView v0_3 = this.d.displayView;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "displayView");
                if ((!v0_3.isLaidOut()) || (v0_3.isLayoutRequested())) {
                    v0_3.addOnLayoutChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$i(this, p5, p6));
                } else {
                    if ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this).isAdded()) && (p5 == com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.o(this))) {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(this).displayView.onCreate(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this).U1(), com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this).S1(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$j(p5, this, p6));
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.k(this);
                        return;
                    }
                }
            } else {
                this.d.getRoot().post(new com.yunke.home.ui.liveStream.quicklive.studio.g(this, p5, p6));
                return;
            }
        }
        return;
    }

    public final void D0()
    {
        this.a.a2().w().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$f(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$subscribeData$1(this)));
        androidx.lifecycle.LiveData v0_3 = this.a.a2().A();
        androidx.lifecycle.LifecycleOwner v1_1 = this.a.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$f v4_1 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$f;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$subscribeData$2(this));
        v0_3.observe(v1_1, v4_1);
        return;
    }

    public final void E0()
    {
        if (!this.p) {
            this.P();
            return;
        } else {
            this.L();
            return;
        }
    }

    public final void F0()
    {
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        this.f.clear();
        com.lansosdk.box.LSOLayerRender v0_1 = kotlin.collections.CollectionsKt___CollectionsKt.y0(((Iterable) this.e.y().getValue()), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$k()).iterator();
        while (v0_1.hasNext()) {
            android.graphics.SurfaceTexture v1_9 = ((com.yunke.api.studio.model.BaseComponent) v0_1.next());
            int v2_7 = ((com.LanSongSDK.box.LSOCamLayer) this.m.get(v1_9.getId()));
            if (v2_7 != 0) {
                v4_1.add(v2_7);
                this.f.add(kotlin.f.a(v2_7, v1_9));
            }
        }
        if (!this.g.compareAndSet(0, 1)) {
            int v2_2 = new StringBuilder();
            v2_2.append("sort:");
            v2_2.append(v4_1);
            android.graphics.SurfaceTexture v1_4 = new Object[0];
            timber.log.Timber.a.a(v2_2.toString(), v1_4);
            com.lansosdk.box.LSOLayerRender v0_6 = this.b;
            if (v0_6 != null) {
                v0_6.updateLayerDisplayView(this.d.displayView.surfaceTexture(), v4_1);
            }
        } else {
            com.lansosdk.box.LSOLayerRender v0_8 = this.b;
            if (v0_8 != null) {
                v0_8.addLayerDisplayView(this.d.displayView.surfaceTexture(), this.d.displayView.getViewWidth(), this.d.displayView.getViewHeight(), v4_1, new com.LanSongSDK.box.LSODisplayViewOption(3, 1));
                return;
            }
        }
        return;
    }

    public final void G(com.yunke.home.model.response.DigitalStreamInfoData p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "streamInfoData");
        if (this.b != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addDigitalPersonComponent$3 v0_10 = p11.getPull_url();
            if ((v0_10 != null) && (v0_10.length() != 0)) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addDigitalPersonComponent$3 v0_2 = this.k.iterator();
                do {
                    String v2_1;
                    com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine v3_0 = 0;
                    if (!v0_2.hasNext()) {
                        v2_1 = 0;
                        break;
                    } else {
                        v2_1 = v0_2.next();
                    }
                } while(!(((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_1) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine));
                if ((v2_1 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine)) {
                    v3_0 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine) v2_1);
                }
                if (v3_0 == null) {
                    String v2_2 = p11.getScript_id();
                    com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine v3_3 = new StringBuilder();
                    v3_3.append("Adding digital person component, script_id: ");
                    v3_3.append(v2_2);
                    Object[] v1_1 = new Object[0];
                    timber.log.Timber.a.a(v3_3.toString(), v1_1);
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_4 = this.a;
                    com.lansosdk.box.LSOLayerRender v5 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5);
                    com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine v3_5 = new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine(v4_4, v5, p11, 0, 8, 0);
                    com.yunke.api.studio.model.BaseComponent v11_1 = v3_5.P();
                    v3_5.Z();
                    this.e.m(v11_1);
                    this.k.add(v3_5);
                    v3_5.K(v11_1, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addDigitalPersonComponent$3(this, v11_1));
                } else {
                    v3_0.r0(p11);
                    com.yunke.api.studio.model.BaseComponent v11_2 = v3_0.c();
                    if (v11_2 != null) {
                        this.e.R(v11_2);
                    }
                    return;
                }
            }
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addDigitalPersonComponent$3 v0_11 = new Object[0];
            timber.log.Timber.a.r("LayerRender is null, cannot add digital person component", v0_11);
            return;
        }
    }

    public final void G0()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            int v0_1;
            int v1_0 = 0;
            if (this.l.getItemCount() != 0) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if (v0_1 != 0) {
                v1_0 = 8;
            }
            this.d.layoutLayerList.setVisibility(v1_0);
            return;
        } else {
            this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.f(this));
            return;
        }
    }

    public final void H(String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imagePath");
        com.lansosdk.box.LSOLayerRender v0_1 = this.b;
        if (v0_1 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v2 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine v1_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine(v2, v0_1, p4, p5);
            v1_1.H();
            com.android.lib.base.utils.l v4_1 = v1_1.z();
            if (v4_1 != null) {
                this.e.m(v4_1);
                this.k.add(v1_1);
                v1_1.w(v4_1, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addImageComponent$2(this, v4_1));
                return;
            } else {
                com.android.lib.base.utils.l.a.d(this.c, "图片加载失败");
                return;
            }
        } else {
            com.android.lib.base.utils.l v4_4 = new Object[0];
            timber.log.Timber.a.r("LayerRender is null, cannot add image component", v4_4);
            return;
        }
    }

    public final void I(java.util.List p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoInfoList");
        if (this.b != null) {
            if (!p3.isEmpty()) {
                if ((p4 != null) && (p4.length() != 0)) {
                    com.yunke.home.ui.liveStream.quicklive.studio.view.a v4_1 = this.T(p4);
                    if (v4_1 != null) {
                        if (!(v4_1 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine)) {
                            if (!(v4_1 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine)) {
                                com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine v0_9 = this.a;
                                com.lansosdk.box.LSOLayerRender v1_1 = this.b;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                                com.yunke.home.ui.liveStream.quicklive.studio.view.a v4_3 = new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine(v0_9, v1_1, p3);
                                v4_3.c0();
                                com.yunke.api.studio.model.BaseComponent v3_3 = v4_3.T();
                                this.e.m(v3_3);
                                this.k.add(v4_3);
                                v4_3.L(v3_3, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addVideoComponent$3(this, v3_3));
                                return;
                            } else {
                                ((com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine) v4_1).M(p3);
                                com.yunke.api.studio.model.BaseComponent v3_1 = v4_1.c();
                                if (v3_1 != null) {
                                    this.e.R(v3_1);
                                }
                            }
                        } else {
                            ((com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine) v4_1).N(p3);
                            com.yunke.api.studio.model.BaseComponent v3_2 = v4_1.c();
                            if (v3_2 != null) {
                                this.e.R(v3_2);
                                return;
                            }
                        }
                        return;
                    }
                }
                v0_9 = this.a;
                v1_1 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v4_3 = new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine(v0_9, v1_1, p3);
                v4_3.c0();
                v3_3 = v4_3.T();
                this.e.m(v3_3);
                this.k.add(v4_3);
                v4_3.L(v3_3, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$addVideoComponent$3(this, v3_3));
                return;
            } else {
                com.yunke.home.ui.liveStream.quicklive.studio.view.a v4_4 = new Object[0];
                timber.log.Timber.a.r("Video info list is empty", v4_4);
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.view.a v4_5 = new Object[0];
            timber.log.Timber.a.r("LayerRender is null, cannot add video component", v4_5);
            return;
        }
    }

    public final void I0()
    {
        this.F0();
        return;
    }

    public final void K()
    {
        kotlinx.coroutines.u1 v0_0 = this.h;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        if (this.b != null) {
            this.h = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$autoRefresh$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void L()
    {
        if (this.p) {
            this.p = 0;
            this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.i(this));
            this.q.clear();
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.a("取消清屏", v0_1);
            return;
        } else {
            return;
        }
    }

    public final boolean N()
    {
        int v1_0;
        int v4_1 = this.k;
        if ((v4_1 == 0) || (!v4_1.isEmpty())) {
            int v4_4 = v4_1.iterator();
            v1_0 = 0;
            while (v4_4.hasNext()) {
                boolean v2_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v4_4.next());
                if (((v2_2 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine)) || ((v2_2 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine))) {
                    v1_0++;
                    if (v1_0 < 0) {
                        kotlin.collections.o.r();
                    }
                }
            }
        } else {
            v1_0 = 0;
        }
        if (v1_0 < 3) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void O()
    {
        int v0_2 = this.k.iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v0_2.next()).j();
        }
        this.k.clear();
        this.m.clear();
        this.n = 0;
        this.d.touchView.e();
        return;
    }

    public final void P()
    {
        if (!this.p) {
            this.p = 1;
            this.q.clear();
            this.r.clear();
            this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.h(this));
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.a("清屏", v0_3);
            return;
        } else {
            return;
        }
    }

    public final void R(String p5, com.yunke.api.studio.model.ComponentType p6)
    {
        timber.log.Timber$a v4_3 = this.a.b2().K();
        if (v4_3 != null) {
            timber.log.Timber$a v0_13 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$a.a[p6.ordinal()];
            if ((v0_13 == 2) || (v0_13 == 4)) {
                timber.log.Timber$a v0_1;
                timber.log.Timber$a v0_0 = v4_3.getProductComponent1();
                if (v0_0 == null) {
                    v0_1 = 0;
                } else {
                    v0_1 = v0_0.getComponentId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, p5)) {
                    timber.log.Timber$a v0_4;
                    timber.log.Timber$a v0_3 = v4_3.getProductComponent2();
                    if (v0_3 == null) {
                        v0_4 = 0;
                    } else {
                        v0_4 = v0_3.getComponentId();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, p5)) {
                        timber.log.Timber$a v0_7;
                        timber.log.Timber$a v0_6 = v4_3.getProductComponent3();
                        if (v0_6 == null) {
                            v0_7 = 0;
                        } else {
                            v0_7 = v0_6.getComponentId();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_7, p5)) {
                            v4_3.setProductComponent3(0);
                            Object[] v1_3 = new StringBuilder();
                            v1_3.append("已清空 productComponent3 的配置，componentId: ");
                            v1_3.append(p5);
                            Object[] v1_4 = new Object[0];
                            timber.log.Timber.a.a(v1_3.toString(), v1_4);
                        }
                    } else {
                        v4_3.setProductComponent2(0);
                        Object[] v1_6 = new StringBuilder();
                        v1_6.append("已清空 productComponent2 的配置，componentId: ");
                        v1_6.append(p5);
                        Object[] v1_7 = new Object[0];
                        timber.log.Timber.a.a(v1_6.toString(), v1_7);
                    }
                } else {
                    v4_3.setProductComponent1(0);
                    Object[] v1_9 = new StringBuilder();
                    v1_9.append("已清空 productComponent1 的配置，componentId: ");
                    v1_9.append(p5);
                    Object[] v1_10 = new Object[0];
                    timber.log.Timber.a.a(v1_9.toString(), v1_10);
                }
                if (p6 == com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON) {
                    v4_3.clearDigitalGoodsBindings();
                    Object[] v6_2 = new Object[0];
                    timber.log.Timber.a.a("已清空 digitalGoodsBindings（数字人删除）", v6_2);
                }
            } else {
                if (v0_13 == 5) {
                    Object[] v6_5;
                    Object[] v6_4 = v4_3.getProductAudioComponent();
                    if (v6_4 == null) {
                        v6_5 = 0;
                    } else {
                        v6_5 = v6_4.getComponentId();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v6_5, p5)) {
                        v4_3.setProductAudioComponent(0);
                        Object[] v6_8 = new StringBuilder();
                        v6_8.append("已清空 productAudioComponent 的配置，componentId: ");
                        v6_8.append(p5);
                        Object[] v6_1 = new Object[0];
                        timber.log.Timber.a.a(v6_8.toString(), v6_1);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final String S(String p4)
    {
        if (kotlin.text.t.F(p4, "http", 0, 2, 0)) {
            String v3_1 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p4);
            if (!new java.io.File(v3_1).exists()) {
                try {
                    kotlinx.coroutines.g.c(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$ensureImageLocal$1(p4, v3_1, 0));
                    return v3_1;
                } catch (String v4_1) {
                    String v4_2 = v4_1.getMessage();
                    String v0_7 = new StringBuilder();
                    v0_7.append("restoreImage error: ");
                    v0_7.append(v4_2);
                    android.util.Log.e("IMG_FIX", v0_7.toString());
                    return v3_1;
                }
            } else {
                return v3_1;
            }
        } else {
            return p4;
        }
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.view.a T(String p4)
    {
        java.util.Iterator v3_2 = this.k.iterator();
        do {
            Object v1_0 = 0;
            if (v3_2.hasNext()) {
                Object v0_1 = v3_2.next();
                com.yunke.api.studio.model.BaseComponent v2_1 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v0_1).c();
                if (v2_1 != null) {
                    v1_0 = v2_1.getId();
                }
            }
            return ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_0);
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, p4));
        v1_0 = v0_1;
        return ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_0);
    }

    public final String U(com.LanSongSDK.box.LSOCamLayer p3)
    {
        int v2_3 = this.m.entrySet().iterator();
        while (v2_3.hasNext()) {
            com.LanSongSDK.box.LSOCamLayer v0_1 = ((java.util.Map$Entry) v2_3.next());
            if (((com.LanSongSDK.box.LSOCamLayer) v0_1.getValue()) == p3) {
                return ((String) v0_1.getKey());
            }
        }
        return 0;
    }

    public final java.util.List V()
    {
        return this.k;
    }

    public final java.util.Map W()
    {
        return this.m;
    }

    public final com.lansosdk.box.LSOLayerRender X()
    {
        return this.b;
    }

    public final void Y(j4.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onInited");
        this.a0(p2);
        this.Z();
        return;
    }

    public final void Z()
    {
        int v0_1 = this.d.rvLayerList;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.a.requireContext()));
        v0_1.setAdapter(this.l);
        this.l.setOnLayerActionListener(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$b(this));
        this.a.a2().u().observe(this.a.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$f(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$initLayerList$3(this)));
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$initLayerList$4(this, 0), 3, 0);
        this.G0();
        return;
    }

    public com.LanSongSDK.box.LSOCamLayer a(float p4, float p5)
    {
        int v0_2 = (this.f.size() - 1);
        while (-1 < v0_2) {
            com.LanSongSDK.box.LSOCamLayer v1_1 = ((kotlin.Pair) this.f.get(v0_2));
            com.LanSongSDK.box.LSOCamLayer v1_3 = ((com.LanSongSDK.box.LSOCamLayer) v1_1.getFirst());
            if ((!((com.yunke.api.studio.model.BaseComponent) v1_1.getSecond()).isVisible()) || (!com.LanSongSDK.box.bh.a(v1_3, p4, p5))) {
                v0_2--;
            } else {
                return v1_3;
            }
        }
        return 0;
    }

    public final void a0(j4.a p6)
    {
        int v0_10 = this.a.J1(this.d.displayView.getWidth());
        this.a.Z2(((Number) v0_10.getFirst()).intValue());
        this.a.X2(((Number) v0_10.getSecond()).intValue());
        int v0_4 = timber.log.Timber.a;
        android.content.Context v1_4 = this.a.U1();
        int v2_3 = new StringBuilder();
        v2_3.append("layerWidth:");
        v2_3.append(v1_4);
        int v3_1 = new Object[0];
        v0_4.a(v2_3.toString(), v3_1);
        android.content.Context v1_7 = this.a.S1();
        int v3_3 = new StringBuilder();
        v3_3.append("layerHeight:");
        v3_3.append(v1_7);
        int v2_5 = new Object[0];
        v0_4.a(v3_3.toString(), v2_5);
        this.e.O(this.a.U1(), this.a.S1());
        int v0_9 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.a.getVb()).touchView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "touchView");
        x.c.p(v0_9, this.a.U1(), this.a.S1());
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.a.getVb()).touchView.setLayerProvider(this);
        int v0_16 = new com.lansosdk.box.LSOLayerRender(this.c, this.a.U1(), this.a.S1());
        this.b = v0_16;
        v0_16.start();
        int v0_18 = (this.j + 1);
        this.j = v0_18;
        this.B0(v0_18, p6);
        return;
    }

    public final void b0()
    {
        com.yunke.home.view.LiveLayerTouchView v0_0 = this.b;
        if (v0_0 != null) {
            this.d.touchView.l(this.a.U1(), this.a.S1());
            this.d.touchView.setTouchPlayer(v0_0);
        }
        this.d.touchView.setOnLayerTouchListener(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$initTouchView$2(this));
        return;
    }

    public final void c0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe v0_0 = this.i;
        if (v0_0 == null) {
            v0_0 = new com.yunke.home.ui.liveStream.quicklive.studio.probe.PreviewProbe();
            this.i = v0_0;
        }
        com.lansosdk.box.LSOLayerDisplayView v2_2 = this.d.displayView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "displayView");
        v0_0.e(v2_2);
        return;
    }

    public final void d0(com.yunke.api.studio.model.ComponentType p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        if (this.k.size() < 20) {
            String v5_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$a.a[p5.ordinal()];
            Object v1_0 = 0;
            if (v5_2 == 1) {
                String v5_7 = this.k.iterator();
                while (v5_7.hasNext()) {
                    com.android.lib.base.utils.l v6_6 = v5_7.next();
                    if ((((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v6_6) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine)) {
                        v1_0 = v6_6;
                        break;
                    }
                }
                if (v1_0 == null) {
                    com.android.lib.base.utils.l v6_7 = this.a;
                    Object v0_7 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
                    String v5_9 = new com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine(v6_7, v0_7);
                    v5_9.E();
                    com.android.lib.base.utils.l v6_8 = v5_9.v();
                    this.e.m(v6_8);
                    this.k.add(v5_9);
                    v5_9.u(v6_8, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$onAddComponentSelected$2(this, v6_8));
                    return;
                } else {
                    com.android.lib.base.utils.l.a.b(this.c, "相机组件只能添加一个");
                    return;
                }
            } else {
                if (v5_2 == 2) {
                    if (!this.N()) {
                        this.a.u3(0);
                        return;
                    } else {
                        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_12 = this.a.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_12, "requireContext(...)");
                        com.android.lib.base.utils.l.a.b(v4_12, "视频和数字人图层最多支持3个");
                        return;
                    }
                } else {
                    if (v5_2 == 3) {
                        this.a.o3(p6);
                        return;
                    } else {
                        if (v5_2 == 4) {
                            if (!this.N()) {
                                String v5_16 = this.l.g().iterator();
                                while (v5_16.hasNext()) {
                                    com.android.lib.base.utils.l v6_12 = v5_16.next();
                                    if ((((com.yunke.api.studio.model.BaseComponent) v6_12) instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                                    }
                                    if (v6_12 == null) {
                                        com.android.lib.base.utils.l v6_14 = this.k.iterator();
                                        while (v6_14.hasNext()) {
                                            Object v0_1 = v6_14.next();
                                            if ((((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v0_1) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine)) {
                                                v1_0 = v0_1;
                                                break;
                                            }
                                        }
                                        if (v1_0 == null) {
                                            this.a.r1();
                                            return;
                                        } else {
                                            com.android.lib.base.utils.l.a.b(this.c, "数字人组件只能添加一个");
                                            return;
                                        }
                                    } else {
                                        com.android.lib.base.utils.l.a.b(this.c, "数字人组件只能添加一个");
                                        return;
                                    }
                                }
                                v6_12 = 0;
                            } else {
                                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_5 = this.a.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "requireContext(...)");
                                com.android.lib.base.utils.l.a.b(v4_5, "视频和数字人图层最多支持3个");
                                return;
                            }
                        } else {
                            com.android.lib.base.utils.l.a.d(this.c, "该组件类型暂未支持");
                            return;
                        }
                    }
                }
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_8 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v4_8, "图层上限20个");
            return;
        }
    }

    public final void f0(com.yunke.api.studio.model.BaseComponent p3, com.LanSongSDK.box.LSOCamLayer p4)
    {
        this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.d(this, p3, p4));
        return;
    }

    public final void h0(com.yunke.api.studio.model.BaseComponent p3, com.LanSongSDK.box.LSOCamLayer p4)
    {
        this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.c(this, p3, p4));
        return;
    }

    public final void j0(boolean p4)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$c v1_4 = 1;
        j1.f.c(this.a).e(k1.d.c()).h(1).c(0).a(0).b(v1_4).d(v1_4).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$c(this, p4));
        return;
    }

    public final void k0(com.LanSongSDK.box.LSOCamLayer p7, com.yunke.api.studio.model.BaseComponent p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "component");
        String v0_1 = p8.getId();
        com.yunke.api.studio.model.ComponentType v1 = p8.getType();
        Exception v2_4 = this.k.iterator();
        while (v2_4.hasNext()) {
            timber.log.Timber$a v3_1 = v2_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v3_1).c(), p8)) {
            }
            timber.log.Timber$a v3_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v3_1);
            if (v3_2 != null) {
                try {
                    v3_2.j();
                    this.k.remove(v3_2);
                    String v5_4 = new Object[0];
                    timber.log.Timber.a.a("ComponentEngine已释放并移除", v5_4);
                } catch (Exception v2_2) {
                    com.lansosdk.box.LSOLayerRender v8_2 = new Object[0];
                    timber.log.Timber.a.f(v2_2, "释放ComponentEngine失败", v8_2);
                }
            }
            this.e.s(v0_1);
            this.R(v0_1, v1);
            this.m.remove(v0_1);
            if (this.n == p7) {
                this.n = 0;
                this.d.touchView.e();
            }
            if (p7 != null) {
                com.lansosdk.box.LSOLayerRender v8_8 = this.b;
                if (v8_8 != null) {
                    v8_8.releaseLayer(p7, 0);
                }
            }
            this.F0();
            this.G0();
            return;
        }
        v3_1 = 0;
    }

    public final void l0(j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onInited");
        com.lansosdk.box.LSOLayerRender v0_5 = this.i;
        if (v0_5 != null) {
            v0_5.g();
        }
        com.lansosdk.box.LSOLayerRender v0_13 = this.h;
        if (v0_13 != null) {
            kotlinx.coroutines.u1$a.b(v0_13, 0, 1, 0);
        }
        this.h = 0;
        com.lansosdk.box.LSOLayerRender v0_2 = this.k.iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v0_2.next()).j();
        }
        this.k.clear();
        this.m.clear();
        this.f.clear();
        this.n = 0;
        this.d.touchView.e();
        this.g.set(0);
        this.j = (this.j + 1);
        com.lansosdk.box.LSOLayerRender v0_12 = this.b;
        if (v0_12 != null) {
            v0_12.release();
        }
        this.b = 0;
        this.a0(p5);
        return;
    }

    public final void m0(boolean p11)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            java.util.List v0_2 = ((java.util.List) this.e.y().getValue());
            Object[] v2_0 = v0_2.size();
            int v3_1 = new StringBuilder();
            v3_1.append("刷新图层列表，共");
            v3_1.append(v2_0);
            v3_1.append("个组件, fullRefresh=");
            v3_1.append(p11);
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.a(v3_1.toString(), v4_1);
            java.util.List v0_3 = kotlin.collections.CollectionsKt___CollectionsKt.y0(v0_2, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$d());
            boolean v1_6 = v0_3.iterator();
            Object[] v2_3 = 0;
            while (v1_6.hasNext()) {
                Object[] v4_3 = v1_6.next();
                int v5 = (v2_3 + 1);
                if (v2_3 < null) {
                    kotlin.collections.o.s();
                }
                Object[] v4_4 = ((com.yunke.api.studio.model.BaseComponent) v4_3);
                String v7 = v4_4.getName();
                Object[] v4_5 = v4_4.getZIndex();
                StringBuilder v8_1 = new StringBuilder();
                v8_1.append("  [");
                v8_1.append(v2_3);
                v8_1.append("] ");
                v8_1.append(v7);
                v8_1.append(" - zIndex=");
                v8_1.append(v4_5);
                Object[] v4_6 = new Object[0];
                timber.log.Timber.a.a(v8_1.toString(), v4_6);
                v2_3 = v5;
            }
            if ((p11 == null) && (this.l.getItemCount() == v0_3.size())) {
                Object[] v2_4 = new Object[0];
                timber.log.Timber.a.a("执行增量更新（notifyDataSetChanged）", v2_4);
                com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter v11_5 = this.l.g();
                if (!kotlin.jvm.internal.TypeIntrinsics.isMutableList(v11_5)) {
                    this.l.b(v0_3);
                } else {
                    v11_5.clear();
                    v11_5.addAll(v0_3);
                    this.l.notifyDataSetChanged();
                }
            } else {
                Object[] v2_5 = new Object[0];
                timber.log.Timber.a.a("执行完全刷新（replaceAll）", v2_5);
                this.l.b(v0_3);
            }
            this.G0();
            return;
        } else {
            this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.b(this, p11));
            return;
        }
    }

    public final void o0()
    {
        int v0_0 = this.i;
        if (v0_0 != 0) {
            v0_0.k("release");
        }
        this.i = 0;
        com.lansosdk.box.LSOLayerRender v1_8 = this.h;
        if (v1_8 != null) {
            kotlinx.coroutines.u1$a.b(v1_8, 0, 1, 0);
        }
        this.h = 0;
        com.lansosdk.box.LSOLayerRender v1_1 = this.k.iterator();
        while (v1_1.hasNext()) {
            ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_1.next()).j();
        }
        this.k.clear();
        this.m.clear();
        this.q.clear();
        this.r.clear();
        com.lansosdk.box.LSOLayerRender v1_7 = this.b;
        if (v1_7 != null) {
            v1_7.release();
        }
        this.b = 0;
        return;
    }

    public final void p0(com.yunke.api.studio.model.CameraComponent p4)
    {
        if (p4 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine v0_3 = this.k.iterator();
            while (v0_3.hasNext()) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreCameraComponent$2 v1_5 = v0_3.next();
                if ((((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v1_5) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine)) {
                }
                if (v1_5 == null) {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreCameraComponent$2 v1_0 = this.a;
                    com.lansosdk.box.LSOLayerRender v2_3 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                    com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine v0_2 = new com.yunke.home.ui.liveStream.quicklive.studio.view.CameraComponentEngine(v1_0, v2_3);
                    v0_2.E();
                    v0_2.k(p4);
                    this.k.add(v0_2);
                    v0_2.u(p4, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreCameraComponent$2(this, p4));
                    return;
                } else {
                    Object[] v4_2 = new Object[0];
                    timber.log.Timber.a.r("相机组件已存在，跳过恢复", v4_2);
                    return;
                }
            }
            v1_5 = 0;
        } else {
            return;
        }
    }

    public final Object q0(com.yunke.api.studio.model.BaseComponent p6, kotlin.coroutines.c p7)
    {
        boolean v0_0 = timber.log.Timber.a;
        int v1_3 = p6.getType();
        int v2_2 = new StringBuilder();
        v2_2.append("restoreComponent:");
        v2_2.append(v1_3);
        int v3_0 = new Object[0];
        v0_0.a(v2_2.toString(), v3_0);
        int v1_2 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$a.a[p6.getType().ordinal()];
        com.yunke.api.studio.model.DigitalPersonComponent v4_0 = 0;
        if (v1_2 == 1) {
            if ((p6 instanceof com.yunke.api.studio.model.CameraComponent)) {
                v4_0 = ((com.yunke.api.studio.model.CameraComponent) p6);
            }
            this.p0(v4_0);
        } else {
            if (v1_2 == 2) {
                if ((p6 instanceof com.yunke.api.studio.model.VideoComponent)) {
                    v4_0 = ((com.yunke.api.studio.model.VideoComponent) p6);
                }
                if ((v4_0 != null) && (!v4_0.getVideoList().isEmpty())) {
                    this.w0(v4_0);
                }
            } else {
                if (v1_2 == 3) {
                    if ((p6 instanceof com.yunke.api.studio.model.ImageComponent)) {
                        v4_0 = ((com.yunke.api.studio.model.ImageComponent) p6);
                    }
                    if ((v4_0 != null) && (!v4_0.getImagePathList().isEmpty())) {
                        this.v0(v4_0, ((String) v4_0.getImagePathList().get(0)));
                    }
                } else {
                    if (v1_2 == 4) {
                        if ((p6 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                            v4_0 = ((com.yunke.api.studio.model.DigitalPersonComponent) p6);
                        }
                        if ((v4_0 != null) && (v4_0.getUrl().length() > 0)) {
                            kotlin.l v5_1 = this.u0(v4_0, p7);
                            if (v5_1 != kotlin.coroutines.intrinsics.a.e()) {
                                return kotlin.l.a;
                            } else {
                                return v5_1;
                            }
                        }
                    } else {
                        kotlin.l v5_3 = p6.getType();
                        Object v6_12 = new StringBuilder();
                        v6_12.append("暂不支持恢复组件类型: ");
                        v6_12.append(v5_3);
                        Object v6_13 = new Object[0];
                        v0_0.r(v6_12.toString(), v6_13);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final void r0(com.yunke.api.studio.model.BaseComponent p18, com.LanSongSDK.box.LSOCamLayer p19)
    {
        if ((!(p18 instanceof com.yunke.api.studio.model.VideoComponent)) || (!((com.yunke.api.studio.model.VideoComponent) p18).isLandscapeOrientation())) {
            boolean v4_0 = 0;
        } else {
            v4_0 = 1;
        }
        com.yunke.api.studio.model.VideoComponent v6_5 = this.a.U1();
        float v7_4 = this.a.S1();
        if ((!v4_0) && ((p18.getCanvasWidth() != v6_5) || (p18.getCanvasHeight() != v7_4))) {
            if (!p18.isFullScreen()) {
                if ((p18.getCanvasWidth() > 0) && (p18.getCanvasHeight() > 0)) {
                    boolean v4_22 = (((float) v6_5) / ((float) p18.getCanvasWidth()));
                    float v8_4 = (((float) v7_4) / ((float) p18.getCanvasHeight()));
                    p18.setX((p18.getX() * v4_22));
                    p18.setY((p18.getY() * v8_4));
                    p18.setWidth((String v1_0.getWidth() * v4_22));
                    p18.setHeight((v1_0.getHeight() * v8_4));
                }
            } else {
                p18.setX(0);
                p18.setY(0);
                p18.setWidth(((float) v6_5));
                p18.setHeight(((float) v7_4));
            }
            float v8_5 = p18.getName();
            float v9_8 = p18.getType();
            boolean v10 = p18.isFullScreen();
            float v11 = p18.getWidth();
            float v12 = p18.getHeight();
            float v13 = p18.getX();
            float v14 = p18.getY();
            StringBuilder v15_1 = new StringBuilder();
            v15_1.append("跨端画布适配: ");
            v15_1.append(v8_5);
            v15_1.append(" type=");
            v15_1.append(v9_8);
            v15_1.append(" 全屏=");
            v15_1.append(v10);
            v15_1.append(" 尺寸=");
            v15_1.append(v11);
            v15_1.append("x");
            v15_1.append(v12);
            v15_1.append(" 位置=(");
            v15_1.append(v13);
            v15_1.append(",");
            v15_1.append(v14);
            v15_1.append(")");
            float v8_0 = new Object[0];
            timber.log.Timber.a.a(v15_1.toString(), v8_0);
            p18.setCanvasWidth(v6_5);
            p18.setCanvasHeight(v7_4);
        }
        if (((p18 instanceof com.yunke.api.studio.model.VideoComponent)) && (((com.yunke.api.studio.model.VideoComponent) p18).isLandscapeOrientation())) {
            Object[] v16;
            if (p18.getCanvasWidth() != this.a.U1()) {
                v16 = 1;
            } else {
                if (p18.getCanvasHeight() == this.a.S1()) {
                    v16 = 0;
                } else {
                }
            }
            if ((p18.isFullScreen()) && (v16 != null)) {
                com.yunke.api.studio.model.VideoOrientationHelper.INSTANCE.applyLandscapeOrientation(((com.yunke.api.studio.model.VideoComponent) p18), ((float) this.a.U1()), ((float) this.a.S1()), p18.getRotation());
            }
        }
        p19.setScaledValue(p18.getWidth(), p18.getHeight());
        p19.setPosition((p18.getX() + (p18.getWidth() / ((float) 2))), (p18.getY() + (p18.getHeight() / ((float) 2))));
        p19.setRotation(p18.getRotation());
        if (((p18 instanceof com.yunke.api.studio.model.VideoComponent)) && (((com.yunke.api.studio.model.VideoComponent) p18).isLandscapeOrientation())) {
            p19.cancelMaskBitmap();
        }
        com.yunke.api.studio.model.VideoOrientationHelper v0_14;
        if (!p18.isVisible()) {
            v0_14 = 4;
        } else {
            v0_14 = 0;
        }
        p19.setVisibility(v0_14);
        p19.setLayerMirror(p18.isFlipHorizontal(), p18.isFlipVertical());
        return;
    }

    public final void s0(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "components");
        if (this.b != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                this.O();
                java.util.List v8_1 = kotlin.collections.CollectionsKt___CollectionsKt.y0(p8, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$e());
                int v2_0 = v8_1.size();
                int v3_1 = new StringBuilder();
                v3_1.append("开始恢复 ");
                v3_1.append(v2_0);
                v3_1.append(" 个组件");
                androidx.lifecycle.LifecycleCoroutineScope v1_0 = new Object[0];
                timber.log.Timber.a.a(v3_1.toString(), v1_0);
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreComponentsFromList$3(v8_1, this, 0), 3, 0);
                return;
            } else {
                this.a.requireActivity().runOnUiThread(new com.yunke.home.ui.liveStream.quicklive.studio.e(this, p8));
                return;
            }
        } else {
            int v0_10 = new Object[0];
            timber.log.Timber.a.r("LayerRender is null, cannot restore components", v0_10);
            return;
        }
    }

    public final Object u0(com.yunke.api.studio.model.DigitalPersonComponent p18, kotlin.coroutines.c p19)
    {
        int v2_1;
        String v1_0 = this;
        if (!(p19 instanceof com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreDigitalPersonComponent$1)) {
            v2_1 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreDigitalPersonComponent$1(this, p19);
        } else {
            v2_1 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreDigitalPersonComponent$1) p19);
            String v3_9 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreDigitalPersonComponent$1) p19).label;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreDigitalPersonComponent$1) p19).label = (v3_9 - -2147483648);
            }
        }
        com.yunke.api.studio.model.DigitalPersonComponent v8_3;
        int v2_2;
        kotlin.l v0_8 = v2_1.result;
        String v3_7 = kotlin.coroutines.intrinsics.a.e();
        Object[] v4_4 = v2_1.label;
        int v5_0 = 1;
        String v7 = 0;
        try {
            if (v4_4 == null) {
                kotlin.e.b(v0_8);
                kotlin.l v0_16 = this.k.iterator();
                while (v0_16.hasNext()) {
                    Object[] v4_6 = v0_16.next();
                    if ((((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v4_6) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine)) {
                    }
                    if (v4_6 == null) {
                        if (p18.getDigitalPersonType() == 0) {
                            if (p18.getRoomId() != 0) {
                                try {
                                    kotlin.l v0_19 = this.e;
                                    Object[] v4_7 = p18.getRoomId();
                                    v2_1.L$0 = this;
                                    v8_3 = p18;
                                } catch (kotlin.l v0_3) {
                                    v8_3 = p18;
                                    v2_2 = 0;
                                    com.yunke.home.model.response.DigitalStreamInfoData v9_0 = new Object[0];
                                    timber.log.Timber.a.t(v0_3, "获取数字人流失败（流可能已随直播结束关闭）", v9_0);
                                    v1_0.a.b2().Q(v8_3.getHbxUseInteractionType());
                                    kotlin.l v0_7 = v1_0.b;
                                    if (v0_7 != null) {
                                        int v12;
                                        Object[] v4_3 = v1_0.a;
                                        int v10 = v8_3.getRoomId();
                                        String v11 = v8_3.getUrl();
                                        int v13 = v8_3.getScriptId();
                                        String v14 = v8_3.getRoomName();
                                        int v15 = v8_3.getHbxUseInteractionType();
                                        int v16 = v8_3.getDigitalPersonType();
                                        if (v2_2 == 0) {
                                            v12 = 0;
                                        } else {
                                            v12 = v2_2.getPush_status();
                                        }
                                        com.yunke.home.model.response.DigitalStreamInfoData v9_3 = new com.yunke.home.model.response.DigitalStreamInfoData(v10, v11, v12, v13, v14, v15, v16);
                                        if (v2_2 != 0) {
                                            v7 = v2_2.getPull_url();
                                        }
                                        if ((v7 != null) && (v7.length() != 0)) {
                                            v5_0 = 0;
                                        }
                                        String v3_8 = new com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine(v4_3, v0_7, v9_3, v5_0);
                                        v3_8.k(v8_3);
                                        v3_8.Z();
                                        v1_0.k.add(v3_8);
                                        v3_8.K(v8_3, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreDigitalPersonComponent$3(v1_0, v8_3));
                                        return kotlin.l.a;
                                    } else {
                                        int v2_4 = new Object[0];
                                        timber.log.Timber.a.r("图层引擎已释放，跳过数字人组件恢复", v2_4);
                                        return kotlin.l.a;
                                    }
                                }
                                v2_1.L$1 = p18;
                                v2_1.label = 1;
                                v0_8 = v0_19.v(v4_7, v2_1);
                                if (v0_8 != v3_7) {
                                    v2_2 = ((com.yunke.home.model.response.DigitalStreamInfoData) v0_8);
                                    kotlin.l v0_25 = v2_2.getPull_url();
                                    if (v0_25 == null) {
                                        v2_2 = 0;
                                    } else {
                                        if (v0_25.length() != 0) {
                                            if (v2_2.getPush_status() < 0) {
                                            } else {
                                                v8_3.setRoomId(v2_2.getRoom_id());
                                                v8_3.setUrl(v2_2.getPull_url());
                                                try {
                                                    String v3_1 = new StringBuilder();
                                                    v3_1.append("重新获取数字人信息：");
                                                    v3_1.append(v2_2);
                                                    Object[] v4_1 = new Object[0];
                                                    timber.log.Timber.a.a(v3_1.toString(), v4_1);
                                                } catch (kotlin.l v0_3) {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    return v3_7;
                                }
                            } else {
                                int v2_8 = this.a.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "requireContext(...)");
                                com.android.lib.base.utils.l.a.d(v2_8, "房间ID无效，请重新添加数字人");
                            }
                        }
                        v8_3 = p18;
                    } else {
                        int v2_9 = new Object[0];
                        timber.log.Timber.a.r("数字人组件已存在，跳过恢复", v2_9);
                        return kotlin.l.a;
                    }
                }
                v4_6 = 0;
            } else {
                if (v4_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    String v1_5 = ((com.yunke.api.studio.model.DigitalPersonComponent) v2_1.L$1);
                    int v2_11 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper) v2_1.L$0);
                    try {
                        kotlin.e.b(v0_8);
                        v8_3 = v1_5;
                        v1_0 = v2_11;
                    } catch (kotlin.l v0_3) {
                        v8_3 = v1_0;
                        v1_0 = v2_11;
                    }
                }
            }
        } catch (kotlin.l v0_4) {
            throw v0_4;
        } catch (kotlin.l v0_3) {
        }
    }

    public final void v0(com.yunke.api.studio.model.ImageComponent p5, String p6)
    {
        if (p6.length() != 0) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreImageComponent$1 v6_7 = this.S(p6);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v2 = this.a;
            com.lansosdk.box.LSOLayerRender v3 = this.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3);
            com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine(v2, v3, v6_7, 0);
            v0_1.H();
            v0_1.k(p5);
            this.k.add(v0_1);
            v0_1.w(p5, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreImageComponent$1(this, p5));
            return;
        } else {
            String v5_1 = p5.getId();
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreImageComponent$1 v6_5 = new StringBuilder();
            v6_5.append("Image path is empty, cannot restore image component: ");
            v6_5.append(v5_1);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreImageComponent$1 v6_6 = new Object[0];
            timber.log.Timber.a.d(v6_5.toString(), v6_6);
            return;
        }
    }

    public final void w0(com.yunke.api.studio.model.VideoComponent p5)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreVideoComponent$1 v1_0 = this.a;
        com.lansosdk.box.LSOLayerRender v2 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine(v1_0, v2, p5.getVideoList());
        v0_1.c0();
        v0_1.k(p5);
        this.k.add(v0_1);
        v0_1.L(p5, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreVideoComponent$1(this, p5));
        return;
    }

    public final void x0(String p3)
    {
        android.graphics.Bitmap v0_1;
        if (p3 == null) {
            v0_1 = android.graphics.BitmapFactory.decodeResource(this.a.getResources(), com.yunke.base.R$drawable.bg_studio_live_default);
        } else {
            if (p3.length() != 0) {
                android.graphics.Bitmap v0_0;
                if (!com.yunke.base.utils.u.a.a(p3)) {
                    v0_0 = p3;
                } else {
                    v0_0 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p3);
                }
                v0_1 = android.graphics.BitmapFactory.decodeFile(v0_0);
                if (v0_1 == null) {
                    v0_1 = android.graphics.BitmapFactory.decodeResource(this.a.getResources(), com.yunke.base.R$drawable.bg_studio_live_default);
                }
            } else {
            }
        }
        if (v0_1 != null) {
            com.lansosdk.box.LSOLayerRender v3_1 = this.b;
            if (v3_1 != null) {
                v3_1.setBackGroundBitmap(v0_1, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$g(this));
            }
            return;
        } else {
            timber.log.Timber.a.r("背景图解码失败，跳过设置背景：%s", new Object[] {p3}));
            return;
        }
    }

    public final void y0(String p9, j4.a p10)
    {
        y1.a$a v0_1 = new y1.a$a(this.c);
        com.lxj.xpopup.impl.ConfirmPopupView v8_3 = new StringBuilder;
        v8_3();
        v8_3.append("确定要删除 \"");
        v8_3.append(p9);
        v8_3.append("\" 吗？");
        v0_1.b("删除图层", v8_3.toString(), "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.j(p10), 0, 0).J();
        return;
    }
}
