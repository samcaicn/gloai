package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.FragmentHomeMineBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.yunke.helper.ui.materialHome.adapter.MineAdapter e;
    private com.yunke.helper.ui.materialHome.adapter.MineAdapter f;
    private int g;
    private int h;
    private final com.chad.library.adapter.base.listener.OnItemClickListener i;
    private final com.chad.library.adapter.base.listener.OnItemClickListener j;

    static HomeMineFragment()
    {
        return;
    }

    public HomeMineFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$special$$inlined$activityViewModels$default$2(this));
        com.yunke.helper.ui.materialHome.frag.HomeMineFragment$onBottomItemClickListener$1 v0_2 = new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MineViewModel), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$special$$inlined$viewModels$default$3(v0_2, this));
        this.i = new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$onItemClickListener$1(this);
        this.j = new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$onBottomItemClickListener$1(this);
        return;
    }

    private final void A()
    {
        this.T();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!com.yunke.helper.u0.a(0)) {
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("上传日志", 2131231504, 0, 4, 0));
            String v1_4 = com.yunke.common.net.PrivateDomainAddress.a;
            if (v1_4.a()) {
                v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("功能介绍", 2131231500, 0, 4, 0));
            }
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("版本更新", 2131231506, 0, 4, 0));
            if ((this.N().X()) && (!v1_4.d())) {
                v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("AI点数明细", 2131232349, 0, 4, 0));
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(com.blankj.utilcode.util.h.l(), "微小助")) && (!this.V())) {
                v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("赚钱", 2131231510, 0, 4, 0));
            }
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("切换企业", 2131231503, 0, 4, 0));
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("清除缓存", 2131231499, 0, 4, 0));
            String v1_11 = v0_1.size();
            com.yunke.helper.ui.materialHome.entity.MineFunctionEntity v3_15 = new StringBuilder();
            v3_15.append("---list-----");
            v3_15.append(v1_11);
            com.yunke.util.j.d(v3_15.toString());
        } else {
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("上传日志", 2131231504, 0, 4, 0));
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("版本更新", 2131231506, 0, 4, 0));
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("赚钱", 2131231510, 0, 4, 0));
            v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("清除缓存", 2131231499, 0, 4, 0));
            String v1_0 = v0_1.size();
            com.yunke.helper.ui.materialHome.entity.MineFunctionEntity v3_2 = new StringBuilder();
            v3_2.append("---list-----");
            v3_2.append(v1_0);
            com.yunke.util.j.d(v3_2.toString());
        }
        v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("Stellar", 2131231499, 0, 4, 0));
        String v1_2 = this.e;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_2 = 0;
        }
        v1_2.setNewInstance(v0_1);
        return;
    }

    private final void B()
    {
        this.O().g().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$1(this)));
        this.O().l().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$2(this)));
        this.O().f().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$3(this)));
        this.N().M().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$4(this)));
        this.O().d().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$5(this)));
        this.O().h().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$6(this)));
        this.O().k().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$7(this)));
        this.O().i().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$8(this)));
        this.O().e().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$9(this)));
        this.N().q().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$bindLiveData$10(this)));
        return;
    }

    private final void C()
    {
        if (!this.requireActivity().isFinishing()) {
            com.yunke.common.utils.f.c(this.requireActivity());
            new Thread(new com.yunke.helper.ui.materialHome.frag.g(this)).start();
            com.yunke.helper.util.f.a("修复完毕");
            return;
        } else {
            return;
        }
    }

    private static final void D(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        try {
            Thread.sleep(1000);
            String v5_6 = p5.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "requireActivity()");
            String v3_1 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getNotNullAPPUser().userId");
            com.yunke.helper.autoTask.TaskWindowsManager.a.l(v5_6, v3_1);
            com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
            com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
            com.yunke.util.j.c("wxz", "SettingActivity:  清空数据");
            String v5_4 = com.yunke.common.utils.b0.h("key_new_wx_task_json", "哦哦哦空的哈哈");
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("SettingActivity:  ");
            v1_2.append(v5_4);
            com.yunke.util.j.c("wxz", v1_2.toString());
            com.yunke.common.utils.f.a();
        } catch (InterruptedException) {
        }
        return;
    }

    private final void E()
    {
        com.yunke.common.net.d.witchNewWxz().Z1().enqueue(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$getAmountOfMoney$1(this));
        return;
    }

    private final int F()
    {
        try {
            return this.requireActivity().getPackageManager().getPackageInfo(this.requireActivity().getPackageName(), 16384).versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return -1;
        }
    }

    private final void H()
    {
        this.h = 0;
        this.g = 0;
        this.E();
        if (com.yunke.helper.j.c().h()) {
            if (com.yunke.common.utils.b0.e("key_red_envelope", 0) == 1) {
                this.L();
                this.M();
            }
            if (com.yunke.login.l0.A().x()) {
                this.Y();
            }
        }
        return;
    }

    private final void L()
    {
        com.yunke.common.net.d.witchNewWxz().X2().enqueue(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$getRedEnvelopeMoney$1(this));
        return;
    }

    private final void M()
    {
        com.yunke.common.net.d.witchNewWxz().s1().enqueue(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$getRedEnvelopeTotalIncome$1(this));
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel N()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.c.getValue());
    }

    private final com.yunke.helper.ui.home.viewmodel.MineViewModel O()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MineViewModel) this.d.getValue());
    }

    private final void P(com.yunke.common.net.entity.UpdateAppEntity p7)
    {
        if (p7.getData() != null) {
            Integer v0_2 = this.F();
            if (((com.yunke.common.net.entity.UpdateEntity) p7.getData()).getUpdate() != null) {
                String v1_2 = ((com.yunke.common.net.entity.UpdateEntity) p7.getData()).getUpdate();
                if ((v1_2 != null) && ((v1_2.intValue() == 2) && (v0_2 < ((com.yunke.common.net.entity.UpdateEntity) p7.getData()).getVersionCode()))) {
                    Integer v7_4 = this.e;
                    Integer v0_1 = 0;
                    if (v7_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v7_4 = 0;
                    }
                    Integer v7_6 = v7_4.getData().iterator();
                    while (v7_6.hasNext()) {
                        com.yunke.helper.ui.materialHome.entity.MineFunctionEntity v3_2 = ((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v7_6.next());
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.b(), "版本更新")) {
                            v3_2.f(Integer.valueOf(2));
                            break;
                        }
                    }
                    Integer v7_8 = this.e;
                    if (v7_8 != null) {
                        v0_1 = v7_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v0_1.notifyDataSetChanged();
                }
            }
        }
        return;
    }

    private final void Q()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.materialHome.adapter.MineAdapter();
        this.f = v0_1;
        v0_1.setOnItemClickListener(this.j);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        String v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rvBottom.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 4));
        androidx.recyclerview.widget.RecyclerView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.rvBottom;
        String v1_0 = this.f;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
        }
        v0_5.setAdapter(v2);
        return;
    }

    private final void T()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.materialHome.adapter.MineAdapter();
        this.e = v0_1;
        v0_1.setOnItemClickListener(this.i);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        String v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rv.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 4));
        androidx.recyclerview.widget.RecyclerView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.rv;
        String v1_0 = this.e;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_5.setAdapter(v2);
        return;
    }

    private final boolean V()
    {
        int v0_2;
        int v0_3 = com.yunke.common.utils.b0.h("key_make_money_setting", 0);
        if ((android.text.TextUtils.isEmpty(v0_3)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "1"))) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if ((!com.yunke.login.l0.A().x()) || (v0_2 != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void Y()
    {
        com.yunke.common.net.d.witchNewWxz().H1().enqueue(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$taskTotalReward$1(this));
        return;
    }

    private final void Z()
    {
        String v0_5 = com.yunke.common.utils.y.g(this.getContext());
        int v1_0 = v0_5.e();
        if (v1_0 == 0) {
            v1_0 = "";
        } else {
            if (v1_0.length() <= 0) {
                v1_0 = 0;
            } else {
            }
            if (v1_0 == 0) {
            }
        }
        String v0_4 = v0_5.a();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v2_2 = com.yunke.util.LogUtils.a;
        int v3_2 = new StringBuilder();
        v3_2.append("----- xxoo imei=");
        v3_2.append(v1_0);
        v2_2.c(v3_2.toString());
        v2_2.c("----- xxoo 去调接口更新了");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v2_3 = this.N();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "version");
        v2_3.c(v1_0, v0_4, this.F(), 0);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMineFragment.D(p0);
        return;
    }

    public static final synthetic void n(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        p0.C();
        return;
    }

    public static final synthetic int o(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeMineBinding p(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.MineAdapter q(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.MineAdapter r(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel s(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.N();
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MineViewModel t(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.O();
    }

    public static final synthetic int u(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        return p0.h;
    }

    public static final synthetic void v(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0, com.yunke.common.net.entity.UpdateAppEntity p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0, int p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void x(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0, int p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void y(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p0)
    {
        p0.Z();
        return;
    }

    private final void z()
    {
        this.Q();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("关于我们", 2131231501, 0, 4, 0));
        v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("隐私协议", 2131231509, 0, 4, 0));
        v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("注销账户", 2131231512, 0, 4, 0));
        v0_1.add(new com.yunke.helper.ui.materialHome.entity.MineFunctionEntity("在线客服", 2131231511, 0, 4, 0));
        int v1_1 = this.f;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
            v1_1 = 0;
        }
        v1_1.setNewInstance(v0_1);
        return;
    }

    public final java.util.ArrayList G()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.AddFriendItemEntity v1_1 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_1.setMessage("");
        v1_1.setRemark("微小助客服");
        v1_1.setFriendKey("RPASOFT");
        v0_1.add(v1_1);
        return v0_1;
    }

    public final String I(double p3)
    {
        String v3_1 = new java.text.DecimalFormat("0.00").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(number)");
        return v3_1;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener J()
    {
        return this.j;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener K()
    {
        return this.i;
    }

    public final void R(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "config");
        int v0_6 = p8.hashCode();
        android.widget.TextView v5 = 0;
        if (v0_6 == -905957840) {
            if (p8.equals("senior")) {
                android.widget.TextView v8_8 = this.b;
                if (v8_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_8 = 0;
                }
                v8_8.ivVipBg.setImageResource(2131231676);
                android.widget.TextView v8_10 = this.b;
                if (v8_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_10 = 0;
                }
                v8_10.ivVipStatus.setImageResource(2131231681);
                android.widget.TextView v8_12 = this.b;
                if (v8_12 != null) {
                    v5 = v8_12;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5.tvVipEndTime.setTextColor(this.getResources().getColor(2131100609));
                return;
            }
        } else {
            if (v0_6 == 658014001) {
                if (p8.equals("smartHosting")) {
                    android.widget.TextView v8_15 = this.b;
                    if (v8_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_15 = 0;
                    }
                    v8_15.ivVipBg.setImageResource(2131231677);
                    android.widget.TextView v8_17 = this.b;
                    if (v8_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_17 = 0;
                    }
                    v8_17.ivVipStatus.setImageResource(2131231683);
                    android.widget.TextView v8_19 = this.b;
                    if (v8_19 != null) {
                        v5 = v8_19;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v5.tvVipEndTime.setTextColor(this.getResources().getColor(2131100600));
                    return;
                }
            } else {
                if ((v0_6 == 1312628413) && (p8.equals("standard"))) {
                    android.widget.TextView v8_22 = this.b;
                    if (v8_22 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_22 = 0;
                    }
                    v8_22.ivVipBg.setImageResource(2131231675);
                    android.widget.TextView v8_24 = this.b;
                    if (v8_24 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v8_24 = 0;
                    }
                    v8_24.ivVipStatus.setImageResource(2131231680);
                    android.widget.TextView v8_26 = this.b;
                    if (v8_26 != null) {
                        v5 = v8_26;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v5.tvVipEndTime.setTextColor(this.getResources().getColor(2131100604));
                    return;
                }
            }
        }
        android.widget.TextView v8_1 = this.b;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        v8_1.ivVipBg.setImageResource(2131231675);
        android.widget.TextView v8_3 = this.b;
        if (v8_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_3 = 0;
        }
        v8_3.ivVipStatus.setImageResource(2131231680);
        android.widget.TextView v8_5 = this.b;
        if (v8_5 != null) {
            v5 = v8_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5.tvVipEndTime.setTextColor(this.getResources().getColor(2131100604));
        return;
    }

    public final void S(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "type");
        int v0_12 = p6.hashCode();
        com.yunke.helper.ui.databinding.FragmentHomeMineBinding v2 = 0;
        if (v0_12 == 1444) {
            if (p6.equals("-1")) {
                android.widget.TextView v6_5 = this.b;
                if (v6_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_5 = 0;
                }
                v6_5.ivVipBg.setImageResource(2131231653);
                android.widget.TextView v6_7 = this.b;
                if (v6_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_7 = 0;
                }
                v6_7.ivVipStatus.setImageResource(2131231682);
                android.widget.TextView v6_9 = this.b;
                if (v6_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_9 = 0;
                }
                v6_9.tvVipEndTime.setText("会员权益暂未开通，升级尊享权益");
                android.widget.TextView v6_11 = this.b;
                if (v6_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_11 = 0;
                }
                v6_11.tvVipEndTime.setTextColor(this.getResources().getColor(2131100614));
                android.widget.TextView v6_13 = this.b;
                if (v6_13 != null) {
                    v2 = v6_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.ivUpgradeVip.setVisibility(0);
            }
        } else {
            switch (v0_12) {
                case 48:
                    if (p6.equals("0")) {
                    }
                    break;
                case 49:
                    if (p6.equals("1")) {
                        android.widget.TextView v6_25 = this.b;
                        if (v6_25 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_25 = 0;
                        }
                        v6_25.ivVipBg.setImageResource(2131231655);
                        android.widget.TextView v6_27 = this.b;
                        if (v6_27 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_27 = 0;
                        }
                        v6_27.ivVipStatus.setImageResource(2131231685);
                        android.widget.TextView v6_29 = this.b;
                        if (v6_29 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_29 = 0;
                        }
                        android.widget.TextView v6_30 = v6_29.tvVipEndTime;
                        int v0_24 = this.b;
                        if (v0_24 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_24 = 0;
                        }
                        int v0_26 = v0_24.tvVipEndTime.getText();
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("到期时间 ");
                        v4_3.append(v0_26);
                        v6_30.setText(v4_3.toString());
                        android.widget.TextView v6_2 = this.b;
                        if (v6_2 != null) {
                            v2 = v6_2;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.tvVipEndTime.setTextColor(this.getResources().getColor(2131100611));
                        return;
                    }
                case 50:
                    if (p6.equals("2")) {
                        android.widget.TextView v6_16 = this.b;
                        if (v6_16 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_16 = 0;
                        }
                        v6_16.ivVipBg.setImageResource(2131231654);
                        android.widget.TextView v6_18 = this.b;
                        if (v6_18 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_18 = 0;
                        }
                        v6_18.ivVipStatus.setImageResource(2131231684);
                        android.widget.TextView v6_20 = this.b;
                        if (v6_20 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_20 = 0;
                        }
                        android.widget.TextView v6_21 = v6_20.tvVipEndTime;
                        int v0_14 = this.b;
                        if (v0_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_14 = 0;
                        }
                        int v0_16 = v0_14.tvVipEndTime.getText();
                        StringBuilder v4_1 = new StringBuilder();
                        v4_1.append("到期时间 ");
                        v4_1.append(v0_16);
                        v6_21.setText(v4_1.toString());
                        android.widget.TextView v6_22 = this.b;
                        if (v6_22 != null) {
                            v2 = v6_22;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.tvVipEndTime.setTextColor(this.getResources().getColor(2131100667));
                        return;
                    }
                default:
            }
        }
        return;
    }

    public final void U()
    {
        android.widget.TextView v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivAvatar.setOnClickListener(this);
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivUpgradeVip.setOnClickListener(this);
        android.widget.TextView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.slMoney.setOnClickListener(this);
        android.widget.TextView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.btn.setOnClickListener(this);
        android.widget.TextView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clWallet.setOnClickListener(this);
        android.widget.TextView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvSwitch.setOnClickListener(this);
        android.widget.TextView v0_11 = this.b;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.ivBanner.setOnClickListener(this);
        android.widget.TextView v0_13 = this.b;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.ivVipBg.setOnClickListener(this);
        android.widget.TextView v0_15 = this.b;
        if (v0_15 != null) {
            v1_0 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_3;
        if (!com.yunke.helper.utils.k.d(this.requireContext())) {
            v1_3 = 0;
        } else {
            v1_3 = 8;
        }
        v1_0.btn.setVisibility(v1_3);
        return;
    }

    public final void W(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        String v1_2 = new StringBuilder();
        v1_2.append("----name---");
        v1_2.append(p9);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if (this.f == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
        }
        int v0_2 = this.f;
        com.yunke.helper.ui.materialHome.adapter.MineAdapter v2_0 = 0;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
            v0_2 = 0;
        }
        int v0_5 = v0_2.getData().size();
        int v3 = 0;
        while (v3 < v0_5) {
            String v5_0 = this.f;
            if (v5_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
                v5_0 = 0;
            }
            String v5_4 = ((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v5_0.getData().get(v3)).b();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("----mAdapter.data[i].name---");
            v6_1.append(v5_4);
            com.yunke.util.LogUtils.a.c(v6_1.toString());
            boolean v4_1 = this.f;
            if (!v4_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
                v4_1 = 0;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v4_1.getData().get(v3)).b(), p9)) {
                v3++;
            } else {
                java.util.List v9_1 = this.f;
                if (v9_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
                    v9_1 = 0;
                }
                v9_1.getData().remove(v3);
                break;
            }
        }
        java.util.List v9_3 = this.f;
        if (v9_3 != null) {
            v2_0 = v9_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapterBottom");
        }
        v2_0.notifyDataSetChanged();
        return;
    }

    public final void X(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        String v1_2 = new StringBuilder();
        v1_2.append("----name---");
        v1_2.append(p9);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if (this.e == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        int v0_2 = this.e;
        com.yunke.helper.ui.materialHome.adapter.MineAdapter v2_0 = 0;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        int v0_5 = v0_2.getData().size();
        int v3 = 0;
        while (v3 < v0_5) {
            String v5_0 = this.e;
            if (v5_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v5_0 = 0;
            }
            String v5_4 = ((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v5_0.getData().get(v3)).b();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("----mAdapter.data[i].name---");
            v6_1.append(v5_4);
            com.yunke.util.LogUtils.a.c(v6_1.toString());
            boolean v4_1 = this.e;
            if (!v4_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_1 = 0;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) v4_1.getData().get(v3)).b(), p9)) {
                v3++;
            } else {
                java.util.List v9_1 = this.e;
                if (v9_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v9_1 = 0;
                }
                v9_1.getData().remove(v3);
                break;
            }
        }
        java.util.List v9_3 = this.e;
        if (v9_3 != null) {
            v2_0 = v9_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_0.notifyDataSetChanged();
        return;
    }

    public void onClick(android.view.View p8)
    {
        int v8_17;
        androidx.fragment.app.FragmentActivity v0_0 = 0;
        if (p8 == 0) {
            v8_17 = 0;
        } else {
            v8_17 = Integer.valueOf(p8.getId());
        }
        Class v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        Class v1_7 = v1_1.tvSwitch.getId();
        if ((v8_17 == 0) || (v8_17.intValue() != v1_7)) {
            Class v1_24 = this.b;
            if (v1_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_24 = 0;
            }
            Class v1_26 = v1_24.ivUpgradeVip.getId();
            if ((v8_17 == 0) || (v8_17.intValue() != v1_26)) {
                Class v1_27 = this.b;
                if (v1_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_27 = 0;
                }
                Class v1_29 = v1_27.ivAvatar.getId();
                if ((v8_17 == 0) || (v8_17.intValue() != v1_29)) {
                    Class v1_31 = this.b;
                    if (v1_31 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_31 = 0;
                    }
                    Class v1_33 = v1_31.ivBanner.getId();
                    if ((v8_17 == 0) || (v8_17.intValue() != v1_33)) {
                        Class v1_4 = this.b;
                        if (v1_4 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_4 = 0;
                        }
                        Class v1_6 = v1_4.ivVipBg.getId();
                        if ((v8_17 == 0) || (v8_17.intValue() != v1_6)) {
                            Class v1_10 = this.b;
                            if (v1_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_10 = 0;
                            }
                            Class v1_12 = v1_10.btn.getId();
                            if ((v8_17 == 0) || (v8_17.intValue() != v1_12)) {
                                Class v1_16 = this.b;
                                if (v1_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_16 = 0;
                                }
                                Class v1_18 = v1_16.clWallet.getId();
                                if ((v8_17 == 0) || (v8_17.intValue() != v1_18)) {
                                    Class v1_19 = this.b;
                                    if (v1_19 != null) {
                                        v0_0 = v1_19;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    androidx.fragment.app.FragmentActivity v0_14 = v0_0.slMoney.getId();
                                    if ((v8_17 == 0) || (v8_17.intValue() != v0_14)) {
                                        return;
                                    }
                                }
                                if (com.yunke.login.m1.a() != null) {
                                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.mine.MoneyLogActivity));
                                }
                            } else {
                                androidx.fragment.app.FragmentActivity v0_9 = Boolean.FALSE;
                                int v8_15 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).N(v0_9).M(v0_9).Z(1);
                                Class v1_13 = this.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "requireContext()");
                                v8_15.r(new com.yunke.helper.dialog.NewLoginOutDialog(v1_13).Z(new com.yunke.helper.ui.materialHome.frag.HomeMineFragment$onClick$2())).P();
                                return;
                            }
                        } else {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.FALSE)) {
                                int v8_10 = this.requireActivity();
                                androidx.fragment.app.FragmentActivity v0_7 = new android.content.Intent();
                                v0_7.putExtra("type", "2");
                                v0_7.setClass(this.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
                                v8_10.startActivity(v0_7);
                                return;
                            }
                        }
                        return;
                    } else {
                        int v8_30 = com.yunke.common.utils.b0.h("key_wx_open_id", "");
                        if ((v8_30 != 0) && (v8_30.length() != 0)) {
                            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.mine.invite.InviteFriendActivity));
                            return;
                        } else {
                            int v8_4 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).N(Boolean.FALSE);
                            Class v1_2 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireActivity()");
                            v8_4.r(new com.yunke.helper.dialog.BindWechatDialog(v1_2)).P();
                            return;
                        }
                    }
                } else {
                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.PersonalInformationActivity));
                    return;
                }
            } else {
                this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.web.PayVipWebView));
                return;
            }
        } else {
            int v8_23 = new android.content.Intent();
            v8_23.setClass(this.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
            v8_23.putExtra("userId", com.yunke.common.i.d().getUserId());
            v8_23.putExtra("phone", com.yunke.common.i.d().getPhone());
            v8_23.putExtra("type", 1);
            this.startActivity(v8_23);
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
        androidx.constraintlayout.widget.ConstraintLayout v1_5 = com.yunke.helper.ui.databinding.FragmentHomeMineBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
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
        this.A();
        this.z();
        this.B();
        this.O().c(com.yunke.helper.utils.k.d(this.requireContext()));
        this.H();
        this.O().j();
        this.O().getVipInfo();
        this.O().m();
        if (com.yunke.helper.u0.a(0)) {
            String v0_5 = this.b;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.tvSwitch.setVisibility(8);
            this.W("在线客服");
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.U();
        return;
    }
}
