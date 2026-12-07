package com.yunke.helper.ui;
 class RegionalAddFriendActivity$4 implements o.e {
    final synthetic com.yunke.helper.ui.RegionalAddFriendActivity a;

    RegionalAddFriendActivity$4(com.yunke.helper.ui.RegionalAddFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p2, int p3, int p4, android.view.View p5)
    {
        int v4_4;
        String v5_3 = "";
        if (com.yunke.helper.ui.RegionalAddFriendActivity.J(this.a).size() <= 0) {
            v4_4 = "";
        } else {
            v4_4 = ((com.yunke.helper.JsonBean) com.yunke.helper.ui.RegionalAddFriendActivity.J(this.a).get(p2)).getPickerViewText();
        }
        if ((com.yunke.helper.ui.RegionalAddFriendActivity.K(this.a).size() > 0) && (((java.util.ArrayList) com.yunke.helper.ui.RegionalAddFriendActivity.K(this.a).get(p2)).size() > 0)) {
            v5_3 = ((String) ((java.util.ArrayList) com.yunke.helper.ui.RegionalAddFriendActivity.K(this.a).get(p2)).get(p3));
        }
        Object v2_5 = new StringBuilder();
        v2_5.append(v4_4);
        v2_5.append(v5_3);
        android.widget.Toast.makeText(this.a, v2_5.toString(), 0).show();
        return;
    }
}
