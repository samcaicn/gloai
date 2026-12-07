package com.yunke.helper.task.wework;
public final class WeWorkTaskDataHelper$getNewTask$1 extends com.yunke.net.a {
    final synthetic android.content.Context a;
    final synthetic String b;
    final synthetic boolean c;

    WeWorkTaskDataHelper$getNewTask$1(android.content.Context p1, String p2, boolean p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        int v0_2 = new StringBuilder();
        v0_2.append("---获取数据Error，停止任务---");
        v0_2.append(com.blankj.utilcode.util.k0.v(p3));
        v0_2.append(125);
        com.yunke.util.j.d(v0_2.toString());
        if (this.c) {
            com.yunke.util.j.d("-----聚合聊天--- TaskId.stop()333---");
            com.yunke.helper.task.TaskId.stop();
        }
        com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.f(0);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p6)
    {
        if (p6 == null) {
            com.yunke.util.LogUtils.a.c("---获取数据异常--body==null");
            if (this.c) {
                com.yunke.util.j.d("-----聚合聊天--- TaskId.stop()222---");
                com.yunke.helper.task.TaskId.stop();
                com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.i(this.a, this.b);
            }
            com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.f(0);
            return;
        } else {
            android.content.Context v1_2 = new StringBuilder();
            v1_2.append("---获取下来的数据总数----");
            v1_2.append(p6.getData().size());
            com.yunke.util.j.d(v1_2.toString());
            if (p6.getData().size() <= 0) {
                if (this.c) {
                    com.yunke.util.j.d("-----聚合聊天--- TaskId.stop()111---");
                    com.yunke.helper.task.TaskId.stop();
                    com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.i(this.a, this.b);
                }
                com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.f(0);
                return;
            } else {
                android.content.Context v1_8 = com.yunke.helper.task.wework.WeWorkTaskDataHelper.a;
                String v2_5 = this.a;
                String v3 = this.b;
                android.content.Context v6_9 = p6.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "body.data");
                android.content.Context v6_10 = v1_8.c(v2_5, v3, v6_9);
                if (v6_10 == null) {
                    com.yunke.util.j.d("--当前数据全是有问题的，放弃执行啊啊啊啊啊");
                    if (this.c) {
                        com.yunke.helper.task.TaskId.stop();
                    }
                    v1_8.f(0);
                    v1_8.i(this.a, this.b);
                    return;
                } else {
                    String v0_3 = new StringBuilder();
                    v0_3.append("---当前要执行的数据---");
                    v0_3.append(com.blankj.utilcode.util.k0.v(v6_10));
                    v0_3.append(125);
                    com.yunke.util.j.d(v0_3.toString());
                    com.yunke.helper.task.wework.WeWorkTaskDataHelper.a(v1_8, this.a, v6_10, this.b);
                    return;
                }
            }
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("---获取数据网络异常，停止任务---");
        if (this.c) {
            com.yunke.util.j.d("-----聚合聊天--- TaskId.stop()444---");
            com.yunke.helper.task.TaskId.stop();
        }
        com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.f(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
