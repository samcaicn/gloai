package com.yunke.helper.ui.materialHome.aiWork;
final class AiCustomerProfileInfoActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity a;

    AiCustomerProfileInfoActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.CustomerProfileInfoEntity p9)
    {
        if (p9 != null) {
            com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity v0 = this.a;
            boolean v1_4 = p9.getCusWxNickName();
            String v2_0 = "";
            if (v1_4) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "it.cusWxNickName ?: \"\"");
            } else {
                v1_4 = "";
            }
            com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.O(v0, v1_4);
            boolean v1_0 = p9.getCusWxId();
            if (v1_0) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "it.cusWxId ?: \"\"");
            } else {
                v1_0 = "";
            }
            com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.P(v0, v1_0);
            com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.N(v0, p9.getProfileNum());
            boolean v1_2 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.J(v0);
            String[] v3_1 = 0;
            if (!v1_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_2 = 0;
            }
            boolean v1_3 = v1_2.tvName;
            int v5_0 = p9.getCusWxNickName();
            if (v5_0 != 0) {
                v2_0 = v5_0;
            }
            v1_3.setText(v2_0);
            boolean v1_5 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.J(v0);
            if (!v1_5) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            boolean v1_6 = v1_5.tvArea;
            String v2_1 = p9.getCusWxRegion();
            int v5_2 = new StringBuilder();
            v5_2.append("地区:");
            v5_2.append(v2_1);
            v1_6.setText(v5_2.toString());
            boolean v1_7 = com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.J(v0);
            if (v1_7) {
                v3_1 = v1_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            boolean v1_8 = v3_1.tvRemark;
            String v2_3 = p9.getCusWxSign();
            String[] v3_3 = new StringBuilder();
            v3_3.append("签名:");
            v3_3.append(v2_3);
            v1_8.setText(v3_3.toString());
            if (!android.text.TextUtils.isEmpty(p9.getCusWxProfile())) {
                boolean v1_11 = p9.getCusWxProfile();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "it.cusWxProfile");
                v0.U(v1_11);
            }
            if (!android.text.TextUtils.isEmpty(p9.getCusWxLabel())) {
                String v2_6 = p9.getCusWxLabel();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "it.cusWxLabel");
                com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.M(v0, kotlin.text.StringsKt.split$default(v2_6, new String[] {"，"}), 0, 0, 6, 0));
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.CustomerProfileInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
