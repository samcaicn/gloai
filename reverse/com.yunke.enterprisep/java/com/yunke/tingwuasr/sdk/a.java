package com.yunke.tingwuasr.sdk;
public final synthetic class a implements kotlin.jvm.functions.Function1 {
    public final synthetic int a;

    public synthetic a(int p1)
    {
        this.a = p1;
        return;
    }

    public final Object invoke(Object p2)
    {
        switch (this.a) {
            case 0:
                return com.yunke.tingwuasr.sdk.TingwuApiService.a(((Byte) p2).byteValue());
            case 1:
                return com.yunke.tingwuasr.sdk.TingwuApiService.b(((Byte) p2).byteValue());
            case 2:
                return com.yunke.tingwuasr.sdk.TingwuPhraseManager.d(((org.json.JSONObject) p2));
            case 3:
                return com.yunke.tingwuasr.sdk.TingwuPhraseManager.b(((org.json.JSONObject) p2));
            case 4:
                return Boolean.valueOf(kotlin.time.InstantKt.f(((Character) p2).charValue()));
            case 5:
                return Boolean.valueOf(kotlin.time.InstantKt.a(((Character) p2).charValue()));
            case 6:
                return Boolean.valueOf(kotlin.time.InstantKt.b(((Character) p2).charValue()));
            case 7:
                return Boolean.valueOf(kotlin.time.InstantKt.d(((Character) p2).charValue()));
            case 8:
                return Boolean.valueOf(kotlin.time.InstantKt.c(((Character) p2).charValue()));
            default:
                return Boolean.valueOf(kotlin.time.InstantKt.e(((Character) p2).charValue()));
        }
    }
}
