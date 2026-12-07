package com.yunke.rpa.filter;
public final class BooleanFilter$e implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$e()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isClickable();
    }

    public String toString()
    {
        return "clickable";
    }
}
