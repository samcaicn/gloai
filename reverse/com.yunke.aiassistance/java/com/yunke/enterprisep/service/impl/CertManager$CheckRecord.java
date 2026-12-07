package com.yunke.enterprisep.service.impl;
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
            this.mSourceDir = com.yunke.enterprisep.service.impl.PluginEnv.getContext().getPackageManager().getApplicationInfo(p3, 0).sourceDir;
            this.mTs = this.getTs();
            this.mRet = com.yunke.enterprisep.service.impl.CertManager.checkCert(p3);
            return;
        } catch (Throwable v3_2) {
            v3_2.printStackTrace();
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
