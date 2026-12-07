package com.yunke.rpa.filter;
public final class BooleanFilter$d implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$d()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isChecked();
    }

    public String toString()
    {
        return "checked";
    }
}
