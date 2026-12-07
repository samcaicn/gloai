package com.yunke.rpa.uni.filter;
public final class BooleanFilter$Companion$CONTEXT_CLICKABLE$1 implements com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier {

    BooleanFilter$Companion$CONTEXT_CLICKABLE$1()
    {
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        return p2.isContextClickable();
    }

    public String toString()
    {
        return "checkable";
    }
}
