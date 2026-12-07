package com.yunke.helper.rgx;
 class TinkerManager$4 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.TinkerManager this$0;
    final synthetic android.content.Context val$context;

    TinkerManager$4(com.yunke.helper.rgx.TinkerManager p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        try {
            if (com.yunke.helper.rgx.TinkerManager.a(this.this$0)) {
                if (com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) {
                    com.tencent.tinker.lib.tinker.Tinker.with(this.val$context).cleanPatch();
                    return;
                } else {
                }
            }
        } catch (com.tencent.tinker.lib.tinker.Tinker v0_1) {
            v0_1.getMessage();
            return;
        }
        return;
    }
}
