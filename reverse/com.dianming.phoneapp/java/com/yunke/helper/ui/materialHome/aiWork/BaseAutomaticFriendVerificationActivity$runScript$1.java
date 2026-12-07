package com.yunke.helper.ui.materialHome.aiWork;
public final class BaseAutomaticFriendVerificationActivity$runScript$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel b;

    BaseAutomaticFriendVerificationActivity$runScript$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        com.yunke.util.j.c("AutoTaskQueueService", "----下载成功去执行任务333---");
        this.a.executeScript(this.b, p3);
        return;
    }
}
