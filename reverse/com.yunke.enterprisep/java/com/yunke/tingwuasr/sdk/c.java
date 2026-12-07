package com.yunke.tingwuasr.sdk;
public final synthetic class c implements kotlin.jvm.functions.Function1 {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic c(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final Object invoke(Object p3)
    {
        kotlin.jvm.internal.TypeReference v1_0 = this.b;
        switch (this.a) {
            case 0:
                return com.yunke.tingwuasr.sdk.TingwuPhraseManager.a(((com.yunke.tingwuasr.sdk.TingwuPhraseManager) v1_0), ((org.json.JSONObject) p3));
            default:
                return kotlin.jvm.internal.TypeReference.a(((kotlin.jvm.internal.TypeReference) v1_0), ((kotlin.reflect.KTypeProjection) p3));
        }
    }
}
