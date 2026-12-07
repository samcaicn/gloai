package com.yunke.rpa.uni.search;
public final class DFS implements com.yunke.rpa.uni.search.SearchAlgorithm {
    public static final com.yunke.rpa.uni.search.DFS a;

    static DFS()
    {
        com.yunke.rpa.uni.search.DFS.a = new com.yunke.rpa.uni.search.DFS();
        return;
    }

    private DFS()
    {
        return;
    }

    public java.util.ArrayList a(com.yunke.rpa.uni.UiObject p6, com.yunke.rpa.uni.filter.Filter p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "root");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "filter");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.LinkedList v1_1 = new java.util.LinkedList();
        v1_1.push(p6);
        while (!v1_1.isEmpty()) {
            int v2_2 = ((com.yunke.rpa.uni.UiObject) v1_1.pop());
            int v3_1 = (v2_2.getChildCount() - 1);
            while (-1 < v3_1) {
                com.yunke.rpa.uni.UiObject v4_1 = v2_2.o(v3_1);
                if (v4_1 != null) {
                    v1_1.push(v4_1);
                }
                v3_1--;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "parent");
            if (!p7.a(v2_2)) {
                if (v2_2 == p6) {
                } else {
                    v2_2.recycle();
                }
            } else {
                v0_3.add(v2_2);
                if (v0_3.size() >= p8) {
                    break;
                }
            }
        }
        return v0_3;
    }
}
