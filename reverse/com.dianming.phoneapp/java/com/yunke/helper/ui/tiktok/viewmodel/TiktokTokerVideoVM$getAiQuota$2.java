package com.yunke.helper.ui.tiktok.viewmodel;
public final class TiktokTokerVideoVM$getAiQuota$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM a;

    TiktokTokerVideoVM$getAiQuota$2(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        int v2_1;
        super.onError(p2);
        androidx.lifecycle.MutableLiveData v0_1 = this.a.a();
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getMsg();
        }
        v0_1.setValue(v2_1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.a().setValue("");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 == null) || (p4.getData() == null)) {
            String v4_1;
            androidx.lifecycle.MutableLiveData v0_6 = this.a.a();
            if (p4 == null) {
                v4_1 = 0;
            } else {
                v4_1 = p4.getMsg();
            }
            v0_6.setValue(v4_1);
            return;
        } else {
            String v4_2;
            this.a.f().setValue(p4.getData());
            androidx.lifecycle.MutableLiveData v0_4 = this.a.a();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "10000")) {
                v4_2 = p4.getMsg();
            } else {
                v4_2 = "";
            }
            v0_4.setValue(v4_2);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
