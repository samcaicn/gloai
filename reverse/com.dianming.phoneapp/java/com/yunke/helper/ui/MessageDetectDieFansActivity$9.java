package com.yunke.helper.ui;
 class MessageDetectDieFansActivity$9 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.MessageDetectDieFansActivity a;

    MessageDetectDieFansActivity$9(com.yunke.helper.ui.MessageDetectDieFansActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.MessageDetectDieFansActivity.O(this.a).setVisibility(0);
        com.yunke.helper.ui.MessageDetectDieFansActivity.R(this.a).setText(p3);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.MessageDetectDieFansActivity.P(this.a).setChecked((android.text.TextUtils.isEmpty(com.yunke.helper.ui.MessageDetectDieFansActivity.R(this.a).getText()) ^ 1));
        if (com.yunke.helper.task.m4.A3(this.a, "MessageDetectDieFansActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.MessageDetectDieFansActivity.P(this.a).setChecked(0);
        com.yunke.helper.ui.MessageDetectDieFansActivity.R(this.a).setText("");
        com.yunke.helper.ui.MessageDetectDieFansActivity.O(this.a).setVisibility(8);
        return;
    }

    public void onSelectCancel()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.MessageDetectDieFansActivity.R(this.a).getText().toString())) {
            com.yunke.helper.ui.MessageDetectDieFansActivity.P(this.a).setChecked(0);
            com.yunke.helper.ui.MessageDetectDieFansActivity.O(this.a).setVisibility(8);
        }
        return;
    }
}
