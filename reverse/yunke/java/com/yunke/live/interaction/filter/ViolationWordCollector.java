package com.yunke.live.interaction.filter;
public final class ViolationWordCollector {
    public final java.util.concurrent.ConcurrentHashMap a;

    public ViolationWordCollector()
    {
        this.a = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public static synthetic Integer a(j4.p p0, Object p1, Object p2)
    {
        return com.yunke.live.interaction.filter.ViolationWordCollector.g(p0, p1, p2);
    }

    public static synthetic java.util.Map c(com.yunke.live.interaction.filter.ViolationWordCollector p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 3;
        }
        return p0.b(p1);
    }

    public static final Integer g(j4.p p1, Object p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((Integer) p1.invoke(p2, p3));
    }

    public final java.util.Map b(int p8)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        java.util.Iterator v7_3 = this.a.entrySet().iterator();
        while (v7_3.hasNext()) {
            java.util.List v1_1 = ((java.util.Map$Entry) v7_3.next());
            java.util.List v1_3 = ((java.util.Map) v1_1.getValue());
            com.yunke.live.interaction.LiveContentType v2_2 = com.yunke.live.interaction.LiveContentType.valueOf(((String) v1_1.getKey()));
            boolean v3_1 = new java.util.LinkedHashMap();
            java.util.ArrayList v4_1 = v1_3.entrySet().iterator();
            while (v4_1.hasNext()) {
                String v5_8 = ((java.util.Map$Entry) v4_1.next());
                if (((Number) v5_8.getValue()).intValue() >= p8) {
                    v3_1.put(v5_8.getKey(), v5_8.getValue());
                }
            }
            java.util.ArrayList v4_3 = new java.util.ArrayList(v3_1.size());
            boolean v3_3 = v3_1.entrySet().iterator();
            while (v3_3.hasNext()) {
                v4_3.add(((String) ((java.util.Map$Entry) v3_3.next()).getKey()));
            }
            java.util.List v1_4 = kotlin.collections.CollectionsKt___CollectionsKt.y0(v4_3, new com.yunke.live.interaction.filter.ViolationWordCollector$a(v1_3));
            if (!v1_4.isEmpty()) {
                v0_1.put(v2_2, v1_4);
            }
        }
        return v0_1;
    }

    public final void d()
    {
        this.a.clear();
        return;
    }

    public final void e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        this.a.clear();
        return;
    }

    public final void f(String p18, com.yunke.live.interaction.LiveContentType p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "contentType");
        String v11 = "。";
        String v13 = "？";
        java.util.ArrayList v1_1 = kotlin.text.StringsKt__StringsKt.z0(p18, new String[] {" ", "："}), 0, 0, 6, 0);
        String v2_2 = new java.util.ArrayList();
        java.util.ArrayList v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            int v3_5 = v1_2.next();
            if (((String) v3_5).length() >= 2) {
                v2_2.add(v3_5);
            }
        }
        java.util.ArrayList v1_4 = new java.util.ArrayList();
        int v3_2 = v2_2.size();
        int v4_1 = 0;
        Integer v5_1 = 0;
        while (v5_1 < v3_2) {
            java.util.Map v6_4 = v2_2.get(v5_1);
            v5_1++;
            if (!new kotlin.text.Regex("[0-9]+").matches(((String) v6_4))) {
                v1_4.add(v6_4);
            }
        }
        String v2_3 = p19.name();
        int v3_3 = this.a;
        if (v3_3.get(v2_3) == null) {
            v3_3.putIfAbsent(v2_3, new java.util.LinkedHashMap());
        }
        int v3_4 = v1_4.size();
        while (v4_1 < v3_4) {
            Integer v5_5 = v1_4.get(v4_1);
            v4_1++;
            java.util.Map v6_3 = ((java.util.Map) this.a.get(v2_3));
            if (v6_3 != null) {
                v6_3.merge(((String) v5_5), Integer.valueOf(1), new com.yunke.live.interaction.filter.b(com.yunke.live.interaction.filter.ViolationWordCollector$collect$2$1.INSTANCE));
            }
        }
        return;
    }
}
