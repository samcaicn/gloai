package com.yunke.lib_call.sipbridge;
public final class SipBridgeAudio$gsmDownlinkListener$1 implements th {

    public SipBridgeAudio$gsmDownlinkListener$1()
    {
        return;
    }

    public final void a(byte[] p4)
    {
        if ((p4 != null) && (j94.g.get())) {
            if (!j94.o) {
                j94.o = 1;
                ee.y(p4.length, "首次收到蜂窝下行 PCM: ", "B", "SipBridgeAudio");
            }
            j20 v3_1 = j94.b(p4);
            if (v3_1 > j94.u) {
                j94.u = v3_1;
            }
            j94.i.e(p4);
            return;
        } else {
            return;
        }
    }

    public final void b(String p1)
    {
        return;
    }
}
