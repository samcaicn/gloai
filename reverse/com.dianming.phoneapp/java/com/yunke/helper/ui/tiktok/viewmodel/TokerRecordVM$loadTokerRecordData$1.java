package com.yunke.helper.ui.tiktok.viewmodel;
public final class TokerRecordVM$loadTokerRecordData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM a;

    TokerRecordVM$loadTokerRecordData$1(com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        if (p2.getData() != null) {
            com.yunke.helper.utils.MutableLiveDataStatus v0_9 = ((com.yunke.entity.YunkePageListCountEntity) p2.getData()).getPageList();
            if ((v0_9 != null) && (!v0_9.isEmpty())) {
                this.a.d().setValue(((com.yunke.entity.YunkePageListCountEntity) p2.getData()).getPageList());
                return;
            }
        }
        this.a.d().setValue(new java.util.ArrayList());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
