package com.yunke.helper.ui.notificationAuto;
public final class NotificationSendAutoService$getAiReplyContent$2 extends com.yunke.net.a {
    final synthetic android.service.notification.StatusBarNotification a;

    NotificationSendAutoService$getAiReplyContent$2(android.service.notification.StatusBarNotification p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----获取大模型消息--onError");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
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
        com.yunke.util.j.d("-----获取大模型消息--onFailure");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        com.yunke.helper.ui.notificationAuto.NotificationHelper v0_5 = com.yunke.util.GsonUtils.a.d(p4);
        android.service.notification.StatusBarNotification v1_3 = new StringBuilder();
        v1_3.append("-----获取大模型消息--onSuccess");
        v1_3.append(v0_5);
        com.yunke.util.j.d(v1_3.toString());
        if ((p4 != null) && ((p4.getData() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.StringIdBatchIdEntity) p4.getData()).getId())))) {
            String v4_3 = ((com.yunke.common.net.entity.StringIdBatchIdEntity) p4.getData()).getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "body.data.id");
            com.yunke.helper.ui.notificationAuto.NotificationHelper.a.h(v4_3, this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
