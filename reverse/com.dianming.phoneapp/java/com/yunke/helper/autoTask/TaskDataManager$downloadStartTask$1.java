package com.yunke.helper.autoTask;
public final class TaskDataManager$downloadStartTask$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic kotlin.jvm.functions.Function3 a;
    final synthetic com.yunke.repository.db.table.AggregateChatModel b;
    final synthetic String c;
    final synthetic boolean d;
    final synthetic kotlin.jvm.functions.Function2 e;

    TaskDataManager$downloadStartTask$1(kotlin.jvm.functions.Function3 p1, com.yunke.repository.db.table.AggregateChatModel p2, String p3, boolean p4, kotlin.jvm.functions.Function2 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public void a(String p3)
    {
        if (p3 == null) {
            p3 = "msg为空";
        }
        String v0_3 = new StringBuilder();
        v0_3.append("-------下载失败333 ");
        v0_3.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_3.toString());
        com.yunke.util.j.c("AutoTaskQueueService", "-------下载失败");
        if (!android.text.TextUtils.isEmpty(this.b.getId())) {
            String v0_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
            Boolean v1_2 = this.b.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            com.yunke.helper.service.PrivateSendMessageUtil.a.a(v0_1, v1_2);
            this.e.invoke(this.c, Boolean.valueOf(this.d));
            return;
        } else {
            return;
        }
    }

    public void b(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.util.j.c("AutoTaskQueueService", "----下载成功去执行任务333---");
        this.a.invoke(this.b, this.c, Boolean.valueOf(this.d));
        return;
    }
}
