package com.yunke.helper.ui;
 class SettingSendMessageActivity$3 implements android.widget.RadioGroup$OnCheckedChangeListener {
    final synthetic com.yunke.helper.ui.SettingSendMessageActivity a;

    SettingSendMessageActivity$3(com.yunke.helper.ui.SettingSendMessageActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onCheckedChanged(android.widget.RadioGroup p1, int p2)
    {
        switch (p2) {
            case 2131364292:
                com.yunke.helper.ui.SettingSendMessageActivity.N(this.a, "不限性别");
                com.yunke.helper.ui.SettingSendMessageActivity.O(this.a, 0);
                com.yunke.helper.ui.SettingSendMessageActivity.L(this.a);
                com.yunke.helper.ui.SettingSendMessageActivity.M(this.a);
                return;
            case 2131364293:
                com.yunke.helper.ui.SettingSendMessageActivity.N(this.a, "只加男用户");
                com.yunke.helper.ui.SettingSendMessageActivity.O(this.a, 2);
                com.yunke.helper.ui.SettingSendMessageActivity.L(this.a);
                com.yunke.helper.ui.SettingSendMessageActivity.M(this.a);
                return;
            case 2131364294:
                com.yunke.helper.ui.SettingSendMessageActivity.N(this.a, "只加女用户");
                com.yunke.helper.ui.SettingSendMessageActivity.O(this.a, 1);
                com.yunke.helper.ui.SettingSendMessageActivity.L(this.a);
                com.yunke.helper.ui.SettingSendMessageActivity.M(this.a);
                return;
            default:
                return;
        }
    }
}
