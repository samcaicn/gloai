package com.yunke.helper.ui;
 class WithoutDisturbDetectDieFansActivity$8 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity a;

    WithoutDisturbDetectDieFansActivity$8(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.N(this.a).setVisibility(0);
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.Q(this.a).setText(p3);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.O(this.a).setChecked((android.text.TextUtils.isEmpty(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.Q(this.a).getText()) ^ 1));
        if (com.yunke.helper.task.m4.A3(this.a, "WithoutDisturbDetectDieFansActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.O(this.a).setChecked(0);
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.Q(this.a).setText("");
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.N(this.a).setVisibility(8);
        return;
    }

    public void onSelectCancel()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.Q(this.a).getText().toString())) {
            com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.O(this.a).setChecked(0);
            com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.N(this.a).setVisibility(8);
        }
        return;
    }
}
