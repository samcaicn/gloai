package com.yunke.whats4b.upload;
public class OSSUploadAsyncCache {
    private static final String TAG = "OSSUploadAsyncCache";
    private android.content.Context mContext;
    private java.util.HashMap mUploadAsynDataCache;
    private Object mUploadAsynDataCacheLock;

    OSSUploadAsyncCache(android.content.Context p2)
    {
        this.mUploadAsynDataCache = new java.util.HashMap();
        this.mUploadAsynDataCacheLock = new Object();
        this.mContext = 0;
        this.mContext = p2;
        return;
    }

    public void addUploadAyncData(String p9, com.alibaba.sdk.android.oss.callback.OSSCompletedCallback p10, com.alibaba.sdk.android.oss.internal.OSSAsyncTask p11, String p12, String p13, int p14, String p15)
    {
        try {
            if (this.mUploadAsynDataCache == null) {
                this.mUploadAsynDataCache = new java.util.HashMap();
            }
        } catch (Throwable v9_1) {
            throw v9_1;
        }
        if (this.mUploadAsynDataCache.get(p9) != null) {
            com.yunke.util.YunkeLog.w(p15, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.addUploadAyncData: the data has existed with id ").append(p9).toString());
        }
        com.yunke.whats4b.upload.OSSUploadAsyncCache$OSSUploadAsyncInfo v15_1 = new com.yunke.whats4b.upload.OSSUploadAsyncCache$OSSUploadAsyncInfo;
        v15_1(p9, p10, p11, p12, p13, p14);
        this.mUploadAsynDataCache.put(p9, v15_1);
        return;
    }

    public boolean canStartUploadAsync(String p8, String p9)
    {
        try {
            StringBuilder v1_10 = this.mUploadAsynDataCache.entrySet().iterator();
            int v2 = 0;
            String v3_0 = 0;
        } catch (String v8_5) {
            throw v8_5;
        }
        while (v1_10.hasNext()) {
            boolean v4_6 = ((com.yunke.whats4b.upload.OSSUploadAsyncCache$OSSUploadAsyncInfo) ((java.util.Map$Entry) v1_10.next()).getValue());
            if (v4_6.getmStatus() == 2) {
                v3_0++;
                if (!android.text.TextUtils.isEmpty(p8)) {
                    boolean v4_7 = v4_6.getmUploadFilePath();
                    if ((!android.text.TextUtils.isEmpty(p8)) && (v4_7.equals(p8))) {
                        com.yunke.util.YunkeLog.v(p9, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.canStartUploadAsync: the uploading is running. ").append(p8).toString());
                        return 0;
                    }
                }
            }
        }
        String v8_2 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValueInt("MAX_OSS_UPLOAD_ASYN_NUM", this.mContext, 1000000);
        com.yunke.util.YunkeLog.v(p9, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.canStartUploadAsync: max_num=").append(v8_2).append(" started_num=").append(v3_0).toString());
        if (v3_0 < v8_2) {
            v2 = 1;
        }
        return v2;
    }

    public void removeUploadAyncData(String p4, String p5)
    {
        try {
            StringBuilder v1_0 = this.mUploadAsynDataCache;
        } catch (String v4_4) {
            throw v4_4;
        }
        if (v1_0 != null) {
            if (v1_0.get(p4) != null) {
                this.mUploadAsynDataCache.remove(p4);
            } else {
                com.yunke.util.YunkeLog.w(p5, new StringBuilder().append("sip call intercept OSSUploadAsyncCache.removeUploadAyncData: the data does not existed with id ").append(p4).toString());
            }
            return;
        } else {
            com.yunke.util.YunkeLog.w(p5, "sip call intercept OSSUploadAsyncCache.removeUploadAyncData: empty cache.");
            return;
        }
    }

    public void setStatus(String p3, int p4)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                com.yunke.whats4b.upload.OSSUploadAsyncCache$OSSUploadAsyncInfo v3_3 = ((com.yunke.whats4b.upload.OSSUploadAsyncCache$OSSUploadAsyncInfo) this.mUploadAsynDataCache.get(p3));
                if (v3_3 != null) {
                    v3_3.setmStatus(p4);
                }
                return;
            } else {
                return;
            }
        } catch (com.yunke.whats4b.upload.OSSUploadAsyncCache$OSSUploadAsyncInfo v3_1) {
            throw v3_1;
        }
    }
}
