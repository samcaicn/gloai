package com.yunke.login;
 class HelperEditText$a extends android.view.inputmethod.InputConnectionWrapper {
    final synthetic com.yunke.login.HelperEditText a;

    public HelperEditText$a(com.yunke.login.HelperEditText p1, android.view.inputmethod.InputConnection p2, boolean p3)
    {
        this.a = p1;
        super(p2, p3);
        return;
    }

    public boolean deleteSurroundingText(int p3, int p4)
    {
        if ((p3 != 1) && ((p4 != 0) && (p3))) {
            return super.deleteSurroundingText(p3, p4);
        } else {
            if ((!this.sendKeyEvent(new android.view.KeyEvent(0, 67))) || (!this.sendKeyEvent(new android.view.KeyEvent(1, 67)))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public boolean sendKeyEvent(android.view.KeyEvent p4)
    {
        if (com.yunke.login.HelperEditText.a(this.a) != null) {
            com.yunke.login.HelperEditText.a(this.a).onKey(this.a, p4.getKeyCode(), p4);
        }
        return super.sendKeyEvent(p4);
    }
}
