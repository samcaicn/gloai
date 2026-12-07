package com.yunke.tingwuasr.sdk;
public final synthetic class b implements kotlin.jvm.functions.Function1 {
    public final synthetic int a;
    public final synthetic String b;

    public synthetic b(String p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final Object invoke(Object p3)
    {
        String v1 = this.b;
        switch (this.a) {
            case 0:
                return com.yunke.tingwuasr.sdk.TingwuPhraseManager.e(v1, ((org.json.JSONObject) p3));
            default:
                return com.yunke.tingwuasr.sdk.TingwuPhraseManager.c(v1, ((org.json.JSONObject) p3));
        }
    }
}
