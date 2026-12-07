package com.yunke.whats4b.upload;
 class OSSUploadFileCache {
    private java.util.HashMap mCache;
    private Object mCacheLock;

    OSSUploadFileCache()
    {
        this.mCache = new java.util.HashMap();
        this.mCacheLock = new Object();
        return;
    }

    void addOSSUploadFile(long p4, Object p6, String p7, String p8)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p7)) {
                if (p6 != null) {
                    if (this.mCache.get(Long.valueOf(p4)) != null) {
                        com.yunke.util.YunkeLog.w(p8, new StringBuilder().append("sip call intercept OSSUploadFileCache.addOSSUploadFile: the file data has existed with key ").append(p4).toString());
                    }
                    this.mCache.put(Long.valueOf(p4), new com.yunke.whats4b.upload.OSSUploadFileCache$OSSUploadFileElement(p7, p6));
                    return;
                } else {
                    com.yunke.util.YunkeLog.e(p8, "sip call intercept OSSUploadFileCache.addOSSUploadFile: invalid file data.");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e(p8, "sip call intercept OSSUploadFileCache.addOSSUploadFile: invalid type");
                return;
            }
        } catch (Long v4_4) {
            throw v4_4;
        }
    }

    Object getOSSUploadFileData(long p4, String p6)
    {
        try {
            StringBuilder v1_3 = ((com.yunke.whats4b.upload.OSSUploadFileCache$OSSUploadFileElement) this.mCache.get(Long.valueOf(p4)));
        } catch (int v4_5) {
            throw v4_5;
        }
        if (v1_3 == null) {
            com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept OSSUploadFileCache.getOSSUploadFileData: the file data has not existed with key ").append(p4).toString());
            return 0;
        } else {
            return v1_3.getmFile();
        }
    }

    String getOSSUploadFileType(long p4, String p6)
    {
        try {
            StringBuilder v1_3 = ((com.yunke.whats4b.upload.OSSUploadFileCache$OSSUploadFileElement) this.mCache.get(Long.valueOf(p4)));
        } catch (int v4_5) {
            throw v4_5;
        }
        if (v1_3 == null) {
            com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("sip call intercept OSSUploadFileCache.getOSSUploadFileType: the file type has not existed with key ").append(p4).toString());
            return 0;
        } else {
            return v1_3.getmType();
        }
    }

    void removeOSSUploadFile(long p3)
    {
        try {
            this.mCache.remove(Long.valueOf(p3));
            return;
        } catch (Throwable v3_2) {
            throw v3_2;
        }
    }
}
