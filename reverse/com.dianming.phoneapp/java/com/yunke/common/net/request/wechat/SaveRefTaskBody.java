package com.yunke.common.net.request.wechat;
public class SaveRefTaskBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private String companyCode;
    private java.util.List tasks;
    private String userId;
    private String wxAlias;

    public SaveRefTaskBody()
    {
        return;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public java.util.List getTasks()
    {
        return this.tasks;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getWxAlias()
    {
        return this.wxAlias;
    }

    public com.yunke.common.net.request.wechat.SaveRefTaskBody setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }

    public com.yunke.common.net.request.wechat.SaveRefTaskBody setTasks(java.util.List p1)
    {
        this.tasks = p1;
        return this;
    }

    public com.yunke.common.net.request.wechat.SaveRefTaskBody setUserId(String p1)
    {
        this.userId = p1;
        return this;
    }

    public com.yunke.common.net.request.wechat.SaveRefTaskBody setWxAlias(String p1)
    {
        this.wxAlias = p1;
        return this;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("SaveRefTaskBody{companyCode=\'");
        v0_1.append(this.companyCode);
        v0_1.append(39);
        v0_1.append(", userId=\'");
        v0_1.append(this.userId);
        v0_1.append(39);
        v0_1.append(", wxAlias=\'");
        v0_1.append(this.wxAlias);
        v0_1.append(39);
        v0_1.append(", tasks=");
        v0_1.append(this.tasks);
        v0_1.append(125);
        return v0_1.toString();
    }
}
