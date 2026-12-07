package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$getTaskStatusInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;

    MainShareViewModel$getTaskStatusInfo$1(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        int v2_1;
        androidx.lifecycle.MutableLiveData v0_1 = this.a.K();
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.common.net.entity.TaskStatsInfoEntity) p2.getData());
        }
        v0_1.setValue(v2_1);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
