package com.yunke.helper.ui.materialHome.aiWork.utils;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel b;
    public final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode c;
    public final synthetic java.util.ArrayList d;

    public synthetic a(String p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p3, java.util.ArrayList p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveFirstThenPassive$1$1.a(this.a, this.b, this.c, this.d);
        return;
    }
}
