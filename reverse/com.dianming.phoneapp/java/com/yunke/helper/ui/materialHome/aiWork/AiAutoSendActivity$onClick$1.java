package com.yunke.helper.ui.materialHome.aiWork;
public final class AiAutoSendActivity$onClick$1 implements com.yunke.helper.dialog.AnswerTypeDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity a;

    AiAutoSendActivity$onClick$1(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity v0_1 = this.a;
        v0_1.startActivity(v0_1.P(p2));
        return;
    }
}
