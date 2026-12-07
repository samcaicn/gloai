package com.yunke.helper.dialog;
public final class AiCustomerProfileDialog$getContentList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.dialog.AiCustomerProfileDialog a;

    AiCustomerProfileDialog$getContentList$1(com.yunke.helper.dialog.AiCustomerProfileDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != null) && ((p3.getData() != null) && (((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList() != null))) {
            com.yunke.helper.dialog.AiCustomerProfileDialog v0_0 = this.a;
            java.util.ArrayList v3_3 = ((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "body.data.pageList");
            v0_0.setRv(v3_3);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
