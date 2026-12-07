package com.yunke.rpa.search;
public final class b implements com.yunke.rpa.search.SearchAlgorithm {
    public static final com.yunke.rpa.search.b a;

    static b()
    {
        com.yunke.rpa.search.b.a = new com.yunke.rpa.search.b();
        return;
    }

    private b()
    {
        return;
    }

    public java.util.ArrayList a(com.yunke.rpa.model.UiObject p7, o3.c p8, int p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "root");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "filter");
        java.util.ArrayList v6_2 = new java.util.ArrayList;
        v6_2();
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        v0_1.push(p7);
        String v2_0 = 0;
        while (!v0_1.isEmpty()) {
            int v3_2 = ((com.yunke.rpa.model.UiObject) v0_1.pop());
            v2_0++;
            if (v2_0 <= p10) {
                int v4_1 = (v3_2.getChildCount() - 1);
                while (-1 < v4_1) {
                    com.yunke.rpa.model.UiObject v5_1 = v3_2.child(v4_1);
                    if (v5_1 != null) {
                        v0_1.push(v5_1);
                    }
                    v4_1--;
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                if (!p8.a(v3_2)) {
                    if (v3_2 != p7) {
                        v3_2.recycle();
                    }
                } else {
                    v6_2.add(v3_2);
                    if (v6_2.size() >= p9) {
                        break;
                    }
                }
            } else {
                String v9_2 = new StringBuilder();
                v9_2.append("DFS: traversal exceeded maxNodes=");
                v9_2.append(p10);
                v9_2.append(", stopping early");
                Object[] v10_2 = new Object[0];
                timber.log.Timber.a.r(v9_2.toString(), v10_2);
                if (v3_2 == p7) {
                    break;
                }
                v3_2.recycle();
                break;
            }
        }
        while (!v0_1.isEmpty()) {
            com.yunke.rpa.model.UiObject v8_4 = ((com.yunke.rpa.model.UiObject) v0_1.pop());
            if (v8_4 != p7) {
                v8_4.recycle();
            }
        }
        return v6_2;
    }
}
