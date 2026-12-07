package com.yunke.repository.db.table;
public final class TokerTiktokAvatarModel {
    private java.util.Date createTime;
    private String imgPath;
    private String tiktokId;
    private java.util.Date uploadTime;
    private String url;

    public TokerTiktokAvatarModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public TokerTiktokAvatarModel(String p2, String p3, String p4, java.util.Date p5, java.util.Date p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tiktokId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imgPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        this.tiktokId = p2;
        this.imgPath = p3;
        this.url = p4;
        this.createTime = p5;
        this.uploadTime = p6;
        return;
    }

    public synthetic TokerTiktokAvatarModel(String p2, String p3, String p4, java.util.Date p5, java.util.Date p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        java.util.Date v7_2;
        if ((p7 & 16) == 0) {
            v7_2 = p6;
        } else {
            v7_2 = 0;
        }
        this(p2, p3, p4, p5, v7_2);
        return;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getImgPath()
    {
        return this.imgPath;
    }

    public final String getTiktokId()
    {
        return this.tiktokId;
    }

    public final java.util.Date getUploadTime()
    {
        return this.uploadTime;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setImgPath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.imgPath = p2;
        return;
    }

    public final void setTiktokId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tiktokId = p2;
        return;
    }

    public final void setUploadTime(java.util.Date p1)
    {
        this.uploadTime = p1;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }
}
