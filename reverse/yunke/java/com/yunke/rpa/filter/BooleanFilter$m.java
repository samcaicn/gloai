package com.yunke.rpa.filter;
public final class BooleanFilter$m implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$m()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isLongClickable();
    }

    public String toString()
    {
        return "longClickable";
    }
}
