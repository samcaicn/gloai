package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$6(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.VipInfoEntity p6)
    {
        if (p6 != null) {
            String v1_0 = "";
            com.yunke.helper.ui.databinding.FragmentHomeMineBinding v2_0 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeMineFragment.s(this.a).N().getValue(), Boolean.FALSE)) {
                if (android.text.TextUtils.isEmpty(com.yunke.login.m1.a().getCompany())) {
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v6_6 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                    if (v6_6 != null) {
                        v2_0 = v6_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.tvCompany.setVisibility(8);
                } else {
                    int v0_11 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                    if (v0_11 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_11 = 0;
                    }
                    int v0_12 = v0_11.tvVipEndTime;
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v6_8 = p6.getDeadLine();
                    if (v6_8 != null) {
                        v1_0 = v6_8;
                    }
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v6_9 = com.yunke.common.utils.e.e(v1_0);
                    String v1_3 = new StringBuilder();
                    v1_3.append("到期时间 ");
                    v1_3.append(v6_9);
                    v0_12.setText(v1_3.toString());
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v6_12 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                    if (v6_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_12 = 0;
                    }
                    v6_12.tvCompany.setText(com.yunke.login.m1.a().getCompany());
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment v6_15 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                    if (v6_15 != null) {
                        v2_0 = v6_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.tvCompany.setVisibility(0);
                    return;
                }
            } else {
                int v0_18 = p6.getIsVip();
                if ((v0_18 != 0) && (v0_18.length() != 0)) {
                    String v4_0 = "1";
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("1", p6.getIsVip())) {
                        this.a.S("0");
                        return;
                    } else {
                        int v0_24 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                        if (v0_24 != 0) {
                            v2_0 = v0_24;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        int v0_25 = v2_0.tvVipEndTime;
                        com.yunke.helper.ui.databinding.FragmentHomeMineBinding v2_1 = p6.getDeadLine();
                        if (v2_1 != null) {
                            v1_0 = v2_1;
                        }
                        v0_25.setText(com.yunke.common.utils.e.e(v1_0));
                        if ((p6.getMemberType() != null) && (p6.getMemberType().getType() == 2)) {
                            v4_0 = "2";
                        }
                        this.a.S(v4_0);
                        return;
                    }
                } else {
                    this.a.S("-1");
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.VipInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
