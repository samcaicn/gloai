package com.yunke.rpa.filter;
public final class BooleanFilter$j implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$j()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isEnabled();
    }

    public String toString()
    {
        return "enabled";
    }
}
