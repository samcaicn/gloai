package com.yunke.helper.autoTask;
public final class CustomerExpansionTaskManager$startTikTokTask$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function4 b;
    final synthetic String c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;
    final synthetic kotlin.jvm.functions.Function0 e;

    CustomerExpansionTaskManager$startTikTokTask$1(String p1, kotlin.jvm.functions.Function4 p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, kotlin.jvm.functions.Function0 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        super.onError(p3);
        kotlin.jvm.functions.Function0 v3_3 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_3 = new StringBuilder();
        v0_3.append("startTikTokTask--onError-");
        v0_3.append(v3_3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_3.toString());
        this.e.invoke();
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
        com.yunke.util.j.c("AutoTaskQueueService", "startTikTokTask网络异常");
        this.e.invoke();
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        com.yunke.repository.model.TiktokTaskConfigModel v6_2 = ((com.yunke.repository.model.TiktokTaskConfigModel) p6.getData());
        if (v6_2 != null) {
            String v0_1 = this.a;
            kotlin.jvm.functions.Function4 v1 = this.b;
            String v2 = this.c;
            com.yunke.repository.db.table.AppInstanceModel v3 = this.d;
            if (v6_2.getTodayFollowMax() > 0) {
                v6_2.setTaskId(v0_1);
                v1.invoke(v6_2, v0_1, v2, v3);
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
