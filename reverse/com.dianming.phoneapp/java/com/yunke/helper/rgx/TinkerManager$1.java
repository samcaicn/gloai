package com.yunke.helper.rgx;
 class TinkerManager$1 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.TinkerManager this$0;
    final synthetic android.content.Context val$context;
    final synthetic java.io.File val$patchFile;
    final synthetic com.tencent.tinker.lib.tinker.Tinker val$tinker;

    TinkerManager$1(com.yunke.helper.rgx.TinkerManager p1, android.content.Context p2, java.io.File p3, com.tencent.tinker.lib.tinker.Tinker p4)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$patchFile = p3;
        this.val$tinker = p4;
        return;
    }

    public void run()
    {
        try {
            com.tencent.tinker.lib.tinker.TinkerInstaller.onReceiveUpgradePatch(this.val$context, this.val$patchFile.getAbsolutePath());
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.rgx.TinkerManager$1$1(this), 1000);
            return;
        } catch (Exception v0_1) {
            v0_1.getMessage();
            return;
        }
    }
}
