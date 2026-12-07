package com.yunke;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic e(Object p1, Object p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void run()
    {
        android.content.Intent v1_0 = this.c;
        android.content.Context v2_0 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.ThirdPartyRecordingService$3.a(((com.yunke.ThirdPartyRecordingService$3) v2_0), ((String) v1_0));
                return;
            default:
                com.yunke.ThirdPartyRecordingService.d(((android.content.Context) v2_0), ((android.content.Intent) v1_0));
                return;
        }
    }
}
