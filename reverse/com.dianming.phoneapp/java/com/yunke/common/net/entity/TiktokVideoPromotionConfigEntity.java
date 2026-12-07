package com.yunke.common.net.entity;
public class TiktokVideoPromotionConfigEntity implements x2.b {
    private String noPermissionAction;
    private String promotionKeyword;
    private String promotionTitle;
    private String promotionType;

    public TiktokVideoPromotionConfigEntity()
    {
        return;
    }

    public String getNoPermissionAction()
    {
        return this.noPermissionAction;
    }

    public String getPromotionKeyword()
    {
        return this.promotionKeyword;
    }

    public String getPromotionTitle()
    {
        return this.promotionTitle;
    }

    public String getPromotionType()
    {
        return this.promotionType;
    }

    public void setNoPermissionAction(String p1)
    {
        this.noPermissionAction = p1;
        return;
    }

    public void setPromotionKeyword(String p1)
    {
        this.promotionKeyword = p1;
        return;
    }

    public void setPromotionTitle(String p1)
    {
        this.promotionTitle = p1;
        return;
    }

    public void setPromotionType(String p1)
    {
        this.promotionType = p1;
        return;
    }
}
