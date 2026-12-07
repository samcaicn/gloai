package com.yunke.recording.sdk;
public interface OnAudioDataListener {

    public void onAudioData(byte[] p1, int p2, long p3)
    {
        return;
    }

    public void onAudioData(byte[] p1, int p2, long p3, long p5, Runnable p7)
    {
        this.onAudioData(p1, p2, p3);
        if (p7 != null) {
            p7.run();
        }
        return;
    }
}
