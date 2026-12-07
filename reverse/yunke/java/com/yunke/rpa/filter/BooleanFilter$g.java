package com.yunke.rpa.filter;
public final class BooleanFilter$g implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$g()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isContextClickable();
    }

    public String toString()
    {
        return "checkable";
    }
}
