package com.yunke.helper.ui.login;
public final class SwitchEnterpriseActivity$listCompanysByPhone$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.login.SwitchEnterpriseActivity a;

    SwitchEnterpriseActivity$listCompanysByPhone$1(com.yunke.helper.ui.login.SwitchEnterpriseActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        String v4_2;
        super.onError(p4);
        com.yunke.helper.ui.login.SwitchEnterpriseActivity v0 = this.a;
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getMessage();
        }
        if (v4_2 == null) {
            v4_2 = "";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("登录异常");
        v1_1.append(v4_2);
        com.yunke.common.util.a.b(v0, v1_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        if ((p7 != null) && (p7.getData() != null)) {
            java.util.ArrayList v0_8 = this.a;
            java.util.List v7_2 = p7.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2, "null cannot be cast to non-null type kotlin.collections.List<com.yunke.common.net.entity.CompanyConfigEntity>");
            java.util.List v7_1 = v0_8.R(v7_2);
            java.util.ArrayList v0_0 = v7_1.iterator();
            do {
                com.yunke.common.widget.CircleImageView v2_0 = 0;
                if (!v0_0.hasNext()) {
                    com.bumptech.glide.l v1_2 = com.yunke.util.GsonUtils.a.d(v7_1);
                    com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding v3_1 = new StringBuilder();
                    v3_1.append("---entityList--");
                    v3_1.append(v1_2);
                    com.yunke.util.LogUtils.a.c(v3_1.toString());
                    java.util.ArrayList v0_4 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.L(this.a);
                    if (v0_4 != null) {
                        v2_0 = v0_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v2_0.setNewInstance(new java.util.ArrayList(v7_1));
                } else {
                    com.bumptech.glide.l v1_5 = ((com.yunke.common.net.entity.CompanyConfigEntity) v0_0.next());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.login.SwitchEnterpriseActivity.N(this.a), v1_5.getUserId())) {
                        com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding v3_6 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.K(this.a);
                        if (v3_6 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_6 = 0;
                        }
                        v3_6.tvName.setText(v1_5.getCompany());
                    }
                }
            } while((android.text.TextUtils.isEmpty(v1_5.getHeadUrl())) || (!com.blankj.utilcode.util.a.R(this.a)));
            com.bumptech.glide.l v1_14 = com.bumptech.glide.b.I(this.a).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231988))).O(com.yunke.common.utils.o.d(com.yunke.login.m1.a().getHeadUrl()));
            com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding v3_18 = com.yunke.helper.ui.login.SwitchEnterpriseActivity.K(this.a);
            if (v3_18 != null) {
                v2_0 = v3_18;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_14.p1(v2_0.circleImageView);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.common.util.a.b(this.a, "网络异常，请检查网络");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
