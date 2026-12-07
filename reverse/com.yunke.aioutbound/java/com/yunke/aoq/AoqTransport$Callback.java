package com.yunke.aoq;
public interface AoqTransport$Callback {

    public abstract void onAudio(int p0, int p1, byte[] p2);

    public abstract void onEvent(String p0);

    public abstract void onStateChanged(String p0);
}
