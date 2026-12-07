package com.yunke.helper.service;
public final class PrivateSendMessageTaskQueueService$downloadStartTask$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.service.PrivateSendMessageTaskQueueService a;
    final synthetic com.yunke.repository.db.table.AggregateChatModel b;

    PrivateSendMessageTaskQueueService$downloadStartTask$1(com.yunke.helper.service.PrivateSendMessageTaskQueueService p1, com.yunke.repository.db.table.AggregateChatModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        if (p3 == null) {
            p3 = "msg为空";
        }
        android.app.Application v0_3 = new StringBuilder();
        v0_3.append("-------下载失败333 ");
        v0_3.append(p3);
        com.yunke.util.j.c("wxz", v0_3.toString());
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "-------下载失败");
        if (!android.text.TextUtils.isEmpty(this.b.getId())) {
            android.app.Application v0_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
            String v1_2 = this.b.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            com.yunke.helper.service.PrivateSendMessageUtil.a.a(v0_2, v1_2);
            com.yunke.helper.service.PrivateSendMessageTaskQueueService.b(this.a);
            return;
        } else {
            return;
        }
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "----下载成功去执行任务333---");
        com.yunke.helper.service.PrivateSendMessageTaskQueueService.d(this.a, this.b);
        return;
    }
}
