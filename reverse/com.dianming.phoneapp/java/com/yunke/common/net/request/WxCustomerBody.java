package com.yunke.common.net.request;
public class WxCustomerBody implements com.yunke.common.net.request.Body, x2.b, java.io.Serializable {
    private String customerWechatAlias;
    private String customerWechatArea;
    private String customerWechatDetail;
    private String customerWechatLabels;
    private String customerWechatNickname;
    private String customerWechatPhone;
    private String customerWechatRemark;
    private String id;
    private String wechatAlias;

    public WxCustomerBody()
    {
        return;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatArea(String p1)
    {
        this.customerWechatArea = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatDetail(String p1)
    {
        this.customerWechatDetail = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatLabels(String p1)
    {
        this.customerWechatLabels = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatNickname(String p1)
    {
        this.customerWechatNickname = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatPhone(String p1)
    {
        this.customerWechatPhone = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerBody customerWechatRemark(String p1)
    {
        this.customerWechatRemark = p1;
        return this;
    }

    public String getCustomerWechatAlias()
    {
        return this.customerWechatAlias;
    }

    public String getCustomerWechatArea()
    {
        return this.customerWechatArea;
    }

    public String getCustomerWechatDetail()
    {
        return this.customerWechatDetail;
    }

    public String getCustomerWechatLabels()
    {
        return this.customerWechatLabels;
    }

    public String getCustomerWechatNickname()
    {
        return this.customerWechatNickname;
    }

    public String getCustomerWechatPhone()
    {
        return this.customerWechatPhone;
    }

    public String getCustomerWechatRemark()
    {
        return this.customerWechatRemark;
    }

    public String getId()
    {
        return this.id;
    }

    public String getWechatAlias()
    {
        return this.wechatAlias;
    }

    public void setCustomerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return;
    }

    public void setCustomerWechatArea(String p1)
    {
        this.customerWechatArea = p1;
        return;
    }

    public void setCustomerWechatDetail(String p1)
    {
        this.customerWechatDetail = p1;
        return;
    }

    public void setCustomerWechatLabels(String p1)
    {
        this.customerWechatLabels = p1;
        return;
    }

    public void setCustomerWechatNickname(String p1)
    {
        this.customerWechatNickname = p1;
        return;
    }

    public void setCustomerWechatPhone(String p1)
    {
        this.customerWechatPhone = p1;
        return;
    }

    public void setCustomerWechatRemark(String p1)
    {
        this.customerWechatRemark = p1;
        return;
    }

    public com.yunke.common.net.request.WxCustomerBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public void setWechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WxCustomerBody{wechatAlias=\'");
        v0_1.append(this.wechatAlias);
        v0_1.append(39);
        v0_1.append(", customerWechatAlias=\'");
        v0_1.append(this.customerWechatAlias);
        v0_1.append(39);
        v0_1.append(", customerWechatDetail=\'");
        v0_1.append(this.customerWechatDetail);
        v0_1.append(39);
        v0_1.append(", customerWechatNickname=\'");
        v0_1.append(this.customerWechatNickname);
        v0_1.append(39);
        v0_1.append(", customerWechatArea=\'");
        v0_1.append(this.customerWechatArea);
        v0_1.append(39);
        v0_1.append(", customerWechatRemark=\'");
        v0_1.append(this.customerWechatRemark);
        v0_1.append(39);
        v0_1.append(", customerWechatPhone=\'");
        v0_1.append(this.customerWechatPhone);
        v0_1.append(39);
        v0_1.append(", customerWechatLabels=\'");
        v0_1.append(this.customerWechatLabels);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }

    public com.yunke.common.net.request.WxCustomerBody wechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return this;
    }
}
