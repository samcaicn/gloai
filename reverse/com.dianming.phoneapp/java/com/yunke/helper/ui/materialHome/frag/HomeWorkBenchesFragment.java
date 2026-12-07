package com.yunke.helper.ui.materialHome.frag;
public final class HomeWorkBenchesFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding b;
    private com.yunke.helper.ui.materialHome.adapter.HomeWorkBenchesAdapter c;
    private final kotlin.Lazy d;
    private final kotlin.Lazy e;
    private java.util.ArrayList f;
    private java.util.ArrayList g;
    private java.util.ArrayList h;
    private java.util.ArrayList i;
    private com.chad.library.adapter.base.listener.OnItemClickListener j;

    static HomeWorkBenchesFragment()
    {
        return;
    }

    public HomeWorkBenchesFragment()
    {
        com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$onItemChildListener$1 v0_4 = new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel), new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$special$$inlined$activityViewModels$default$2(this));
        this.j = new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$onItemChildListener$1(this);
        return;
    }

    private final void A()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_11 = new java.util.ArrayList();
        this.f = v1_11;
        v1_11.add("16");
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_23 = this.f;
        if (v1_23 != null) {
            v1_23.add("1");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_2 = this.f;
        if (v1_2 != null) {
            v1_2.add("50");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_6 = this.f;
        if (v1_6 != null) {
            v1_6.add("143");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_7 = this.f;
        if (v1_7 != null) {
            v1_7.add("30");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_9 = this.f;
        if (v1_9 != null) {
            v1_9.add("149");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_10 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
        v0_1.addAll(v1_10);
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_13 = new java.util.ArrayList();
        this.g = v1_13;
        v1_13.add("6");
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_14 = this.g;
        if (v1_14 != null) {
            v1_14.add("4");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_15 = this.g;
        if (v1_15 != null) {
            v1_15.add("136");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_16 = this.g;
        if (v1_16 != null) {
            v1_16.add("148");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_17 = this.g;
        if (v1_17 != null) {
            v1_17.add("10");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_18 = this.g;
        if (v1_18 != null) {
            v1_18.add("53");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_19 = this.g;
        if (v1_19 != null) {
            v1_19.add("8");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_20 = this.g;
        if (v1_20 != null) {
            v1_20.add("9");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_21 = this.g;
        if (v1_21 != null) {
            v1_21.add("55");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_22 = this.g;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_22);
        v0_1.addAll(v1_22);
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_25 = new java.util.ArrayList();
        this.h = v1_25;
        v1_25.add("5");
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_26 = this.h;
        if (v1_26 != null) {
            v1_26.add("138");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_27 = this.h;
        if (v1_27 != null) {
            v1_27.add("61");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_28 = this.h;
        if (v1_28 != null) {
            v1_28.add("63");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_29 = this.h;
        if (v1_29 != null) {
            v1_29.add("62");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_30 = this.h;
        if (v1_30 != null) {
            v1_30.add("60");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_31 = this.h;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_31);
        v0_1.addAll(v1_31);
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_33 = new java.util.ArrayList();
        this.i = v1_33;
        v1_33.add("59");
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_0 = this.i;
        if (v1_0 != null) {
            v1_0.add("68");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_1 = this.i;
        if (v1_1 != null) {
            v1_1.add("41");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_3 = this.i;
        if (v1_3 != null) {
            v1_3.add("40");
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel v1_4 = this.i;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
        v0_1.addAll(v1_4);
        this.z().a(v0_1);
        return;
    }

    private final void B()
    {
        android.widget.TextView v0_0 = this.b;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvWorkCount1.setText("0");
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvWcMessage1.setText("加好友");
        android.widget.TextView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvWorkCount2.setText("0");
        android.widget.TextView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvWcMessage2.setText("发消息");
        android.widget.TextView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvWorkCount3.setText("0");
        android.widget.TextView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvWcMessage3.setText("发朋友圈");
        android.widget.TextView v0_11 = this.b;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvWorkCount4.setText("-");
        android.widget.TextView v0_13 = this.b;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvWcMessage4.setText("发群消息");
        return;
    }

    private final void C()
    {
        this.c = new com.yunke.helper.ui.materialHome.adapter.HomeWorkBenchesAdapter();
        com.chad.library.adapter.base.listener.OnItemClickListener v0_5 = this.b;
        com.yunke.helper.ui.materialHome.adapter.HomeWorkBenchesAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvWc.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 4));
        com.chad.library.adapter.base.listener.OnItemClickListener v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_3 = v0_2.rvWc;
        int v1_0 = this.c;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mWcAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemClickListener v0_4 = this.c;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mWcAdapter");
        }
        v2.setOnItemClickListener(this.j);
        return;
    }

    private final void D()
    {
        android.widget.TextView v0_0 = this.b;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvWeworkCount1.setText("0");
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvWwMessage1.setText("加好友");
        android.widget.TextView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvWeworkCount2.setText("0");
        android.widget.TextView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvWwMessage2.setText("发消息");
        android.widget.TextView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvWeworkCount3.setText("0");
        android.widget.TextView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvWwMessage3.setText("发朋友圈");
        android.widget.TextView v0_11 = this.b;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvWeworkCount4.setText("0");
        android.widget.TextView v0_13 = this.b;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvWwMessage4.setText("发群消息");
        return;
    }

    private final void E()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.z();
        com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0 v2_6 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireActivity()");
        v0_0.b(com.yunke.repository.db.AppDB.Companion.get(v2_6).getRpaFunctionDao().getOpenRpaFunctionId());
        this.z().c().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$initliveData$1(this)));
        this.z().d().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$initliveData$2(this)));
        this.y().K().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$initliveData$3(this)));
        this.y().O().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$initliveData$4(this)));
        this.y().N().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$initliveData$5(this)));
        this.y().R().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment$initliveData$6(this)));
        return;
    }

    public static final synthetic java.util.ArrayList m(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding n(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeWorkBenchesAdapter o(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.ArrayList p(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.g;
    }

    public static final synthetic java.util.ArrayList q(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.ArrayList r(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel s(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0)
    {
        return p0.y();
    }

    public static final synthetic void t(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0, java.util.ArrayList p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void u(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0, java.util.ArrayList p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p0, java.util.ArrayList p1)
    {
        p0.i = p1;
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel y()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.e.getValue());
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel z()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel) this.d.getValue());
    }

    public void onClick(android.view.View p5)
    {
        int v5_4;
        int v0_0 = 0;
        if (p5 == 0) {
            v5_4 = 0;
        } else {
            v5_4 = Integer.valueOf(p5.getId());
        }
        com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_2 = this.b;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_6 = v1_2.clFnTitle.getId();
        if ((v5_4 == 0) || (v5_4.intValue() != v1_6)) {
            com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_8 = this.b;
            if (v1_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_8 = 0;
            }
            com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_10 = v1_8.ivHead.getId();
            if ((v5_4 == 0) || (v5_4.intValue() != v1_10)) {
                com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_11 = this.b;
                if (v1_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_11 = 0;
                }
                com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_13 = v1_11.ivSwitch.getId();
                if ((v5_4 == 0) || (v5_4.intValue() != v1_13)) {
                    com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_18 = this.b;
                    if (v1_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_18 = 0;
                    }
                    com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_20 = v1_18.clSetting.getId();
                    if ((v5_4 == 0) || (v5_4.intValue() != v1_20)) {
                        com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_21 = this.b;
                        if (v1_21 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_21 = 0;
                        }
                        com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_23 = v1_21.clPush.getId();
                        if ((v5_4 == 0) || (v5_4.intValue() != v1_23)) {
                            com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_0 = this.b;
                            if (v1_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_0 = 0;
                            }
                            com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_3 = v1_0.clTaskHint.getId();
                            if ((v5_4 == 0) || (v5_4.intValue() != v1_3)) {
                                com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v1_4 = this.b;
                                if (v1_4 != null) {
                                    v0_0 = v1_4;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                int v0_2 = v0_0.clInvite.getId();
                                if ((v5_4 != 0) && (v5_4.intValue() == v0_2)) {
                                    com.yunke.common.util.a.b(this.requireContext(), "陆续开放，敬请期待");
                                }
                            }
                        }
                    }
                    return;
                }
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.y().R().getValue(), Boolean.TRUE)) {
                int v5_12 = new android.content.Intent();
                v5_12.setClass(this.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
                v5_12.putExtra("userId", com.yunke.common.i.d().getUserId());
                v5_12.putExtra("phone", com.yunke.common.i.d().getPhone());
                v5_12.putExtra("type", 1);
                this.startActivity(v5_12);
                return;
            } else {
                return;
            }
        } else {
            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.home.HomeFunctionActivity));
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_10 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "requireActivity().window.decorView");
        v1_10.setSystemUiVisibility(1280);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        androidx.constraintlayout.widget.ConstraintLayout v1_5 = com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_5;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        return v1_5.getRoot();
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_1 = this.z();
        androidx.fragment.app.FragmentActivity v2 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireActivity()");
        v0_1.b(com.yunke.repository.db.AppDB.Companion.get(v2).getRpaFunctionDao().getOpenRpaFunctionId());
        this.y().getVipInfo();
        this.A();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.C();
        this.E();
        this.B();
        this.D();
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = this.b;
        com.yunke.helper.ui.databinding.FragmentHomeWorkBenchesBinding v3_1 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.ivHead.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_3 = this.b;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        v2_3.ivSwitch.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_5 = this.b;
        if (v2_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_5 = 0;
        }
        v2_5.clFnTitle.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_7 = this.b;
        if (v2_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_7 = 0;
        }
        v2_7.ivHead.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_9 = this.b;
        if (v2_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_9 = 0;
        }
        v2_9.ivSwitch.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_11 = this.b;
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        v2_11.clSetting.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_13 = this.b;
        if (v2_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_13 = 0;
        }
        v2_13.clPush.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_15 = this.b;
        if (v2_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_15 = 0;
        }
        v2_15.clTaskHint.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v2_17 = this.b;
        if (v2_17 != null) {
            v3_1 = v2_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_1.clInvite.setOnClickListener(this);
        return;
    }

    public final void setOnItemChildListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.j = p2;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener x()
    {
        return this.j;
    }
}
