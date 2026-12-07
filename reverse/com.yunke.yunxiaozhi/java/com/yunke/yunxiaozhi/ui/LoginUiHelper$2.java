package com.yunke.yunxiaozhi.ui;
 class LoginUiHelper$2 extends android.text.style.ClickableSpan {
    final synthetic Runnable val$action;
    final synthetic int val$color;

    LoginUiHelper$2(Runnable p1, int p2)
    {
        this.val$action = p1;
        this.val$color = p2;
        return;
    }

    public void onClick(android.view.View p1)
    {
        p1 = this.val$action;
        if (p1 != null) {
            p1.run();
        }
        return;
    }

    public void updateDrawState(android.text.TextPaint p2)
    {
        p2.setColor(this.val$color);
        p2.setUnderlineText(0);
        return;
    }
}
