package com.yunke.common.net.request;
public class MyCardMessageBody implements com.yunke.common.net.request.Body {
    private String wechatAlias;
    private String wechatArea;
    private String wechatDetail;
    private String wechatLabels;
    private String wechatNickname;
    private String wechatPhone;
    private String wechatRemark;

    public MyCardMessageBody(String p1, String p2, String p3, String p4)
    {
        this.wechatAlias = p1;
        this.wechatDetail = " ";
        this.wechatNickname = p2;
        this.wechatArea = p3;
        this.wechatRemark = p4;
        this.wechatPhone = " ";
        this.wechatLabels = " ";
        return;
    }

    public String getWechatAlias()
    {
        return this.wechatAlias;
    }

    public String getWechatArea()
    {
        return this.wechatArea;
    }

    public String getWechatDetail()
    {
        return this.wechatDetail;
    }

    public String getWechatLabels()
    {
        return this.wechatLabels;
    }

    public String getWechatNickname()
    {
        return this.wechatNickname;
    }

    public String getWechatPhone()
    {
        return this.wechatPhone;
    }

    public String getWechatRemark()
    {
        return this.wechatRemark;
    }

    public void setWechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return;
    }

    public void setWechatArea(String p1)
    {
        this.wechatArea = p1;
        return;
    }

    public void setWechatDetail(String p1)
    {
        this.wechatDetail = p1;
        return;
    }

    public void setWechatLabels(String p1)
    {
        this.wechatLabels = p1;
        return;
    }

    public void setWechatNickname(String p1)
    {
        this.wechatNickname = p1;
        return;
    }

    public void setWechatPhone(String p1)
    {
        this.wechatPhone = p1;
        return;
    }

    public void setWechatRemark(String p1)
    {
        this.wechatRemark = p1;
        return;
    }
}
