package com.yunke.module_auxiliary.util;
 class WindowManage$1 implements com.yunke.module_auxiliary.window.MessageWindow$OnMessageListener {
    final synthetic Runnable val$onConfirm;
    final synthetic Runnable val$onReset;

    public WindowManage$1(Runnable p1, Runnable p2)
    {
        this.val$onConfirm = p1;
        this.val$onReset = p2;
        return;
    }

    public void onConfirm()
    {
        Runnable v0 = this.val$onConfirm;
        if (v0 != null) {
            v0.run();
        }
        return;
    }

    public void onReset()
    {
        Runnable v0 = this.val$onReset;
        if (v0 != null) {
            v0.run();
        }
        return;
    }
}
