package com.yunke.repository.db;
public final class ListConverters {

    public ListConverters()
    {
        return;
    }

    public final String fromArrayList(java.util.List p2)
    {
        String v2_1 = new com.google.gson.Gson().toJson(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "gson.toJson(list)");
        return v2_1;
    }

    public final String fromMsgContentList(java.util.List p2)
    {
        return new com.google.gson.Gson().toJson(p2);
    }

    public final java.util.List fromString(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "value");
        return ((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.repository.db.ListConverters$fromString$listType$1().getType()));
    }

    public final java.util.List toMsgContentList(String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            java.util.List v3_4 = new com.google.gson.Gson().fromJson(p3, com.yunke.repository.db.model.MsgContent[]);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "Gson().fromJson(value, A…<MsgContent>::class.java)");
            return kotlin.collections.ArraysKt.toList(((Object[]) v3_4));
        } else {
            return 0;
        }
    }
}
