package com.yunke.repository.db.dao;
public interface CrashLogUploadDao {

    public abstract int accumulateErrorPrecise(String p0, int p1);

    public abstract java.util.List findPendingOrFailedWithLocalFiles();

    public abstract com.yunke.repository.db.table.CrashLogUploadModel getAllByDayKey(String p0);

    public abstract com.yunke.repository.db.table.CrashLogUploadModel getByDayKey(String p0);

    public abstract long insertIfAbsent(com.yunke.repository.db.table.CrashLogUploadModel p0);

    public abstract int markStartUpload(String p0);

    public abstract int markUploadFailure(String p0);

    public abstract int markUploadSuccessIfExists(String p0, int p1);

    public abstract int tryMarkStartUpload(String p0);

    public abstract int updateAppInfo(String p0, Integer p1, String p2, String p3);

    public abstract int upsertByDayKey(String p0, int p1);

    public abstract int upsertByDayKeyPrecise(String p0, int p1);
}
