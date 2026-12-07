package com.yunke.helper.autoTask;
public final class AiAutoDBUtil$getTaskList$2$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    AiAutoDBUtil$getTaskList$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        super.onError(p4);
        Object v0_3 = com.yunke.helper.script.Script.a.n();
        kotlinx.coroutines.CancellableContinuation v4_5 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("---onError---");
        v1_2.append(v4_5);
        com.yunke.util.j.c(v0_3, v1_2.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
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
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(0));
        }
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        java.util.List v5_4;
        kotlinx.coroutines.CancellableContinuation v0_1 = com.yunke.helper.script.Script.a.n();
        Object v1_6 = com.yunke.util.GsonUtils.a.d(p5);
        int v2_8 = new StringBuilder();
        v2_8.append("---onSuccess---");
        v2_8.append(v1_6);
        com.yunke.util.j.c(v0_1, v2_8.toString());
        if (p5 == null) {
            v5_4 = 0;
        } else {
            java.util.List v5_2 = ((com.yunke.entity.YunkeListEntity) p5.getData());
            if (v5_2 == null) {
            } else {
                java.util.List v5_3 = v5_2.getDataDataList();
                if (v5_3 == null) {
                } else {
                    kotlinx.coroutines.CancellableContinuation v0_3 = new java.util.ArrayList();
                    java.util.List v5_5 = v5_3.iterator();
                    while (v5_5.hasNext()) {
                        int v2_7;
                        Object v1_7 = v5_5.next();
                        int v2_5 = ((com.yunke.common.net.entity.TaskEntity) v1_7).getTaskKey();
                        if ((v2_5 != 0) && (v2_5.length() != 0)) {
                            v2_7 = 0;
                        } else {
                            v2_7 = 1;
                        }
                        if (v2_7 == 0) {
                            v0_3.add(v1_7);
                        }
                    }
                    v5_4 = kotlin.collections.CollectionsKt.toMutableList(v0_3);
                }
            }
        }
        kotlinx.coroutines.CancellableContinuation v0_5 = com.yunke.helper.script.Script.a.n();
        Object v1_4 = com.yunke.util.GsonUtils.a.d(v5_4);
        int v2_1 = new StringBuilder();
        v2_1.append("---onSuccess---result---");
        v2_1.append(v1_4);
        com.yunke.util.j.c(v0_5, v2_1.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(v5_4));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
