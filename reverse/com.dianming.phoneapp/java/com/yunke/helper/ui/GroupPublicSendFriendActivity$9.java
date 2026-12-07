package com.yunke.helper.ui;
 class GroupPublicSendFriendActivity$9 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupPublicSendFriendActivity a;

    GroupPublicSendFriendActivity$9(com.yunke.helper.ui.GroupPublicSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.GroupPublicSendFriendActivity.a0(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.GroupPublicSendFriendActivity.Q(this.a).setText(p3);
            }
        } else {
            com.yunke.helper.ui.GroupPublicSendFriendActivity.R(this.a).setText(p3);
        }
        com.yunke.helper.ui.GroupPublicSendFriendActivity.S(this.a).setVisibility(8);
        com.yunke.helper.ui.GroupPublicSendFriendActivity.O(this.a).setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "GroupPublicSendFriendActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.GroupPublicSendFriendActivity.a0(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.GroupPublicSendFriendActivity.Q(this.a).setText("");
                com.yunke.helper.ui.GroupPublicSendFriendActivity.S(this.a).setVisibility(0);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.O(this.a).setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.GroupPublicSendFriendActivity.R(this.a).setText("");
            com.yunke.helper.ui.GroupPublicSendFriendActivity.S(this.a).setVisibility(0);
            com.yunke.helper.ui.GroupPublicSendFriendActivity.O(this.a).setVisibility(8);
        }
        com.yunke.helper.ui.GroupPublicSendFriendActivity.U(this.a).setSelected(1);
        com.yunke.helper.ui.GroupPublicSendFriendActivity.V(this.a).setSelected(0);
        com.yunke.helper.ui.GroupPublicSendFriendActivity.W(this.a).setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.GroupPublicSendFriendActivity.a0(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.GroupPublicSendFriendActivity.Q(this.a).getText().toString()))) {
                com.yunke.helper.ui.GroupPublicSendFriendActivity.Q(this.a).setText("");
                com.yunke.helper.ui.GroupPublicSendFriendActivity.S(this.a).setVisibility(0);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.O(this.a).setVisibility(8);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.U(this.a).setSelected(1);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.V(this.a).setSelected(0);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.W(this.a).setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.GroupPublicSendFriendActivity.R(this.a).getText().toString())) {
                com.yunke.helper.ui.GroupPublicSendFriendActivity.R(this.a).setText("");
                com.yunke.helper.ui.GroupPublicSendFriendActivity.S(this.a).setVisibility(0);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.O(this.a).setVisibility(8);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.U(this.a).setSelected(1);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.V(this.a).setSelected(0);
                com.yunke.helper.ui.GroupPublicSendFriendActivity.W(this.a).setSelected(0);
                return;
            }
        }
        return;
    }
}
