package com.yunke.enterprise.service.common.aidl;
 class CommonMessenger$1 implements android.os.Handler$Callback {
    final synthetic com.yunke.enterprise.service.common.aidl.CommonMessenger this$0;

    public CommonMessenger$1(com.yunke.enterprise.service.common.aidl.CommonMessenger p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean handleMessage(android.os.Message p3)
    {
        android.os.Bundle v3_1 = p3.peekData();
        if (v3_1 != null) {
            this.this$0.handle(v3_1);
            return 1;
        } else {
            return 1;
        }
    }
}
