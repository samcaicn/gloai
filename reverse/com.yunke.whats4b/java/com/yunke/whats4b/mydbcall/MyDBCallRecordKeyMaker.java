package com.yunke.whats4b.mydbcall;
public class MyDBCallRecordKeyMaker {
    public static final int KEY_TYPE_ADUIO_RECORD = 1;
    public static final int KEY_TYPE_ADUIO_TRACK = 2;
    private com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKey mKey;
    private Object mKeyLock;

    private MyDBCallRecordKeyMaker()
    {
        this.mKey = 0;
        this.mKeyLock = new Object();
        return;
    }

    public static com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker getInstance()
    {
        com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.access$000();
        try {
            if (com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.access$100() == null) {
                com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.access$102(new com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker());
            }
        } catch (com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker v1_0) {
            throw v1_0;
        }
        return com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.access$100();
    }

    private long makeNewKey(long p5)
    {
        long v0 = System.currentTimeMillis();
        while (v0 == p5) {
            v0++;
        }
        return v0;
    }

    public long requestKey(int p6)
    {
        try {
            if (this.mKey == null) {
                this.mKey = new com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKey(System.currentTimeMillis());
            }
        } catch (com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKey v6_2) {
            throw v6_2;
        }
        if (p6 == 1) {
            if (this.mKey.hasAudioRecord()) {
                this.mKey = new com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKey(this.makeNewKey(this.mKey.getmKey()));
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("MyDBCallRecordKeyMaker.requestKey: request audio record key, but it has existed, so make new key. ").append(this.mKey.getmKey()).toString());
            }
            this.mKey.registerAudioRecord();
        } else {
            if (p6 == 2) {
                if (this.mKey.hasAudioTrack()) {
                    this.mKey = new com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKey(this.makeNewKey(this.mKey.getmKey()));
                    com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("MyDBCallRecordKeyMaker.requestKey: request audio track key, but it has existed, so make new key. ").append(this.mKey.getmKey()).toString());
                }
                this.mKey.registerAudioTrack();
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("MyDBCallRecordKeyMaker.requestKey: invalid type.").append(p6).toString());
                return -1;
            }
        }
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("MyDBCallRecordKeyMaker.requestKey: end type=").append(p6).append(" key=").append(this.mKey.getmKey()).toString());
        return this.mKey.getmKey();
    }
}
