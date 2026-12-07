package com.yunke.whats4b.net;
public class OSSInfoCenter {
    private Object mAccessKeyLock;
    private android.content.Context mContext;
    private Object mRequestOSSKeyLock;
    private int mRequestOSSKeyLockWaitCount;

    private OSSInfoCenter()
    {
        this.mContext = 0;
        this.mAccessKeyLock = new Object();
        this.mRequestOSSKeyLock = new Object();
        this.mRequestOSSKeyLockWaitCount = 0;
        return;
    }

    synthetic OSSInfoCenter(com.yunke.whats4b.net.OSSInfoCenter$1 p1)
    {
        return;
    }

    static synthetic void access$100(com.yunke.whats4b.net.OSSInfoCenter p0, android.os.Bundle p1, String p2)
    {
        p0.saveSPAccessKey(p1, p2);
        return;
    }

    static synthetic void access$200(com.yunke.whats4b.net.OSSInfoCenter p0, String p1, String p2)
    {
        p0.saveSPAccessStatus(p1, p2);
        return;
    }

    static synthetic Object access$300(com.yunke.whats4b.net.OSSInfoCenter p0)
    {
        return p0.mRequestOSSKeyLock;
    }

    static synthetic boolean access$400(com.yunke.whats4b.net.OSSInfoCenter p0)
    {
        return p0.hasRequestOSSKeyWait();
    }

    static synthetic void access$500(com.yunke.whats4b.net.OSSInfoCenter p0)
    {
        p0.decreaseRequestOSSKeyWaitCount();
        return;
    }

    private void addRequestOSSKeyWaitCount()
    {
        this.mRequestOSSKeyLockWaitCount = (this.mRequestOSSKeyLockWaitCount + 1);
        return;
    }

    private void decreaseRequestOSSKeyWaitCount()
    {
        this.mRequestOSSKeyLockWaitCount = (this.mRequestOSSKeyLockWaitCount - 1);
        return;
    }

    public static com.yunke.whats4b.net.OSSInfoCenter getInstance(android.content.Context p1)
    {
        if (p1 != null) {
            com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterFactory.access$000().setContext(p1);
        }
        return com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterFactory.access$000();
    }

    private android.os.Bundle getSPOSSAccessKey(String p10)
    {
        try {
            String v1_0 = this.mContext;
        } catch (android.os.Bundle v10_1) {
            throw v10_1;
        }
        if (v1_0 != null) {
            String v1_13 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(v1_0, 0, "oss_access_info", "oss_access_info_status");
            if (com.yunke.whats4b.other.MyDBTypeConsts.isValidSPOSSAccessKeyInfoStatus(v1_13)) {
                if (!v1_13.equals("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED")) {
                    if (!v1_13.equals("SP_OSS_ACCESS_INFO_STATUS_PREPARING")) {
                        String v3_6 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.mContext, 0, "oss_access_info", "oss_access_info_access_key");
                        if (!android.text.TextUtils.isEmpty(v3_6)) {
                            String v4_3 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.mContext, 0, "oss_access_info", "oss_access_info_secret_key");
                            if (!android.text.TextUtils.isEmpty(v4_3)) {
                                String v5_0 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.mContext, 0, "oss_access_info", "oss_access_info_security_token");
                                if (!android.text.TextUtils.isEmpty(v5_0)) {
                                    com.yunke.util.YunkeLog.v(p10, new StringBuilder().append("OSSInfoCenter.getSPOSSAccessKey: accessKeyStatus=").append(v1_13).append(" accessKeyId=").append(v3_6).append(" secretKeyId=").append(v4_3).append(" securityToken=").append(v5_0).toString());
                                    android.os.Bundle v10_3 = new android.os.Bundle();
                                    v10_3.putString("accessKeyId", v3_6);
                                    v10_3.putString("accessKeySecret", v4_3);
                                    v10_3.putString("token", v5_0);
                                    return v10_3;
                                } else {
                                    com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: invalid security token id.");
                                    return 0;
                                }
                            } else {
                                com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: invalid secret key id.");
                                return 0;
                            }
                        } else {
                            com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: invalid access key id.");
                            return 0;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: access key is preparing.");
                        return 0;
                    }
                } else {
                    com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: access key is not prepared.");
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: access key is not inited.");
                this.saveSPAccessStatus("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED", p10);
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e(p10, "OSSInfoCenter.getSPOSSAccessKey: invalid context.");
            return 0;
        }
    }

    private boolean hasRequestOSSKeyWait()
    {
        int v0_1;
        if (this.mRequestOSSKeyLockWaitCount <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    private void requestOSSAccessKey(String p6)
    {
        this.saveSPAccessStatus("SP_OSS_ACCESS_INFO_STATUS_PREPARING", p6);
        long v0_1 = System.currentTimeMillis();
        com.yunke.util.YunkeLog.v(p6, new StringBuilder().append("OSSInfoCenter.requestOSSAccessKey: id=").append(v0_1).toString());
        com.yunke.whats4b.NetRequest.getNetRequest().requestOSSAccessKey(v0_1, this.mContext, new com.yunke.whats4b.net.OSSInfoCenter$1(this, p6));
        return;
    }

    private android.os.Bundle requestOSSAccessKeyWait(String p4)
    {
        try {
            com.yunke.util.YunkeLog.v(p4, "OSSInfoCenter.requestOSSAccessKeyWait: ");
            this.requestOSSAccessKey(p4);
            this.addRequestOSSKeyWaitCount();
            try {
                this.mRequestOSSKeyLock.wait();
            } catch (Exception v1_2) {
                com.yunke.util.YunkeLog.e(p4, "OSSInfoCenter.getOSSAccessKeyWait: wait caught exception -> ", v1_2);
            }
            return this.getSPOSSAccessKey(p4);
        } catch (android.os.Bundle v4_2) {
            throw v4_2;
        }
    }

    private void saveSPAccessKey(android.os.Bundle p7, String p8)
    {
        try {
            if (p7 != null) {
                String v1_1 = p7.getString("accessKeyId");
                String v2_2 = p7.getString("accessKeySecret");
                String v7_1 = p7.getString("token");
                com.yunke.util.YunkeLog.v(p8, new StringBuilder().append("OSSInfoCenter.saveSPAccessKey: accessKeyId=").append(v1_1).append(" secretKeyId=").append(v2_2).append(" securityToken=").append(v7_1).toString());
                if ((!android.text.TextUtils.isEmpty(v1_1)) && (!android.text.TextUtils.isEmpty(v2_2))) {
                    if (!android.text.TextUtils.isEmpty(v7_1)) {
                        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(this.mContext, 0, "oss_access_info", "oss_access_info_access_key", v1_1);
                        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(this.mContext, 0, "oss_access_info", "oss_access_info_secret_key", v2_2);
                        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(this.mContext, 0, "oss_access_info", "oss_access_info_security_token", v7_1);
                        return;
                    } else {
                    }
                }
                com.yunke.util.YunkeLog.e(p8, "OSSInfoCenter.saveSPAccessKey: not all access key info is valid. ");
                return;
            } else {
                com.yunke.util.YunkeLog.e(p8, "OSSInfoCenter.saveSPAccessKey: invalid bundle. ");
                return;
            }
        } catch (String v7_4) {
            throw v7_4;
        }
    }

    private void saveSPAccessStatus(String p5, String p6)
    {
        try {
            if (!com.yunke.whats4b.other.MyDBTypeConsts.isValidSPOSSAccessKeyInfoStatus(p5)) {
                com.yunke.util.YunkeLog.e(p6, new StringBuilder().append("OSSInfoCenter.saveSPAccessStatus: invalid access key status. ").append(p5).toString());
            } else {
                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(this.mContext, 0, "oss_access_info", "oss_access_info_status", p5);
            }
        } catch (String v5_3) {
            throw v5_3;
        }
        return;
    }

    private void setContext(android.content.Context p1)
    {
        this.mContext = p1;
        return;
    }

    public android.os.Bundle getOSSAccessKey(boolean p3, String p4)
    {
        android.os.Bundle v3_1;
        com.yunke.util.YunkeLog.v(p4, new StringBuilder().append("OSSInfoCenter.getOSSAccessKey: isForceRequest=").append(p3).toString());
        if (p3 == null) {
            v3_1 = this.getSPOSSAccessKey(p4);
        } else {
            v3_1 = 0;
        }
        if (v3_1 == null) {
            v3_1 = this.requestOSSAccessKeyWait(p4);
        }
        return v3_1;
    }

    public void informIneffectiveOSSAccessKey(String p5)
    {
        String v0_4 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.mContext, 0, "oss_access_info", "oss_access_info_status");
        if (com.yunke.whats4b.other.MyDBTypeConsts.isValidSPOSSAccessKeyInfoStatus(v0_4)) {
            if (!v0_4.equals("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED")) {
                com.yunke.util.YunkeLog.e(p5, "OSSInfoCenter.getSPOSSAccessKey: access key is prepared.");
                this.saveSPAccessStatus("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED", p5);
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e(p5, "OSSInfoCenter.informIneffectiveOSSAccessKey: access key is not inited.");
            this.saveSPAccessStatus("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED", p5);
            return;
        }
    }

    public boolean isOSSAccessKeyEffective(String p5)
    {
        String v0_3 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.mContext, 0, "oss_access_info", "oss_access_info_status");
        if (com.yunke.whats4b.other.MyDBTypeConsts.isValidSPOSSAccessKeyInfoStatus(v0_3)) {
            return v0_3.equals("SP_OSS_ACCESS_INFO_STATUS_PREPARED");
        } else {
            com.yunke.util.YunkeLog.e(p5, "OSSInfoCenter.informIneffectiveOSSAccessKey: access key is not inited.");
            this.saveSPAccessStatus("SP_OSS_ACCESS_INFO_STATUS_UNPREPARED", p5);
            return 0;
        }
    }
}
