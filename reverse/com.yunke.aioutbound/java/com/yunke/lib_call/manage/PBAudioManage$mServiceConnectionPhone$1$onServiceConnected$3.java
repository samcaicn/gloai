package com.yunke.lib_call.manage;
public final class PBAudioManage$mServiceConnectionPhone$1$onServiceConnected$3 extends com.yunke.phonebridge.IAudioDataCallback$Stub {
    final synthetic com.yunke.lib_call.manage.PBAudioManage this$0;

    public PBAudioManage$mServiceConnectionPhone$1$onServiceConnected$3(com.yunke.lib_call.manage.PBAudioManage p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onAudioDataReceived(byte[] p2)
    {
        th v1_1 = this.this$0;
        if (v1_1.d) {
            th v1_2 = v1_1.e;
            if (v1_2 != null) {
                v1_2.a(p2);
            }
        }
        return;
    }
}
