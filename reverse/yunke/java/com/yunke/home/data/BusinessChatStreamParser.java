package com.yunke.home.data;
public final class BusinessChatStreamParser {
    public static final com.yunke.home.data.BusinessChatStreamParser a;
    public static final com.google.gson.JsonParser b;

    static BusinessChatStreamParser()
    {
        com.yunke.home.data.BusinessChatStreamParser.a = new com.yunke.home.data.BusinessChatStreamParser();
        com.yunke.home.data.BusinessChatStreamParser.b = new com.google.gson.JsonParser();
        return;
    }

    private BusinessChatStreamParser()
    {
        return;
    }

    public static final synthetic com.google.gson.JsonParser a()
    {
        return com.yunke.home.data.BusinessChatStreamParser.b;
    }

    public final kotlinx.coroutines.flow.c b(okhttp3.ResponseBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "responseBody");
        kotlinx.coroutines.flow.c v1_1 = new com.yunke.home.data.BusinessChatStreamParser$parse$1;
        v1_1(p2, 0);
        return kotlinx.coroutines.flow.e.x(v1_1);
    }
}
