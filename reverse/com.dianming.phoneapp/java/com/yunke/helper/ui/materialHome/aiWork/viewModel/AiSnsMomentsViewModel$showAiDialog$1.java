package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiSnsMomentsViewModel$showAiDialog$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic int a;
    final synthetic android.app.Activity b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel c;

    AiSnsMomentsViewModel$showAiDialog$1(int p1, android.app.Activity p2, com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        return;
    }

    public void onClick()
    {
        android.content.Intent v0_0 = this.a;
        if (v0_0 != 3) {
            if (v0_0 != 5) {
                if (v0_0 == 2) {
                    if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                        android.content.Intent v0_3 = new android.content.Intent(this.b, com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity);
                        v0_3.putExtra("type", "setting");
                        this.b.startActivity(v0_3);
                    } else {
                        android.app.Activity v1_5 = Boolean.FALSE;
                        new com.lxj.xpopup.XPopup$Builder(this.b).M(v1_5).N(v1_5).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(this.b)).P();
                        return;
                    }
                }
            } else {
                if (com.yunke.helper.task.m4.s3(this.b, this.c.f())) {
                    this.b.finish();
                    return;
                }
            }
            return;
        } else {
            android.app.Activity v1_14 = com.yunke.login.m1.a().getToken();
            String v2_3 = this.b;
            android.content.Intent v3_1 = new android.content.Intent(this.b, com.yunke.helper.ui.web.WebActivity);
            v3_1.putExtra("title", "充值");
            String v4_2 = com.yunke.common.net.d.a();
            StringBuilder v5_3 = new StringBuilder();
            v5_3.append(v4_2);
            v5_3.append("userId=");
            v5_3.append(com.yunke.login.m1.a().userId);
            v5_3.append("&token=");
            v5_3.append(v1_14);
            v5_3.append("&source=wxz");
            v3_1.putExtra("url", v5_3.toString());
            v2_3.startActivity(v3_1);
            return;
        }
    }
}
