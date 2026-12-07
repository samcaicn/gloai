package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$initFuzzAdapter$1$getView$view$1 implements com.yunke.helper.ui.notificationAuto.view.AnswerLabelView$OnClickListener {
    final synthetic java.util.ArrayList a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity c;

    AddAutoSendGroupActivity$initFuzzAdapter$1$getView$view$1(java.util.ArrayList p1, int p2, com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "string");
        com.yunke.util.LogUtils.a.c("---onAdd----");
        this.a.add(0, p3);
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.U(this.c).x(this.a);
        return;
    }

    public void onDelete()
    {
        this.a.remove(this.b);
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.U(this.c).x(this.a);
        return;
    }
}
