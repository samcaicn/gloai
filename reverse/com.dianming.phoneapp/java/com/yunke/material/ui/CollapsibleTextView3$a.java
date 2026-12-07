package com.yunke.material.ui;
 class CollapsibleTextView3$a implements java.lang.Runnable {
    final synthetic com.yunke.material.ui.CollapsibleTextView3 a;

    CollapsibleTextView3$a(com.yunke.material.ui.CollapsibleTextView3 p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.material.ui.CollapsibleTextView3.c(this.a) != 2) {
            if (com.yunke.material.ui.CollapsibleTextView3.c(this.a) == 1) {
                com.yunke.material.ui.CollapsibleTextView3.a(this.a).setMaxLines(2147483647);
                com.yunke.material.ui.CollapsibleTextView3.b(this.a).setVisibility(0);
                com.yunke.material.ui.CollapsibleTextView3.b(this.a).setText(com.yunke.material.ui.CollapsibleTextView3.d(this.a));
                com.yunke.material.ui.CollapsibleTextView3.f(this.a, 2);
            }
            return;
        } else {
            com.yunke.material.ui.CollapsibleTextView3.a(this.a).setMaxLines(3);
            com.yunke.material.ui.CollapsibleTextView3.b(this.a).setVisibility(0);
            com.yunke.material.ui.CollapsibleTextView3.b(this.a).setText(com.yunke.material.ui.CollapsibleTextView3.e(this.a));
            com.yunke.material.ui.CollapsibleTextView3.f(this.a, 1);
            return;
        }
    }
}
