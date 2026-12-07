package com.yunke.helper.ui;
 class VoiceSendGroupActivity$8 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.VoiceSendGroupActivity a;

    VoiceSendGroupActivity$8(com.yunke.helper.ui.VoiceSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.VoiceSendGroupActivity.X(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.VoiceSendGroupActivity.M(this.a).setText(p3);
            }
        } else {
            com.yunke.helper.ui.VoiceSendGroupActivity.N(this.a).setText(p3);
        }
        com.yunke.helper.ui.VoiceSendGroupActivity.O(this.a).setVisibility(8);
        com.yunke.helper.ui.VoiceSendGroupActivity.L(this.a).setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.x3(this.a, "VoiceSendGroupActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.VoiceSendGroupActivity.X(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.VoiceSendGroupActivity.M(this.a).setText("");
                com.yunke.helper.ui.VoiceSendGroupActivity.O(this.a).setVisibility(0);
                com.yunke.helper.ui.VoiceSendGroupActivity.L(this.a).setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.VoiceSendGroupActivity.N(this.a).setText("");
            com.yunke.helper.ui.VoiceSendGroupActivity.O(this.a).setVisibility(0);
            com.yunke.helper.ui.VoiceSendGroupActivity.L(this.a).setVisibility(8);
        }
        com.yunke.helper.ui.VoiceSendGroupActivity.Q(this.a).setSelected(1);
        com.yunke.helper.ui.VoiceSendGroupActivity.R(this.a).setSelected(0);
        com.yunke.helper.ui.VoiceSendGroupActivity.S(this.a).setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.VoiceSendGroupActivity.X(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.VoiceSendGroupActivity.M(this.a).getText().toString()))) {
                com.yunke.helper.ui.VoiceSendGroupActivity.M(this.a).setText("");
                com.yunke.helper.ui.VoiceSendGroupActivity.O(this.a).setVisibility(0);
                com.yunke.helper.ui.VoiceSendGroupActivity.L(this.a).setVisibility(8);
                com.yunke.helper.ui.VoiceSendGroupActivity.Q(this.a).setSelected(1);
                com.yunke.helper.ui.VoiceSendGroupActivity.R(this.a).setSelected(0);
                com.yunke.helper.ui.VoiceSendGroupActivity.S(this.a).setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.VoiceSendGroupActivity.N(this.a).getText().toString())) {
                com.yunke.helper.ui.VoiceSendGroupActivity.N(this.a).setText("");
                com.yunke.helper.ui.VoiceSendGroupActivity.O(this.a).setVisibility(0);
                com.yunke.helper.ui.VoiceSendGroupActivity.L(this.a).setVisibility(8);
                com.yunke.helper.ui.VoiceSendGroupActivity.Q(this.a).setSelected(1);
                com.yunke.helper.ui.VoiceSendGroupActivity.R(this.a).setSelected(0);
                com.yunke.helper.ui.VoiceSendGroupActivity.S(this.a).setSelected(0);
                return;
            }
        }
        return;
    }
}
