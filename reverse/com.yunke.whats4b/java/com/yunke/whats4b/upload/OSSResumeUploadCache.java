package com.yunke.whats4b.upload;
 class OSSResumeUploadCache {
    private android.content.Context mContext;
    private java.util.HashMap mResumeUploadDataCache;
    private Object mResumeUploadDataCacheLock;

    OSSResumeUploadCache(android.content.Context p2)
    {
        this.mResumeUploadDataCache = new java.util.HashMap();
        this.mResumeUploadDataCacheLock = new Object();
        this.mContext = 0;
        this.mContext = p2;
        return;
    }

    public void addOSSResumeUploadData(String p14, com.alibaba.sdk.android.oss.callback.OSSCompletedCallback p15, com.alibaba.sdk.android.oss.internal.OSSAsyncTask p16, String p17, String p18, String p19, int p20, String p21)
    {
        try {
            if (this.mResumeUploadDataCache == null) {
                this.mResumeUploadDataCache = new java.util.HashMap();
            }
        } catch (String v0_10) {
            throw v0_10;
        }
        if (this.mResumeUploadDataCache.get(p14) != null) {
            com.yunke.util.YunkeLog.w(p21, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.addOSSResumeUploadData: the data has existed with id ").append(p14).toString());
        }
        com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo v12 = new com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo;
        v12(p14, p15, p16, p17, p18, p19, p20);
        this.mResumeUploadDataCache.put(p14, v12);
        com.yunke.util.YunkeLog.v(p21, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.addOSSResumeUploadData: add resume upload data with id=").append(p14).append(" recordDir=").append(p17).append(" uploadFilePath=").append(p18).append(" objectName=").append(p19).append(" status=").append(p20).toString());
        return;
    }

    public boolean canStartResumeUpload(String p13, String p14)
    {
        try {
            String v13_6 = com.yunke.whats4b.util.FileUtil.pareOrgFileNameFromReuploadFileName(p13, "resumeupload");
            StringBuilder v1_13 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueLong("RESUME_UPLOAD_TIME_OUT", this.mContext, 3600000);
            int v3_0 = new StringBuffer();
            v3_0.append("sip call intercept OSSUploadAsyncCache.getOSSResumeUploadRecordPath: all resume upload -> ");
            java.util.Iterator v4_3 = this.mResumeUploadDataCache.entrySet().iterator();
            int v5 = 0;
            int v6 = 0;
        } catch (String v13_3) {
            throw v13_3;
        }
        while (v4_3.hasNext()) {
            String v7_11 = ((com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo) ((java.util.Map$Entry) v4_3.next()).getValue());
            if (v7_11.getmStatus() == 2) {
                String v8_2 = v7_11.getmUploadFilePath();
                v3_0.append(new StringBuilder().append(v8_2).append(" ").toString());
                if ((android.text.TextUtils.isEmpty(v13_6)) || ((android.text.TextUtils.isEmpty(v8_2)) || (!v13_6.equals(v8_2)))) {
                    v6++;
                } else {
                    String v8_5 = (System.currentTimeMillis() - v7_11.getmCreateTime());
                    if (v8_5 <= v1_13) {
                        com.yunke.util.YunkeLog.e(p14, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.getOSSResumeUploadRecordPath: the resume upload is running. ").append(v13_6).toString());
                        return 0;
                    } else {
                        com.yunke.util.YunkeLog.v(p14, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.getOSSResumeUploadRecordPath: the resume upload is time out. elapse=").append(v8_5).append(" ").append(v13_6).toString());
                        v4_3.remove();
                    }
                }
            }
        }
        int v3_4;
        com.yunke.util.YunkeLog.v(p14, v3_0.toString());
        String v13_7 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueInt("MAX_OSS_RESUME_UPLOAD_NUM", this.mContext, 1);
        StringBuilder vtmp16 = new StringBuilder().append("sip call intercept OSSUploadAsyncCache.getOSSResumeUploadRecordPath: started num=").append(v6).append(" max started=").append(v13_7).append(" can do resume ");
        if (v6 >= v13_7) {
            v3_4 = 0;
        } else {
            v3_4 = 1;
        }
        com.yunke.util.YunkeLog.v(p14, vtmp16.append(v3_4).toString());
        if (v6 < v13_7) {
            v5 = 1;
        }
        return v5;
    }

    public String[] getOSSResumeUploadRecordPath(String p8, boolean p9, String p10)
    {
        try {
            String v1_0 = this.mResumeUploadDataCache;
        } catch (String v8_8) {
            throw v8_8;
        }
        if (v1_0 != null) {
            if (v1_0.size() != 0) {
                String v1_5 = com.yunke.whats4b.util.FileUtil.pareOrgFileNameFromReuploadFileName(p8, "resumeupload");
                if (!android.text.TextUtils.isEmpty(v1_5)) {
                    java.util.Iterator v3_3 = this.mResumeUploadDataCache.entrySet().iterator();
                    while (v3_3.hasNext()) {
                        com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo v4_4 = ((com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo) ((java.util.Map$Entry) v3_3.next()).getValue());
                        String v5_0 = v4_4.getmUploadFilePath();
                        if (!android.text.TextUtils.isEmpty(v5_0)) {
                            if (v5_0.equals(v1_5)) {
                                String v1_1 = v4_4.getmRecordDir();
                                com.yunke.util.YunkeLog.v(p10, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.getOSSResumeUploadRecordPath: found upload file path ").append(p8).append(" record path=").append(v1_1).toString());
                                if (p9 != null) {
                                    v3_3.remove();
                                }
                                String v8_5 = v4_4.getmObjectName();
                                String[] v9_2 = new String[2];
                                v9_2[0] = v1_1;
                                v9_2[1] = v8_5;
                                return v9_2;
                            }
                        } else {
                        }
                    }
                    return 0;
                } else {
                    com.yunke.util.YunkeLog.e(p10, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.getOSSResumeUploadRecordPath: cannot get org file name with resume upload file ").append(p8).toString());
                    return 0;
                }
            } else {
            }
        }
        return 0;
    }

    public void removeOSSResumeUploadData(String p5, String p6)
    {
        try {
            StringBuilder v1_0 = this.mResumeUploadDataCache;
        } catch (String v5_5) {
            throw v5_5;
        }
        if (v1_0 != null) {
            if (v1_0.get(p5) != null) {
                StringBuilder v1_1 = ((com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo) this.mResumeUploadDataCache.remove(p5)).getmRecordDir();
                com.yunke.whats4b.util.FileUtil.deleteFile(v1_1, p6);
                com.yunke.util.YunkeLog.w(p6, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.removeOSSResumeUploadData: delete the record dir ").append(v1_1).append(" with id ").append(p5).toString());
            } else {
                com.yunke.util.YunkeLog.w(p6, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.removeOSSResumeUploadData: the data does not existed with id ").append(p5).toString());
            }
            return;
        } else {
            return;
        }
    }

    public void setResumeUploadStatus(String p3, int p4)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo v3_3 = ((com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo) this.mResumeUploadDataCache.get(p3));
                if (v3_3 != null) {
                    v3_3.setmStatus(p4);
                }
                return;
            } else {
                return;
            }
        } catch (com.yunke.whats4b.upload.OSSResumeUploadCache$OSSResumeUploadInfo v3_1) {
            throw v3_1;
        }
    }
}
