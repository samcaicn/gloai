package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$onClick$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$onClick$6(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity);
        v0_1.putExtra("title", "新建小程序");
        v0_1.putExtra("hint", "请输入小程序的分享链接");
        int v1_1 = this.a;
        com.demon.core.DeMonActivityResult v2_0 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v1_1);
        if (v2_0 != null) {
            v2_0.c(v0_1, 0, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$6$invoke$$inlined$forActivityResult$default$1(v1_1));
            return;
        } else {
            return;
        }
    }
}
