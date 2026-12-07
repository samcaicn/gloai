package com.yunke.phonebridge.sdk;
public interface AudioDataListener {

    public String getCallbackId()
    {
        return 0;
    }

    public int getReceivedSampleRate()
    {
        return -1;
    }

    public int getReceivedSource()
    {
        return -1;
    }

    public abstract void onAudioDataReceived(byte[] p0);
}
