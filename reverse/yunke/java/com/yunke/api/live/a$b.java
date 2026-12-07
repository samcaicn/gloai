package com.yunke.api.live;
public final class a$b extends android.accessibilityservice.AccessibilityService$GestureResultCallback {

    public a$b()
    {
        return;
    }

    public void onCancelled(android.accessibilityservice.GestureDescription p2)
    {
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.v(com.yunke.api.live.a.a()).r("结束手势被取消", v2_2);
        return;
    }

    public void onCompleted(android.accessibilityservice.GestureDescription p1)
    {
        return;
    }
}
