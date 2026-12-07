package com.yunke.helper.ui.home.viewmodel;
public final class MineViewModel$getbindCompanyState$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MineViewModel a;

    MineViewModel$getbindCompanyState$1(com.yunke.helper.ui.home.viewmodel.MineViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        int v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        int v2_2 = ((com.yunke.common.net.entity.ApplyBindCompanyStatusEntity) p2.getData());
        if (v2_2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.getCreateCompany();
        }
        this.a.a().setValue(v2_3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
