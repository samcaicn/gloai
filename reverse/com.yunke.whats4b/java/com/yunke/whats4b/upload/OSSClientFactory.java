package com.yunke.whats4b.upload;
 class OSSClientFactory {
    private static final String TAG = "OSSClientFactory";

    private OSSClientFactory()
    {
        return;
    }

    synthetic OSSClientFactory(com.yunke.whats4b.upload.OSSClientFactory$1 p1)
    {
        return;
    }

    public static com.yunke.whats4b.upload.OSSClientFactory getInstance()
    {
        return com.yunke.whats4b.upload.OSSClientFactory$OSSClientFactoryInstance.access$000();
    }

    private void logV(String p2, String p3, int p4)
    {
        if (p4 == 1) {
            com.yunke.util.YunkeLog.v("MyDBCall", p3);
        } else {
            com.yunke.util.YunkeLog.v(p2, p3);
        }
        return;
    }

    public com.alibaba.sdk.android.oss.OSSClient buildOSSClient(android.content.Context p6, boolean p7, String p8)
    {
        String v7_2 = com.yunke.whats4b.net.OSSInfoCenter.getInstance(p6).getOSSAccessKey(p7, p8);
        if (v7_2 != null) {
            String v1_7 = v7_2.getString("accessKeyId");
            String v2_0 = v7_2.getString("accessKeySecret");
            String v7_1 = v7_2.getString("token");
            com.yunke.util.YunkeLog.v(p8, new StringBuilder().append("sip call intercept OSSClientFactory.buildOSSClient: accessKeyId=").append(v1_7).append(" secretKeyId=").append(v2_0).append(" securityToken=").append(v7_1).toString());
            if ((!android.text.TextUtils.isEmpty(v1_7)) && ((!android.text.TextUtils.isEmpty(v2_0)) && (!android.text.TextUtils.isEmpty(v7_1)))) {
                com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider v0_3 = new com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider(v1_7, v2_0, v7_1);
                String v7_4 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("OSS_CLIENT_ENDPOINT", p6, "http://oss-cn-beijing.aliyuncs.com");
                com.yunke.util.YunkeLog.v(p8, new StringBuilder().append("sip call intercept OSSClientFactory.buildOSSClient: endpoint=").append(v7_4).toString());
                return new com.alibaba.sdk.android.oss.OSSClient(p6, v7_4, v0_3);
            } else {
                com.yunke.util.YunkeLog.e(p8, "sip call intercept OSSClientFactory.buildOSSClient: not all the access key info is valid. ");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p8, "sip call intercept OSSClientFactory.buildOSSClient: cannot get oss key. ");
            return 0;
        }
    }
}
