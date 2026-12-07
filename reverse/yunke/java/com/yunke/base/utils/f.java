package com.yunke.base.utils;
public abstract class f {

    public static final String a(com.google.gson.JsonObject p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        String v1_2 = p1.get(p2);
        if ((v1_2 == null) || ((!v1_2.isJsonPrimitive()) || (!v1_2.getAsJsonPrimitive().isString()))) {
            return 0;
        } else {
            return v1_2.getAsString();
        }
    }
}
