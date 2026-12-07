package com.yunke.helper.ui.mine.viewmodel;
public final class MakeMoneyInviteViewModel$getInviteRank$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel a;

    MakeMoneyInviteViewModel$getInviteRank$1(com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        if (p3 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = p3.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "body.data");
            if (!v0_1.isEmpty()) {
                this.a.b().setValue(p3.getData());
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
