package com.yunke.helper.ui;
 class RegionalAddFriendActivity$3 extends android.os.Handler {
    final synthetic com.yunke.helper.ui.RegionalAddFriendActivity a;

    RegionalAddFriendActivity$3(com.yunke.helper.ui.RegionalAddFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void handleMessage(android.os.Message p4)
    {
        android.widget.Toast v4_1 = p4.what;
        if (v4_1 == 1) {
            if (com.yunke.helper.ui.RegionalAddFriendActivity.M(this.a) == null) {
                android.widget.Toast.makeText(this.a, "Begin Parse Data", 0).show();
                com.yunke.helper.ui.RegionalAddFriendActivity.N(this.a, new Thread(new com.yunke.helper.ui.RegionalAddFriendActivity$3$1(this)));
                com.yunke.helper.ui.RegionalAddFriendActivity.M(this.a).start();
            }
        } else {
            if (v4_1 == 2) {
                android.widget.Toast.makeText(this.a, "Parse Succeed", 0).show();
                com.yunke.helper.ui.RegionalAddFriendActivity.P(1);
                return;
            } else {
                if (v4_1 == 3) {
                    android.widget.Toast.makeText(this.a, "Parse Failed", 0).show();
                    return;
                }
            }
        }
        return;
    }
}
