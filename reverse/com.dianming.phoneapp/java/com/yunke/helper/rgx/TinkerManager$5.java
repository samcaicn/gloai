package com.yunke.helper.rgx;
 class TinkerManager$5 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.TinkerManager this$0;

    TinkerManager$5(com.yunke.helper.rgx.TinkerManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            if (com.yunke.helper.rgx.TinkerManager.a(this.this$0)) {
                if (com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) {
                    com.tencent.tinker.lib.tinker.Tinker.with(com.yunke.helper.UiApp.mContext).cleanPatch();
                    this.this$0.forceRestartApp(com.yunke.helper.UiApp.mContext, 1);
                    return;
                } else {
                }
            }
        } catch (com.yunke.helper.rgx.TinkerManager v0_2) {
            v0_2.getMessage();
            return;
        }
        return;
    }
}
