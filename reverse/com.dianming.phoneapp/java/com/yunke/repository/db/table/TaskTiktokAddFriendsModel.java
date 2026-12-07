package com.yunke.repository.db.table;
public final class TaskTiktokAddFriendsModel implements java.io.Serializable {
    private String customerPhone;
    private String customerRemark;
    private String customerTikTokId;
    private String customerTikTokName;
    private String jdAccountType;
    private String jdPinCode;
    private int status;
    private String tikTokId;
    private String tikTokName;

    public TaskTiktokAddFriendsModel()
    {
        this.tikTokId = "";
        this.tikTokName = "";
        this.customerTikTokId = "";
        this.customerTikTokName = "";
        this.customerPhone = "";
        this.customerRemark = "";
        this.jdPinCode = "";
        this.jdAccountType = "";
        return;
    }

    public final String getCustomerPhone()
    {
        return this.customerPhone;
    }

    public final String getCustomerRemark()
    {
        return this.customerRemark;
    }

    public final String getCustomerTikTokId()
    {
        return this.customerTikTokId;
    }

    public final String getCustomerTikTokName()
    {
        return this.customerTikTokName;
    }

    public final String getJdAccountType()
    {
        return this.jdAccountType;
    }

    public final String getJdPinCode()
    {
        return this.jdPinCode;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getTikTokId()
    {
        return this.tikTokId;
    }

    public final String getTikTokName()
    {
        return this.tikTokName;
    }

    public final void setCustomerPhone(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customerPhone = p2;
        return;
    }

    public final void setCustomerRemark(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customerRemark = p2;
        return;
    }

    public final void setCustomerTikTokId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customerTikTokId = p2;
        return;
    }

    public final void setCustomerTikTokName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customerTikTokName = p2;
        return;
    }

    public final void setJdAccountType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.jdAccountType = p2;
        return;
    }

    public final void setJdPinCode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.jdPinCode = p2;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setTikTokId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tikTokId = p2;
        return;
    }

    public final void setTikTokName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tikTokName = p2;
        return;
    }
}
