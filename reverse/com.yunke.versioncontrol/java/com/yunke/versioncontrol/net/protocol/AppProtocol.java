package com.yunke.versioncontrol.net.protocol;
public class AppProtocol extends com.yunke.versioncontrol.net.protocol.BaseProtocol {

    public AppProtocol()
    {
        return;
    }

    public java.util.Map getParams()
    {
        return com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(com.yunke.versioncontrol.utils.UIUtils.getContext());
    }

    public int getPostID()
    {
        return 100;
    }

    public String getUrl()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v0_1.append(com.yunke.versioncontrol.utils.Constants.GET_ALL_APP_URL_MANAL);
        return v0_1.toString();
    }

    public bridge synthetic Object parseJson(String p1)
    {
        return this.parseJson(p1);
    }

    public java.util.ArrayList parseJson(String p1)
    {
        return com.yunke.versioncontrol.utils.StringUtils.parseJson(p1);
    }
}
