package com.yunke.rpa.search;
public abstract class SearchAlgorithm$a {

    public static synthetic java.util.ArrayList a(com.yunke.rpa.search.SearchAlgorithm p0, com.yunke.rpa.model.UiObject p1, o3.c p2, int p3, int p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        } else {
            if ((p5 & 4) != 0) {
                p3 = 2147483647;
            }
            if ((p5 & 8) != 0) {
                p4 = 2000;
            }
            return p0.a(p1, p2, p3, p4);
        }
    }
}
