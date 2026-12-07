package com.yunke.whats4b.mydbcall;
final class MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder {
    private static com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker mInstance;
    private static Object mInstanceLock;

    static MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder()
    {
        com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.mInstanceLock = new Object();
        return;
    }

    private MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder()
    {
        return;
    }

    static synthetic Object access$000()
    {
        return com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.mInstanceLock;
    }

    static synthetic com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker access$100()
    {
        return com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.mInstance;
    }

    static synthetic com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker access$102(com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker p0)
    {
        com.yunke.whats4b.mydbcall.MyDBCallRecordKeyMaker$MyDBCallRecordKeyMakerHolder.mInstance = p0;
        return p0;
    }
}
