package com.yunke.enterprise.service.common.support;
public final synthetic class a implements android.view.View$OnTouchListener {
    public final synthetic com.yunke.enterprise.service.common.support.TopObserveManager a;

    public synthetic a(com.yunke.enterprise.service.common.support.TopObserveManager p1)
    {
        this.a = p1;
        return;
    }

    public final boolean onTouch(android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.enterprise.service.common.support.TopObserveManager.b(this.a, p2, p3);
    }
}
