package com.yunke.helper.ui.materialHome.windowReply.viewModel;
public final class AddWindowNotificationReplyGroupViewModel$pushAutoSendGroup$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel a;

    AddWindowNotificationReplyGroupViewModel$pushAutoSendGroup$1(com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        String v4_1;
        super.onError(p4);
        androidx.lifecycle.MutableLiveData v0_4 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("--上传智能回复分组---onError");
        v1_3.append(v0_4);
        com.yunke.util.j.d(v1_3.toString());
        androidx.lifecycle.MutableLiveData v0_3 = this.a.k();
        if (p4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = p4.getMessage();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("上传失败 ");
        v1_1.append(v4_1);
        v0_3.postValue(v1_1.toString());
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
        com.yunke.util.j.d("--上传智能回复分组---onFailure");
        this.a.k().postValue("网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        int v0_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("--上传智能回复分组---onSuccess");
        v1_1.append(v0_2);
        com.yunke.util.j.d(v1_1.toString());
        if (p4 != null) {
            p4.getData();
        }
        this.a.k().postValue(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
