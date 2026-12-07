package com.yunke.common.net.entity;
public class RecoverFriendListEntity implements x2.b {
    private String companyCode;
    private String customerId;
    private String customerWechatAlias;
    private String customerWechatNickname;
    private String customerWechatRemark;
    private boolean select;

    public RecoverFriendListEntity()
    {
        return;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getCustomerId()
    {
        return this.customerId;
    }

    public String getCustomerWechatAlias()
    {
        return this.customerWechatAlias;
    }

    public String getCustomerWechatNickname()
    {
        return this.customerWechatNickname;
    }

    public String getCustomerWechatRemark()
    {
        return this.customerWechatRemark;
    }

    public boolean isSelect()
    {
        return this.select;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setCustomerId(String p1)
    {
        this.customerId = p1;
        return;
    }

    public void setCustomerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return;
    }

    public void setCustomerWechatNickname(String p1)
    {
        this.customerWechatNickname = p1;
        return;
    }

    public void setCustomerWechatRemark(String p1)
    {
        this.customerWechatRemark = p1;
        return;
    }

    public void setSelect(boolean p1)
    {
        this.select = p1;
        return;
    }
}
