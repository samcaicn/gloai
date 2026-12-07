package com.yunke.dispatcher.manager;
 class CertManager$CheckRecord {
    private boolean mRet;
    private String mSourceDir;
    private long mTs;

    public CertManager$CheckRecord()
    {
        this.mRet = 0;
        this.mSourceDir = 0;
        this.mTs = -1;
        return;
    }

    private boolean checkTs()
    {
        int v0_0 = this.getTs();
        if ((v0_0 == 0) || (v0_0 != this.mTs)) {
            return 0;
        } else {
            return 1;
        }
    }

    private long getTs()
    {
        if (!android.text.TextUtils.isEmpty(this.mSourceDir)) {
            return new java.io.File(this.mSourceDir).lastModified();
        } else {
            return 0;
        }
    }

    private void update(String p3)
    {
        try {
            this.mSourceDir = com.yunke.dispatcher.api.base.AppEnv.getAppContext().getPackageManager().getApplicationInfo(p3, 0).sourceDir;
            this.mTs = this.getTs();
            this.mRet = com.yunke.dispatcher.manager.CertManager.checkCert(p3);
            return;
        } catch (String v3_2) {
            String v0_3 = new StringBuilder();
            v0_3.append("CheckRecord update e: ");
            v0_3.append(v3_2);
            com.yunke.dispatcher.api.AssistLog.info("CertManager", v0_3.toString());
            return;
        }
    }

    public boolean isValid(String p2)
    {
        if (!this.checkTs()) {
            this.update(p2);
        }
        return this.mRet;
    }
}
