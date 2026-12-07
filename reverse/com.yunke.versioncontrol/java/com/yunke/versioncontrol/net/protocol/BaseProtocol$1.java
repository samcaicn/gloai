package com.yunke.versioncontrol.net.protocol;
 class BaseProtocol$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.net.protocol.BaseProtocol this$0;
    final synthetic int val$index;
    final synthetic H1.e val$stringCallback;
    final synthetic android.view.View val$view;

    public BaseProtocol$1(com.yunke.versioncontrol.net.protocol.BaseProtocol p1, int p2, H1.e p3, android.view.View p4)
    {
        this.this$0 = p1;
        this.val$index = p2;
        this.val$stringCallback = p3;
        this.val$view = p4;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.net.protocol.BaseProtocol.access$000(this.this$0, this.val$index, this.val$stringCallback, this.val$view);
        return;
    }
}
