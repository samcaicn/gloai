package com.yunke.oppo.voip;
public class DataBean {
    private byte[] mBytes;
    private int mReadSize;

    public DataBean(byte[] p1, int p2)
    {
        this.mBytes = p1;
        this.mReadSize = p2;
        return;
    }

    public byte[] getBytes()
    {
        return this.mBytes;
    }

    public int getReadSize()
    {
        return this.mReadSize;
    }

    public void setBytes(byte[] p1)
    {
        this.mBytes = p1;
        return;
    }

    public void setReadSize(int p1)
    {
        this.mReadSize = p1;
        return;
    }
}
