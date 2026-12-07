package com.yunke;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.ThirdPartyRecordingService b;

    public synthetic d(com.yunke.ThirdPartyRecordingService p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        com.yunke.ThirdPartyRecordingService v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.ThirdPartyRecordingService.b(v1);
                return;
            case 1:
                com.yunke.ThirdPartyRecordingService.g(v1);
                return;
            default:
                com.yunke.ThirdPartyRecordingService.e(v1);
                return;
        }
    }
}
