package com.yunke.whats4b.mydbcall;
final class MyDBCallRecordKeyMaker$MyDBCallRecordKey {
    private boolean mHasAudioRecord;
    private boolean mHasAudioTrack;
    private long mKey;

    public MyDBCallRecordKeyMaker$MyDBCallRecordKey(long p3)
    {
        this.mKey = -1;
        this.mHasAudioRecord = 0;
        this.mHasAudioTrack = 0;
        this.mKey = p3;
        return;
    }

    public long getmKey()
    {
        return this.mKey;
    }

    public boolean hasAudioRecord()
    {
        return this.mHasAudioRecord;
    }

    public boolean hasAudioTrack()
    {
        return this.mHasAudioTrack;
    }

    public void registerAudioRecord()
    {
        this.mHasAudioRecord = 1;
        return;
    }

    public void registerAudioTrack()
    {
        this.mHasAudioTrack = 1;
        return;
    }
}
