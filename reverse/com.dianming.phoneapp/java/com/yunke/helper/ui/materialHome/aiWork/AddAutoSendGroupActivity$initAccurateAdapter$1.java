package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$initAccurateAdapter$1 extends com.zhy.view.flowlayout.b {
    final synthetic java.util.List d;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity e;

    AddAutoSendGroupActivity$initAccurateAdapter$1(java.util.List p1, com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p2)
    {
        this.d = p1;
        this.e = p2;
        super(p1);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((String) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p3, int p4, String p5)
    {
        com.yunke.helper.ui.notificationAuto.view.AnswerLabelView v3_2 = new com.yunke.helper.ui.notificationAuto.view.AnswerLabelView(this.e).f(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initAccurateAdapter$1$getView$view$1(this.d, p4, this.e));
        v3_2.setDate(((String) this.d.get(p4)));
        return v3_2;
    }
}
