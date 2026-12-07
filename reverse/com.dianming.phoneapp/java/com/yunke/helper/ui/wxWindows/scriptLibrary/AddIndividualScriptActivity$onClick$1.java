package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$onClick$1 implements com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;

    AddIndividualScriptActivity$onClick$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        int v0_0 = System.currentTimeMillis();
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v2_4 = new StringBuilder();
        v2_4.append("recorded_audio");
        v2_4.append(v0_0);
        v2_4.append(".3gp");
        int v0_1 = v2_4.toString();
        android.content.Intent v1_1 = new android.content.Intent(this.a, com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity);
        v1_1.putExtra("fileName", v0_1);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v2_2 = this.a;
        com.demon.core.DeMonActivityResult v3_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v2_2);
        if (v3_1 != null) {
            v3_1.c(v1_1, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$1$addVoice$$inlined$forActivityResult$default$1(v2_2, v0_1));
            return;
        } else {
            return;
        }
    }

    public void b()
    {
        this.a.U(2);
        return;
    }

    public void c()
    {
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener$DefaultImpls.f(this);
        return;
    }

    public void d()
    {
        this.a.U(1);
        return;
    }

    public void e()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.P(this.a);
        return;
    }

    public void f()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity);
        v0_1.putExtra("title", "新建文本消息");
        int v1_3 = this.a;
        com.demon.core.DeMonActivityResult v2_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v1_3);
        if (v2_2 != null) {
            v2_2.c(v0_1, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$1$addText$$inlined$forActivityResult$default$1(v1_3));
            return;
        } else {
            return;
        }
    }
}
