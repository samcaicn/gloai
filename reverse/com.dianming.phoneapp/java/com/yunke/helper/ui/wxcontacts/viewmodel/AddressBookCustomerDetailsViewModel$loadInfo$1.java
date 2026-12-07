package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookCustomerDetailsViewModel$loadInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel a;
    final synthetic com.yunke.common.net.request.WxCustomerBody b;

    AddressBookCustomerDetailsViewModel$loadInfo$1(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel p1, com.yunke.common.net.request.WxCustomerBody p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel v0_1 = this.a;
        String v3_4 = ((com.yunke.common.net.entity.YunkeContactInfoEntity) p3.getData()).getInfo().getPlanCustomerId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "body.data.info.planCustomerId");
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel.a(v0_1, v3_4, this.b);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
