package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenFragment extends com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment {
    public com.yunke.api.live.model.LiveType d;
    public com.lansosdk.box.LSOLayerRender e;
    public com.LanSongSDK.box.LSOCamLayer f;
    public com.LanSongSDK.box.LSOCamLayer g;
    public final java.util.List h;
    public final java.util.concurrent.atomic.AtomicBoolean i;
    public kotlinx.coroutines.u1 j;
    public com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 k;
    public com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 l;
    public com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 m;
    public int n;
    public int o;

    public LiveGreenFragment()
    {
        this.d = com.yunke.api.live.model.LiveType.LIVE_GREEN;
        this.h = new java.util.ArrayList();
        this.i = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.n = 1080;
        this.o = 1920;
        return;
    }

    private final void a0()
    {
        androidx.lifecycle.LiveData v0_1 = this.T().q0();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$c v3_1 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$c;
        v3_1(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static synthetic void b0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment.p0(p0, p1);
        return;
    }

    private final void c()
    {
        kotlinx.coroutines.u1 v0_0 = this.j;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.j = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$autoRefresh$1(this, 0), 3, 0);
        return;
    }

    public static synthetic void c0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p0)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment.o0(p0);
        return;
    }

    public static final synthetic void d0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p0)
    {
        p0.c();
        return;
    }

    public static final synthetic void e0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p0)
    {
        p0.n0();
        return;
    }

    private final void m0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$initRender$1(this, 0), 3, 0);
        return;
    }

    private final void n0()
    {
        if (this.e != null) {
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayView.onCreate(this.n, this.o, new com.yunke.home.ui.liveStream.quicklive.green.b(this));
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).touchView.setOnLayerTouchListener(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$a(this));
            return;
        } else {
            return;
        }
    }

    public static final void o0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.home.view.YKLayerTouchView v0_4 = p2.e;
        if (v0_4 != null) {
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) p2.getVb()).touchView.setTouchPlayer(v0_4);
        }
        ((com.yunke.home.databinding.FragmentLiveGreenBinding) p2.getVb()).touchView.m(((com.yunke.home.databinding.FragmentLiveGreenBinding) p2.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentLiveGreenBinding) p2.getVb()).displayView.getViewHeight());
        return;
    }

    public static final void p0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public com.yunke.api.live.model.LiveType S()
    {
        return this.d;
    }

    public void W(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "streamUrl");
        return;
    }

    public void X(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        this.r0();
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v2_1 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion.build(p2);
        v2_1.N(new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$b(v2_1));
        v2_1.show(this.getParentFragmentManager(), "LiveCheckerFragment");
        return;
    }

    public final com.LanSongSDK.box.LSOCamLayer f0()
    {
        return this.g;
    }

    public final com.LanSongSDK.box.LSOCamLayer g0()
    {
        return this.f;
    }

    public final int h0()
    {
        return this.o;
    }

    public final com.lansosdk.box.LSOLayerRender i0()
    {
        return this.e;
    }

    public final int j0()
    {
        return this.n;
    }

    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 k0()
    {
        int v0_1 = this.k;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveGreenStep2");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 l0()
    {
        int v0_1 = this.m;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveGreenStep3");
            return 0;
        } else {
            return v0_1;
        }
    }

    public void onCreate(android.os.Bundle p5)
    {
        Object[] v5_10;
        super.onCreate(p5);
        Object[] v5_4 = this.getArguments();
        if (v5_4 == null) {
            v5_10 = 0;
        } else {
            v5_10 = v5_4.getInt("ratio_type", 0);
        }
        if (v5_10 != null) {
            this.T().L0(com.yunke.api.live.model.RatioType.RATIO_4_3);
        } else {
            this.T().L0(com.yunke.api.live.model.RatioType.RATIO_SOURCE);
        }
        Object[] v5_5 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getLayerSizeForUI(this.T().e0());
        this.n = ((Number) v5_5.getFirst()).intValue();
        Object[] v5_8 = ((Number) v5_5.getSecond()).intValue();
        this.o = v5_8;
        String v4_1 = this.n;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("layerWidth:");
        v2_1.append(v4_1);
        v2_1.append(" layerHeight:");
        v2_1.append(v5_8);
        Object[] v5_9 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v5_9);
        return;
    }

    public void onDestroyView()
    {
        this.r0();
        if (this.k != null) {
            this.k0().G();
        }
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.q0();
        this.l0().E();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_18 = this.requireActivity().getOnBackPressedDispatcher();
        int v3_12 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "getViewLifecycleOwner(...)");
        v2_18.addCallback(v3_12, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment$onViewCreated$1());
        this.T().J0(com.yunke.api.live.model.LiveType.LIVE_GREEN);
        ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).btnBack.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.green.a(this));
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_7 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).touchView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "touchView");
        x.c.p(v2_7, this.n, this.o);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_10 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "displayView");
        x.c.p(v2_10, this.n, this.o);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_14 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).ivBackground;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "ivBackground");
        x.c.p(v2_14, this.n, this.o);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_17 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayBackgroundView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_17, "displayBackgroundView");
        x.c.p(v2_17, this.n, this.o);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_20 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2(this);
        v2_20.u();
        this.w0(v2_20);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_22 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1(this);
        v2_22.k();
        this.v0(v2_22);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 v2_24 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3(this);
        v2_24.t();
        this.x0(v2_24);
        this.a0();
        return;
    }

    public final void q0()
    {
        if (!this.i.get()) {
            this.m0();
        }
        return;
    }

    public final void r0()
    {
        if (this.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.CREATED)) {
            Object[] v3 = new Object[0];
            timber.log.Timber.a.a("releaseLayer", v3);
            this.i.set(0);
            ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).touchView.g();
            com.lansosdk.box.LSOLayerRender v0_5 = this.j;
            if (v0_5 != null) {
                kotlinx.coroutines.u1$a.b(v0_5, 0, 1, 0);
            }
            com.lansosdk.box.LSOLayerRender v0_6 = this.f;
            if (v0_6 != null) {
                com.lansosdk.box.LSOLayerRender v2_2 = this.e;
                if (v2_2 != null) {
                    v2_2.releaseLayer(v0_6, 0);
                }
                this.f = 0;
            }
            com.lansosdk.box.LSOLayerRender v0_8 = this.g;
            if (v0_8 != null) {
                com.lansosdk.box.LSOLayerRender v2_3 = this.e;
                if (v2_3 != null) {
                    v2_3.releaseLayer(v0_8, 0);
                }
                this.g = 0;
            }
            com.lansosdk.box.LSOLayerRender v0_9 = this.e;
            if (v0_9 != null) {
                v0_9.release();
            }
            this.e = 0;
            return;
        } else {
            return;
        }
    }

    public final void s0(com.LanSongSDK.box.LSOCamLayer p1)
    {
        this.g = p1;
        return;
    }

    public final void t0(com.LanSongSDK.box.LSOCamLayer p1)
    {
        this.f = p1;
        return;
    }

    public final void u0(com.lansosdk.box.LSOLayerRender p1)
    {
        this.e = p1;
        return;
    }

    public final void v0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.l = p2;
        return;
    }

    public final void w0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.k = p2;
        return;
    }

    public final void x0(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.m = p2;
        return;
    }

    public final void y0()
    {
        ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).touchView.g();
        this.h.clear();
        com.lansosdk.box.LSOLayerDisplayView v0_18 = this.g;
        if (v0_18 != null) {
            this.h.add(v0_18);
        }
        com.lansosdk.box.LSOLayerDisplayView v0_1 = this.f;
        if (v0_1 != null) {
            this.h.add(v0_1);
        }
        com.lansosdk.box.LSOLayerDisplayView v0_2 = this.e;
        if (v0_2 != null) {
            v0_2.setOnPlayerOutLayers(this.h);
        }
        if (!this.i.compareAndSet(0, 1)) {
            com.lansosdk.box.LSOLayerDisplayView v0_6 = this.e;
            if (v0_6 != null) {
                v0_6.updateLayerDisplayView(((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayView.surfaceTexture(), this.h);
            }
        } else {
            com.lansosdk.box.LSOLayerRender v3 = this.e;
            if (v3 != null) {
                v3.addLayerDisplayView(((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayView.surfaceTexture(), ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayView.getViewWidth(), ((com.yunke.home.databinding.FragmentLiveGreenBinding) this.getVb()).displayView.getViewHeight(), this.h, new com.LanSongSDK.box.LSODisplayViewOption(3, 1));
                return;
            }
        }
        return;
    }
}
