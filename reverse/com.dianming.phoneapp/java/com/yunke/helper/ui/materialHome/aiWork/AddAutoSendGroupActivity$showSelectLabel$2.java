package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$showSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$showSelectLabel$2(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labels");
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.a0(this.a, new java.util.ArrayList());
        String v0_6 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.S(this.a);
        if (v0_6 != null) {
            v0_6.addAll(new kotlin.text.Regex(",").split(p5, 0));
        }
        String v0_3 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.S(this.a);
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("mWeChatLabel:");
        v2_3.append(v0_3);
        com.yunke.util.LogUtils.a.c(v2_3.toString());
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.X(this.a);
        com.zhy.view.flowlayout.TagFlowLayout v5_5 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.O(this.a);
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.glLable.setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "materialHome.aiWork.AddAutoSendGroupActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
