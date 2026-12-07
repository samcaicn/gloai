package com.yunke.rpa.filter;
public final class BooleanFilter$l implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$l()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isFocused();
    }

    public String toString()
    {
        return "focused";
    }
}
