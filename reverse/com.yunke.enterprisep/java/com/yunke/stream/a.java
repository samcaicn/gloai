package com.yunke.stream;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.stream.AudioStreamManager b;

    public synthetic a(com.yunke.stream.AudioStreamManager p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        com.yunke.stream.AudioStreamManager v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.stream.AudioStreamManager.a(v1);
                return;
            default:
                com.yunke.stream.AudioStreamManager.b(v1);
                return;
        }
    }
}
