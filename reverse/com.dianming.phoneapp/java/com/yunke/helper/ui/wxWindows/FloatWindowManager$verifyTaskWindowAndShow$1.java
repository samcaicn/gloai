package com.yunke.helper.ui.wxWindows;
public final class FloatWindowManager$verifyTaskWindowAndShow$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.TaskEntity a;

    FloatWindowManager$verifyTaskWindowAndShow$1(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        super.onError(p4);
        com.yunke.helper.ui.wxWindows.FloatWindowManager.c(0);
        String v0_3 = this.a.getTaskKey();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---verifyTaskWindowAndShow---接口异常，不弹不删---taskKey=");
        v1_1.append(v0_3);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        return;
    }

    public void netFail(retrofit2.Call p4, String p5)
    {
        super.netFail(p4, p5);
        com.yunke.helper.ui.wxWindows.FloatWindowManager.c(0);
        String v0_2 = this.a.getTaskKey();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---verifyTaskWindowAndShow---网络异常(");
        v1_1.append(p5);
        v1_1.append(")，不弹不删---taskKey=");
        v1_1.append(v0_2);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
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
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p12)
    {
        String v12_3;
        com.yunke.helper.autoTask.TaskWindowsManager v0_0 = com.yunke.helper.ui.wxWindows.FloatWindowManager.a;
        com.yunke.helper.ui.wxWindows.FloatWindowManager.c(0);
        if (p12 == null) {
            v12_3 = 0;
        } else {
            v12_3 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
        }
        if (v12_3 != null) {
            String v3_0 = v12_3.getTaskKey();
            if ((v3_0 != null) && (v3_0.length() != 0)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_3.getTaskStatus(), "3")) {
                    long v7_0 = com.yunke.helper.ui.wxWindows.FloatWindowManager.a(v0_0, v12_3.getStartTime());
                    if ((v7_0 <= 0) || (v7_0 <= System.currentTimeMillis())) {
                        String v3_5 = v12_3.getTaskKey();
                        String v4_2 = v12_3.getStartTime();
                        StringBuilder v5_2 = new StringBuilder();
                        v5_2.append("---verifyTaskWindowAndShow---校验通过，弹窗---taskKey=");
                        v5_2.append(v3_5);
                        v5_2.append("---startTime=");
                        v5_2.append(v4_2);
                        com.yunke.util.LogUtils.a.c(v5_2.toString());
                        com.yunke.helper.ui.wxWindows.FloatWindowManager.b(v0_0, v12_3);
                        com.yunke.helper.ui.wxWindows.FloatWindowManager.d(v0_0, v12_3);
                        return;
                    } else {
                        android.app.Application v1_6 = v12_3.getTaskKey();
                        String v3_6 = v12_3.getStartTime();
                        long v7_1 = System.currentTimeMillis();
                        StringBuilder v9_2 = new StringBuilder();
                        v9_2.append("---verifyTaskWindowAndShow---未到开始时间，删除本地记录---taskKey=");
                        v9_2.append(v1_6);
                        v9_2.append("---startTime=");
                        v9_2.append(v3_6);
                        v9_2.append("---now=");
                        v9_2.append(v7_1);
                        com.yunke.util.LogUtils.a.c(v9_2.toString());
                        android.app.Application v1_9 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "mContext");
                        String v2_6 = com.yunke.login.l0.C().userId;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "getNotNullAPPUser().userId");
                        String v12_5 = v12_3.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_5, "latest.taskKey");
                        com.yunke.helper.autoTask.TaskWindowsManager.a.m(v1_9, v2_6, v12_5);
                        return;
                    }
                } else {
                    android.app.Application v1_10 = v12_3.getTaskKey();
                    String v2_8 = new StringBuilder();
                    v2_8.append("---verifyTaskWindowAndShow---任务已过期，删除本地记录---taskKey=");
                    v2_8.append(v1_10);
                    com.yunke.util.LogUtils.a.c(v2_8.toString());
                    android.app.Application v1_12 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "mContext");
                    String v2_1 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getNotNullAPPUser().userId");
                    String v12_1 = v12_3.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "latest.taskKey");
                    com.yunke.helper.autoTask.TaskWindowsManager.a.m(v1_12, v2_1, v12_1);
                    return;
                }
            }
        }
        com.yunke.helper.autoTask.TaskWindowsManager v0_2 = this.a.getTaskKey();
        android.app.Application v1_2 = new StringBuilder();
        v1_2.append("---verifyTaskWindowAndShow---data为空，不弹不删---taskKey=");
        v1_2.append(v0_2);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
