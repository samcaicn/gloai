package com.yunke.helper.ui.materialHome.windowReply.viewModel;
public final class AddWindowNotificationReplyGroupViewModel$deleteAutoReply$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel a;

    AddWindowNotificationReplyGroupViewModel$deleteAutoReply$1(com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        String v4_2;
        super.onError(p4);
        androidx.lifecycle.MutableLiveData v0_1 = this.a.k();
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getMessage();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("删除失败 ");
        v1_1.append(v4_2);
        v0_1.postValue(v1_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.k().postValue(0);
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
        this.a.k().postValue("删除失败，网络异常！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
