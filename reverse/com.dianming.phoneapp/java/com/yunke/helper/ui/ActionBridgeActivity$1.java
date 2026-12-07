package com.yunke.helper.ui;
 class ActionBridgeActivity$1 implements java.util.function.Supplier {
    final synthetic com.yunke.helper.ui.ActionBridgeActivity a;

    ActionBridgeActivity$1(com.yunke.helper.ui.ActionBridgeActivity p1)
    {
        this.a = p1;
        return;
    }

    public Boolean a()
    {
        try {
            java.util.concurrent.TimeUnit.SECONDS.sleep(1);
            return Boolean.FALSE;
        } catch (InterruptedException v0_2) {
            throw new IllegalStateException(v0_2);
        }
    }

    public bridge synthetic Object get()
    {
        return this.a();
    }
}
