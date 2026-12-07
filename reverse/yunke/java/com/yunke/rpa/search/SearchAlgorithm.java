package com.yunke.rpa.search;
public interface SearchAlgorithm {
    public static final com.yunke.rpa.search.SearchAlgorithm$Companion Companion;

    static SearchAlgorithm()
    {
        com.yunke.rpa.search.SearchAlgorithm.Companion = com.yunke.rpa.search.SearchAlgorithm$Companion.$$INSTANCE;
        return;
    }

    public abstract java.util.ArrayList a(com.yunke.rpa.model.UiObject p0, o3.c p1, int p2, int p3);
}
