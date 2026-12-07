package com.yunke.helper.script.entity;
public final class WeworkSendGroupEntity {
    public static final int $stable = 8;
    private java.util.ArrayList groups;
    private int materialCount;
    private int materialType;
    private String message;
    private java.util.List msgs;
    private int searchType;
    private String taskKey;

    static WeworkSendGroupEntity()
    {
        return;
    }

    public WeworkSendGroupEntity()
    {
        this.taskKey = "";
        this.message = "";
        this.searchType = 1;
        return;
    }

    public final java.util.ArrayList getGroups()
    {
        return this.groups;
    }

    public final int getMaterialCount()
    {
        return this.materialCount;
    }

    public final int getMaterialType()
    {
        return this.materialType;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final java.util.List getMsgs()
    {
        return this.msgs;
    }

    public final int getSearchType()
    {
        return this.searchType;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final void setGroups(java.util.ArrayList p1)
    {
        this.groups = p1;
        return;
    }

    public final void setMaterialCount(int p1)
    {
        this.materialCount = p1;
        return;
    }

    public final void setMaterialType(int p1)
    {
        this.materialType = p1;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
        return;
    }

    public final void setSearchType(int p1)
    {
        this.searchType = p1;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }
}
