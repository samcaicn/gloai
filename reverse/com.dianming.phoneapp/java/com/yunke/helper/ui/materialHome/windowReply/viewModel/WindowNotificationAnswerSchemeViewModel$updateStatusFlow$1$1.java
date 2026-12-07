package com.yunke.helper.ui.materialHome.windowReply.viewModel;
public final class WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.channels.ProducerScope a;

    WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1$1(kotlinx.coroutines.channels.ProducerScope p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p5)
    {
        kotlinx.coroutines.channels.ProducerScope v5_1;
        super.onError(p5);
        com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Error v1_4 = com.yunke.util.GsonUtils.a.d(p5);
        int v2_2 = new StringBuilder();
        v2_2.append("---updateStatusFlow---onError--");
        v2_2.append(v1_4);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        int v0_1 = this.a;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = p5.getMessage();
        }
        if (v5_1 == null) {
            v5_1 = "开启错误";
        }
        v0_1.trySend-JP2dKIU(new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Error(v5_1));
        kotlinx.coroutines.channels.SendChannel$DefaultImpls.close$default(this.a, 0, 1, 0);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        kotlinx.coroutines.channels.ProducerScope v4_4 = com.yunke.util.GsonUtils.a.d(p4);
        int v1_3 = new StringBuilder();
        v1_3.append("---updateStatusFlow---onSuccess--");
        v1_3.append(v4_4);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
        this.a.trySend-JP2dKIU(com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Success.b);
        kotlinx.coroutines.channels.SendChannel$DefaultImpls.close$default(this.a, 0, 1, 0);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.trySend-JP2dKIU(new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Error("网络异常"));
        kotlinx.coroutines.channels.SendChannel$DefaultImpls.close$default(this.a, 0, 1, 0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
