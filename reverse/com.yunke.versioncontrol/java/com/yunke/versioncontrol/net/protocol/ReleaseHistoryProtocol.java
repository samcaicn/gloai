package com.yunke.versioncontrol.net.protocol;
public class ReleaseHistoryProtocol extends com.yunke.versioncontrol.net.protocol.BaseProtocol {
    private String packageName;

    public ReleaseHistoryProtocol(String p1)
    {
        this.packageName = p1;
        return;
    }

    public java.util.Map getParams()
    {
        return com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(com.yunke.versioncontrol.utils.UIUtils.getContext());
    }

    public int getPostID()
    {
        return 400;
    }

    public String getUrl()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.yunke.versioncontrol.utils.Constants.GET_RELEASE_HISTORY);
        v0_1.append("?pkg=");
        v0_1.append(this.packageName);
        return v0_1.toString();
    }

    public bridge synthetic Object parseJson(String p1)
    {
        return this.parseJson(p1);
    }

    public java.util.ArrayList parseJson(String p1)
    {
        return com.yunke.versioncontrol.utils.StringUtils.parseReleaseHistoryJson(p1);
    }
}
