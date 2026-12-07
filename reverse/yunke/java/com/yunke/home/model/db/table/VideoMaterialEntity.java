package com.yunke.home.model.db.table;
public final class VideoMaterialEntity {
    private java.util.Date createTime;
    private String fileAliasing;
    private String fileName;
    private String filePath;
    private int groupId;
    private final int id;
    private boolean isPlay;
    private int order;
    private java.util.Date updateTime;
    private long videoDuration;

    public VideoMaterialEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public VideoMaterialEntity(int p2, int p3, String p4, String p5, java.util.Date p6, java.util.Date p7, long p8, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "fileAliasing");
        this.id = p2;
        this.groupId = p3;
        this.fileName = p4;
        this.filePath = p5;
        this.createTime = p6;
        this.updateTime = p7;
        this.videoDuration = p8;
        this.fileAliasing = p10;
        this.order = p11;
        return;
    }

    public synthetic VideoMaterialEntity(int p3, int p4, String p5, String p6, java.util.Date p7, java.util.Date p8, long p9, String p11, int p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = 0;
        }
        if ((p13 & 2) != 0) {
            p4 = 0;
        }
        if ((p13 & 4) != 0) {
            p5 = "";
        }
        if ((p13 & 8) != 0) {
            p6 = "";
        }
        if ((p13 & 16) != 0) {
            p7 = 0;
        }
        if ((p13 & 32) != 0) {
            p8 = 0;
        }
        if ((p13 & 64) != 0) {
            p9 = 0;
        }
        if ((p13 & 128) != 0) {
            p11 = "";
        }
        if ((p13 & 256) != 0) {
            p12 = 99;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p11, p12);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.VideoMaterialEntity copy$default(com.yunke.home.model.db.table.VideoMaterialEntity p0, int p1, int p2, String p3, String p4, java.util.Date p5, java.util.Date p6, long p7, String p9, int p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.groupId;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.fileName;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.filePath;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.createTime;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.updateTime;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.videoDuration;
        }
        if ((p11 & 128) != 0) {
            p9 = p0.fileAliasing;
        }
        if ((p11 & 256) != 0) {
            p10 = p0.order;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p9, p10);
    }

    public static synthetic void isPlay$annotations()
    {
        return;
    }

    public final int component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.groupId;
    }

    public final String component3()
    {
        return this.fileName;
    }

    public final String component4()
    {
        return this.filePath;
    }

    public final java.util.Date component5()
    {
        return this.createTime;
    }

    public final java.util.Date component6()
    {
        return this.updateTime;
    }

    public final long component7()
    {
        return this.videoDuration;
    }

    public final String component8()
    {
        return this.fileAliasing;
    }

    public final int component9()
    {
        return this.order;
    }

    public final com.yunke.home.model.db.table.VideoMaterialEntity copy(int p12, int p13, String p14, String p15, java.util.Date p16, java.util.Date p17, long p18, String p20, int p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "fileAliasing");
        return new com.yunke.home.model.db.table.VideoMaterialEntity(p12, p13, p14, p15, p16, p17, p18, p20, p21);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.VideoMaterialEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).id) {
                    if (this.groupId == ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).groupId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).fileName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.filePath, ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).filePath)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).createTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).updateTime)) {
                                        if (this.videoDuration == ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).videoDuration) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileAliasing, ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).fileAliasing)) {
                                                if (this.order == ((com.yunke.home.model.db.table.VideoMaterialEntity) p8).order) {
                                                    return 1;
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getFileAliasing()
    {
        return this.fileAliasing;
    }

    public final String getFileName()
    {
        return this.fileName;
    }

    public final String getFilePath()
    {
        return this.filePath;
    }

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final long getVideoDuration()
    {
        return this.videoDuration;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.groupId)) * 31) + this.fileName.hashCode()) * 31) + this.filePath.hashCode()) * 31);
        int v1_3 = this.createTime;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_4 + v1_4) * 31);
        int v1_5 = this.updateTime;
        if (v1_5 != 0) {
            v2 = v1_5.hashCode();
        }
        return (((((((v0_7 + v2) * 31) + Long.hashCode(this.videoDuration)) * 31) + this.fileAliasing.hashCode()) * 31) + Integer.hashCode(this.order));
    }

    public final boolean isPlay()
    {
        return this.isPlay;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setFileAliasing(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileAliasing = p2;
        return;
    }

    public final void setFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileName = p2;
        return;
    }

    public final void setFilePath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.filePath = p2;
        return;
    }

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setPlay(boolean p1)
    {
        this.isPlay = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setVideoDuration(long p1)
    {
        this.videoDuration = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        int v1 = this.groupId;
        String v2 = this.fileName;
        String v3 = this.filePath;
        java.util.Date v4 = this.createTime;
        java.util.Date v5 = this.updateTime;
        long v6 = this.videoDuration;
        String v8 = this.fileAliasing;
        String v11_3 = this.order;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("VideoMaterialEntity(id=");
        v9_0.append(v0_0);
        v9_0.append(", groupId=");
        v9_0.append(v1);
        v9_0.append(", fileName=");
        v9_0.append(v2);
        v9_0.append(", filePath=");
        v9_0.append(v3);
        v9_0.append(", createTime=");
        v9_0.append(v4);
        v9_0.append(", updateTime=");
        v9_0.append(v5);
        v9_0.append(", videoDuration=");
        v9_0.append(v6);
        v9_0.append(", fileAliasing=");
        v9_0.append(v8);
        v9_0.append(", order=");
        v9_0.append(v11_3);
        v9_0.append(")");
        return v9_0.toString();
    }
}
