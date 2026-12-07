package com.yunke.helper.ui.automaticHosting;
public final class AutomaticHostingUtil$getNewTask$1 extends com.yunke.net.a {
    final synthetic android.content.Context a;

    AutomaticHostingUtil$getNewTask$1(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(android.content.Context p0, com.yunke.entity.YunkeDataEntity p1)
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil$getNewTask$1.d(p0, p1);
        return;
    }

    public static synthetic void b(android.content.Context p0, com.yunke.entity.YunkeDataEntity p1)
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil$getNewTask$1.e(p0, p1);
        return;
    }

    private static final void d(android.content.Context p4, com.yunke.entity.YunkeDataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$body");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil v0_4 = com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil v0_7 = v0_4.j(p4, v0_4.d());
        String v1_4 = com.yunke.util.LogUtils.a;
        String v2_1 = new StringBuilder();
        v2_1.append("unlockDevice: ");
        v2_1.append(v0_7);
        v1_4.c(v2_1.toString());
        String v2_4 = new StringBuilder();
        v2_4.append("unlockDevice: ");
        v2_4.append(v0_7);
        com.yunke.util.j.d(v2_4.toString());
        if (v0_7 == null) {
            v1_4.c("---自动托管中，解锁失败---");
            com.yunke.util.j.d("解锁失败---");
            com.yunke.common.utils.x.c(p4, "【自动托管失败】可能由于您的手机密码解锁设置不正确导致自动托管失败，请在托管设置中修改手机密码，若密码正确请联系客服解决。");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil.a.f();
            return;
        } else {
            v1_4.c("---自动托管中，首个任务");
            com.yunke.util.j.d("自动托管中，首个任务");
            com.yunke.helper.task.TaskId.get().mTrusteeship = 1;
            String v5_7 = ((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList().get(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "body.data.dataDataList[0]");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil.a.c(p4, ((com.yunke.common.net.entity.TaskEntity) v5_7));
            return;
        }
    }

    private static final void e(android.content.Context p3, com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$body");
        if (!com.blankj.utilcode.util.g1.r()) {
            com.yunke.helper.task.TaskId.get().mTrusteeship = 1;
            android.app.Activity v1 = com.yunke.common.utils.a.d();
            com.yunke.common.net.entity.TaskEntity v4_4 = ((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().get(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "body.data.dataDataList[0]");
            com.yunke.helper.ui.task.TaskDataUtils.a.R(v1, ((com.yunke.common.net.entity.TaskEntity) v4_4), 1);
            return;
        } else {
            com.yunke.util.j.d("到这怎么还没解锁呢，直接干掉");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil.a.f();
            com.yunke.common.utils.x.c(p3, "【自动托管失败】可能由于您的手机密码解锁设置不正确导致自动托管失败，请在托管设置中修改手机密码，若密码正确请联系客服解决。");
            return;
        }
    }

    public void c(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        com.yunke.helper.task.TaskId.get().mTrusteeship = 0;
        com.yunke.util.LogUtils.a.c("----onError接口报错，五分钟后重试");
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.helper.task.TaskId.get().mTrusteeship = 0;
        com.yunke.util.LogUtils.a.c("----网络错误，五分钟后重试");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.c(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (p4.getData() != null) {
            Thread v0_1 = ((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList();
            if ((v0_1 != null) && (!v0_1.isEmpty())) {
                Thread v0_4 = com.yunke.util.GsonUtils.a.d(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().get(0));
                android.content.Context v1_2 = new StringBuilder();
                v1_2.append("---托管获取到的任务--");
                v1_2.append(v0_4);
                com.yunke.util.j.d(v1_2.toString());
                if (com.yunke.helper.task.TaskId.get().mTrusteeship) {
                    com.yunke.util.j.d("自动托管中，非首个任务");
                    new Thread(new com.yunke.helper.ui.automaticHosting.b(this.a, p4)).start();
                    return;
                } else {
                    new Thread(new com.yunke.helper.ui.automaticHosting.a(this.a, p4)).start();
                    return;
                }
            }
        }
        com.yunke.helper.task.TaskId.get().mTrusteeship = 0;
        com.yunke.util.LogUtils.a.c("---当前没有数据，过会再试");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
