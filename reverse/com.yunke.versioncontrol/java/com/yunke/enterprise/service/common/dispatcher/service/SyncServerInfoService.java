package com.yunke.enterprise.service.common.dispatcher.service;
public abstract class SyncServerInfoService implements com.yunke.enterprise.service.common.dispatcher.Dispatcher {
    private com.yunke.enterprise.service.common.dispatcher.service.SyncServerInfoService$SyncServerInfoCallBack mSyncServerInfoCallBack;

    public SyncServerInfoService()
    {
        return;
    }

    public String getChannelCode()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getChannelCode();
        } else {
            return "";
        }
    }

    public String getCompanyCode()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getCompanyCode();
        } else {
            return "";
        }
    }

    public String getDomain()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getDomain();
        } else {
            return "";
        }
    }

    public String getImei()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getImei();
        } else {
            return "";
        }
    }

    public String getPhoneConfig()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getPhoneConfig();
        } else {
            return "";
        }
    }

    public String getToken()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getToken();
        } else {
            return "";
        }
    }

    public String getUserId()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getUserId();
        } else {
            return "";
        }
    }

    public String getUserName()
    {
        String v0_0 = this.mSyncServerInfoCallBack;
        if (v0_0 != null) {
            return v0_0.getUserName();
        } else {
            return "";
        }
    }

    public void onPhoneConfigChange(String p1)
    {
        return;
    }

    public void onProductOpenConfigChange(String p1)
    {
        return;
    }

    public void setSyncServerInfoCallBack(com.yunke.enterprise.service.common.dispatcher.service.SyncServerInfoService$SyncServerInfoCallBack p1)
    {
        this.mSyncServerInfoCallBack = p1;
        return;
    }
}
