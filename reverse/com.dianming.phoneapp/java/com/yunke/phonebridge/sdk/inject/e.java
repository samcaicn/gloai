package com.yunke.phonebridge.sdk.inject;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic com.yunke.phonebridge.sdk.inject.d a;
    public final synthetic String b;
    public final synthetic com.yunke.phonebridge.sdk.inject.c c;

    public synthetic e(com.yunke.phonebridge.sdk.inject.d p1, String p2, com.yunke.phonebridge.sdk.inject.c p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.phonebridge.sdk.inject.f.a(this.a, this.b, this.c);
        return;
    }
}
