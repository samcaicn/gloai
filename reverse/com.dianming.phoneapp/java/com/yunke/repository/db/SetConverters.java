package com.yunke.repository.db;
public final class SetConverters {
    public static final com.yunke.repository.db.SetConverters INSTANCE;

    static SetConverters()
    {
        com.yunke.repository.db.SetConverters.INSTANCE = new com.yunke.repository.db.SetConverters();
        return;
    }

    private SetConverters()
    {
        return;
    }

    public static final java.util.Set jsonToSet(String p2)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt.isBlank(p2))) {
            java.util.Set v2_2 = ((java.util.Set) new com.google.gson.Gson().fromJson(p2, new com.yunke.repository.db.SetConverters$jsonToSet$type$1().getType()));
            if (v2_2 == null) {
                v2_2 = kotlin.collections.SetsKt.emptySet();
            }
            return v2_2;
        } else {
            return kotlin.collections.SetsKt.emptySet();
        }
    }

    public static final String setToJson(java.util.Set p1)
    {
        String v0_1 = new com.google.gson.Gson();
        if (p1 == null) {
            p1 = kotlin.collections.SetsKt.emptySet();
        }
        String v1_1 = v0_1.toJson(p1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Gson().toJson(value ?: emptySet<String>())");
        return v1_1;
    }
}
