package com.yunke.material.ui;
 class CollapsibleTextView$a implements java.lang.Runnable {
    final synthetic com.yunke.material.ui.CollapsibleTextView a;

    CollapsibleTextView$a(com.yunke.material.ui.CollapsibleTextView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.material.ui.CollapsibleTextView.c(this.a) != 2) {
            if (com.yunke.material.ui.CollapsibleTextView.c(this.a) == 1) {
                com.yunke.material.ui.CollapsibleTextView.a(this.a).setMaxLines(2147483647);
                com.yunke.material.ui.CollapsibleTextView.b(this.a).setVisibility(0);
                com.yunke.material.ui.CollapsibleTextView.b(this.a).setText(com.yunke.material.ui.CollapsibleTextView.d(this.a));
                com.yunke.material.ui.CollapsibleTextView.f(this.a, 2);
            }
            return;
        } else {
            com.yunke.material.ui.CollapsibleTextView.a(this.a).setMaxLines(6);
            com.yunke.material.ui.CollapsibleTextView.b(this.a).setVisibility(0);
            com.yunke.material.ui.CollapsibleTextView.b(this.a).setText(com.yunke.material.ui.CollapsibleTextView.e(this.a));
            com.yunke.material.ui.CollapsibleTextView.f(this.a, 1);
            return;
        }
    }
}
