package com.yunke.helper.ui.home.viewmodel;
public final class HomeAddressViewModel$loadProgressAndResult$1 extends com.yunke.net.a {

    HomeAddressViewModel$loadProgressAndResult$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if (p4 != null) {
            String v0_0 = com.yunke.util.GsonUtils.a;
            com.yunke.common.utils.b0.s("key_address_book_sales_progress", v0_0.d(((com.yunke.common.net.entity.SalesProgressContactResultsEntity) p4.getData()).getSalesProgress()));
            com.yunke.common.utils.b0.s("key_address_book_contact_results", v0_0.d(((com.yunke.common.net.entity.SalesProgressContactResultsEntity) p4.getData()).getContactResults()));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
