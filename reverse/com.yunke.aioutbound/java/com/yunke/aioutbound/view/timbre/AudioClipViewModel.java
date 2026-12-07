package com.yunke.aioutbound.view.timbre;
public final class AudioClipViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public AudioClipViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final int b(com.yunke.aioutbound.view.timbre.AudioClipViewModel p11, java.io.File p12)
    {
        p11.getClass();
        short v2_4 = new java.io.FileInputStream(p12);
        int v3_1 = new byte[44];
        if (v2_4.read(v3_1) == 44) {
            v2_4.close();
            String v12_2 = java.nio.ByteBuffer.wrap(v3_1).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            v12_2.position(22);
            short v2_2 = v12_2.getShort();
            int v3_0 = v12_2.getInt();
            v12_2.position(34);
            short v4_1 = v12_2.getShort();
            v12_2.position(40);
            String v12_3 = v12_2.getInt();
            int v5_3 = ((int) ((((long) v12_3) * 1000) / ((long) ((v3_0 * v2_2) * (v4_1 / 8)))));
            String v6_2 = p11.getTAG();
            v6_2.getClass();
            StringBuilder v7_4 = new StringBuilder("WAV文件信息 - 采样率:");
            v7_4.append(v3_0);
            v7_4.append(", 声道:");
            v7_4.append(v2_2);
            v7_4.append(", 位深:");
            v7_4.append(v4_1);
            v7_4.append(", 数据大小:");
            v7_4.append(v12_3);
            v7_4.append(", 时长:");
            v7_4.append(v5_3);
            v7_4.append("ms");
            com.yunke.lib_common.util.LogUtil.w(v6_2, v7_4.toString());
            return v5_3;
        } else {
            v2_4.close();
            return 0;
        }
    }
}
