package com.yunke.rpa.filter;
public final class BooleanFilter$n implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$n()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isMultiLine();
    }

    public String toString()
    {
        return "multiLine";
    }
}
