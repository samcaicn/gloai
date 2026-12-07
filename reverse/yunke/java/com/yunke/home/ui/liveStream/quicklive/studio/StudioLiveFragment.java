package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public String A;
    public String B;
    public Boolean C;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog D;
    public int E;
    public int F;
    public boolean G;
    public String H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public j4.a M;
    public String N;
    public com.yunke.api.studio.model.NewShopCarRuleVO O;
    public com.lxj.xpopup.core.BasePopupView P;
    public android.content.BroadcastReceiver Q;
    public final kotlin.c R;
    public final com.yunke.api.live.model.LiveType a;
    public final kotlin.c b;
    public com.yunke.api.live.model.LivePlatform c;
    public final kotlin.c d;
    public com.yunke.api.live.model.RoomType e;
    public com.yunke.api.studio.model.StudioLiveConfig f;
    public String g;
    public String h;
    public String i;
    public int j;
    public int k;
    public com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper l;
    public com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio m;
    public androidx.activity.result.ActivityResultLauncher n;
    public androidx.activity.result.ActivityResultLauncher o;
    public boolean p;
    public androidx.activity.result.ActivityResultLauncher q;
    public androidx.activity.result.ActivityResultLauncher r;
    public androidx.activity.result.ActivityResultLauncher s;
    public androidx.activity.result.ActivityResultLauncher t;
    public androidx.activity.result.ActivityResultLauncher u;
    public androidx.activity.result.ActivityResultLauncher v;
    public j4.l w;
    public com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine x;
    public com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine y;
    public com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine z;

    public StudioLiveFragment()
    {
        this.a = com.yunke.api.live.model.LiveType.LIVE_STUDIO;
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$activityViewModels$default$3(this));
        kotlin.c v0_4 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$viewModels$default$3(v0_4), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$viewModels$default$4(0, v0_4), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$special$$inlined$viewModels$default$5(this, v0_4));
        this.e = com.yunke.api.live.model.RoomType.NORMAL;
        this.j = 1080;
        this.k = 1920;
        this.m = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_9_16;
        this.F = 50;
        this.G = 1;
        this.R = kotlin.d.a(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$homeRepository$2.INSTANCE);
        return;
    }

    public static synthetic void A(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.n2(p0, p1);
        return;
    }

    public static final synthetic int A0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.I2();
    }

    public static final void A2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p13, androidx.activity.result.ActivityResult p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "this$0");
        if (p14.getResultCode() == -1) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_6 = p14.getData();
            if (v14_6 != null) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_1 = v14_6.getParcelableArrayListExtra("data");
                if (v14_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_1);
                    if (p13.y == null) {
                        java.util.ArrayList v0_3 = new com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine(p13);
                        p13.y = v0_3;
                        v0_3.p();
                        java.util.ArrayList v0_4 = p13.y;
                        if (v0_4 != null) {
                            v0_4.g();
                        }
                    }
                    java.util.ArrayList v0_6 = new java.util.ArrayList(kotlin.collections.p.t(v14_1, 10));
                    int v1_2 = v14_1.size();
                    int v2 = 0;
                    while (v2 < v1_2) {
                        com.yunke.home.model.response.AudioLibrary v3_0 = v14_1.get(v2);
                        v2++;
                        com.yunke.home.model.response.AudioLibrary v3_1 = ((com.yunke.home.model.response.AudioLibrary) v3_0);
                        v0_6.add(new com.yunke.api.live.model.AudioInfo(v3_1.getId(), 0, v3_1.getName(), v3_1.getUrl(), v3_1.getDuration(), 2, 0));
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_2 = p13.y;
                    if (v14_2 != null) {
                        v14_2.f(v0_6);
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_3 = p13.y;
                    if (v14_3 != null) {
                        v14_3.A();
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_4 = p13.y;
                    if (v14_4 != null) {
                        v14_4.z();
                    }
                    p13.a2().H();
                    p13.C3();
                }
            }
        }
        return;
    }

    public static synthetic void B(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.w2(p0, p1);
        return;
    }

    public static final synthetic void B0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.P2();
        return;
    }

    private final boolean B1()
    {
        if (!((java.util.List) this.a2().y().getValue()).isEmpty()) {
            if ((this.b2().F() != null) || (this.b2().E() > 0)) {
                if ((this.e != com.yunke.api.live.model.RoomType.CAMERA_SCENE) || (this.Q1() <= 14400)) {
                    if (this.V1() == com.yunke.api.live.model.LivePlatform.XHS) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.C, Boolean.TRUE)) {
                            Object[] v0_18 = this.B;
                            if ((v0_18 == null) || (v0_18.length() == 0)) {
                                this.B = "请来看我的直播间";
                            }
                            Object[] v0_21 = this.A;
                            if ((v0_21 == null) || (v0_21.length() == 0)) {
                                this.A = String.valueOf(a3.a.a.b(this.V1()));
                            }
                        } else {
                            Object[] v0_4 = new Object[0];
                            com.blankj.utilcode.util.ToastUtils.s("请设置直播封面和标题", v0_4);
                            return 0;
                        }
                    }
                    Object[] v0_30 = this.T1().V().iterator();
                    do {
                        com.yunke.api.live.model.LivePlatform v2_7;
                        String v3 = 0;
                        if (!v0_30.hasNext()) {
                            v2_7 = 0;
                            break;
                        } else {
                            v2_7 = v0_30.next();
                        }
                    } while(!(((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v2_7) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine));
                    com.yunke.api.live.model.LivePlatform v2_8 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine) v2_7);
                    if ((v2_8 == null) || (!v2_8.b0())) {
                        Object[] v0_32 = this.z;
                        if (v0_32 != null) {
                            Object[] v0_34 = v0_32.q();
                            if ((v0_34 != null) && (v0_34.getScriptCount() == 0)) {
                                Object[] v0_2 = new Object[0];
                                com.blankj.utilcode.util.ToastUtils.s("当前剧本数量为0，请先添加剧本", v0_2);
                                return 0;
                            }
                        }
                        String v5_7 = this.z;
                        if (v5_7 != null) {
                            if (v5_7 != null) {
                                String v5_8 = v5_7.q();
                                if (v5_8 != null) {
                                    v3 = v5_8.getScriptVoiceId();
                                }
                            }
                            if ((v3 == null) || (v3.length() == 0)) {
                                Object[] v0_1 = new Object[0];
                                com.blankj.utilcode.util.ToastUtils.s("请设置剧本音色", v0_1);
                                return 0;
                            }
                        }
                        return 1;
                    } else {
                        Object[] v0_3 = new Object[0];
                        com.blankj.utilcode.util.ToastUtils.r("数字人直播间已失效，请重新添加", v0_3);
                        return 0;
                    }
                } else {
                    Object[] v0_5 = new Object[0];
                    com.blankj.utilcode.util.ToastUtils.s("剧本直播时长最长为4小时，请调整时长或素材", v0_5);
                    return 0;
                }
            } else {
                com.yunke.api.live.model.LivePlatform v2_0 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.s("请设置直播时长", v2_0);
                this.W2();
                return 0;
            }
        } else {
            Object[] v0_8 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.s("请添加组件", v0_8);
            return 0;
        }
    }

    public static synthetic void C(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.A2(p0, p1);
        return;
    }

    public static final synthetic void C0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine p1)
    {
        p0.x = p1;
        return;
    }

    private final void C2(com.yunke.api.live.model.LiveInfo p2)
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment v2_1 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion.build(p2);
        v2_1.N(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$f(v2_1));
        v2_1.show(this.getParentFragmentManager(), "StudioLiveFragment");
        return;
    }

    public static synthetic void D(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.z2(p0, p1);
        return;
    }

    public static final synthetic void D0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p1)
    {
        p0.y = p1;
        return;
    }

    public static final void D2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.G2();
        void v1_1 = p1.o2();
        v1_1.g2();
        v1_1.C3();
        v1_1.B3();
        v1_1.E3();
        v1_1.L3();
        return;
    }

    public static synthetic void E(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.m2(p0, p1);
        return;
    }

    public static final synthetic void E0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.H = p1;
        return;
    }

    public static synthetic void F(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.d2(p0, p1);
        return;
    }

    public static final synthetic void F0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio p1)
    {
        p0.m = p1;
        return;
    }

    public static synthetic void G(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.y2(p0, p1);
        return;
    }

    public static final synthetic void G0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, Boolean p1)
    {
        p0.C = p1;
        return;
    }

    public static synthetic void H(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.t2(p0, p1);
        return;
    }

    public static final synthetic void H0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.A = p1;
        return;
    }

    public static synthetic void I(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.p2(p0, p1);
        return;
    }

    public static final synthetic void I0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.N = p1;
        return;
    }

    private final int I1(int p1)
    {
        return kotlin.ranges.a.d(((p1 / 4) * 4), 4);
    }

    public static synthetic void J(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.f2(p0, p1);
        return;
    }

    public static final synthetic void J0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.W2();
        return;
    }

    public static synthetic void K(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.l2(p0, p1);
        return;
    }

    public static final synthetic void K0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog p1)
    {
        p0.D = p1;
        return;
    }

    public static synthetic void L(j4.a p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.N2(p0);
        return;
    }

    public static final synthetic void L0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.B = p1;
        return;
    }

    private final int L2(int p1)
    {
        return kotlin.ranges.a.d((((p1 + 2) / 4) * int v0_0), 4);
    }

    public static synthetic void M(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.e3(p0, p1, p2);
        return;
    }

    public static final synthetic void M0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, boolean p1)
    {
        p0.p = p1;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.x2(p0, p1);
        return;
    }

    public static final synthetic void N0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, j4.a p1)
    {
        p0.M = p1;
        return;
    }

    public static final void N2(j4.a p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$onExitDone");
        p1.invoke();
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.e2(p0, p1);
        return;
    }

    public static final synthetic void O0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.u2(p0, p1);
        return;
    }

    public static final synthetic void P0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.D2(p0);
        return;
    }

    public static final synthetic void Q0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.i = p1;
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.v2(p0, p1);
        return;
    }

    public static final synthetic void R0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.api.live.model.RoomType p1)
    {
        p0.e = p1;
        return;
    }

    private final com.yunke.home.data.HomeRepository R1()
    {
        return ((com.yunke.home.data.HomeRepository) this.R.getValue());
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.w1();
        return;
    }

    public static final synthetic void S0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, boolean p1)
    {
        p0.K = p1;
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.x1();
        return;
    }

    public static final synthetic void T0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, boolean p1)
    {
        p0.I = p1;
        return;
    }

    public static final synthetic boolean U(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.z1();
    }

    public static final synthetic void U0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, boolean p1)
    {
        p0.J = p1;
        return;
    }

    public static final synthetic boolean V(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.A1();
    }

    public static final synthetic void V0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, boolean p1)
    {
        p0.L = p1;
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.D1(p1);
        return;
    }

    public static final synthetic void W0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p1)
    {
        p0.z = p1;
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.G1(p1);
        return;
    }

    public static final synthetic void X0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.api.studio.model.NewShopCarRuleVO p1)
    {
        p0.O = p1;
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1, long p2)
    {
        p0.H1(p1, p2);
        return;
    }

    public static final synthetic void Y0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.api.studio.model.StudioLiveConfig p1)
    {
        p0.c3(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine Z(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.x;
    }

    public static final synthetic void Z0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.f3();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine a0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.y;
    }

    public static final synthetic void a1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.g3();
        return;
    }

    public static final synthetic String b0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.H;
    }

    public static final synthetic void b1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.h3();
        return;
    }

    public static final synthetic String c0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.A;
    }

    public static final synthetic void c1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, int p1)
    {
        p0.i3(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog d0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.D;
    }

    public static final synthetic void d1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.j3();
        return;
    }

    public static final void d2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.v3();
        return;
    }

    public static final synthetic com.yunke.api.studio.model.StudioLiveConfig e0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void e1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p1)
    {
        p0.k3(p1);
        return;
    }

    public static final void e2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.w3();
        return;
    }

    public static final void e3(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bundle");
        if (p3.getBoolean("result_key_exit_studio")) {
            com.android.lib.base.fragment.tools.b.c(p1, 0, 1, 0);
        }
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository f0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.R1();
    }

    public static final synthetic void f1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p1)
    {
        p0.l3(p1);
        return;
    }

    public static final void f2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.q3();
        return;
    }

    public static final synthetic int g0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.E;
    }

    public static final synthetic void g1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.n3();
        return;
    }

    public static final synthetic String h0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.B;
    }

    public static final synthetic void h1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.s3();
        return;
    }

    public static final synthetic int i0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.F;
    }

    public static final synthetic void i1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.api.studio.model.NewShopCarRuleVO p1)
    {
        p0.t3(p1);
        return;
    }

    public static final void i2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.m3();
        return;
    }

    public static final synthetic com.yunke.api.studio.model.NewShopCarRuleVO j0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.X1();
    }

    public static final synthetic void j1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.v3();
        return;
    }

    private final void j3()
    {
        y1.a$a v1_5 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseRoomPlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseRoomPlatformDialog(v1_5, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showChoosePlatform$chooseLabelPopView$1(this));
        v0_1.setData(this.R1().v());
        v0_1.R(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$k(this));
        com.lxj.xpopup.core.BasePopupView v3_2 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).i(v3_2).p(Boolean.FALSE).h(0).j(v3_2).k(0).o(0).d(v0_1).J();
        return;
    }

    public static final synthetic j4.a k0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.M;
    }

    public static final synthetic void k1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.x3(p1);
        return;
    }

    public static final synthetic String l0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void l1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.D3();
        return;
    }

    public static final void l2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p0.l != null) {
            p0.T1().E0();
        }
        return;
    }

    private final void l3(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p4)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$m v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseShopeePlatformDialog(v1_2);
        v0_1.T(com.yunke.home.data.HomeRepository.Companion.getTiktokVersionList(), this.R1().t());
        v0_1.U(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$m(this, p4));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }

    public static final synthetic String m0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.h;
    }

    public static final synthetic void m1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, int p1, int p2, boolean p3)
    {
        p0.G3(p1, p2, p3);
        return;
    }

    public static final void m2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.G = (p0.G ^ 1);
        p0.K3();
        return;
    }

    public static final synthetic String n0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.i;
    }

    public static final synthetic void n1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.K3();
        return;
    }

    public static final void n2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p3();
        return;
    }

    public static final synthetic com.yunke.api.live.model.RoomType o0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.e;
    }

    public static final synthetic void o1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.N3();
        return;
    }

    private final void o2()
    {
        this.j2();
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnBack.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.m(this));
        this.h2();
        this.k2();
        this.c2();
        this.D3();
        this.K3();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.z;
    }

    public static final void p2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.x1();
        return;
    }

    public static final synthetic void q0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        p0.j2();
        return;
    }

    private final boolean q2(String p4)
    {
        if ((!kotlin.text.t.F(p4, "rtmp://", 0, 2, 0)) && ((!kotlin.text.t.F(p4, "rtmps://", 0, 2, 0)) && ((!kotlin.text.t.F(p4, "http://", 0, 2, 0)) && (!kotlin.text.t.F(p4, "https://", 0, 2, 0))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Boolean r0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.C;
    }

    public static final synthetic boolean s0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.K;
    }

    public static final synthetic boolean t0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.I;
    }

    public static final void t2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p13, androidx.activity.result.ActivityResult p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "this$0");
        if (p14.getResultCode() == -1) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_6 = p14.getData();
            if (v14_6 != null) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_1 = v14_6.getParcelableArrayListExtra("data");
                if (v14_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_1);
                    if (p13.x == null) {
                        java.util.ArrayList v0_3 = new com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine(p13);
                        p13.x = v0_3;
                        v0_3.p();
                        java.util.ArrayList v0_4 = p13.x;
                        if (v0_4 != null) {
                            v0_4.i();
                        }
                    }
                    java.util.ArrayList v0_6 = new java.util.ArrayList(kotlin.collections.p.t(v14_1, 10));
                    int v1_2 = v14_1.size();
                    int v2 = 0;
                    while (v2 < v1_2) {
                        com.yunke.home.model.response.AudioLibrary v3_0 = v14_1.get(v2);
                        v2++;
                        com.yunke.home.model.response.AudioLibrary v3_1 = ((com.yunke.home.model.response.AudioLibrary) v3_0);
                        v0_6.add(new com.yunke.api.live.model.AudioInfo(v3_1.getId(), 0, v3_1.getName(), v3_1.getUrl(), v3_1.getDuration(), 2, 0));
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_2 = p13.x;
                    if (v14_2 != null) {
                        v14_2.g(v0_6);
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_3 = p13.x;
                    if (v14_3 != null) {
                        v14_3.z();
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v14_4 = p13.x;
                    if (v14_4 != null) {
                        v14_4.y();
                    }
                    p13.a2().H();
                    p13.B3();
                }
            }
        }
        return;
    }

    public static final synthetic boolean u0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.J;
    }

    public static synthetic void u1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.t1(p1);
        return;
    }

    public static final void u2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p4, androidx.activity.result.ActivityResult p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5.getResultCode() == -1) {
            int v5_2 = p5.getData();
            if (v5_2 != 0) {
                com.yunke.home.model.response.DigitalStreamInfoData v0_2 = ((com.yunke.home.model.response.DigitalStreamInfoData) v5_2.getParcelableExtra("data"));
                if (v0_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                    p4.b2().Q(v5_2.getIntExtra("type", 2));
                    p4.B2(v0_2);
                }
            }
        }
        return;
    }

    public static final synthetic boolean v0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0)
    {
        return p0.L;
    }

    public static final void v2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            String v3_3 = p3.getData();
            if (v3_3 != null) {
                String v3_1 = v3_3.getStringExtra("script_id");
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v0_1 = p2.z;
                if (v0_1 != null) {
                    if (v3_1 == null) {
                        v3_1 = "";
                    }
                    v0_1.A(v3_1);
                }
                p2.L3();
                p2.a2().H();
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v2_1 = p2.z;
                if (v2_1 != null) {
                    v2_1.C();
                }
            }
        }
        return;
    }

    public static final synthetic void w0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, int p1, com.yunke.api.live.model.LivePlatform p2)
    {
        p0.s2(p1, p2);
        return;
    }

    public static final void w2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p4, androidx.activity.result.ActivityResult p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5.getResultCode() == -1) {
            String v5_4 = p5.getData();
            if (v5_4 != null) {
                String v5_2 = ((com.yunke.api.home.model.SpeakInfo) v5_4.getParcelableExtra("speak_info"));
                if (v5_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
                    com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v0_1 = p4.z;
                    if (v0_1 != null) {
                        v0_1.B(v5_2.getSpeakId(), v5_2.getName(), v5_2.getVersion(), v5_2.getResourceId());
                    }
                    p4.a2().H();
                }
            }
        }
        return;
    }

    public static final synthetic void x0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, com.yunke.api.live.model.LiveInfo p1)
    {
        p0.C2(p1);
        return;
    }

    private final void x1()
    {
        if (this.a2().E()) {
            int v1_5 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
            String v2_1 = this.getString(com.yunke.home.R$string.dialog_content_no_save);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_5, "确定退出", v2_1);
            v0_1.S(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$d(this));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
            return;
        } else {
            this.requireActivity().finish();
            return;
        }
    }

    public static final void x2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p18, androidx.activity.result.ActivityResult p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "this$0");
        if (p19.getResultCode() == -1) {
            String v0_3 = p19.getData();
            if (v0_3 != null) {
                java.util.ArrayList v2_1 = v0_3.getParcelableArrayListExtra("data");
                if (v2_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    String v0_1 = v0_3.getStringExtra("component_id");
                    java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.p.t(v2_1, 10));
                    int v4_2 = v2_1.size();
                    int v5 = 0;
                    while (v5 < v4_2) {
                        com.yunke.home.model.response.VideoLibrary v6_0 = v2_1.get(v5);
                        v5++;
                        com.yunke.home.model.response.VideoLibrary v6_1 = ((com.yunke.home.model.response.VideoLibrary) v6_0);
                        v3_2.add(new com.yunke.api.live.model.VideoInfo(v6_1.getId(), v6_1.getName(), 0, v6_1.getUrl(), v6_1.getDuration(), v6_1.getWidth(), v6_1.getHeight(), 4, 0));
                    }
                    p18.T1().I(v3_2, v0_1);
                }
            }
        }
        return;
    }

    public static final synthetic com.yunke.api.live.model.VideoInfo y0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        return p0.E2(p1);
    }

    public static final void y2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p3, androidx.activity.result.ActivityResult p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p4.getResultCode() == -1) {
            String v4_6 = p4.getData();
            if (v4_6 != null) {
                String v4_2;
                if (android.os.Build$VERSION.SDK_INT < 33) {
                    v4_2 = ((com.yunke.home.model.response.PasterMaterial) v4_6.getParcelableExtra("paster_material"));
                } else {
                    v4_2 = ((com.yunke.home.model.response.PasterMaterial) com.yunke.home.ui.bgmusic.local.e.a(v4_6, "paster_material", com.yunke.home.model.response.PasterMaterial));
                }
                if ((v4_2 != null) && (!kotlin.text.StringsKt__StringsKt.W(v4_2.getUrl()))) {
                    p3.a2().t(v4_2.getUrl(), p3.p);
                    return;
                } else {
                    boolean v3_2 = p3.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v3_2, "贴片信息无效");
                }
            }
        }
        return;
    }

    private final void y3()
    {
        this.b2().L().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$1(this)));
        this.a2().B().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$2(this)));
        this.b2().G().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$3(this)));
        this.b2().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$4(this)));
        this.b2().C().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$5(this)));
        this.b2().D().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$6(this)));
        androidx.lifecycle.LiveData v0_13 = this.a2().x();
        androidx.lifecycle.LifecycleOwner v1_6 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g v4_1 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$g;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$subscribeData$7(this));
        v0_13.observe(v1_6, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.i2(p0, p1);
        return;
    }

    public static final synthetic void z0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p0, String p1)
    {
        p0.F2(p1);
        return;
    }

    public static final void z2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p3, androidx.activity.result.ActivityResult p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p4.getResultCode() == -1) {
            com.android.lib.base.utils.l v4_1;
            com.android.lib.base.utils.l v4_3 = p4.getData();
            if (v4_3 == null) {
                v4_1 = 0;
            } else {
                v4_1 = v4_3.getStringExtra("scan_result");
            }
            if ((v4_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v4_1))) {
                j4.l v0_3 = p3.w;
                if (v0_3 != null) {
                    v0_3.invoke(v4_1);
                }
            } else {
                j4.l v0_4 = p3.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_4, "扫描失败");
            }
        }
        p3.w = 0;
        return;
    }

    public final boolean A1()
    {
        if (this.e == com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
            new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper(this, this.T1()).j(com.yunke.api.live.model.LiveType.LIVE_ACTION);
            return 1;
        } else {
            return 0;
        }
    }

    public final void A3()
    {
        int v0_0 = this.Q;
        if (v0_0 != 0) {
            try {
                androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this.requireContext().getApplicationContext()).unregisterReceiver(v0_0);
            } catch (Exception) {
            }
            this.Q = 0;
        }
        return;
    }

    public final void B2(com.yunke.home.model.response.DigitalStreamInfoData p1)
    {
        this.T1().G(p1);
        return;
    }

    public final void B3()
    {
        int v0_0 = this.x;
        int v1 = 0;
        if (v0_0 != 0) {
            int v0_1 = v0_0.l();
            if ((v0_1 != 0) && ((v0_1.isEmpty() ^ 1) == 1)) {
                v1 = 1;
            }
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsAudio.a(v1);
        return;
    }

    public final void C1()
    {
        if (this.O != null) {
            int v0_4 = this.b2().K();
            if ((v0_4 != 0) && (v0_4.isOpen() == 1)) {
                this.a2().H();
                this.O = 0;
            }
        }
        return;
    }

    public final void C3()
    {
        int v0_0 = this.y;
        int v1 = 0;
        if (v0_0 != 0) {
            int v0_1 = v0_0.j();
            if ((v0_1 != 0) && ((v0_1.isEmpty() ^ 1) == 1)) {
                v1 = 1;
            }
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsMusic.a(v1);
        return;
    }

    public final void D1(String p4)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog v0_0 = this.P;
        if (v0_0 != null) {
            v0_0.p();
        }
        Boolean v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog v0_2 = new com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog(v1_4);
        v0_2.R(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$e(this, p4));
        com.lxj.xpopup.core.BasePopupView v4_7 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_2);
        this.P = v4_7;
        if (v4_7 != null) {
            v4_7.J();
        }
        return;
    }

    public final void D3()
    {
        android.widget.TextView v0_2 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvCanvasRatio;
        String v3_3 = this.m.getDisplayName();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("画布比例");
        v1_1.append(v3_3);
        v0_2.setText(v1_1.toString());
        return;
    }

    public final void E1()
    {
        this.O1().launch(new android.content.Intent(this.requireContext(), com.yunke.home.ui.timbre.ChooseSpeakerActivity));
        return;
    }

    public final com.yunke.api.live.model.VideoInfo E2(String p15)
    {
        String v2_1 = new org.json.JSONObject(p15);
        timber.log.Timber$a v15_4 = v2_1.optString("url");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_4, "optString(...)");
        String v7 = kotlin.text.StringsKt__StringsKt.T0(v15_4).toString();
        if (this.q2(v7)) {
            String v14_3 = v2_1.optString("title");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "optString(...)");
            String v14_5 = kotlin.text.StringsKt__StringsKt.T0(v14_3).toString();
            if (v14_5.length() == 0) {
                v14_5 = "扫码视频";
            }
            String v5 = v14_5;
            long v8_0 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "toString(...)");
            return new com.yunke.api.live.model.VideoInfo(kotlin.text.t.B(v8_0, "-", "", 0, 4, 0), v5, 0, v7, 0, 0, 0, 100, 0);
        } else {
            return 0;
        }
    }

    public final void E3()
    {
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsRatio.a(kotlin.jvm.internal.Intrinsics.areEqual(this.C, Boolean.TRUE));
        return;
    }

    public final int F1()
    {
        if (this.l != null) {
            int v4_6 = this.T1().V().iterator();
            do {
                int v0_2;
                com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine v2_0 = 0;
                if (!v4_6.hasNext()) {
                    v0_2 = 0;
                    break;
                } else {
                    v0_2 = v4_6.next();
                }
            } while(!(((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v0_2) instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine));
            if ((v0_2 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine)) {
                v2_0 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine) v0_2);
            }
            if (v2_0 != null) {
                int v4_2 = v2_0.U();
                if (v4_2 != 0) {
                    return v4_2.getPush_status();
                }
            }
            return 3;
        } else {
            return 3;
        }
    }

    public final void F2(String p9)
    {
        int v0_0 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_0), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$performSaveConfig$1(this, p9, 0), 3, 0);
        return;
    }

    public final void F3()
    {
        if ((this.b2().F() == null) && ((this.b2().F() != null) || (this.b2().E() <= 0))) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsDuration.a(v0_3);
        return;
    }

    public final void G1(String p18)
    {
        this.a2().Q(this.T1().W());
        java.util.List v8 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((java.util.Collection) this.a2().y().getValue()));
        int v1_3 = this.y;
        if (v1_3 != 0) {
            int v1_5 = v1_3.k();
            if (v1_5 != 0) {
                v8.add(v1_5);
            }
        }
        int v1_6 = this.x;
        if (v1_6 != 0) {
            int v1_7 = v1_6.m();
            if (v1_7 != 0) {
                v8.add(v1_7);
            }
        }
        int v1_8 = this.z;
        if (v1_8 != 0) {
            int v1_9 = v1_8.q();
            if (v1_9 != 0) {
                v8.add(v1_9);
            }
        }
        com.yunke.api.live.model.RatioType v12_0 = this.F1();
        this.K2();
        int v1_10 = v8.iterator();
        do {
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_2;
            String v3_0 = 0;
            if (!v1_10.hasNext()) {
                v2_2 = 0;
                break;
            } else {
                v2_2 = v1_10.next();
            }
        } while(!(((com.yunke.api.studio.model.BaseComponent) v2_2) instanceof com.yunke.api.studio.model.DigitalPersonComponent));
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_3;
        if (!(v2_2 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
            v2_3 = 0;
        } else {
            v2_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v2_2);
        }
        int v9_0;
        if (v2_3 == null) {
            v9_0 = 0;
        } else {
            v9_0 = new com.yunke.home.model.response.DigitalStreamInfoData(v2_3.getRoomId(), v2_3.getUrl(), v12_0, v2_3.getScriptId(), v2_3.getRoomName(), v2_3.getHbxUseInteractionType(), v2_3.getDigitalPersonType());
        }
        int v1_14;
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_5 = this.b2();
        int v6_0 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.C, v6_0)) {
            v1_14 = 0;
        } else {
            v1_14 = this.B;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.C, v6_0)) {
            v3_0 = this.A;
        }
        v2_5.T(p18, this.h, this.i, v1_14, v3_0, v8, v9_0, this.H, this.e, this.m.toRatioType(), this.E, this.F);
        return;
    }

    public final void G2()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio v0_4;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio v0_0 = this.getArguments();
        if (v0_0 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_0.getString("key_live_config_json");
        }
        if (v0_4 == null) {
            v0_4 = "";
        }
        if (!kotlin.text.StringsKt__StringsKt.W(v0_4)) {
            try {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio v0_1 = com.yunke.base.utils.ComponentParser.a.e(v0_4);
            } catch (Object v3_3) {
                Object v3_2 = kotlin.Result.constructor-impl(kotlin.e.a(v3_3));
                Object v3_5 = kotlin.Result.exceptionOrNull-impl(v3_2);
                if (v3_5 != null) {
                    Object[] v1_5 = new Object[0];
                    timber.log.Timber.a.t(v3_5, "preloadCanvasRatio failed", v1_5);
                }
            }
            if (v0_1 != null) {
                Object[] v1_2 = v0_1.getCanvasWidth();
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio v0_2 = v0_1.getCanvasHeight();
                if ((v1_2 > null) && (v0_2 > null)) {
                    this.m = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.Companion.fromSize(v1_2, v0_2);
                }
                v3_2 = kotlin.Result.constructor-impl(kotlin.l.a);
            } else {
            }
        }
        return;
    }

    public final void G3(int p4, int p5, boolean p6)
    {
        int v4_1;
        int v0 = 0;
        if (p4 != 1) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        int v5_1 = kotlin.ranges.a.l(p5, 0, 100);
        if ((this.E != v4_1) || (this.F != v5_1)) {
            v0 = 1;
        }
        this.E = v4_1;
        this.F = v5_1;
        this.H3();
        if ((v0 != 0) && (p6)) {
            this.a2().H();
        }
        return;
    }

    public final void H1(String p18, long p19)
    {
        this.a2().Q(this.T1().W());
        java.util.List v10 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((java.util.Collection) this.a2().y().getValue()));
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_3 = this.y;
        if (v1_3 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_5 = v1_3.k();
            if (v1_5 != null) {
                v10.add(v1_5);
            }
        }
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_6 = this.x;
        if (v1_6 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_7 = v1_6.m();
            if (v1_7 != null) {
                v10.add(v1_7);
            }
        }
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_8 = this.z;
        if (v1_8 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_9 = v1_8.q();
            if (v1_9 != null) {
                v10.add(v1_9);
            }
        }
        String v5_0 = this.F1();
        this.K2();
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_10 = v10.iterator();
        do {
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_3;
            int v11_0 = 0;
            if (!v1_10.hasNext()) {
                v2_3 = 0;
                break;
            } else {
                v2_3 = v1_10.next();
            }
        } while(!(((com.yunke.api.studio.model.BaseComponent) v2_3) instanceof com.yunke.api.studio.model.DigitalPersonComponent));
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_4;
        if (!(v2_3 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
            v2_4 = 0;
        } else {
            v2_4 = ((com.yunke.api.studio.model.DigitalPersonComponent) v2_3);
        }
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_5;
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = new com.yunke.home.model.response.DigitalStreamInfoData(v2_4.getRoomId(), v2_4.getUrl(), v5_0, v2_4.getScriptId(), v2_4.getRoomName(), v2_4.getHbxUseInteractionType(), v2_4.getDigitalPersonType());
        }
        String v3_6;
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v1_12 = this.b2();
        int v6_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.C, v6_1)) {
            v3_6 = 0;
        } else {
            v3_6 = this.B;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.C, v6_1)) {
            v11_0 = this.A;
        }
        v1_12.U(p18, this.h, this.i, v3_6, v11_0, p19, v10, v2_5, this.H, this.e, this.m.toRatioType(), this.E, this.F);
        return;
    }

    public final void H2()
    {
        if (!this.a2().E()) {
            String v0_5 = this.g;
            if ((v0_5 != null) && (v0_5.length() != 0)) {
                String v0_1 = this.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                this.D1(v0_1);
                return;
            }
        }
        this.J = 1;
        this.I = 0;
        this.O2();
        return;
    }

    public final void H3()
    {
        android.widget.ImageView v0_0 = this.getVb();
        int v1 = 1;
        if (this.E != 1) {
            v1 = 0;
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) v0_0).ivToolsMic.setSelected(v1);
        return;
    }

    public final int I2()
    {
        String v0_4 = this.b2().F();
        if ((v0_4 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_4))) {
            int v1_1 = this.y1(v0_4);
            if (v1_1 > 0) {
                this.b2().P(v1_1);
                Object[] v2_1 = new StringBuilder();
                v2_1.append("重新计算时长: componentId=");
                v2_1.append(v0_4);
                v2_1.append(", duration=");
                v2_1.append(v1_1);
                v2_1.append(" 秒");
                Object[] v2_3 = new Object[0];
                timber.log.Timber.a.a(v2_1.toString(), v2_3);
            }
            return v1_1;
        } else {
            return this.b2().E();
        }
    }

    public final void I3()
    {
        com.yunke.api.live.model.LivePlatform v0_0 = com.yunke.base.utils.o.a;
        if (!v0_0.c()) {
            if (!v0_0.d()) {
                if ((com.yunke.base.utils.DeviceBrandUtil.a.h()) && (this.V1() != com.yunke.api.live.model.LivePlatform.WX_VIDEO)) {
                    androidx.appcompat.widget.LinearLayoutCompat v3_6 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsMic;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "layoutToolsMic");
                    x.c.r(v3_6);
                    return;
                }
            } else {
                if (this.V1() == com.yunke.api.live.model.LivePlatform.DY) {
                    v3_6 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsMic;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "layoutToolsMic");
                    x.c.r(v3_6);
                    return;
                }
            }
            androidx.appcompat.widget.LinearLayoutCompat v3_3 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsMic;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "layoutToolsMic");
            x.c.e(v3_3);
            return;
        }
        v3_6 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsMic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "layoutToolsMic");
        x.c.r(v3_6);
        return;
    }

    public final kotlin.Pair J1(int p5)
    {
        Integer v5_1 = Integer.valueOf(p5);
        int v1_0 = 0;
        if (v5_1.intValue() <= 0) {
            v5_1 = 0;
        }
        Integer v5_8;
        if (v5_1 == null) {
            Integer v5_5 = Integer.valueOf(((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).getRoot().getWidth());
            if (v5_5.intValue() > 0) {
                v1_0 = v5_5;
            }
            if (v1_0 == 0) {
                v5_8 = this.getResources().getDisplayMetrics().widthPixels;
            } else {
                v5_8 = v1_0.intValue();
            }
        } else {
            v5_8 = v5_1.intValue();
        }
        int v0_8;
        Integer v5_9 = this.I1(v5_8);
        int v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$a.b[this.m.ordinal()];
        if (v0_4 == 1) {
            v0_8 = k4.b.b(((((float) v5_9) / 1091567616) * 1098907648));
        } else {
            if (v0_4 == 2) {
                v0_8 = k4.b.b(((((float) v5_9) / 1098907648) * 1091567616));
            } else {
                if (v0_4 != 3) {
                    kotlin.NoWhenBranchMatchedException v4_1 = new kotlin.NoWhenBranchMatchedException;
                    v4_1();
                    throw v4_1;
                } else {
                    v0_8 = k4.b.b(((((float) v5_9) / 1082130432) * 1077936128));
                }
            }
        }
        return kotlin.f.a(Integer.valueOf(v5_9), Integer.valueOf(this.L2(v0_8)));
    }

    public final void J2()
    {
        if (this.Q == null) {
            this.Q = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$registerSaveAndExitForTimerTaskReceiver$1(this);
            androidx.localbroadcastmanager.content.LocalBroadcastManager v0_1 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(this.requireContext().getApplicationContext());
            android.content.BroadcastReceiver v3_1 = this.Q;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            v0_1.registerReceiver(v3_1, new android.content.IntentFilter("com.yunke.home.action.SAVE_AND_EXIT_FOR_TIMER_TASK"));
            return;
        } else {
            return;
        }
    }

    public final void J3()
    {
        int v0_1 = this.b2().c();
        int v1 = 0;
        if ((v0_1 != 0) && ((v0_1.isEmpty() ^ 1) == 1)) {
            v1 = 1;
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsReply.a(v1);
        return;
    }

    public final androidx.activity.result.ActivityResultLauncher K1()
    {
        int v0_1 = this.r;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseAudioLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void K2()
    {
        if (this.l != null) {
            this.T1().o0();
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine v0_2 = this.y;
        if (v0_2 != null) {
            v0_2.r();
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine v0_3 = this.x;
        if (v0_3 != null) {
            v0_3.r();
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v1_1 = this.z;
        if (v1_1 != null) {
            v1_1.x();
        }
        return;
    }

    public final void K3()
    {
        if (!this.G) {
            int v0_14 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutSafeAreaLeft;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "layoutSafeAreaLeft");
            x.c.e(v0_14);
            int v0_3 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutSafeAreaRight;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "layoutSafeAreaRight");
            x.c.e(v0_3);
            ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).ivToolsShowSafeArea.setImageResource(com.yunke.home.R$drawable.icon_tool_hide_area);
            return;
        } else {
            int v0_7 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutSafeAreaLeft;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutSafeAreaLeft");
            x.c.r(v0_7);
            int v0_10 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutSafeAreaRight;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "layoutSafeAreaRight");
            x.c.r(v0_10);
            ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).ivToolsShowSafeArea.setImageResource(com.yunke.home.R$drawable.icon_tool_show_area);
            return;
        }
    }

    public final androidx.activity.result.ActivityResultLauncher L1()
    {
        int v0_1 = this.q;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseBgMusicLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void L3()
    {
        com.yunke.home.view.ToolButtonWithBadge v0_0 = this.getVb();
        boolean v3_1 = this.z;
        int v1 = 0;
        if ((v3_1) && (v3_1.s() == 1)) {
            v1 = 1;
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) v0_0).tvToolsScript.a(v1);
        return;
    }

    public final androidx.activity.result.ActivityResultLauncher M1()
    {
        int v0_1 = this.s;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseDigitalPersonLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void M2(j4.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onExitDone");
        String v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.android.lib.base.utils.l.a.b(v1_1, "直播任务已开始，将自动保存并退出");
        if (!this.a2().E()) {
            int v0_3 = this.g;
            if ((v0_3 != 0) && (v0_3.length() != 0)) {
                int v0_6 = this.getView();
                if (v0_6 != 0) {
                    v0_6.post(new com.yunke.home.ui.liveStream.quicklive.studio.c0(p4));
                }
                com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
                return;
            }
        }
        this.L = 1;
        this.M = p4;
        int v4_2 = this.N;
        if ((v4_2 == 0) || (kotlin.text.StringsKt__StringsKt.W(v4_2))) {
            int v4_5 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "toString(...)");
            int v4_6 = kotlin.text.v.d1(v4_5, 4);
            int v0_11 = new StringBuilder();
            v0_11.append("我的直播间-");
            v0_11.append(v4_6);
            this.N = v0_11.toString();
        }
        int v4_8 = this.N;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
        this.F2(v4_8);
        return;
    }

    public final void M3()
    {
        boolean v0_1 = this.b2().K();
        int v1 = 0;
        if ((v0_1) && (v0_1.isOpen() == 1)) {
            v1 = 1;
        }
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsMakeMoney.a(v1);
        return;
    }

    public final androidx.activity.result.ActivityResultLauncher N1()
    {
        int v0_1 = this.t;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseScriptLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void N3()
    {
        if (this.e != com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
            com.yunke.home.view.ToolButtonWithBadge v0_18 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsScript;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "tvToolsScript");
            x.c.e(v0_18);
            com.yunke.home.view.ToolButtonWithBadge v0_3 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).viewAudioLine;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "viewAudioLine");
            x.c.e(v0_3);
            com.yunke.home.view.ToolButtonWithBadge v0_6 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsAudio;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "tvToolsAudio");
            x.c.r(v0_6);
        } else {
            com.yunke.home.view.ToolButtonWithBadge v0_9 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsScript;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "tvToolsScript");
            x.c.r(v0_9);
            com.yunke.home.view.ToolButtonWithBadge v0_12 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).viewAudioLine;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "viewAudioLine");
            x.c.e(v0_12);
            com.yunke.home.view.ToolButtonWithBadge v0_15 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsAudio;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "tvToolsAudio");
            x.c.e(v0_15);
        }
        this.L3();
        return;
    }

    public final androidx.activity.result.ActivityResultLauncher O1()
    {
        int v0_1 = this.u;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseSpeakerForScriptLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void O2()
    {
        String v0_0 = this.N;
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            String v0_2 = this.N;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            this.F2(v0_2);
            return;
        } else {
            this.r3();
            return;
        }
    }

    public final androidx.activity.result.ActivityResultLauncher P1()
    {
        int v0_1 = this.n;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseVideoLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void P2()
    {
        j1.f.c(this).e(k1.d.c()).h(1).l(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$h(this));
        return;
    }

    public final int Q1()
    {
        int v0_1 = this.b2().F();
        if ((v0_1 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v0_1))) {
            int v0_2 = this.y1(v0_1);
            if (v0_2 <= 0) {
                return this.b2().E();
            } else {
                return v0_2;
            }
        } else {
            return this.b2().E();
        }
    }

    public final void Q2(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.r = p2;
        return;
    }

    public final void R2(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.q = p2;
        return;
    }

    public final int S1()
    {
        return this.k;
    }

    public final void S2(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.s = p2;
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper T1()
    {
        int v0_1 = this.l;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("layerUIHelper");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void T2(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.t = p2;
        return;
    }

    public final int U1()
    {
        return this.j;
    }

    public final void U2(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.u = p2;
        return;
    }

    public final com.yunke.api.live.model.LivePlatform V1()
    {
        int v0_1 = this.c;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("livePlatform");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void V2(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.n = p2;
        return;
    }

    public final com.yunke.api.live.model.LiveType W1()
    {
        return this.a;
    }

    public final void W2()
    {
        Boolean v2_1 = new java.util.ArrayList();
        boolean v3_0 = 0;
        int v5_0 = 0;
        if (this.l != null) {
            com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog v0_1 = this.T1().V().iterator();
            while (v0_1.hasNext()) {
                Integer v6_1 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v0_1.next());
                if ((v6_1 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine)) {
                    Integer v6_3;
                    Integer v6_2 = v6_1.c();
                    if (!(v6_2 instanceof com.yunke.api.studio.model.VideoComponent)) {
                        v6_3 = 0;
                    } else {
                        v6_3 = ((com.yunke.api.studio.model.VideoComponent) v6_2);
                    }
                    if (v6_3 != null) {
                        int v7_3 = v6_3.getVideoList().iterator();
                        com.yunke.api.live.model.RoomType v8_3 = 0;
                        while (v7_3.hasNext()) {
                            v8_3 += ((com.yunke.api.live.model.VideoInfo) v7_3.next()).getDuration();
                        }
                        com.yunke.api.live.model.RoomType v8_4 = (v8_3 / ((long) 1000));
                        if (v8_4 > 0) {
                            v2_1.add(new com.yunke.home.ui.liveStream.quicklive.x0(v6_3.getId(), v6_3.getName(), ((int) v8_4)));
                        }
                    }
                }
            }
        }
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog v0_3;
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog v0_2 = this.x;
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.m();
        }
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog v0_5;
        if (v0_3 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_3.getId();
        }
        int v4;
        Integer v6_6 = this.x;
        int v7_7 = 0;
        if (v6_6 == null) {
            v4 = 0;
        } else {
            Integer v6_7 = v6_6.l();
            if (v6_7 == null) {
            } else {
                Integer v6_8 = v6_7.iterator();
                while (v6_8.hasNext()) {
                    v3_0 += ((com.yunke.api.live.model.AudioInfo) v6_8.next()).getDuration();
                }
                v4 = ((int) (v3_0 / ((long) 1000)));
            }
        }
        Boolean v1_4 = this.b2().F();
        if (v1_4 == null) {
            v1_4 = 0;
        } else {
            if (!v2_1.isEmpty()) {
                boolean v3_3 = v2_1.size();
                while (v7_7 < v3_3) {
                    Integer v6_9 = v2_1.get(v7_7);
                    v7_7++;
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.x0) v6_9).a(), v1_4)) {
                        boolean v3_5 = v0_5;
                        Integer v6_13 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "requireContext(...)");
                        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog v0_7 = new com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog(v6_13);
                        Integer v6_15 = this.b2().E();
                        if (this.e == com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
                            v5_0 = Integer.valueOf(14400);
                        }
                        v0_7.a0(v6_15, v2_1, v3_5, v4, v1_4, v5_0);
                        v0_7.b0(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$i(this));
                        new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_7).J();
                        return;
                    }
                }
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, v1_4)) {
            }
        }
    }

    public final com.yunke.api.studio.model.NewShopCarRuleVO X1()
    {
        if (this.b2().K() == null) {
            this.b2().R(new com.yunke.api.studio.model.NewShopCarRuleVO(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, this.a, 0, 24575, 0));
        }
        com.yunke.api.studio.model.NewShopCarRuleVO v1_20;
        com.yunke.api.studio.model.NewShopCarRuleVO v1_19 = this.b2().K();
        java.util.ArrayList v2_1 = 0;
        if (v1_19 == null) {
            v1_20 = 0;
        } else {
            v1_20 = v1_19.getProductAudioComponent();
        }
        if (v1_20 == null) {
            com.yunke.api.studio.model.NewShopCarRuleVO v1_22 = this.x;
            if (v1_22 != null) {
                com.yunke.api.studio.model.NewShopCarRuleVO v1_23 = v1_22.m();
                if (v1_23 != null) {
                    Object v4_10 = v1_23.getId();
                    String v5_3 = v1_23.getName();
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_24 = v1_23.getAudioLibraryList();
                    com.yunke.api.studio.model.ShopCarProductComponentVO v6_30 = new java.util.ArrayList(kotlin.collections.p.t(v1_24, 10));
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_25 = v1_24.iterator();
                    while (v1_25.hasNext()) {
                        v6_30.add(new com.yunke.api.studio.model.ShopCarProductComponentVO(0, ((com.yunke.api.live.model.AudioInfo) v1_25.next()), 0, 5, 0));
                    }
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_27 = new com.yunke.api.studio.model.ShopCarProductComponent(v6_30, v4_10, v5_3);
                    Object v4_12 = this.b2().K();
                    if (v4_12 != null) {
                        v4_12.setProductAudioComponent(v1_27);
                    }
                }
            }
        }
        com.yunke.api.studio.model.NewShopCarRuleVO v1_31;
        com.yunke.api.studio.model.NewShopCarRuleVO v1_30 = this.b2().K();
        if (v1_30 == null) {
            v1_31 = 0;
        } else {
            v1_31 = v1_30.getProductComponent1();
        }
        if (v1_31 == null) {
            com.yunke.api.studio.model.NewShopCarRuleVO v1_33 = this.T1().V();
            Object v4_14 = new java.util.ArrayList();
            com.yunke.api.studio.model.NewShopCarRuleVO v1_34 = v1_33.iterator();
            while (v1_34.hasNext()) {
                String v5_2 = v1_34.next();
                com.yunke.api.studio.model.ShopCarProductComponentVO v6_27 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v5_2);
                if (((v6_27 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine)) || ((v6_27 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine))) {
                    v4_14.add(v5_2);
                }
            }
            if (!v4_14.isEmpty()) {
                com.yunke.api.studio.model.NewShopCarRuleVO v1_39 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v4_14.get(0)).c();
                if (v1_39 != null) {
                    com.yunke.api.studio.model.ShopCarProductComponentVO v6_1;
                    if (!(v1_39 instanceof com.yunke.api.studio.model.VideoComponent)) {
                        if (!(v1_39 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                            v6_1 = kotlin.collections.o.j();
                        } else {
                            int v8_0 = v1_39.getId();
                            com.yunke.api.studio.model.ShopCarProductComponentVO v6_3 = ((com.yunke.api.studio.model.DigitalPersonComponent) v1_39);
                            int v9_0 = v6_3.getRoomName();
                            if (v9_0 == 0) {
                                v9_0 = "数字人";
                            }
                            v6_1 = kotlin.collections.n.e(new com.yunke.api.live.model.VideoInfo(v8_0, v9_0, 0, v6_3.getUrl(), 0, 0, 0, 100, 0));
                        }
                    } else {
                        v6_1 = ((com.yunke.api.studio.model.VideoComponent) v1_39).getVideoList();
                    }
                    int v8_1;
                    com.yunke.api.live.model.VideoInfo v7_2 = v1_39.getId();
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_0 = v1_39.getName();
                    if (v6_1 == null) {
                        v8_1 = 0;
                    } else {
                        v8_1 = new java.util.ArrayList(kotlin.collections.p.t(v6_1, 10));
                        com.yunke.api.studio.model.ShopCarProductComponentVO v6_6 = v6_1.iterator();
                        while (v6_6.hasNext()) {
                            v8_1.add(new com.yunke.api.studio.model.ShopCarProductComponentVO(((com.yunke.api.live.model.VideoInfo) v6_6.next()), 0, 0, 6, 0));
                        }
                    }
                    com.yunke.api.studio.model.ShopCarProductComponentVO v6_8 = new com.yunke.api.studio.model.ShopCarProductComponent(v8_1, v7_2, v1_0);
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_2 = this.b2().K();
                    if (v1_2 != null) {
                        v1_2.setProductComponent1(v6_8);
                    }
                }
            }
            if (v4_14.size() > 1) {
                com.yunke.api.studio.model.NewShopCarRuleVO v1_6 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v4_14.get(1)).c();
                if (v1_6 != null) {
                    com.yunke.api.studio.model.ShopCarProductComponentVO v6_13;
                    if (!(v1_6 instanceof com.yunke.api.studio.model.VideoComponent)) {
                        if (!(v1_6 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                            v6_13 = kotlin.collections.o.j();
                        } else {
                            int v8_3 = v1_6.getId();
                            com.yunke.api.studio.model.ShopCarProductComponentVO v6_15 = ((com.yunke.api.studio.model.DigitalPersonComponent) v1_6);
                            int v9_3 = v6_15.getRoomName();
                            if (v9_3 == 0) {
                                v9_3 = "数字人";
                            }
                            v6_13 = kotlin.collections.n.e(new com.yunke.api.live.model.VideoInfo(v8_3, v9_3, 0, v6_15.getUrl(), 0, 0, 0, 100, 0));
                        }
                    } else {
                        v6_13 = ((com.yunke.api.studio.model.VideoComponent) v1_6).getVideoList();
                    }
                    int v8_5;
                    com.yunke.api.live.model.VideoInfo v7_6 = v1_6.getId();
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_7 = v1_6.getName();
                    if (v6_13 == null) {
                        v8_5 = 0;
                    } else {
                        v8_5 = new java.util.ArrayList(kotlin.collections.p.t(v6_13, 10));
                        com.yunke.api.studio.model.ShopCarProductComponentVO v6_18 = v6_13.iterator();
                        while (v6_18.hasNext()) {
                            v8_5.add(new com.yunke.api.studio.model.ShopCarProductComponentVO(((com.yunke.api.live.model.VideoInfo) v6_18.next()), 0, 0, 6, 0));
                        }
                    }
                    com.yunke.api.studio.model.ShopCarProductComponentVO v6_20 = new com.yunke.api.studio.model.ShopCarProductComponent(v8_5, v7_6, v1_7);
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_10 = this.b2().K();
                    if (v1_10 != null) {
                        v1_10.setProductComponent2(v6_20);
                    }
                }
            }
            if (v4_14.size() > 2) {
                com.yunke.api.studio.model.NewShopCarRuleVO v1_14 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v4_14.get(2)).c();
                if (v1_14 != null) {
                    Object v4_3;
                    if (!(v1_14 instanceof com.yunke.api.studio.model.VideoComponent)) {
                        if (!(v1_14 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                            v4_3 = kotlin.collections.o.j();
                        } else {
                            com.yunke.api.live.model.VideoInfo v7_7 = v1_14.getId();
                            Object v4_5 = ((com.yunke.api.studio.model.DigitalPersonComponent) v1_14);
                            int v8_7 = v4_5.getRoomName();
                            if (v8_7 == 0) {
                                v8_7 = "数字人";
                            }
                            v4_3 = kotlin.collections.n.e(new com.yunke.api.live.model.VideoInfo(v7_7, v8_7, 0, v4_5.getUrl(), 0, 0, 0, 100, 0));
                        }
                    } else {
                        v4_3 = ((com.yunke.api.studio.model.VideoComponent) v1_14).getVideoList();
                    }
                    String v5_1 = v1_14.getId();
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_15 = v1_14.getName();
                    if (v4_3 != null) {
                        v2_1 = new java.util.ArrayList(kotlin.collections.p.t(v4_3, 10));
                        com.yunke.api.studio.model.ShopCarProductComponent v3_2 = v4_3.iterator();
                        while (v3_2.hasNext()) {
                            v2_1.add(new com.yunke.api.studio.model.ShopCarProductComponentVO(((com.yunke.api.live.model.VideoInfo) v3_2.next()), 0, 0, 6, 0));
                        }
                    }
                    com.yunke.api.studio.model.ShopCarProductComponent v3_4 = new com.yunke.api.studio.model.ShopCarProductComponent(v2_1, v5_1, v1_15);
                    com.yunke.api.studio.model.NewShopCarRuleVO v1_17 = this.b2().K();
                    if (v1_17 != null) {
                        v1_17.setProductComponent3(v3_4);
                    }
                }
            }
        }
        com.yunke.api.studio.model.NewShopCarRuleVO v0_2 = this.b2().K();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        return v0_2;
    }

    public final void X2(int p1)
    {
        this.k = p1;
        return;
    }

    public final androidx.activity.result.ActivityResultLauncher Y1()
    {
        int v0_1 = this.o;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("pickPasterLauncher");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void Y2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.l = p2;
        return;
    }

    public final String Z1()
    {
        return this.g;
    }

    public final void Z2(int p1)
    {
        this.j = p1;
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel a2()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel) this.d.getValue());
    }

    public final void a3(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel b2()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel) this.b.getValue());
    }

    public final void b3(androidx.activity.result.ActivityResultLauncher p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.o = p2;
        return;
    }

    public final void c2()
    {
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnStartLive.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.o(this));
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnTimerStart.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.p(this));
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnSave.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.q(this));
        return;
    }

    public final void c3(com.yunke.api.studio.model.StudioLiveConfig p2)
    {
        this.N = p2.getName();
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnBack.setText(p2.getName());
        return;
    }

    public final void d3()
    {
        this.getParentFragmentManager().setFragmentResultListener("request_key_exit_studio", this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.studio.l(this));
        return;
    }

    public final void f3()
    {
        boolean v0_1;
        boolean v0_0 = this.x;
        if (!v0_0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.l();
        }
        if ((this.x != null) && ((v0_1) && (!v0_1.isEmpty()))) {
            com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine v2_1 = this.x;
            if (v2_1 != null) {
                v2_1.y();
            }
            return;
        } else {
            this.p1();
            return;
        }
    }

    public final void g2()
    {
        this.Y2(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper(this));
        this.T1().Y(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initLayer$1(this));
        this.T1().D0();
        return;
    }

    public final void g3()
    {
        boolean v0_1;
        boolean v0_0 = this.y;
        if (!v0_0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.j();
        }
        if ((this.y != null) && ((v0_1) && (!v0_1.isEmpty()))) {
            com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine v2_1 = this.y;
            if (v2_1 != null) {
                v2_1.z();
            }
            return;
        } else {
            this.q1();
            return;
        }
    }

    public final void h2()
    {
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsComponent.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.n(this));
        com.yunke.home.view.ToolButtonWithBadge v1_0 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsAudio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "tvToolsAudio");
        x.c.n(v1_0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initLeftToolbar$2(this), 1, 0);
        com.yunke.home.view.ToolButtonWithBadge v1_1 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsScript;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvToolsScript");
        x.c.n(v1_1, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initLeftToolbar$3(this), 1, 0);
        com.yunke.home.view.ToolButtonWithBadge v1_2 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsMusic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "tvToolsMusic");
        x.c.n(v1_2, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initLeftToolbar$4(this), 1, 0);
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsBackground.a(1);
        com.yunke.home.view.ToolButtonWithBadge v1_5 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsBackground;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "tvToolsBackground");
        x.c.n(v1_5, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initLeftToolbar$5(this), 1, 0);
        this.N3();
        return;
    }

    public final void h3()
    {
        y1.a$a v1_5 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseTwoItemDialog v0_1 = new com.yunke.home.ui.dialog.ChooseTwoItemDialog(v1_5, "选择背景图片", "默认", "手机相册", "贴片库");
        v0_1.X(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1(this, v0_1));
        com.lxj.xpopup.core.BasePopupView v6_2 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).i(v6_2).p(Boolean.FALSE).h(0).j(v6_2).k(0).o(0).d(v0_1).J();
        return;
    }

    public final void i3(int p14)
    {
        int v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseSinglePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseSinglePlatformDialog(v1_2);
        com.yunke.api.live.model.LivePlatform v5 = com.yunke.api.live.model.LivePlatform.XHS;
        com.yunke.api.live.model.LivePlatform v7 = com.yunke.api.live.model.LivePlatform.PDD;
        com.yunke.api.live.model.LivePlatform v9 = com.yunke.api.live.model.LivePlatform.MT;
        com.yunke.api.live.model.LivePlatform v11 = com.yunke.api.live.model.LivePlatform.SHOPEE;
        v0_1.setData(kotlin.collections.o.m(new com.yunke.api.live.model.LivePlatform[] {com.yunke.api.live.model.LivePlatform.DY, com.yunke.api.live.model.LivePlatform.LAZADA})));
        v0_1.R(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$j(this, p14));
        com.lxj.xpopup.core.BasePopupView v13_2 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).i(v13_2).p(Boolean.FALSE).h(0).j(v13_2).k(0).o(0).d(v0_1).J();
        return;
    }

    public final void j2()
    {
        String v0_0 = a3.a.a;
        androidx.appcompat.widget.LinearLayoutCompat v1_0 = this.V1();
        long v2_4 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "tvStart");
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnStartLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "btnStartLive");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initPlatform$1 v4_3 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).btnTimerStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "btnTimerStart");
        v0_0.e(v1_0, v2_4, v3_2, v4_3);
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).ivToolsPlatform.setImageResource(v0_0.c(this.V1()));
        this.I3();
        androidx.appcompat.widget.LinearLayoutCompat v1_4 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsLeft3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "layoutToolsLeft3");
        x.c.n(v1_4, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initPlatform$1(this), 1, 0);
        return;
    }

    public final void k2()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.t v1_2 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsDuration;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "tvToolsDuration");
        x.c.n(v1_2, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initRightToolbar$1(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.t v1_0 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsReply;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "tvToolsReply");
        x.c.n(v1_0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initRightToolbar$2(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.t v1_1 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsMakeMoney;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvToolsMakeMoney");
        x.c.n(v1_1, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initRightToolbar$3(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.t v1_3 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).tvToolsRatio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvToolsRatio");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$initRightToolbar$4(this), 1, 0);
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsClearScreen.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.r(this));
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsShowSafeArea.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.s(this));
        this.H3();
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).layoutToolsMic.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.t(this));
        return;
    }

    public final void k3(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p4)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$l v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseShopeePlatformDialog(v1_2);
        v0_1.T(com.yunke.home.data.HomeRepository.Companion.getShopeeVersionList(), this.R1().s());
        v0_1.U(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$l(this, p4));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }

    public final void m3()
    {
        int v2_0;
        y1.a$a v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        if (this.e == com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog(v1_2, v2_0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showComponentDialog$dialog$1(this))).J();
        return;
    }

    public final void n3()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$o v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        y1.a$a v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.EditLiveCoverDialog(v1_4, this.V1(), this.B, this.A, this.C);
        v0_1.d0(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$n(this));
        this.D = v0_1;
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).s(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$o(this)).d(this.D).J();
        return;
    }

    public final void o3(boolean p12)
    {
        Boolean v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        Boolean v1_1 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v11_5 = new y1.a$a(this.requireContext()).m(1).j(v1_1).n(1).l(v1_1).d(new com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog(v1_0, 0, "选择来源", "相册", "贴片库", 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showImageSourceDialog$dialog$1(this, p12), 98, 0));
        if (v11_5 != null) {
            v11_5.J();
        }
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        androidx.activity.result.ActivityResultLauncher v3_23 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.u(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "registerForActivityResult(...)");
        this.V2(v3_23);
        androidx.activity.result.ActivityResultLauncher v3_4 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.v(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "registerForActivityResult(...)");
        this.b3(v3_4);
        androidx.activity.result.ActivityResultLauncher v3_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.w(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "registerForActivityResult(...)");
        this.v = v3_8;
        androidx.activity.result.ActivityResultLauncher v3_11 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.x(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "registerForActivityResult(...)");
        this.R2(v3_11);
        androidx.activity.result.ActivityResultLauncher v3_14 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.y(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "registerForActivityResult(...)");
        this.Q2(v3_14);
        androidx.activity.result.ActivityResultLauncher v3_17 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.z(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "registerForActivityResult(...)");
        this.S2(v3_17);
        androidx.activity.result.ActivityResultLauncher v3_20 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.a0(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_20, "registerForActivityResult(...)");
        this.T2(v3_20);
        androidx.activity.result.ActivityResultLauncher v3_24 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.quicklive.studio.b0(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_24, "registerForActivityResult(...)");
        this.U2(v3_24);
        return;
    }

    public void onDestroyView()
    {
        this.A3();
        super.onDestroyView();
        this.K2();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper v0_2 = this.y;
        if (v0_2 != null) {
            v0_2.r();
        }
        this.y = 0;
        Object[] v1_3 = this.x;
        if (v1_3 != null) {
            v1_3.r();
        }
        this.x = 0;
        Object[] v1_0 = this.z;
        if (v1_0 != null) {
            v1_0.x();
        }
        this.z = 0;
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.a("onDestroyView", v1_2);
        if (this.l != null) {
            this.T1().o0();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.M3();
        this.E3();
        this.C1();
        if (com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
            int v1_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_0, "直播中，将自动退出编辑直播间");
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.d3();
        androidx.constraintlayout.widget.ConstraintLayout v2_14 = this.requireActivity().getOnBackPressedDispatcher();
        com.yunke.home.ui.liveStream.quicklive.studio.k v3_8 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getViewLifecycleOwner(...)");
        v2_14.addCallback(v3_8, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$onViewCreated$1(this));
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = this.getArguments();
        com.yunke.home.ui.liveStream.quicklive.studio.k v3_1 = 0;
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getSerializable("live_platform");
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_3;
        if (!(v2_2 instanceof com.yunke.api.live.model.LivePlatform)) {
            v2_3 = 0;
        } else {
            v2_3 = ((com.yunke.api.live.model.LivePlatform) v2_2);
        }
        if (v2_3 == null) {
            v2_3 = com.yunke.api.live.model.LivePlatform.DY;
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_5;
        this.a3(v2_3);
        androidx.constraintlayout.widget.ConstraintLayout v2_4 = this.getArguments();
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = v2_4.getSerializable("live_template");
        }
        if ((v2_5 instanceof com.yunke.api.live.model.LiveType)) {
            v3_1 = ((com.yunke.api.live.model.LiveType) v2_5);
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_7;
        if (v3_1 != null) {
            v2_7 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$a.a[v3_1.ordinal()];
        } else {
            v2_7 = -1;
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_8;
        if (v2_7 != 1) {
            v2_8 = com.yunke.api.live.model.RoomType.NORMAL;
        } else {
            v2_8 = com.yunke.api.live.model.RoomType.CAMERA_SCENE;
        }
        this.e = v2_8;
        this.b2().p(this.V1());
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).getRoot().post(new com.yunke.home.ui.liveStream.quicklive.studio.k(this));
        this.y3();
        this.J2();
        return;
    }

    public final void p1()
    {
        Boolean v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_4, "选择素材来源", "本地语音库", "云端语音库");
        v0_1.setData(0);
        v0_1.V(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$b(this));
        com.lxj.xpopup.core.BasePopupView v5_5 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_1);
        if (v5_5 != null) {
            v5_5.J();
        }
        return;
    }

    public final void p3()
    {
        y1.a$a v0_1 = new y1.a$a(this.requireContext()).n(1).p(Boolean.FALSE).k(0);
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        v0_1.d(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.MicVolumeDialog(v2, this.E, this.F, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showMicVolumeDialog$1(this))).J();
        return;
    }

    public final void q1()
    {
        this.L1().launch(new android.content.Intent(this.requireContext(), com.yunke.home.ui.liveStream.bgmusic.studio.ChooseMusicForStudioActivity));
        return;
    }

    public final void q3()
    {
        this.I = 0;
        this.r3();
        return;
    }

    public final void r1()
    {
        if (!com.yunke.api.home.DigitalPersonConfigManager.a.h()) {
            android.content.Context v3_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_2, "您暂未开启数字人，请联系管理员");
            return;
        } else {
            this.M1().launch(new android.content.Intent(this.requireContext(), com.yunke.home.ui.liveStream.digitalperson.ChooseDigitalPersonForStudioActivity));
            return;
        }
    }

    public final void r2(com.yunke.api.studio.model.StudioLiveConfig p3)
    {
        this.showLoadingDialog();
        this.f = p3;
        this.g = p3.getId();
        this.h = p3.getName();
        this.i = p3.getThumbnail();
        this.a2().G(p3, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1(this));
        return;
    }

    public final void r3()
    {
        int v0_0 = this.N;
        if (v0_0 == 0) {
            int v0_8 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "toString(...)");
            int v0_1 = v0_8.substring(0, 4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "substring(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v2_2 = new StringBuilder();
            v2_2.append("我的直播间-");
            v2_2.append(v0_1);
            v0_0 = v2_2.toString();
        }
        android.content.Context v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v2_4 = new com.yunke.home.ui.dialog.ChangeNameDialog(v3_1, v0_0, "保存直播间配置");
        v2_4.T(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$p(this));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(v2_4).J();
        return;
    }

    public final void s1()
    {
        Boolean v1_5 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_5, "选择素材来源", "本地素材", "云端素材");
        v0_1.setData(this.b2().j());
        v0_1.V(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$c(this));
        com.lxj.xpopup.core.BasePopupView v5_5 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_1);
        if (v5_5 != null) {
            v5_5.J();
        }
        return;
    }

    public final void s2(int p10, com.yunke.api.live.model.LivePlatform p11)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putSerializable("live_type", this.a);
        v0_1.putSerializable("room_type", this.e);
        if (p11 != null) {
            v0_1.putSerializable("live_platform", p11);
        }
        kotlin.l v9_1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v11_3 = v9_1.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "beginTransaction(...)");
        kotlin.l v9_2 = v9_1.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_2, v11_3);
        if (p10 != 0) {
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment v4_1 = new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment();
            v4_1.setArguments(v0_1);
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v2_1, 0, v4_1, 0, 0, 13, 0);
        } else {
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment v4_3 = new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment();
            v4_3.setArguments(v0_1);
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v2_1, 0, v4_3, 0, 0, 13, 0);
        }
        v11_3.commit();
        return;
    }

    public final void s3()
    {
        int v0_0 = this.z;
        if (v0_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.s()) {
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v3_1 = this.z;
                if (v3_1 != null) {
                    v3_1.C();
                }
                return;
            }
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.u1(this, 0, 1, 0);
        return;
    }

    public final void t1(boolean p1)
    {
        if (p1 != 0) {
            if (this.z == null) {
                int v1_2 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine(this);
                this.z = v1_2;
                v1_2.t();
                int v1_3 = this.z;
                if (v1_3 != 0) {
                    v1_3.n();
                }
            }
            int v1_4 = this.g;
            if ((v1_4 != 0) && (v1_4.length() != 0)) {
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v0_1 = this.z;
                if (v0_1 != null) {
                    v0_1.C();
                }
            } else {
                this.K = 1;
                this.I = 0;
                this.J = 0;
                this.O2();
                return;
            }
        } else {
            int v1_1 = this.z;
            if (v1_1 == 0) {
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                if (!v1_1.s()) {
                } else {
                    com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v0_2 = this.z;
                    if (v0_2 != null) {
                        v0_2.C();
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void t3(com.yunke.api.studio.model.NewShopCarRuleVO p20)
    {
        androidx.fragment.app.FragmentTransaction v2_1;
        if (p20 == null) {
            v2_1 = 0;
        } else {
            v2_1 = com.yunke.api.studio.model.NewShopCarRuleVO.copy$default(p20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        }
        Boolean v1_6;
        this.O = v2_1;
        Boolean v1_4 = ((Iterable) this.a2().y().getValue());
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$q v4_2 = 0;
        if ((!(v1_4 instanceof java.util.Collection)) || (!((java.util.Collection) v1_4).isEmpty())) {
            Boolean v1_5 = v1_4.iterator();
            while (v1_5.hasNext()) {
                if ((((com.yunke.api.studio.model.BaseComponent) v1_5.next()) instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                    v1_6 = 1;
                }
            }
            v1_6 = 0;
        }
        if ((this.V1() == com.yunke.api.live.model.LivePlatform.DY) || (this.V1() == com.yunke.api.live.model.LivePlatform.KS)) {
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v5_4;
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v5_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
            androidx.fragment.app.FragmentTransaction v2_14 = new com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog(v5_3);
            if (p20 == null) {
                v5_4 = 0;
            } else {
                v5_4 = p20.getType();
            }
            if (p20 != null) {
                v4_2 = 1;
            }
            v2_14.a0(v5_4, v4_2);
            v2_14.b0(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$q(this, v1_6));
            Boolean v1_9 = Boolean.FALSE;
            new y1.a$a(this.requireContext()).m(1).j(v1_9).n(1).l(v1_9).d(v2_14).J();
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v0_9 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v2_0 = v0_9.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "beginTransaction(...)");
            com.lxj.xpopup.core.BasePopupView v0_1 = v0_9.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v2_0), 0, com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.Companion.newInstance(v1_6), 0, 0, 13, 0);
            v2_0.commit();
            return;
        }
    }

    public final void u3(String p14)
    {
        Boolean v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        Boolean v1_1 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v13_5 = new y1.a$a(this.requireContext()).m(1).j(v1_1).n(1).l(v1_1).d(new com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog(v1_0, 0, "选择来源", "本地视频库", "云端视频库", "扫码获取", 0, 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showVideoConfigDialog$durationSettingDialog$1(this, p14), 448, 0));
        if (v13_5 != null) {
            v13_5.J();
        }
        return;
    }

    public final boolean v1(int p7, int p8)
    {
        int v0_10 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).getRoot().getHeight();
        int v1 = 0;
        if (v0_10 > 0) {
            int v2_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$a.b[this.m.ordinal()];
            if (v2_1 != 1) {
                if ((v2_1 != 2) && (v2_1 != 3)) {
                    com.lansosdk.box.LSOLayerDisplayView v6_1 = new kotlin.NoWhenBranchMatchedException;
                    v6_1();
                    throw v6_1;
                } else {
                    v1 = kotlin.ranges.a.d(((v0_10 - p8) / 2), 0);
                }
            }
            int v0_8;
            int v0_7 = ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).displayView.getLayoutParams();
            if (!(v0_7 instanceof androidx.constraintlayout.widget.ConstraintLayout$LayoutParams)) {
                v0_8 = 0;
            } else {
                v0_8 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v0_7);
            }
            if (v0_8 != 0) {
                if ((v0_8.width != p7) || ((v0_8.height != p8) || (v0_8.topMargin != v1))) {
                    v0_8.width = p7;
                    v0_8.height = p8;
                    v0_8.topMargin = v1;
                    ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.getVb()).displayView.setLayoutParams(v0_8);
                }
                return 1;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final void v3()
    {
        if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
            if (this.B1()) {
                if (!this.a2().E()) {
                    String v0_5;
                    String v0_4 = this.f;
                    if (v0_4 == null) {
                        v0_5 = 0;
                    } else {
                        v0_5 = v0_4.getId();
                    }
                    if ((v0_5 != null) && (v0_5.length() != 0)) {
                        String v0_8 = this.f;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                        String v0_9 = v0_8.getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                        this.G1(v0_9);
                        return;
                    }
                }
                this.I = 1;
                this.J = 0;
                this.O2();
                return;
            } else {
                return;
            }
        } else {
            String v0_15 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
            android.content.Context v2_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            v0_15.d(new com.yunke.home.ui.dialog.CommonDialog(v2_1, "提醒", "当前有任务正在执行\n是否终止重新开播", 0, "仅终止", "终止并重新开播", com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$startLive$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$startLive$2(this), 0, 264, 0)).J();
            return;
        }
    }

    public final void w1()
    {
        androidx.lifecycle.LifecycleOwner v0_0 = this.g;
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            androidx.lifecycle.LifecycleOwner v0_6 = this.f;
            if (v0_6 != null) {
                androidx.lifecycle.LifecycleOwner v0_7 = v0_6.getComponents();
                if (v0_7 != null) {
                    if (!v0_7.isEmpty()) {
                        androidx.lifecycle.LifecycleOwner v0_3 = v0_7.iterator();
                        while (v0_3.hasNext()) {
                            String v1_6 = ((com.yunke.api.studio.model.BaseComponent) v0_3.next());
                            if ((v1_6.isFullScreen()) || ((v1_6.getWidth() > 0) && (v1_6.getHeight() > 0))) {
                                long v2_13;
                                long v2_9 = this.i;
                                androidx.lifecycle.LifecycleOwner v0_5 = 0;
                                if (v2_9 == 0) {
                                    v2_13 = 0;
                                } else {
                                    long v2_10 = kotlin.text.StringsKt__StringsKt.z0(v2_9, new String[] {"/"}), 0, 0, 6, 0);
                                    if (v2_10 == 0) {
                                    } else {
                                        int v3_7 = new java.util.ArrayList();
                                        long v2_11 = v2_10.iterator();
                                        while (v2_11.hasNext()) {
                                            int v4_3 = kotlin.text.s.n(((String) v2_11.next()));
                                            if (v4_3 != 0) {
                                                v3_7.add(v4_3);
                                            }
                                        }
                                        long v2_12 = v3_7.size();
                                        int v4_6 = 0;
                                        while (v4_6 < v2_12) {
                                            int v5_4 = v3_7.get(v4_6);
                                            v4_6++;
                                            int v6_4 = ((Number) v5_4).longValue();
                                            if ((1000000000000 <= v6_4) && (v6_4 < 100000000000000)) {
                                            }
                                            int v5_5 = ((Long) v5_4);
                                            if (v5_5 == 0) {
                                            } else {
                                                v2_13 = v5_5.longValue();
                                            }
                                        }
                                        v5_4 = 0;
                                    }
                                }
                                int v4_7 = this.f;
                                if (v4_7 != 0) {
                                    v0_5 = v4_7.getUpdateTime();
                                }
                                androidx.lifecycle.LifecycleOwner v0_10;
                                int v4_8 = this.i;
                                int v5_0 = 1;
                                if ((v4_8 == 0) || ((kotlin.text.StringsKt__StringsKt.W(v4_8)) || ((1 > v2_13) || (v2_13 >= (v0_5 - ((long) 30000)))))) {
                                    v0_10 = 0;
                                } else {
                                    v0_10 = 1;
                                }
                                String v1_9 = this.i;
                                if ((v1_9 != null) && ((!kotlin.text.StringsKt__StringsKt.W(v1_9)) && (v0_10 == null))) {
                                    return;
                                } else {
                                    long v2_0 = this.i;
                                    if ((v2_0 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v2_0))) {
                                        v5_0 = 0;
                                    }
                                    long v2_3 = new StringBuilder();
                                    v2_3.append("封面需更新: 无封面=");
                                    v2_3.append(v5_0);
                                    v2_3.append(" 封面过期=");
                                    v2_3.append(v0_10);
                                    long v2_4 = new Object[0];
                                    timber.log.Timber.a.a(v2_3.toString(), v2_4);
                                    androidx.lifecycle.LifecycleOwner v0_2 = this.getViewLifecycleOwner();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getViewLifecycleOwner(...)");
                                    kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_2), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$autoFillRoomThumbnailIfNeeded$1(this, 0), 3, 0);
                                    break;
                                }
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void w3()
    {
        if (this.B1()) {
            this.H2();
            return;
        } else {
            return;
        }
    }

    public final void x3(String p3)
    {
        this.w = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$startVideoConfigScan$1(this, p3);
        int v3_1 = this.v;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("qrScanLauncher");
            v3_1 = 0;
        }
        v3_1.launch(new android.content.Intent(this.requireContext(), com.yunke.home.ui.qr.QRScanActivity));
        return;
    }

    public final int y1(String p8)
    {
        long v0_5;
        long v0_0 = this.x;
        if (v0_0 == 0) {
            v0_5 = 0;
        } else {
            v0_5 = v0_0.m();
        }
        long v0_10;
        if (v0_5 == 0) {
            v0_10 = 0;
        } else {
            v0_10 = v0_5.getId();
        }
        long v4_1;
        long v4_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_10, p8)) {
            if (this.l != null) {
                long v7_3 = this.T1().V().iterator();
                while (v7_3.hasNext()) {
                    long v0_6 = ((com.yunke.home.ui.liveStream.quicklive.studio.view.a) v7_3.next());
                    if ((v0_6 instanceof com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine)) {
                        long v0_8;
                        long v0_7 = v0_6.c();
                        if (!(v0_7 instanceof com.yunke.api.studio.model.VideoComponent)) {
                            v0_8 = 0;
                        } else {
                            v0_8 = ((com.yunke.api.studio.model.VideoComponent) v0_7);
                        }
                        boolean v6_2;
                        if (v0_8 == 0) {
                            v6_2 = 0;
                        } else {
                            v6_2 = v0_8.getId();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v6_2, p8)) {
                            long v7_5 = v0_8.getVideoList().iterator();
                            while (v7_5.hasNext()) {
                                v4_0 += ((com.yunke.api.live.model.VideoInfo) v7_5.next()).getDuration();
                            }
                            v4_1 = (v4_0 / ((long) 1000));
                            return ((int) v4_1);
                        }
                    }
                }
            }
            return 0;
        } else {
            long v7_7 = this.x;
            if (v7_7 != 0) {
                long v7_8 = v7_7.l();
                if (v7_8 != 0) {
                    long v7_9 = v7_8.iterator();
                    while (v7_9.hasNext()) {
                        v4_0 += ((com.yunke.api.live.model.AudioInfo) v7_9.next()).getDuration();
                    }
                    v4_1 = (v4_0 / ((long) 1000));
                    return ((int) v4_1);
                }
            }
            return 0;
        }
        return ((int) v4_1);
    }

    public final boolean z1()
    {
        String v0_1;
        String v0_0 = this.getArguments();
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getString("key_live_config_json");
        }
        timber.log.Timber$a v1_2 = timber.log.Timber.a;
        Object[] v2_10 = new StringBuilder();
        v2_10.append("configJson:");
        v2_10.append(v0_1);
        String v4_0 = new Object[0];
        v1_2.a(v2_10.toString(), v4_0);
        if ((v0_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_1))) {
            Object[] v2_3 = com.yunke.base.utils.ComponentParser.a.e(v0_1);
            if (v2_3 == null) {
                String v5_1 = new StringBuilder;
                v5_1();
                v5_1.append("反序列化配置失败: ");
                v5_1.append(v0_1);
                Object[] v2_5 = new Object[0];
                v1_2.r(v5_1.toString(), v2_5);
            } else {
                this.r2(v2_3);
                return 1;
            }
        }
        return 0;
    }

    public final void z3()
    {
        androidx.activity.result.ActivityResultLauncher v0 = this.N1();
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        android.content.Intent v4_2 = this.g;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
        v0.launch(com.yunke.home.ui.remotescript.RoomLiveScriptActivity.Companion.createIntent(v2, v4_2));
        return;
    }
}
