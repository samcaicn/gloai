package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookCustomerDetailsViewModel$getFlowInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel a;

    AddressBookCustomerDetailsViewModel$getFlowInfo$1(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if (p3.getData() != null) {
            this.a.d().setValue(p3.getData());
            if ((((com.yunke.common.net.entity.GenjinEntity) p3.getData()).getCutomerTags() != null) && (((com.yunke.common.net.entity.GenjinEntity) p3.getData()).getCutomerTags().size() > 0)) {
                java.util.ArrayList v0_9 = new java.util.ArrayList();
                androidx.lifecycle.MutableLiveData v3_4 = ((com.yunke.common.net.entity.GenjinEntity) p3.getData()).getCutomerTags().iterator();
                while (v3_4.hasNext()) {
                    v0_9.add(((com.yunke.common.net.entity.CustomerLableEntity) v3_4.next()).getGroupName());
                }
                this.a.k().setValue(v0_9);
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
