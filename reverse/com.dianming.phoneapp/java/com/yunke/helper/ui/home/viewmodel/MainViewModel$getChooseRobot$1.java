package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getChooseRobot$1 extends com.yunke.net.a {

    MainViewModel$getChooseRobot$1()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 == 0) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000")) || (p3.getData() == null))) {
            int v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        com.yunke.common.utils.b0.p("key_last_message_robot", v3_1);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
