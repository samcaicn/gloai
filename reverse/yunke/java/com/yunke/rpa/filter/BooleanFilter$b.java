package com.yunke.rpa.filter;
public final class BooleanFilter$b implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$b()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isAccessibilityFocused();
    }

    public String toString()
    {
        return "accessibilityFocused";
    }
}
