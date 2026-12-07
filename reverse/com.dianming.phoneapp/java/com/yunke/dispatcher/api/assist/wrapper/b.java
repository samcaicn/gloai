package com.yunke.dispatcher.api.assist.wrapper;
public final synthetic class b implements com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper$DataGetListener {
    public final synthetic android.accessibilityservice.AccessibilityService$GestureResultCallback a;
    public final synthetic android.accessibilityservice.GestureDescription b;

    public synthetic b(android.accessibilityservice.AccessibilityService$GestureResultCallback p1, android.accessibilityservice.GestureDescription p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onGetData(Object p3)
    {
        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.a(this.a, this.b, ((Boolean) p3));
        return;
    }
}
