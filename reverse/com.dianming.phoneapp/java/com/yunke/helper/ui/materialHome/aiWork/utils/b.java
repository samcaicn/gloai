package com.yunke.helper.ui.materialHome.aiWork.utils;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic com.yunke.repository.db.table.NotificationMessageModel b;

    public synthetic b(String p1, com.yunke.repository.db.table.NotificationMessageModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveFirstThenActive$1.a(this.a, this.b);
        return;
    }
}
