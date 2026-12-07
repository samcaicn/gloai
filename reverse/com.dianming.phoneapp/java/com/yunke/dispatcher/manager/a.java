package com.yunke.dispatcher.manager;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.dispatcher.manager.AssistProviderManager a;
    public final synthetic android.view.accessibility.AccessibilityEvent b;

    public synthetic a(com.yunke.dispatcher.manager.AssistProviderManager p1, android.view.accessibility.AccessibilityEvent p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.h(this.a, this.b);
        return;
    }
}
