package com.yunke.dispatcher.api.assist.wrapper;
 class AssistCoreWrapper$1 extends android.accessibilityservice.AccessibilityService$GestureResultCallback {
    final synthetic java.util.concurrent.CountDownLatch val$cdl;
    final synthetic int val$centerX;
    final synthetic int val$centerY;
    final synthetic java.util.concurrent.atomic.AtomicBoolean val$res;

    AssistCoreWrapper$1(int p1, int p2, java.util.concurrent.atomic.AtomicBoolean p3, java.util.concurrent.CountDownLatch p4)
    {
        this.val$centerX = p1;
        this.val$centerY = p2;
        this.val$res = p3;
        this.val$cdl = p4;
        return;
    }

    public void onCancelled(android.accessibilityservice.GestureDescription p3)
    {
        super.onCancelled(p3);
        java.util.concurrent.CountDownLatch v3_3 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.a();
        int v0_3 = new StringBuilder();
        v0_3.append("gesture performClickAction end Cancelled:  centerX: ");
        v0_3.append(this.val$centerX);
        v0_3.append(" centerY: ");
        v0_3.append(this.val$centerY);
        com.yunke.dispatcher.api.AssistLog.info(v3_3, v0_3.toString());
        this.val$res.set(0);
        this.val$cdl.countDown();
        return;
    }

    public void onCompleted(android.accessibilityservice.GestureDescription p3)
    {
        super.onCompleted(p3);
        java.util.concurrent.CountDownLatch v3_3 = com.yunke.dispatcher.api.assist.wrapper.AssistCoreWrapper.a();
        int v0_3 = new StringBuilder();
        v0_3.append("gesture performClickAction end Completed : centerX: ");
        v0_3.append(this.val$centerX);
        v0_3.append(" centerY: ");
        v0_3.append(this.val$centerY);
        com.yunke.dispatcher.api.AssistLog.info(v3_3, v0_3.toString());
        this.val$res.set(1);
        this.val$cdl.countDown();
        return;
    }
}
