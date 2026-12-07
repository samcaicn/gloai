package com.yunke.rpa.filter;
public final class BooleanFilter$i implements com.yunke.rpa.filter.BooleanFilter$a {

    public BooleanFilter$i()
    {
        return;
    }

    public boolean a(com.yunke.rpa.model.UiObject p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "node");
        return p1.isEditable();
    }

    public String toString()
    {
        return "editable";
    }
}
