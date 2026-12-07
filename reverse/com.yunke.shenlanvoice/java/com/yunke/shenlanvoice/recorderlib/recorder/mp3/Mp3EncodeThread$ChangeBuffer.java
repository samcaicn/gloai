package com.yunke.shenlanvoice.recorderlib.recorder.mp3;
public class Mp3EncodeThread$ChangeBuffer {
    private short[] rawData;
    private int readSize;

    public Mp3EncodeThread$ChangeBuffer(short[] p1, int p2)
    {
        this.rawData = ((short[]) p1.clone());
        this.readSize = p2;
        return;
    }

    short[] getData()
    {
        return this.rawData;
    }

    int getReadSize()
    {
        return this.readSize;
    }
}
