package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationAnswerSchemeFragment$initRv$1$4 implements com.yunke.helper.dialog.AiDefaultDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment a;
    final synthetic com.yunke.common.net.entity.AutoReplyEntity b;
    final synthetic String c;
    final synthetic int d;

    WindowNotificationAnswerSchemeFragment$initRv$1$4(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1, com.yunke.common.net.entity.AutoReplyEntity p2, String p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v0 = this.a;
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.o(v0, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onLeft$1(v0, this.b), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onLeft$2(this.a, this.c), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onLeft$3(this.a, this.b, this.d));
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4 v0_20 = ((Integer) com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).b().getValue());
        if (((v0_20 != null) && (v0_20.intValue() == 2)) || (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).a().getValue() != null)) {
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4 v0_12;
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4 v0_11 = ((com.yunke.common.net.entity.AutoReplyEntity) com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).a().getValue());
            if (v0_11 == null) {
                v0_12 = 0;
            } else {
                v0_12 = v0_11.getStatus();
            }
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_1 = this.a;
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.o(v1_1, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$2(v1_1, this.b), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$3(this.a, this.c, v0_12), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4(this.a, this.b, this.d));
            return;
        } else {
            com.yunke.common.util.a.b(this.a.requireActivity(), "请先创建默认应答后再使用");
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$4 v0_18 = this.a;
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_4 = new android.content.Intent();
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4$onRight$2 v2_2 = this.a;
            v1_4.putExtra("type", "2");
            v1_4.setClass(v2_2.requireActivity(), com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity);
            v2_2.requireActivity().finish();
            v0_18.startActivity(v1_4);
            return;
        }
    }
}
