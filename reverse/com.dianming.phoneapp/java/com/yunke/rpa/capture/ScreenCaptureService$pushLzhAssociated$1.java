package com.yunke.rpa.capture;
public final class ScreenCaptureService$pushLzhAssociated$1 extends com.yunke.net.a {
    final synthetic com.yunke.rpa.capture.ScreenCaptureService a;
    final synthetic String b;
    final synthetic String c;
    final synthetic com.yunke.common.net.request.TaskCompleteBody d;

    ScreenCaptureService$pushLzhAssociated$1(com.yunke.rpa.capture.ScreenCaptureService p1, String p2, String p3, com.yunke.common.net.request.TaskCompleteBody p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p6)
    {
        String v2_1;
        super.onError(p6);
        String v1 = "body nullll";
        if (p6 == null) {
            v2_1 = "body nullll";
        } else {
            v2_1 = p6.getMessage();
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LZH关联好友进行中---------onError--");
        v3_1.append(v2_1);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        if (p6 != null) {
            v1 = p6.getMessage();
        }
        String v6_2 = new StringBuilder();
        v6_2.append("LZH关联好友进行中---------onError--");
        v6_2.append(v1);
        com.yunke.util.j.c("wxz", v6_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p6)
    {
        String v2_1;
        String v1 = "body nullll";
        if (p6 == null) {
            v2_1 = "body nullll";
        } else {
            v2_1 = com.yunke.util.GsonUtils.a.d(p6.getData());
        }
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("LZH关联好友进行中---------onSuccess");
        v3_0.append(v2_1);
        com.yunke.util.LogUtils.a.c(v3_0.toString());
        if (p6 != null) {
            v1 = com.yunke.util.GsonUtils.a.d(p6.getData());
        }
        String v6_3 = new StringBuilder();
        v6_3.append("LZH关联好友进行中---------onSuccess");
        v6_3.append(v1);
        com.yunke.util.j.c("wxz", v6_3.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p6, Throwable p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "t");
        super.onFailure(p6, p7);
        com.yunke.rpa.capture.ScreenCaptureService v0_15 = p7.getMessage();
        com.yunke.common.net.request.TaskCompleteBody v1_3 = new StringBuilder();
        v1_3.append("LZH关联好友进行中---------onFailure--");
        v1_3.append(v0_15);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v6_1 = p7.getMessage();
        com.yunke.repository.db.table.TaskTimeoutRetryModel v7_2 = new StringBuilder();
        v7_2.append("LZH关联好友进行中---------onFailure--");
        v7_2.append(v6_1);
        com.yunke.util.j.c("wxz", v7_2.toString());
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v6_3 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.repository.db.table.TaskTimeoutRetryModel v7_6 = v6_3.get(this.a).getTaskTimeoutRetryModel();
        com.yunke.rpa.capture.ScreenCaptureService v0_4 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getUser().userId");
        if (v7_6.taskTimeoutRetryQueryFriend(v0_4, "11", this.b, this.c) == null) {
            com.yunke.repository.db.table.TaskTimeoutRetryModel v7_9 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
            v7_9.setTaskType("3");
            v7_9.setTaskKey(this.b);
            com.yunke.rpa.capture.ScreenCaptureService v0_8 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "getUser().userId");
            v7_9.setUserId(v0_8);
            v7_9.setTaskFriendKey(this.c);
            v7_9.setRetryCount(Integer.valueOf(1));
            v7_9.setTaskCompleteBodyJson(com.yunke.util.GsonUtils.a.d(this.d));
            v6_3.get(this.a).getTaskTimeoutRetryModel().taskTimeoutRetryInsert(v7_9);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
