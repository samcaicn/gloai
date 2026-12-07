package com.yunke.phonebridge.sdk;
public final synthetic class PhoneBridgeSdk$2$$ExternalSyntheticLambda0 implements java.lang.Runnable {
    public final synthetic com.yunke.phonebridge.sdk.AudioDataListener f$0;
    public final synthetic byte[] f$1;

    public synthetic PhoneBridgeSdk$2$$ExternalSyntheticLambda0(com.yunke.phonebridge.sdk.AudioDataListener p1, byte[] p2)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        return;
    }

    public final void run()
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk$2.lambda$onAudioDataReceived$0(this.f$0, this.f$1);
        return;
    }
}
