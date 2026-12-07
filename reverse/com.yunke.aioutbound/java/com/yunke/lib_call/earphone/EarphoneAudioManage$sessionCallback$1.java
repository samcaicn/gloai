package com.yunke.lib_call.earphone;
public final class EarphoneAudioManage$sessionCallback$1 implements td1 {
    public final synthetic com.yunke.lib_call.earphone.EarphoneAudioManage a;

    public EarphoneAudioManage$sessionCallback$1(com.yunke.lib_call.earphone.EarphoneAudioManage p1)
    {
        this.a = p1;
        return;
    }

    public final void a(short[] p4)
    {
        p4.getClass();
        th v3_2 = this.a.a;
        if (v3_2 != null) {
            byte[] v0_2 = new byte[(p4.length * 2)];
            java.nio.ByteBuffer.wrap(v0_2).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(p4);
            v3_2.c(v0_2, 1);
        }
        return;
    }
}
