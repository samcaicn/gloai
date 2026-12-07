package com.yunke.helper.ui.task;
public final class TaskDataUtils$autoTaskSetting$1 extends com.yunke.net.a {
    final synthetic String a;

    TaskDataUtils$autoTaskSetting$1(String p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.ui.task.TaskDataUtils$autoTaskSetting$1.c();
        return;
    }

    private static final void c()
    {
        com.yunke.helper.accessibility.n.I0(com.yunke.common.utils.a.d());
        return;
    }

    public void b(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v0_1 = new StringBuilder();
        v0_1.append("TaskDataUtil: -----获取任务详情接口OnError, ");
        v0_1.append(p3);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.util.f.a("任务执行失败！");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = p3.getMessage();
        String v3_3 = new StringBuilder();
        v3_3.append("TaskDataUtil: -----获取任务详情接口onFailure, 网络异常 ");
        v3_3.append(v2_3);
        com.yunke.util.j.c("wxz", v3_3.toString());
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p12)
    {
        com.yunke.helper.ui.task.TaskDataUtils v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("-----onSuccess");
        com.yunke.util.j.c("wxz", "TaskDataUtil:  -----onSuccess");
        if ((p12 != null) && (p12.getData() != null)) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.TaskEntity) p12.getData()).getTaskStatus(), "3")) && (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.TaskEntity) p12.getData()).getTaskStatus(), "6"))) {
                if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                    com.yunke.util.j.c("wxz", "TaskDataUtil: -----没有任务执行");
                    v0_0.c("-----没有任务执行");
                    if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                        String v1_24 = this.a;
                        com.yunke.helper.ui.task.TaskDataUtils v5_5 = new StringBuilder();
                        v5_5.append("-----没有任务执行,启动奥利给 ");
                        v5_5.append(v1_24);
                        v0_0.c(v5_5.toString());
                        String v1_27 = com.yunke.util.GsonUtils.a.d(p12.getData());
                        com.yunke.helper.ui.task.TaskDataUtils v5_8 = new StringBuilder();
                        v5_8.append("-----没有任务执行, ");
                        v5_8.append(v1_27);
                        v0_0.c(v5_8.toString());
                        String v1_29 = this.a;
                        com.yunke.helper.ui.task.TaskDataUtils v5_10 = new StringBuilder();
                        v5_10.append("TaskDataUtil: -----没有任务执行,启动奥利给 ");
                        v5_10.append(v1_29);
                        com.yunke.util.j.c("wxz", v5_10.toString());
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("3", ((com.yunke.common.net.entity.TaskEntity) p12.getData()).getTaskType())) {
                            v0_0.c("-----自动--22222");
                            android.app.Activity v6_4 = com.yunke.common.utils.a.d();
                            x2.b v12_9 = p12.getData();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_9, "body.data");
                            com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, v6_4, ((com.yunke.common.net.entity.TaskEntity) v12_9), 0, 4, 0);
                            return;
                        } else {
                            v0_0.c("-----自动--11111");
                            x2.b v12_1 = p12.getData();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "body.data");
                            com.yunke.helper.ui.task.TaskDataUtils.a.N(0, ((com.yunke.common.net.entity.TaskEntity) v12_1));
                            return;
                        }
                    } else {
                        String v2_0 = com.blankj.utilcode.util.h.l();
                        String v3_1 = new StringBuilder();
                        v3_1.append("到【设置>辅助功能>无障碍>");
                        v3_1.append(v2_0);
                        v3_1.append("辅助服务】去开启辅助功能服务。\n如果已开启，请重启手机重试。");
                        new com.yunke.view.dialog.SelectOpenServiceDialog(com.yunke.helper.UiApp.mContext, "开启辅助服务", v3_1.toString(), "去开启").e(new com.yunke.helper.ui.task.e()).show();
                        x2.b v12_3 = p12.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "body.data");
                        com.yunke.helper.ui.task.TaskDataUtils.a.c(((com.yunke.common.net.entity.TaskEntity) v12_3));
                        return;
                    }
                } else {
                    com.yunke.util.j.c("wxz", "TaskDataUtil:  -----有任务在执行，存到SP");
                    String v1_8 = com.yunke.util.GsonUtils.a;
                    String v3_4 = v1_8.d(p12.getData());
                    com.yunke.helper.ui.task.TaskDataUtils v5_3 = new StringBuilder();
                    v5_3.append("TaskDataUtil:  ------");
                    v5_3.append(v3_4);
                    com.yunke.util.j.c("wxz", v5_3.toString());
                    v0_0.c("-----有任务在执行，存到SP");
                    String v1_10 = v1_8.d(p12.getData());
                    String v2_6 = new StringBuilder();
                    v2_6.append("-----");
                    v2_6.append(v1_10);
                    v0_0.c(v2_6.toString());
                    x2.b v12_5 = p12.getData();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_5, "body.data");
                    com.yunke.helper.ui.task.TaskDataUtils.a.c(((com.yunke.common.net.entity.TaskEntity) v12_5));
                    return;
                }
            } else {
                com.yunke.util.j.c("wxz", "TaskDataUtil:  -----任务已经过期 不处理");
                v0_0.c("-----任务已经过期 不处理");
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
