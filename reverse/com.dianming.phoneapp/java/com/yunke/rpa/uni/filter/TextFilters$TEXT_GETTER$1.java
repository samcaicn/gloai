package com.yunke.rpa.uni.filter;
public final class TextFilters$TEXT_GETTER$1 implements com.yunke.rpa.uni.filter.KeyGetter {

    TextFilters$TEXT_GETTER$1()
    {
        return;
    }

    public String a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nodeInfo");
        int v2_1 = p2.getText();
        if (v2_1 == 0) {
            return 0;
        } else {
            return v2_1.toString();
        }
    }

    public String toString()
    {
        return "text";
    }
}
