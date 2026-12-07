package com.yunke.home.ui.liveStream.quicklive;
public abstract class BaseLiveFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public com.yunke.api.live.model.LivePlatform b;
    public com.lxj.xpopup.core.BasePopupView c;

    public BaseLiveFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static final synthetic Object A(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0, long p1, String p3, String p4, com.yunke.api.live.model.MixWindowParam p5, kotlin.coroutines.c p6)
    {
        return p0.N(p1, p3, p4, p5, p6);
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView B(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0)
    {
        return p0.c;
    }

    public static synthetic void F(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0, boolean p1, int p2, Object p3)
    {
        if (p3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addDigitalRoom");
        } else {
            if ((p2 & 1) != 0) {
                p1 = 0;
            }
            p0.E(p1);
            return;
        }
    }

    public static synthetic void H(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0, String p1, String p2, com.yunke.api.live.model.MixWindowParam p3, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addImmediateTask");
        } else {
            if ((p4 & 4) != 0) {
                p3 = 0;
            }
            p0.G(p1, p2, p3);
            return;
        }
    }

    public static synthetic void M(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0, boolean p1, int p2, Object p3)
    {
        if (p3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addVideo");
        } else {
            if ((p2 & 1) != 0) {
                p1 = 0;
            }
            p0.L(p1);
            return;
        }
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0, String p1, String p2, com.yunke.api.live.model.MixWindowParam p3, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: chooseTimer");
        } else {
            if ((p4 & 4) != 0) {
                p3 = 0;
            }
            p0.P(p1, p2, p3);
            return;
        }
    }

    private final void a0()
    {
        this.T().E().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$f(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$subscribe$1(this)));
        this.T().D().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$f(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.T().C();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$f v4_1 = new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$f;
        v4_1(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public static final synthetic void z(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p0, long p1, String p3, String p4, com.yunke.api.live.model.MixWindowParam p5)
    {
        p0.J(p1, p3, p4, p5);
        return;
    }

    public void C()
    {
        Boolean v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.lxj.xpopup.core.BasePopupView v13_5 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(new com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog(v1_0, this.T().F(), "选择来源", "本地语音库", "云端语音库", "云端TTS库", 0, 0, 0, new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$addAudio$durationSettingDialog$1(this), 448, 0));
        if (v13_5 != null) {
            v13_5.J();
        }
        return;
    }

    public void D()
    {
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$Companion v9_1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v0_2 = v9_1.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "beginTransaction(...)");
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$Companion v9_2 = v9_1.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_2, v0_2), 0, com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.Companion.chooseBackgroundAudio(), 0, 0, 13, 0);
        v0_2.commit();
        return;
    }

    public final void E(boolean p2)
    {
        if (!com.yunke.api.home.DigitalPersonConfigManager.a.h()) {
            android.content.Context v1_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, "您暂未开启数字人，请联系管理员");
            return;
        } else {
            this.V(p2);
            return;
        }
    }

    public final void G(String p1, String p2, com.yunke.api.live.model.MixWindowParam p3)
    {
        this.T().P0(p1, p2, p3);
        return;
    }

    public final void I()
    {
        Boolean v1_5 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_5, "选择素材来源", "本地素材", "云端素材");
        v0_1.setData(this.T().j());
        v0_1.V(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$b(this));
        com.lxj.xpopup.core.BasePopupView v5_5 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_1);
        if (v5_5 != null) {
            v5_5.J();
        }
        return;
    }

    public final void J(long p9, String p11, String p12, com.yunke.api.live.model.MixWindowParam p13)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$addLocalTimerTask$1(this, p9, p11, p12, p13, 0), 3, 0);
        return;
    }

    public final void K()
    {
        Boolean v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_4, "选择素材来源", "本地素材", "云端素材");
        Boolean v1_1 = this.T().d0();
        int v2_0 = 0;
        int v3_0 = 1;
        if ((v1_1 != null) && ((v1_1.isEmpty() ^ v3_0) == v3_0)) {
            v2_0 = 1;
        }
        v0_1.setData(v2_0);
        v0_1.V(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$c(this));
        com.lxj.xpopup.core.BasePopupView v5_6 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_1);
        if (v5_6 != null) {
            v5_6.J();
        }
        return;
    }

    public final void L(boolean p16)
    {
        int v4;
        Boolean v0_1;
        if (this.T().T() == null) {
            if (!this.T().r0()) {
                v0_1 = 0;
                v4 = v0_1;
            } else {
                v4 = 1;
            }
        } else {
            v0_1 = 2;
        }
        android.content.Context v3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "requireContext(...)");
        com.lxj.xpopup.core.BasePopupView v15_6 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(new com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog(v3, v4, "选择来源", "本地视频库", "云端视频库", "数字人", 0, 0, 0, new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$addVideo$durationSettingDialog$1(this, p16), 448, 0));
        if (v15_6 != null) {
            v15_6.J();
        }
        return;
    }

    public final Object N(long p10, String p12, String p13, com.yunke.api.live.model.MixWindowParam p14, kotlin.coroutines.c p15)
    {
        return this.T().B(p10, this.R(), this.S(), p12, p13, p14, p15);
    }

    public final void O()
    {
        Boolean v1_2;
        Boolean v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_4, "选择画面比例", "原始比例", "横屏4:3");
        if (this.T().e0() != com.yunke.api.live.model.RatioType.RATIO_SOURCE) {
            v1_2 = 1;
        } else {
            v1_2 = 0;
        }
        v0_1.setData(v1_2);
        v0_1.V(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$d(this));
        com.lxj.xpopup.core.BasePopupView v5_6 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_1);
        if (v5_6 != null) {
            v5_6.J();
        }
        return;
    }

    public final void P(String p4, String p5, com.yunke.api.live.model.MixWindowParam p6)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.p();
        }
        com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$e v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog v0_2 = new com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog(v1_1);
        v0_2.R(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$e(this, p4, p5, p6));
        com.lxj.xpopup.core.BasePopupView v4_7 = new y1.a$a(this.requireContext()).m(1).j(Boolean.TRUE).n(1).l(Boolean.FALSE).d(v0_2);
        this.c = v4_7;
        if (v4_7 != null) {
            v4_7.J();
        }
        return;
    }

    public final com.yunke.api.live.model.LivePlatform R()
    {
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("livePlatform");
            return 0;
        } else {
            return v0_1;
        }
    }

    public abstract com.yunke.api.live.model.LiveType S();

    public final com.yunke.home.ui.liveStream.QuickLiveViewModel T()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.a.getValue());
    }

    public final boolean U()
    {
        switch (com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$a.a[this.R().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return 1;
            default:
                return 0;
        }
    }

    public final void V(boolean p10)
    {
        kotlin.l v9_1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v0_2 = v9_1.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "beginTransaction(...)");
        kotlin.l v9_2 = v9_1.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_2, v0_2);
        com.yunke.home.ui.liveStream.digitalperson.ChooseDigitalPersonFragment v4_1 = new com.yunke.home.ui.liveStream.digitalperson.ChooseDigitalPersonFragment();
        kotlin.l v9_3 = new android.os.Bundle;
        v9_3();
        v9_3.putBoolean("isFront", p10);
        v4_1.setArguments(v9_3);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v2_1, 0, v4_1, 0, 0, 13, 0);
        v0_2.commit();
        return;
    }

    public void W(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "streamUrl");
        return;
    }

    public abstract void X(com.yunke.api.live.model.LiveInfo p0);

    public final void Y(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void Z(com.yunke.home.model.vo.ShopCarRuleVO p9)
    {
        if ((this.R() == com.yunke.api.live.model.LivePlatform.DY) || (this.R() == com.yunke.api.live.model.LivePlatform.KS)) {
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_1;
            int v1_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
            String v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog(v1_0);
            int v1_1 = 0;
            if (p9 == null) {
                v2_1 = 0;
            } else {
                v2_1 = p9.getType();
            }
            if (p9 != null) {
                v1_1 = 1;
            }
            v0_1.a0(v2_1, v1_1);
            v0_1.b0(new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$g(this));
            Boolean v9_5 = Boolean.FALSE;
            new y1.a$a(this.requireContext()).m(1).j(v9_5).n(1).l(v9_5).d(v0_1).J();
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v8_7 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "requireActivity(...)");
            Boolean v9_8 = v8_7.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "beginTransaction(...)");
            com.lxj.xpopup.core.BasePopupView v8_8 = v8_7.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v8_8, v9_8), 0, new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment(), 0, 0, 13, 0);
            v9_8.commit();
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_3;
        super.onCreate(p2);
        int v2_2 = this.getArguments();
        if (v2_2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.getSerializable("live_platform");
        }
        int v2_4 = ((com.yunke.api.live.model.LivePlatform) v2_3);
        if (v2_4 != 0) {
            this.Y(v2_4);
            com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopImageHook();
            return;
        } else {
            com.android.lib.base.fragment.tools.b.a(this, 1);
            return;
        }
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.home.YKHomeUIService.Companion.getInstance().h(0);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.a0();
        return;
    }
}
