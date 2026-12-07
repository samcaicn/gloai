package com.yunke.helper.stellar.bridge;
final class StellarInputBridge$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.stellar.bridge.StellarInputBridge$a a;

    static StellarInputBridge$a()
    {
        com.yunke.helper.stellar.bridge.StellarInputBridge$a.a = new com.yunke.helper.stellar.bridge.StellarInputBridge$a();
        return;
    }

    StellarInputBridge$a()
    {
        super(1);
        return;
    }

    public final CharSequence a(int p3)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("input keyevent ");
        v0_1.append(p3);
        return v0_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((Number) p1).intValue());
    }
}
