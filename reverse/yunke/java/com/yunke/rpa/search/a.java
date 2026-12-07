package com.yunke.rpa.search;
public final class a implements com.yunke.rpa.search.SearchAlgorithm {
    public static final com.yunke.rpa.search.a a;

    static a()
    {
        com.yunke.rpa.search.a.a = new com.yunke.rpa.search.a();
        return;
    }

    private a()
    {
        return;
    }

    public java.util.ArrayList a(com.yunke.rpa.model.UiObject p9, o3.c p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "root");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "filter");
        java.util.ArrayList v8_2 = new java.util.ArrayList;
        v8_2();
        java.util.ArrayDeque v0_1 = new java.util.ArrayDeque();
        v0_1.add(p9);
        String v2_0 = 0;
        while (!v0_1.isEmpty()) {
            com.yunke.rpa.model.UiObject v3_2 = ((com.yunke.rpa.model.UiObject) v0_1.poll());
            if (v3_2 != null) {
                v2_0++;
                if (v2_0 <= p12) {
                    boolean v4 = p10.a(v3_2);
                    if (v4) {
                        v8_2.add(v3_2);
                        if (v8_2.size() >= p11) {
                            return v8_2;
                        }
                    }
                    int v5_1 = v3_2.getChildCount();
                    int v6 = 0;
                    while (v6 < v5_1) {
                        com.yunke.rpa.model.UiObject v7 = v3_2.child(v6);
                        if (v7 != null) {
                            v0_1.add(v7);
                        }
                        v6++;
                    }
                    if ((!v4) && (v3_2 != p9)) {
                        v3_2.recycle();
                    }
                } else {
                    String v11_2 = new StringBuilder();
                    v11_2.append("BFS: traversal exceeded maxNodes=");
                    v11_2.append(p12);
                    v11_2.append(", stopping early");
                    Object[] v12_2 = new Object[0];
                    timber.log.Timber.a.r(v11_2.toString(), v12_2);
                    if (v3_2 == p9) {
                        break;
                    }
                    v3_2.recycle();
                    break;
                }
            }
            return v8_2;
        }
        while (!v0_1.isEmpty()) {
            timber.log.Timber$a v10_4 = ((com.yunke.rpa.model.UiObject) v0_1.poll());
            if ((v10_4 != null) && (v10_4 != p9)) {
                v10_4.recycle();
            }
        }
        return v8_2;
    }
}
