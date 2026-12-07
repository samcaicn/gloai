package com.yunke;
 class ThirdPartyRecordingService$2 implements com.yunke.tingwuasr.sdk.TingwuLogCallback {
    final synthetic com.yunke.ThirdPartyRecordingService this$0;

    public ThirdPartyRecordingService$2(com.yunke.ThirdPartyRecordingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void d(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder("[Tingwu/");
        v0_1.append(p3);
        v0_1.append("] ");
        v0_1.append(p4);
        com.yunkelib.common.utils.YunKeLog.d("ThirdPartyRecordingService", v0_1.toString());
        return;
    }

    public void e(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder("[Tingwu/");
        v0_1.append(p3);
        v0_1.append("] ");
        v0_1.append(p4);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_1.toString());
        return;
    }

    public void e(String p3, String p4, Throwable p5)
    {
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", g.l("[Tingwu/", p3, "] ", p4), p5);
        return;
    }

    public void i(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder("[Tingwu/");
        v0_1.append(p3);
        v0_1.append("] ");
        v0_1.append(p4);
        com.yunkelib.common.utils.YunKeLog.i("ThirdPartyRecordingService", v0_1.toString());
        return;
    }

    public void v(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder("[Tingwu/");
        v0_1.append(p3);
        v0_1.append("] ");
        v0_1.append(p4);
        com.yunkelib.common.utils.YunKeLog.v("ThirdPartyRecordingService", v0_1.toString());
        return;
    }

    public void w(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder("[Tingwu/");
        v0_1.append(p3);
        v0_1.append("] ");
        v0_1.append(p4);
        com.yunkelib.common.utils.YunKeLog.w("ThirdPartyRecordingService", v0_1.toString());
        return;
    }
}
