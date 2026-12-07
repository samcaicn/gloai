package com.yunke.phonebridge.sdk;
 class PhoneBridgeSdk$2 extends com.yunke.phonebridge.IAudioDataCallback$Stub {
    final synthetic com.yunke.phonebridge.sdk.PhoneBridgeSdk this$0;
    final synthetic com.yunke.phonebridge.sdk.AudioDataListener val$listener;

    PhoneBridgeSdk$2(com.yunke.phonebridge.sdk.PhoneBridgeSdk p1, com.yunke.phonebridge.sdk.AudioDataListener p2)
    {
        this.this$0 = p1;
        this.val$listener = p2;
        return;
    }

    static synthetic void lambda$onAudioDataReceived$0(com.yunke.phonebridge.sdk.AudioDataListener p0, byte[] p1)
    {
        p0.onAudioDataReceived(p1);
        return;
    }

    public String getCallbackId()
    {
        return this.val$listener.getCallbackId();
    }

    public int getReceivedSampleRate()
    {
        return this.val$listener.getReceivedSampleRate();
    }

    public int getReceivedSource()
    {
        return this.val$listener.getReceivedSource();
    }

    public void onAudioDataReceived(byte[] p4)
    {
        com.yunke.phonebridge.sdk.PhoneBridgeSdk.-$$Nest$fgetmainHandler(this.this$0).post(new com.yunke.phonebridge.sdk.PhoneBridgeSdk$2$$ExternalSyntheticLambda0(this.val$listener, p4));
        return;
    }
}
