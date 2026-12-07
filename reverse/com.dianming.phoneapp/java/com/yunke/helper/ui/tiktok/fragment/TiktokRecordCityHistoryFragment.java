package com.yunke.helper.ui.tiktok.fragment;
public final class TiktokRecordCityHistoryFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int j = 8;
    private com.yunke.helper.ui.databinding.FragmentTiktokTokerRecordBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.yunke.helper.ui.tiktok.adapter.TokerRecordCityAdapter e;
    private int f;
    private com.yunke.repository.model.TiktokTaskConfigModel g;
    private boolean h;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener i;

    static TiktokRecordCityHistoryFragment()
    {
        return;
    }

    public TiktokRecordCityHistoryFragment()
    {
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment v0_1 = ;
com.yunke.helper.ui.tiktok.fragment.b v1_6 = new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$special$$inlined$viewModels$default$1(v0_1);
        v0_1.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(v0_1, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM), new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$special$$inlined$viewModels$default$2(v1_6), new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$special$$inlined$viewModels$default$3(v1_6, v0_1));
        com.yunke.helper.ui.tiktok.fragment.b v1_2 = new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$special$$inlined$viewModels$default$4(v0_1);
        v0_1.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(v0_1, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM), new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$special$$inlined$viewModels$default$5(v1_2), new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$special$$inlined$viewModels$default$6(v1_2, v0_1));
        v0_1.f = 3;
        v0_1.g = new com.yunke.repository.model.TiktokTaskConfigModel(0, 0, 0, 0, 0, 0, 0, 0, "3", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -257, 262143, 0);
        v0_1.i = new com.yunke.helper.ui.tiktok.fragment.b(v0_1);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.z(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0)
    {
        com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment.y(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentTiktokTokerRecordBinding o(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.adapter.TokerRecordCityAdapter p(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0)
    {
        return p0.e;
    }

    public static final synthetic int q(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM r(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0)
    {
        return p0.v();
    }

    public static final synthetic void s(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0, com.yunke.repository.model.TiktokTaskConfigModel p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void t(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    private final void u()
    {
        this.v().d().observeStatus(this, new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$bindLiveData$1(this));
        this.v().d().observe(this, new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$bindLiveData$2(this)));
        this.w().l().observe(this, new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$bindLiveData$3(this)));
        return;
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM v()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM) this.c.getValue());
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM w()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM) this.d.getValue());
    }

    private static final void y(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.v().e(p3.f, 0, 1);
        return;
    }

    private static final void z(com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "v");
        com.yunke.helper.utils.AiDialogUtil v6_3 = p5.e;
        com.yunke.helper.dialog.PermissionDialog v0_2 = 0;
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_3 = 0;
        }
        com.yunke.helper.utils.AiDialogUtil v6_19 = ((com.yunke.repository.model.TokerRecordModel) v6_3.getData().get(p8));
        String v7_6 = p7.getId();
        String v4 = "";
        if (v7_6 == 2131362552) {
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                com.yunke.helper.utils.AiDialogUtil v6_20 = v6_19.getCustomer();
                if (v6_20 != null) {
                    com.yunke.helper.utils.AiDialogUtil v6_21 = v6_20.getThirdUserId();
                    if (v6_21 != null) {
                        v4 = v6_21;
                    }
                }
                com.yunke.helper.utils.AiDialogUtil v6_23 = new StringBuilder();
                v6_23.append("-----thirdUserId=");
                v6_23.append(v4);
                com.yunke.util.j.a("----", v6_23.toString());
                if (v4.length() != 0) {
                    com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$onItemChildListener$1$3(v4), "抖音私信");
                    return;
                } else {
                    com.yunke.helper.script.Script v5_6 = p5.getContext();
                    if (v5_6 != null) {
                        com.yunke.helper.utils.AiDialogUtil.a.a(v5_6, "未能找到用户ID");
                    }
                }
            } else {
                String v7_12 = Boolean.FALSE;
                com.yunke.helper.utils.AiDialogUtil v6_34 = new com.lxj.xpopup.XPopup$Builder(p5.getContext()).M(v7_12).N(v7_12).Z(1);
                com.yunke.helper.script.Script v5_7 = p5.getContext();
                if (v5_7 != null) {
                    v0_2 = new com.yunke.helper.dialog.PermissionDialog(v5_7);
                }
                v6_34.r(v0_2).P();
                return;
            }
        } else {
            if (v7_6 == 2131365375) {
                if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    com.yunke.helper.utils.AiDialogUtil v6_35 = v6_19.getVideo();
                    if (v6_35 != null) {
                        com.yunke.helper.utils.AiDialogUtil v6_37 = v6_35.getUrl();
                        if (v6_37 != null) {
                            v4 = v6_37;
                        }
                    }
                    if (v4.length() != 0) {
                        com.yunke.helper.script.Script.a.H(new com.yunke.helper.ui.tiktok.fragment.TiktokRecordCityHistoryFragment$onItemChildListener$1$6(v4), "抖音查看视频");
                        return;
                    } else {
                        com.yunke.helper.script.Script v5_1 = p5.getContext();
                        if (v5_1 != null) {
                            com.yunke.helper.utils.AiDialogUtil.a.a(v5_1, "未能找到视频链接");
                            return;
                        }
                    }
                } else {
                    String v7_3 = Boolean.FALSE;
                    com.yunke.helper.utils.AiDialogUtil v6_7 = new com.lxj.xpopup.XPopup$Builder(p5.getContext()).M(v7_3).N(v7_3).Z(1);
                    com.yunke.helper.script.Script v5_2 = p5.getContext();
                    if (v5_2 != null) {
                        v0_2 = new com.yunke.helper.dialog.PermissionDialog(v5_2);
                    }
                    v6_7.r(v0_2).P();
                    return;
                }
            } else {
                if (v7_6 == 2131365718) {
                    com.yunke.helper.utils.AiDialogUtil v6_9 = v6_19.getCustomer();
                    if (v6_9 != null) {
                        com.yunke.helper.utils.AiDialogUtil v6_10 = v6_9.getThirdUserId();
                        if (v6_10 != null) {
                            v4 = v6_10;
                        }
                    }
                    com.yunke.helper.utils.AiDialogUtil v6_12 = new StringBuilder();
                    v6_12.append("-----thirdUserId=");
                    v6_12.append(v4);
                    com.yunke.util.j.a("----", v6_12.toString());
                    if (v4.length() > 0) {
                        com.blankj.utilcode.util.v.b(v4);
                        com.yunke.helper.script.Script v5_4 = p5.getContext();
                        com.yunke.helper.utils.AiDialogUtil v6_17 = new StringBuilder();
                        v6_17.append("抖音号：");
                        v6_17.append(v4);
                        v6_17.append(" 已复制");
                        com.yunke.common.util.a.b(v5_4, v6_17.toString());
                    }
                    return;
                }
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentTiktokTokerRecordBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        try {
            this.requireActivity().getWindow().addFlags(-2080374784);
            this.requireActivity().getWindow().setNavigationBarColor(this.getResources().getColor(2131099694, 0));
            this.requireActivity().getWindow().getDecorView().setSystemUiVisibility(8192);
        } catch (Exception) {
        }
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.x();
        com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM v3_3 = this.b;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.srlTokerRecord.setRefreshing(1);
        this.u();
        this.w().o(this.f);
        this.v().e(this.f, 0, 1);
        return;
    }

    public final void x()
    {
        com.yunke.view.PTRefresh v0_11 = com.bumptech.glide.b.H(this).M(Integer.valueOf(2131232385));
        com.yunke.helper.ui.tiktok.fragment.a v1_0 = this.b;
        com.yunke.helper.ui.databinding.FragmentTiktokTokerRecordBinding v3 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v0_11.p1(v1_0.ivLeftImg);
        com.yunke.view.PTRefresh v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivAllBg02.setVisibility(0);
        com.yunke.view.PTRefresh v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivAllBg01.setVisibility(8);
        com.yunke.view.PTRefresh v0_6 = new com.yunke.helper.ui.tiktok.adapter.TokerRecordCityAdapter();
        this.e = v0_6;
        v0_6.setAnimationEnable(1);
        com.yunke.view.PTRefresh v0_7 = this.e;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_7 = 0;
        }
        v0_7.addChildClickViewIds(new int[] {2131365718, 2131362552, 2131365375}));
        com.yunke.view.PTRefresh v0_8 = this.e;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.setOnItemChildClickListener(this.i);
        com.yunke.view.PTRefresh v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.rvTokerRecord.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        com.yunke.view.PTRefresh v0_12 = this.b;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        com.yunke.view.PTRefresh v0_13 = v0_12.rvTokerRecord;
        int v4_5 = this.e;
        if (v4_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_5 = 0;
        }
        v0_13.setAdapter(v4_5);
        com.yunke.view.PTRefresh v0_14 = this.b;
        if (v0_14 != null) {
            v3 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.srlTokerRecord.setOnRefreshListener(new com.yunke.helper.ui.tiktok.fragment.a(this));
        return;
    }
}
