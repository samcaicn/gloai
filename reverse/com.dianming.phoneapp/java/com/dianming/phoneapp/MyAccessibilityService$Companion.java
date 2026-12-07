package com.dianming.phoneapp;
public final class MyAccessibilityService$Companion {

    private MyAccessibilityService$Companion()
    {
        return;
    }

    public synthetic MyAccessibilityService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(int p2, com.yunke.rpa.accessibilty.AccessibilityDelegate p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "delegate");
        com.dianming.phoneapp.MyAccessibilityService.access$getMDelegates$cp().put(Integer.valueOf(p2), p3);
        return;
    }

    public final com.dianming.phoneapp.MyAccessibilityService b()
    {
        return com.dianming.phoneapp.MyAccessibilityService.access$getInstance$cp();
    }
}
