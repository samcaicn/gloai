package com.yunke.helper.ui.contacts;
 class MyClientCreateGroupActivity$2 implements android.view.View$OnTouchListener {
    final synthetic com.yunke.helper.ui.contacts.MyClientCreateGroupActivity a;

    MyClientCreateGroupActivity$2(com.yunke.helper.ui.contacts.MyClientCreateGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public boolean onTouch(android.view.View p1, android.view.MotionEvent p2)
    {
        if (2 != p2.getAction()) {
            return 0;
        } else {
            return 1;
        }
    }
}
