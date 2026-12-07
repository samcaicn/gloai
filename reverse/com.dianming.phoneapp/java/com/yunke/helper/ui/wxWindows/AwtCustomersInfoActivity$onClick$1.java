package com.yunke.helper.ui.wxWindows;
public final class AwtCustomersInfoActivity$onClick$1 implements com.yunke.helper.dialog.AwtPhoneDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity a;

    AwtCustomersInfoActivity$onClick$1(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        return;
    }

    public void b(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "phone");
        com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel v0_3 = new java.util.ArrayList();
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v1_7 = new com.yunke.common.net.entity.AwtPhoneListEntity();
        v1_7.setCellPhone(p5);
        v0_3.add(v1_7);
        com.yunke.common.net.request.AwtSaveInfoBody v5_2 = this.a;
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v1_0 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(v5_2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v1_1 = v1_0.getCustomerWechatAlias();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mWxBody!!.customerWechatAlias");
        int v2_2 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
        int v2_3 = v2_2.getWechatAlias();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "mWxBody!!.wechatAlias");
        com.yunke.common.net.request.AwtSaveInfoBody v5_1 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.O(v5_2, v1_1, v2_3, v0_3);
        com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(v5_1));
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.V(this.a, 1);
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.Q(this.a).e(this.a, v5_1, 0);
        return;
    }
}
