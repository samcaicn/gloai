package com.yunke.versioncontrol.net.protocol;
public class CenterAppProtocol extends com.yunke.versioncontrol.net.protocol.BaseProtocol {

    public CenterAppProtocol()
    {
        return;
    }

    public java.util.Map getParams()
    {
        return com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(com.yunke.versioncontrol.utils.UIUtils.getContext());
    }

    public int getPostID()
    {
        return 300;
    }

    public String getUrl()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v0_1.append(com.yunke.versioncontrol.utils.Constants.GET_CENTER_APP_URL);
        String v0_2 = v0_1.toString();
        String v1_0 = new StringBuilder();
        v1_0.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v1_0.append(com.yunke.versioncontrol.utils.Constants.getUploadAppUrlInterface());
        com.yunke.versioncontrol.utils.Constants.GET_UPLOAD_APP_ALL_URL = v1_0.toString();
        String v1_3 = new StringBuilder();
        v1_3.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v1_3.append(com.yunke.versioncontrol.utils.Constants.getIncreaseAppUrlInterface());
        com.yunke.versioncontrol.utils.Constants.GET_INCREASE_APP_URL = v1_3.toString();
        return v0_2;
    }

    public bridge synthetic Object parseJson(String p1)
    {
        return this.parseJson(p1);
    }

    public java.util.ArrayList parseJson(String p1)
    {
        return com.yunke.versioncontrol.utils.StringUtils.parseCenterAppJson(p1);
    }
}
