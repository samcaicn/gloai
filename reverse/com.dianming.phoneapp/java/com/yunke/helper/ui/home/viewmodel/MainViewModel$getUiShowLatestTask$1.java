package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getUiShowLatestTask$1 extends com.yunke.net.a {

    MainViewModel$getUiShowLatestTask$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "body");
        if ((p12.getData() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.TaskEntity) p12.getData()).getTaskKey()))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("12", ((com.yunke.common.net.entity.TaskEntity) p12.getData()).getTaskType())) {
                int v1_3;
                int v1_2 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
                String v2 = 0;
                if (v1_2 == 0) {
                    v1_3 = 0;
                } else {
                    v1_3 = v1_2.getTaskType();
                }
                com.yunke.util.GsonUtils v3_2;
                com.yunke.util.GsonUtils v3_1 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
                if (v3_1 == null) {
                    v3_2 = 0;
                } else {
                    v3_2 = v3_1.getIsCondition();
                }
                String v4_2;
                String v4_1 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
                if (v4_1 == null) {
                    v4_2 = 0;
                } else {
                    v4_2 = v4_1.getTaskTypeQ();
                }
                String v10 = com.yunke.helper.ui.task.TaskDataUtils.a.E(v1_3, v3_2, v4_2);
                if (!kotlin.collections.CollectionsKt.listOf(new String[] {"1", "2", "4", "5"})).contains(v10)) {
                    x2.b v12_4 = new StringBuilder();
                    v12_4.append("当前不是支持的平台任务（taskTypeQ=");
                    v12_4.append(v10);
                    v12_4.append("），不去首页插入弹窗任务");
                    com.yunke.util.j.d(v12_4.toString());
                } else {
                    com.yunke.common.net.entity.TaskEntity v0_25;
                    com.yunke.common.net.entity.TaskEntity v0_24 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
                    if (v0_24 == null) {
                        v0_25 = 0;
                    } else {
                        v0_25 = v0_24.getTaskTypeQ();
                    }
                    int v1_7;
                    int v1_6 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
                    if (v1_6 == 0) {
                        v1_7 = 0;
                    } else {
                        v1_7 = v1_6.getIsCondition();
                    }
                    com.yunke.util.GsonUtils v3_4 = com.yunke.util.GsonUtils.a;
                    String v4_5 = v3_4.d(p12.getData());
                    com.yunke.helper.autoTask.TaskWindowsManager v5_2 = new StringBuilder();
                    v5_2.append("首页插入弹窗任务---taskTypeQ=");
                    v5_2.append(v10);
                    v5_2.append("---serverTaskTypeQ=");
                    v5_2.append(v0_25);
                    v5_2.append("---isCondition=");
                    v5_2.append(v1_7);
                    v5_2.append("---");
                    v5_2.append(v4_5);
                    com.yunke.util.j.d(v5_2.toString());
                    android.app.Application v6_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "mContext");
                    String v7 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "getNotNullAPPUser().userId");
                    com.yunke.common.net.entity.TaskEntity v0_7 = ((com.yunke.common.net.entity.TaskEntity) p12.getData());
                    if (v0_7 != null) {
                        v2 = v0_7.getTaskKey();
                    }
                    if (v2 == null) {
                        v2 = "";
                    }
                    com.yunke.helper.autoTask.TaskWindowsManager.a.b(v6_0, v7, v2, v3_4.d(p12.getData()), v10);
                    return;
                }
            } else {
                com.yunke.util.j.c("wxz", "MainViewModel：  自动化群发不添加到最新任务中");
                return;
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
