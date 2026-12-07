package com.yunke.module_db.dao;
public interface CallRecordDao {

    public abstract long insert(com.yunke.module_db.bean.CallRecordDbBean p0);

    public abstract com.yunke.module_db.bean.CallRecordDbBean query(long p0);

    public abstract com.yunke.module_db.bean.CallRecordDbBean query(String p0, String p1);

    public abstract java.util.List query(String p0);

    public abstract java.util.List queryByDialFamily(String p0, String p1, String p2, String p3, int p4, String p5, int p6);

    public abstract com.yunke.module_db.bean.CallRecordDbBean queryByPhoneCallId(String p0);

    public abstract java.util.List queryByPhoneCallIds(java.util.List p0);

    public abstract java.util.List queryCallActionId(String p0);

    public abstract java.util.List queryFailedReports(int p0, long p1);

    public abstract java.util.List queryFromPhone(String p0);

    public abstract java.util.List queryFromPhone(String p0, int p1);

    public abstract java.util.List queryFromPhone(String p0, int p1, String p2);

    public abstract java.util.List queryFromPhone(String p0, String p1);

    public abstract java.util.List queryFromTask(String p0);

    public abstract java.util.List queryFromTask(String p0, int p1);

    public abstract java.util.List queryFromUpload(int p0, int p1);

    public abstract com.yunke.module_db.bean.CallRecordDbBean queryIntention(String p0);

    public abstract int updateIntention(long p0, String p1);

    public abstract int updateIntention(long p0, String p1, String p2);

    public abstract int updatePath(long p0, String p1);

    public abstract int updateReceivedStatus(long p0, int p1);

    public abstract int updateSubmitStatus(long p0, int p1);

    public abstract int updateUploadStatus(long p0, int p1);

    public abstract long upsert(com.yunke.module_db.bean.CallRecordDbBean p0);
}
