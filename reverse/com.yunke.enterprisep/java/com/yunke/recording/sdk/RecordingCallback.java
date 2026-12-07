package com.yunke.recording.sdk;
public interface RecordingCallback {

    public void onAsrComplete(String p1)
    {
        return;
    }

    public void onAsrError(String p1, String p2)
    {
        return;
    }

    public abstract void onError(int p0, String p1);

    public abstract void onRecordingStopped(String p0);

    public abstract void onSegmentComplete(String p0, long p1, long p2, long p3, int p4, String p5);

    public abstract void onStateChanged(int p0);

    public void onTextReceived(String p1)
    {
        return;
    }
}
