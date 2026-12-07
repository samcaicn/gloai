package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWeChatAutoFriendVerificationActivity$runJs$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity a;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef b;

    AiWeChatAutoFriendVerificationActivity$runJs$1(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p1, kotlin.jvm.internal.Ref$ObjectRef p2)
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
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.P(this.a, ((com.yunke.common.net.AutoMaticFriendVerificationModel) this.b.element), p3);
        return;
    }
}
