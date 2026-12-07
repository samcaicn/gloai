package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$initAccurateAdapter$1$getView$view$1 implements com.yunke.helper.ui.notificationAuto.view.AnswerLabelView$OnClickListener {
    final synthetic java.util.List a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity c;

    AddAutoSendGroupActivity$initAccurateAdapter$1$getView$view$1(java.util.List p1, int p2, com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "string");
        this.a.add(0, p3);
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.U(this.c).v(this.a);
        return;
    }

    public void onDelete()
    {
        this.a.remove(this.b);
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.U(this.c).v(this.a);
        return;
    }
}
