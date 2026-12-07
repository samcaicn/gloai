package com.yunke.home.model.db.goods;
public final class GoodsConverters {
    public static final com.yunke.home.model.db.goods.GoodsConverters$Companion Companion = None;
    private static final String SEPARATOR = "||";

    static GoodsConverters()
    {
        com.yunke.home.model.db.goods.GoodsConverters.Companion = new com.yunke.home.model.db.goods.GoodsConverters$Companion(0);
        return;
    }

    public GoodsConverters()
    {
        return;
    }

    public final java.util.List fromStringList(String p7)
    {
        if (p7 != null) {
            java.util.Iterator v6_1 = kotlin.text.StringsKt__StringsKt.z0(p7, new String[] {"||"}), 0, 0, 6, 0);
            if (v6_1 != null) {
                java.util.ArrayList v7_2 = new java.util.ArrayList();
                java.util.Iterator v6_3 = v6_1.iterator();
                while (v6_3.hasNext()) {
                    Object v0_1 = v6_3.next();
                    if (!kotlin.text.StringsKt__StringsKt.W(((String) v0_1))) {
                        v7_2.add(v0_1);
                    }
                }
                return v7_2;
            }
        }
        return kotlin.collections.o.j();
    }

    public final String toStringList(java.util.List p10)
    {
        if (p10 != null) {
            String v9_0 = kotlin.collections.CollectionsKt___CollectionsKt.k0(p10, "||", 0, 0, 0, 0, 0, 62, 0);
            if (v9_0 != null) {
                return v9_0;
            }
        }
        return "";
    }
}
