package com.yunke.helper.ui.login;
public final class ChooseIdentityActivity$listCompanysByPhone$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.login.ChooseIdentityActivity a;

    ChooseIdentityActivity$listCompanysByPhone$1(com.yunke.helper.ui.login.ChooseIdentityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        String v4_2;
        super.onError(p4);
        com.yunke.helper.ui.login.ChooseIdentityActivity v0 = this.a;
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
        com.yunke.helper.ui.login.ChooseIdentityActivity.R(v0, v1_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p6)
    {
        if ((p6 != null) && (p6.getData() != null)) {
            com.bumptech.glide.l v0_11 = com.yunke.helper.ui.login.ChooseIdentityActivity.N(this.a);
            com.yunke.common.widget.CircleImageView v1_14 = this.a;
            com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter v6_8 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_8, "null cannot be cast to non-null type kotlin.collections.List<com.yunke.common.net.entity.CompanyConfigEntity>");
            v0_11.addAll(v1_14.S(v6_8));
        }
        com.bumptech.glide.l v0_3 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.login.ChooseIdentityActivity.N(this.a));
        com.yunke.common.widget.CircleImageView v1_7 = new StringBuilder();
        v1_7.append("--mCompanyData--");
        v1_7.append(v0_3);
        com.yunke.util.LogUtils.a.c(v1_7.toString());
        com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter v6_5 = com.yunke.helper.ui.login.ChooseIdentityActivity.N(this.a).iterator();
        while (v6_5.hasNext()) {
            com.bumptech.glide.l v0_10 = ((com.yunke.common.net.entity.CompanyConfigEntity) v6_5.next());
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.login.ChooseIdentityActivity.P(this.a), v0_10.getUserId())) {
                com.yunke.common.widget.CircleImageView v1_12 = com.yunke.helper.ui.login.ChooseIdentityActivity.K(this.a);
                com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding v2_1 = 0;
                if (v1_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_12 = 0;
                }
                com.yunke.common.widget.CircleImageView v1_13 = v1_12.tvCompany;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_13);
                v1_13.setText(v0_10.getCompany());
                v0_10.setmTemp(1);
                if ((!android.text.TextUtils.isEmpty(v0_10.getHeadUrl())) && (com.blankj.utilcode.util.a.R(this.a))) {
                    com.bumptech.glide.l v0_0 = com.bumptech.glide.b.I(this.a).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(com.yunke.common.utils.o.d(com.yunke.login.m1.a().getHeadUrl()));
                    com.yunke.common.widget.CircleImageView v1_2 = com.yunke.helper.ui.login.ChooseIdentityActivity.K(this.a);
                    if (v1_2 != null) {
                        v2_1 = v1_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    com.yunke.common.widget.CircleImageView v1_3 = v2_1.circleImageView;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                    v0_0.p1(v1_3);
                }
            }
        }
        com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter v6_7 = com.yunke.helper.ui.login.ChooseIdentityActivity.M(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7);
        v6_7.d(com.yunke.helper.ui.login.ChooseIdentityActivity.N(this.a));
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
        com.yunke.helper.ui.login.ChooseIdentityActivity.R(this.a, "网络异常，请检查网络");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
