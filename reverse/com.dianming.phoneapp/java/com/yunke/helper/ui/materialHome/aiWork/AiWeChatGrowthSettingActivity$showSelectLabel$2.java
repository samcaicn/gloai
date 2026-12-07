package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWeChatGrowthSettingActivity$showSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity a;

    AiWeChatGrowthSettingActivity$showSelectLabel$2(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "labels");
        com.yunke.util.LogUtils v0_1 = com.yunke.util.LogUtils.a;
        StringBuilder v1_6 = new StringBuilder();
        v1_6.append("哈哈哈哈--");
        v1_6.append(p6);
        v0_1.c(v1_6.toString());
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.Q(this.a, new java.util.ArrayList());
        StringBuilder v1_2 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.O(this.a);
        if (v1_2 != null) {
            v1_2.addAll(new kotlin.text.Regex(",").split(p6, 0));
        }
        com.zhy.view.flowlayout.TagFlowLayout v6_3 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.O(this.a);
        StringBuilder v1_5 = new StringBuilder();
        v1_5.append("mWeChatLabel:");
        v1_5.append(v6_3);
        v0_1.c(v1_5.toString());
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.P(this.a);
        com.zhy.view.flowlayout.TagFlowLayout v6_7 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.M(this.a);
        if (v6_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_7 = 0;
        }
        v6_7.glLable.setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.r3(this.a, "materialHome.aiWork.AiWeChatGrowthSettingActivity", 1)) {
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
