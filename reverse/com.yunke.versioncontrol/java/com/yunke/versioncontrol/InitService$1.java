package com.yunke.versioncontrol;
 class InitService$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.InitService this$0;

    public InitService$1(com.yunke.versioncontrol.InitService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            this.this$0.stopForeground(1);
        } catch (com.yunke.versioncontrol.InitService v0_2) {
            String v1_2 = new StringBuilder("stopForeground error: ");
            v1_2.append(v0_2);
            com.elvishew.xlog.XLog$Log.e("InitService", v1_2.toString(), v0_2);
        }
        this.this$0.stopSelf();
        return;
    }
}
