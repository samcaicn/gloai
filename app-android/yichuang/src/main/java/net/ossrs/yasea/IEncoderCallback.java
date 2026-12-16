package net.ossrs.yasea;

import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface IEncoderCallback {
    void onEncodeCallback(byte[] bArr);

    void onEncodeSpsAndPpsCallback(Vector<byte[]> vector);
}
