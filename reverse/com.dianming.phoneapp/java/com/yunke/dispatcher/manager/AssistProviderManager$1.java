package com.yunke.dispatcher.manager;
 class AssistProviderManager$1 extends android.accessibilityservice.AccessibilityService$GestureResultCallback {
    final synthetic com.yunke.dispatcher.manager.AssistProviderManager this$0;
    final synthetic android.os.Bundle val$bundle;
    final synthetic String val$key;
    final synthetic String val$pkg;

    AssistProviderManager$1(com.yunke.dispatcher.manager.AssistProviderManager p1, android.os.Bundle p2, String p3, String p4)
    {
        this.val$bundle = p2;
        this.val$pkg = p3;
        this.val$key = p4;
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.dispatcher.manager.AssistProviderManager$1 p0, String p1, String p2, android.os.Bundle p3)
    {
        p0.this$0.sendMessage(p1, p2, p3);
        return;
    }

    public static synthetic void b(com.yunke.dispatcher.manager.AssistProviderManager$1 p0, String p1, String p2, android.os.Bundle p3)
    {
        p0.this$0.sendMessage(p1, p2, p3);
        return;
    }

    public void onCancelled(android.accessibilityservice.GestureDescription p5)
    {
        super.onCancelled(p5);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "dispatchGestureDescription false");
        this.val$bundle.putBoolean("EXTRA_RESULT_BOOL", 0);
        com.yunke.dispatcher.manager.AssistProviderManager.x(this.this$0).post(new com.yunke.dispatcher.manager.y(this, this.val$pkg, this.val$key, this.val$bundle));
        return;
    }

    public void onCompleted(android.accessibilityservice.GestureDescription p5)
    {
        super.onCompleted(p5);
        com.yunke.dispatcher.api.AssistLog.info("AssistProviderManager", "dispatchGestureDescription true");
        this.val$bundle.putBoolean("EXTRA_RESULT_BOOL", 1);
        com.yunke.dispatcher.manager.AssistProviderManager.x(this.this$0).post(new com.yunke.dispatcher.manager.x(this, this.val$pkg, this.val$key, this.val$bundle));
        return;
    }
}
