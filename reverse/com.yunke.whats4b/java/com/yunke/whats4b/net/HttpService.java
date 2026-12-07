package com.yunke.whats4b.net;
public interface HttpService {

    public abstract retrofit2.Call verifyFileMd5(String p0, String p1, String p2);

    public abstract retrofit2.Call verifyFileMd5(String[] p0, String p1, String[] p2);

    public abstract retrofit2.Call verifyFileTypeMd5(java.util.List p0);

    public abstract retrofit2.Call verifySnsFileMd5(String p0, String p1, String p2, String p3);

    public abstract retrofit2.Call verifyYuyinRecordFileMd5(String p0, String p1);
}
