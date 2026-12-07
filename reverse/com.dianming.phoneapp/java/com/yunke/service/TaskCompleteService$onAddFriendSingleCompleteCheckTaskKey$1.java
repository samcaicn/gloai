package com.yunke.service;
public final class TaskCompleteService$onAddFriendSingleCompleteCheckTaskKey$1 extends com.yunke.net.a {
    final synthetic com.yunke.service.TaskCompleteService a;
    final synthetic com.yunke.common.net.request.TaskCompleteBody b;

    TaskCompleteService$onAddFriendSingleCompleteCheckTaskKey$1(com.yunke.service.TaskCompleteService p1, com.yunke.common.net.request.TaskCompleteBody p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p3)
    {
        super.onError(p3);
        if (p3 != null) {
            p3.getMessage();
        }
        String v3_1;
        String v0_2 = new StringBuilder();
        v0_2.append("TaskCompleteService---添加好友接口调用onError------");
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getMessage();
        }
        v0_2.append(v3_1);
        com.yunke.util.j.c("wxz", v0_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            new com.google.gson.Gson().toJson(p3.getData());
        }
        String v3_1;
        String v0_0 = new StringBuilder();
        v0_0.append("TaskCompleteService---添加好友接口调用成功------");
        if ((p3 == null) || (p3.getData() == null)) {
            v3_1 = "body.getData()==null";
        } else {
            v3_1 = new com.google.gson.Gson().toJson(p3.getData());
        }
        v0_0.append(v3_1);
        com.yunke.util.j.c("wxz", v0_0.toString());
        return;
    }

    public void netFail(retrofit2.Call p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "failMessage");
        super.netFail(p6, p7);
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v6_8 = new StringBuilder();
        v6_8.append("TaskCompleteService---添加好友接口调用netFailr------");
        v6_8.append(p7);
        com.yunke.util.j.c("wxz", v6_8.toString());
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v6_1 = com.yunke.common.net.PrivateDomainAddress.a;
        if (!v6_1.a()) {
            com.yunke.common.net.request.TaskCompleteBody v1_1 = com.yunke.common.net.d.h();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getWxzBaseUrl()");
            if (!v6_1.w(v1_1, "yoncsp.cn")) {
                return;
            }
        }
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v6_4 = new StringBuilder();
        v6_4.append("TaskCompleteService---添加好友接口调用netFail------");
        v6_4.append(p7);
        com.yunke.util.j.c("wxz", v6_4.toString());
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v6_7 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.repository.db.table.TaskTimeoutRetryModel v7_3 = v6_7.get(this.a).getTaskTimeoutRetryModel();
        com.yunke.service.TaskCompleteService v0_3 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getUser().userId");
        String v2_3 = this.b.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "data.taskKey");
        String v3_2 = this.b.getFriendKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "data.friendKey");
        if (v7_3.taskTimeoutRetryQueryFriend(v0_3, "3", v2_3, v3_2) == null) {
            com.yunke.repository.db.table.TaskTimeoutRetryModel v7_6 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
            v7_6.setTaskType("3");
            v7_6.setTaskKey(this.b.getTaskKey());
            com.yunke.service.TaskCompleteService v0_8 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "getUser().userId");
            v7_6.setUserId(v0_8);
            v7_6.setTaskFriendKey(this.b.getFriendKey());
            v7_6.setRetryCount(Integer.valueOf(1));
            v7_6.setTaskCompleteBodyJson(com.yunke.util.GsonUtils.a.d(this.b));
            v6_7.get(this.a).getTaskTimeoutRetryModel().taskTimeoutRetryInsert(v7_6);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
