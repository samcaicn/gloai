package com.yunke.helper;
 class c0$n extends com.yunke.net.a {
    final synthetic String a;
    final synthetic String b;
    final synthetic com.yunke.common.net.request.TaskCompleteBody c;
    final synthetic com.yunke.helper.c0 d;

    c0$n(com.yunke.helper.c0 p1, String p2, String p3, com.yunke.common.net.request.TaskCompleteBody p4)
    {
        this.d = p1;
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p3)
    {
        super.onError(p3);
        String v0_2 = new StringBuilder();
        v0_2.append("添加好友接口调用onError------");
        v0_2.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v0_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p4)
    {
        int v1_0;
        Boolean v0_1 = new StringBuilder();
        v0_1.append("添加好友接口调用成功------");
        if (p4.getData() == null) {
            v1_0 = "body.getData()==null";
        } else {
            v1_0 = new com.google.gson.Gson().toJson(p4.getData());
        }
        v0_1.append(v1_0);
        com.yunke.util.j.c("wxz", v0_1.toString());
        if ((p4.getData1() != null) && (p4.getData1().getMoney() > -1)) {
            com.yunke.helper.task.data.p0.d(p4.getData1().getMoney());
        }
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
        com.yunke.helper.c0.A0(this.d);
        return;
    }

    public void netFail(retrofit2.Call p5, String p6)
    {
        super.netFail(p5, p6);
        com.yunke.repository.db.dao.TaskTimeoutRetryDao v5_1 = com.yunke.common.net.PrivateDomainAddress.a;
        if ((!v5_1.a()) && (!v5_1.w(com.yunke.common.net.d.h(), "yoncsp.cn"))) {
            return;
        } else {
            com.yunke.repository.db.dao.TaskTimeoutRetryDao v5_3 = new StringBuilder();
            v5_3.append("添加好友接口调用netFail------");
            v5_3.append(p6);
            com.yunke.util.j.c("wxz", v5_3.toString());
            com.yunke.repository.db.dao.TaskTimeoutRetryDao v5_5 = com.yunke.repository.db.AppDB.Companion;
            if (v5_5.get(com.yunke.helper.a0.n().p().a()).getTaskTimeoutRetryModel().taskTimeoutRetryQueryFriend(com.yunke.common.i.d().getUserId(), "3", this.a, this.b) == null) {
                com.yunke.repository.db.table.TaskTimeoutRetryModel v6_9 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
                v6_9.setTaskKey(this.a);
                v6_9.setTaskType("3");
                v6_9.setUserId(com.yunke.common.i.d().getUserId());
                v6_9.setTaskFriendKey(this.b);
                v6_9.setRetryCount(Integer.valueOf(1));
                v6_9.setTaskCompleteBodyJson(com.yunke.util.GsonUtils.a.d(this.c));
                v5_5.get(com.yunke.helper.a0.n().p().a()).getTaskTimeoutRetryModel().taskTimeoutRetryInsert(v6_9);
            }
            return;
        }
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
