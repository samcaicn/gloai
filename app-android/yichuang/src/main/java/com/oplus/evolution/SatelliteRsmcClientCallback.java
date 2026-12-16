package com.oplus.evolution;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class SatelliteRsmcClientCallback {
    public abstract void onServiceConnect(boolean z);

    public abstract void onStateChanged(int i);

    public abstract void queryStateResponse(boolean z);

    public abstract void readRsmcFileResponse(int i, byte[] bArr);

    public abstract void sendData(int i, int i2, byte[] bArr);

    public abstract void writeRsmcFileResponse(int i);
}
