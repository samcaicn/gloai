package com.yunke.helper.ui.contactAddress;
public final class ContactAddressAddActivity$initType$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.contactAddress.ContactAddressAddActivity a;

    ContactAddressAddActivity$initType$1(com.yunke.helper.ui.contactAddress.ContactAddressAddActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        if (p3 != 0) {
            com.yunke.helper.ui.contactAddress.ContactAddressAddActivity v0 = this.a;
            int v3_2 = Integer.valueOf(p3.getData());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "valueOf(body.data)");
            com.yunke.helper.ui.contactAddress.ContactAddressAddActivity.S(v0, v3_2.intValue());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
