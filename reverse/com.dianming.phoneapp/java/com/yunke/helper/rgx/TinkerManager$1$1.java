package com.yunke.helper.rgx;
 class TinkerManager$1$1 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.TinkerManager$1 this$1;

    TinkerManager$1$1(com.yunke.helper.rgx.TinkerManager$1 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        if (!this.this$1.val$tinker.isTinkerLoaded()) {
            try {
                Exception v0_2 = this.this$1.val$tinker.getClass().getDeclaredField("isTinkerLoaded");
                v0_2.setAccessible(1);
                v0_2.set(this.this$1.val$tinker, Boolean.TRUE);
                this.this$1.val$tinker.isTinkerLoaded();
                return;
            } catch (Exception v0_5) {
                v0_5.getMessage();
            }
        }
        return;
    }
}
