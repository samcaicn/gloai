package com.yunke.helper.ui.materialHome.windowReply;
final class AddWindowNotificationReplyGroupActivity$onClick$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity a;

    AddWindowNotificationReplyGroupActivity$onClick$1(com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity p1)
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
        v0_1.putExtra("title", "新建文本消息");
        int v1_3 = this.a;
        com.demon.core.DeMonActivityResult v2_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v1_3);
        if (v2_2 != null) {
            v2_2.c(v0_1, 0, new com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity$onClick$1$invoke$$inlined$forActivityResult$default$1(v1_3));
            return;
        } else {
            return;
        }
    }
}
