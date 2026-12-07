package com.yunke.helper.ui;
 class MyAddressBookFragemnt$2 implements android.content.DialogInterface$OnClickListener {
    final synthetic int a;
    final synthetic android.widget.LinearLayout b;

    MyAddressBookFragemnt$2(int p1, android.widget.LinearLayout p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onClick(android.content.DialogInterface p2, int p3)
    {
        if (this.a > 0) {
            this.b.setVisibility(8);
        }
        p2.dismiss();
        return;
    }
}
