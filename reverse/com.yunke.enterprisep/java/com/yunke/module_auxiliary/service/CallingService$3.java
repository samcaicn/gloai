package com.yunke.module_auxiliary.service;
 class CallingService$3 implements android.content.ServiceConnection {
    final synthetic com.yunke.module_auxiliary.service.CallingService this$0;

    public CallingService$3(com.yunke.module_auxiliary.service.CallingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onServiceConnected(android.content.ComponentName p3, android.os.IBinder p4)
    {
        String v0_1 = new StringBuilder("服务连接 Service connected with component name ");
        v0_1.append(p3);
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v0_1.toString());
        com.yunke.module_auxiliary.service.CallingService.N(this.this$0, com.yunke.phonebridge.IPhoneBridgeInterface$Stub.asInterface(p4));
        com.yunke.module_auxiliary.service.CallingService.K(this.this$0, new com.yunke.module_auxiliary.service.CallingService$3$1(this));
        if ((com.yunke.module_auxiliary.service.CallingService.I(this.this$0) == null) || (com.yunke.module_auxiliary.service.CallingService.F(this.this$0) == null)) {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "phoneBridgeService 或 audioDataCallback 为空");
        } else {
            try {
                com.yunke.module_auxiliary.service.CallingService.I(this.this$0).registerCallback(com.yunke.module_auxiliary.service.CallingService.F(this.this$0));
            } catch (android.os.RemoteException v3_9) {
                String v4_7 = new StringBuilder("注册回调失败:");
                v4_7.append(v3_9.getMessage());
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v4_7.toString());
                v3_9.printStackTrace();
            }
        }
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p3)
    {
        com.yunke.module_auxiliary.service.CallingService.N(this.this$0, 0);
        com.yunke.module_auxiliary.service.CallingService.M(this.this$0);
        String v0_4 = new StringBuilder("服务断开  onServiceDisconnected: Service disconnected with component name ");
        v0_4.append(p3);
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v0_4.toString());
        return;
    }
}
