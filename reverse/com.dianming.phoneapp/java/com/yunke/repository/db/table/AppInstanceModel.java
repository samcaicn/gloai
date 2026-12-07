package com.yunke.repository.db.table;
public final class AppInstanceModel {
    private String account;
    private String avatarUrl;
    private String categoryName;
    private int errorType;
    private int id;
    private int index;
    private String name;
    private String result;
    private boolean select;
    private java.util.Date updateTime;

    public AppInstanceModel()
    {
        this.categoryName = "";
        this.account = "";
        this.name = "";
        this.avatarUrl = "";
        this.updateTime = new java.util.Date();
        this.result = "";
        return;
    }

    public final String getAccount()
    {
        return this.account;
    }

    public final String getAvatarUrl()
    {
        return this.avatarUrl;
    }

    public final String getCategoryName()
    {
        return this.categoryName;
    }

    public final int getErrorType()
    {
        return this.errorType;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getResult()
    {
        return this.result;
    }

    public final boolean getSelect()
    {
        return this.select;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final void setAccount(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.account = p2;
        return;
    }

    public final void setAvatarUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.avatarUrl = p2;
        return;
    }

    public final void setCategoryName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.categoryName = p2;
        return;
    }

    public final void setErrorType(int p1)
    {
        this.errorType = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setIndex(int p1)
    {
        this.index = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setResult(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.result = p2;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.select = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.updateTime = p2;
        return;
    }
}
