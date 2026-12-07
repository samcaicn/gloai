package com.yunke.helper.ui.wxcontacts;
final class AddressBookCustomerLabelsModifyActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity a;

    AddressBookCustomerLabelsModifyActivity$initLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p8)
    {
        java.util.Iterator v8_1 = p8.iterator();
        while (v8_1.hasNext()) {
            android.widget.LinearLayout v0_6 = ((com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity) v8_1.next());
            java.util.List v1_0 = v0_6.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "wechatIdLabelEntity.labelList");
            if (!v1_0.isEmpty()) {
                java.util.List v1_2 = this.a;
                androidx.fragment.app.FragmentManager v3_1 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity.M(v1_2).b();
                String v4_0 = v0_6.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "wechatIdLabelEntity.wechatId");
                String v5_2 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity.L(this.a);
                if (v5_2 == null) {
                    v5_2 = "";
                }
                java.util.List v6 = v0_6.a();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "wechatIdLabelEntity.labelList");
                v0_6.c(com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity.K(v1_2, v3_1, v4_0, v5_2, v6));
            }
            java.util.List v1_5 = new com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity();
            v1_5.c("点击添加标签");
            v0_6.a().add(v1_5);
            com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity v2_3 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "wechatIdLabelEntity");
            androidx.fragment.app.FragmentManager v3_4 = this.a.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "supportFragmentManager");
            java.util.List v1_7 = new com.yunke.helper.ui.wxcontacts.view.WechatLabelView(v2_3, v0_6, v3_4);
            android.widget.LinearLayout v0_2 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerLabelsModifyActivity.J(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.ll.addView(v1_7);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
