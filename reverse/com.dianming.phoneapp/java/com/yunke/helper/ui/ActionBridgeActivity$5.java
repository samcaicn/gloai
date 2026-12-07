package com.yunke.helper.ui;
 class ActionBridgeActivity$5 implements java.lang.Runnable {
    final synthetic com.yunke.helper.ui.ActionBridgeActivity a;

    ActionBridgeActivity$5(com.yunke.helper.ui.ActionBridgeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        try {
            Thread.sleep(2000);
            com.yunke.helper.ui.ActionBridgeActivity.X(this.a);
            return;
        } catch (InterruptedException v0_2) {
            throw new RuntimeException(v0_2);
        }
    }
}
