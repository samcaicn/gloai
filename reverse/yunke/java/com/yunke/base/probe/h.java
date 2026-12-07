package com.yunke.base.probe;
public final class h {
    public static final com.yunke.base.probe.h a;

    static h()
    {
        com.yunke.base.probe.h.a = new com.yunke.base.probe.h();
        return;
    }

    private h()
    {
        return;
    }

    public final void a(android.content.Context p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        java.util.Iterator v11_8 = com.yunke.base.probe.j.a.g(p11).listFiles();
        if (v11_8 != null) {
            int v0_1 = new java.util.ArrayList();
            long v1_0 = v11_8.length;
            int v2 = 0;
            while (v2 < v1_0) {
                long v3_1 = v11_8[v2];
                if (v3_1.isDirectory()) {
                    v0_1.add(v3_1);
                }
                v2++;
            }
            if (!v0_1.isEmpty()) {
                long v1_1 = System.currentTimeMillis();
                java.util.Iterator v11_5 = kotlin.collections.CollectionsKt___CollectionsKt.y0(v0_1, new com.yunke.base.probe.h$a());
                int v0_3 = v11_5.iterator();
                long v3_0 = 0;
                while (v0_3.hasNext()) {
                    String v5_7 = ((java.io.File) v0_3.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_7);
                    v3_0 += com.yunke.base.probe.j.a.a(v5_7);
                }
                int v0_5 = v11_5.size();
                java.util.Iterator v11_6 = v11_5.iterator();
                while (v11_6.hasNext()) {
                    String v5_3 = ((java.io.File) v11_6.next());
                    if ((v0_5 <= 20) && (v3_0 <= 1073741824)) {
                        break;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getName(), p12)) {
                        StringBuilder v6_6 = new java.io.File(v5_3, ".heartbeat");
                        if ((!v6_6.exists()) || ((v1_1 - v6_6.lastModified()) >= 60000)) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                            StringBuilder v6_11 = com.yunke.base.probe.j.a.a(v5_3);
                            if (kotlin.io.i.h(v5_3)) {
                                v0_5--;
                                v3_0 -= v6_11;
                                String v5_4 = v5_3.getName();
                                StringBuilder v6_13 = new StringBuilder();
                                v6_13.append("pruned session: ");
                                v6_13.append(v5_4);
                                android.util.Log.i("ProbePruner", v6_13.toString());
                            }
                        }
                    }
                }
            } else {
            }
        }
        return;
    }
}
