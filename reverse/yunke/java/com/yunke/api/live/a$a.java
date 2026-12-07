package com.yunke.api.live;
public final class a$a extends android.accessibilityservice.AccessibilityService$GestureResultCallback {

    public a$a()
    {
        return;
    }

    public void onCancelled(android.accessibilityservice.GestureDescription p2)
    {
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.v(com.yunke.api.live.a.a()).r("初始手势被取消", v2_2);
        com.yunke.api.live.a.b(0);
        return;
    }

    public void onCompleted(android.accessibilityservice.GestureDescription p1)
    {
        return;
    }
}
