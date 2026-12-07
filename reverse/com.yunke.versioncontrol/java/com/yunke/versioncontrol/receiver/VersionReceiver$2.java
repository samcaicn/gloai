package com.yunke.versioncontrol.receiver;
 class VersionReceiver$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.receiver.VersionReceiver this$0;
    final synthetic android.content.Intent val$intent;

    public VersionReceiver$2(com.yunke.versioncontrol.receiver.VersionReceiver p1, android.content.Intent p2)
    {
        this.this$0 = p1;
        this.val$intent = p2;
        return;
    }

    public void run()
    {
        String v0_1 = this.val$intent.getData();
        if (v0_1 != null) {
            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().onPackageInstalled(v0_1.getSchemeSpecificPart());
        }
        return;
    }
}
