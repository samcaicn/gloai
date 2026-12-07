package com.yunke.helper.ui;
 class VoiceSendFriendActivity$8 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.VoiceSendFriendActivity a;

    VoiceSendFriendActivity$8(com.yunke.helper.ui.VoiceSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.VoiceSendFriendActivity.X(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.VoiceSendFriendActivity.M(this.a).setText(p3);
            }
        } else {
            com.yunke.helper.ui.VoiceSendFriendActivity.N(this.a).setText(p3);
        }
        com.yunke.helper.ui.VoiceSendFriendActivity.O(this.a).setVisibility(8);
        com.yunke.helper.ui.VoiceSendFriendActivity.L(this.a).setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "VoiceSendFriendActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.VoiceSendFriendActivity.X(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.VoiceSendFriendActivity.M(this.a).setText("");
                com.yunke.helper.ui.VoiceSendFriendActivity.O(this.a).setVisibility(0);
                com.yunke.helper.ui.VoiceSendFriendActivity.L(this.a).setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.VoiceSendFriendActivity.N(this.a).setText("");
            com.yunke.helper.ui.VoiceSendFriendActivity.O(this.a).setVisibility(0);
            com.yunke.helper.ui.VoiceSendFriendActivity.L(this.a).setVisibility(8);
        }
        com.yunke.helper.ui.VoiceSendFriendActivity.Q(this.a).setSelected(1);
        com.yunke.helper.ui.VoiceSendFriendActivity.R(this.a).setSelected(0);
        com.yunke.helper.ui.VoiceSendFriendActivity.S(this.a).setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.VoiceSendFriendActivity.X(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.VoiceSendFriendActivity.M(this.a).getText().toString()))) {
                com.yunke.helper.ui.VoiceSendFriendActivity.M(this.a).setText("");
                com.yunke.helper.ui.VoiceSendFriendActivity.O(this.a).setVisibility(0);
                com.yunke.helper.ui.VoiceSendFriendActivity.L(this.a).setVisibility(8);
                com.yunke.helper.ui.VoiceSendFriendActivity.Q(this.a).setSelected(1);
                com.yunke.helper.ui.VoiceSendFriendActivity.R(this.a).setSelected(0);
                com.yunke.helper.ui.VoiceSendFriendActivity.S(this.a).setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.VoiceSendFriendActivity.N(this.a).getText().toString())) {
                com.yunke.helper.ui.VoiceSendFriendActivity.N(this.a).setText("");
                com.yunke.helper.ui.VoiceSendFriendActivity.O(this.a).setVisibility(0);
                com.yunke.helper.ui.VoiceSendFriendActivity.L(this.a).setVisibility(8);
                com.yunke.helper.ui.VoiceSendFriendActivity.Q(this.a).setSelected(1);
                com.yunke.helper.ui.VoiceSendFriendActivity.R(this.a).setSelected(0);
                com.yunke.helper.ui.VoiceSendFriendActivity.S(this.a).setSelected(0);
                return;
            }
        }
        return;
    }
}
