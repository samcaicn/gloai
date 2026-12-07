package com.yunke.oppo.voip;
 class MiDataEncodeThread$Task {
    private short[] lRawData;
    private short[] rRawData;
    private int readSize;
    final synthetic com.yunke.oppo.voip.MiDataEncodeThread this$0;

    public MiDataEncodeThread$Task(com.yunke.oppo.voip.MiDataEncodeThread p1, short[] p2, short[] p3, int p4)
    {
        this.this$0 = p1;
        this.lRawData = ((short[]) p2.clone());
        this.rRawData = p3;
        this.readSize = p4;
        return;
    }

    public int getReadSize()
    {
        return this.readSize;
    }

    public short[] getlRawData()
    {
        return this.lRawData;
    }

    public short[] getrRawData()
    {
        return this.rRawData;
    }
}
