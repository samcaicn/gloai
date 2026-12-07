package com.yunke.rpa.uni.search;
public final class BFS implements com.yunke.rpa.uni.search.SearchAlgorithm {
    public static final com.yunke.rpa.uni.search.BFS a;

    static BFS()
    {
        com.yunke.rpa.uni.search.BFS.a = new com.yunke.rpa.uni.search.BFS();
        return;
    }

    private BFS()
    {
        return;
    }

    public java.util.ArrayList a(com.yunke.rpa.uni.UiObject p8, com.yunke.rpa.uni.filter.Filter p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "root");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "filter");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.ArrayDeque v1_1 = new java.util.ArrayDeque();
        v1_1.add(p8);
        while (!v1_1.isEmpty()) {
            com.yunke.rpa.uni.UiObject v2_2 = ((com.yunke.rpa.uni.UiObject) v1_1.poll());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "top");
            boolean v3_1 = p9.a(v2_2);
            if (v3_1) {
                v0_3.add(v2_2);
                if (v0_3.size() > p10) {
                    break;
                }
            }
            int v4_1 = v2_2.getChildCount();
            int v5 = 0;
            while (v5 < v4_1) {
                com.yunke.rpa.uni.UiObject v6 = v2_2.o(v5);
                if (v6 != null) {
                    v1_1.add(v6);
                }
                v5++;
            }
            if ((!v3_1) && (v2_2 != p8)) {
                v2_2.recycle();
            }
        }
        return v0_3;
    }
}
