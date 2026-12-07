package com.yunke.rpa.util;
public final class ByAuto$gestures$1$1$1$1 extends android.accessibilityservice.AccessibilityService$GestureResultCallback {
    public final synthetic kotlinx.coroutines.l a;

    public ByAuto$gestures$1$1$1$1(kotlinx.coroutines.l p1)
    {
        this.a = p1;
        return;
    }

    public void onCancelled(android.accessibilityservice.GestureDescription p2)
    {
        super.onCancelled(p2);
        this.a.resume(Boolean.FALSE, com.yunke.rpa.util.ByAuto$gestures$1$1$1$1$onCancelled$1.INSTANCE);
        return;
    }

    public void onCompleted(android.accessibilityservice.GestureDescription p2)
    {
        super.onCompleted(p2);
        this.a.resume(Boolean.TRUE, com.yunke.rpa.util.ByAuto$gestures$1$1$1$1$onCompleted$1.INSTANCE);
        return;
    }
}
