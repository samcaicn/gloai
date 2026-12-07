package com.yunke.phonebridge.sdk;
 class PhoneBridgeSdk$b extends com.yunke.phonebridge.a$b {
    final synthetic com.yunke.phonebridge.sdk.AudioDataListener e;
    final synthetic com.yunke.phonebridge.sdk.PhoneBridgeSdk f;

    PhoneBridgeSdk$b(com.yunke.phonebridge.sdk.PhoneBridgeSdk p1, com.yunke.phonebridge.sdk.AudioDataListener p2)
    {
        this.f = p1;
        this.e = p2;
        return;
    }

    public static synthetic void M(com.yunke.phonebridge.sdk.AudioDataListener p0, byte[] p1)
    {
        p0.onAudioDataReceived(p1);
        return;
    }

    public String getCallbackId()
    {
        return this.e.getCallbackId();
    }

    public int getReceivedSampleRate()
    {
        return this.e.getReceivedSampleRate();
    }

    public int getReceivedSource()
    {
        return this.e.getReceivedSource();
    }

    public void onAudioDataReceived(byte[] p4)
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.access$400(this.f).post(new com.yunke.phonebridge.sdk.e(this.e, p4));
        return;
    }
}
