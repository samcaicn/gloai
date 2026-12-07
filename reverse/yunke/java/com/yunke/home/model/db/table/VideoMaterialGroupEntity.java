package com.yunke.home.model.db.table;
public final class VideoMaterialGroupEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private long allVideoDuration;
    private boolean choose;
    private java.util.Date createTime;
    private int fileCount;
    private String groupName;
    private final int id;
    private java.util.Date updateTime;

    static VideoMaterialGroupEntity()
    {
        com.yunke.home.model.db.table.VideoMaterialGroupEntity.CREATOR = new com.yunke.home.model.db.table.VideoMaterialGroupEntity$Creator();
        return;
    }

    public VideoMaterialGroupEntity()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public VideoMaterialGroupEntity(int p2, String p3, java.util.Date p4, java.util.Date p5, long p6, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupName");
        this.id = p2;
        this.groupName = p3;
        this.createTime = p4;
        this.updateTime = p5;
        this.allVideoDuration = p6;
        this.fileCount = p8;
        return;
    }

    public synthetic VideoMaterialGroupEntity(int p3, String p4, java.util.Date p5, java.util.Date p6, long p7, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = 0;
        }
        if ((p10 & 2) != 0) {
            p4 = "";
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p7 = 0;
        }
        if ((p10 & 32) != 0) {
            p9 = 0;
        }
        this(p3, p4, p5, p6, p7, p9);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.VideoMaterialGroupEntity copy$default(com.yunke.home.model.db.table.VideoMaterialGroupEntity p0, int p1, String p2, java.util.Date p3, java.util.Date p4, long p5, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.groupName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.createTime;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.updateTime;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.allVideoDuration;
        }
        if ((p8 & 32) != 0) {
            p7 = p0.fileCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p7);
    }

    public static synthetic void getChoose$annotations()
    {
        return;
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.groupName;
    }

    public final java.util.Date component3()
    {
        return this.createTime;
    }

    public final java.util.Date component4()
    {
        return this.updateTime;
    }

    public final long component5()
    {
        return this.allVideoDuration;
    }

    public final int component6()
    {
        return this.fileCount;
    }

    public final com.yunke.home.model.db.table.VideoMaterialGroupEntity copy(int p9, String p10, java.util.Date p11, java.util.Date p12, long p13, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "groupName");
        return new com.yunke.home.model.db.table.VideoMaterialGroupEntity(p9, p10, p11, p12, p13, p15);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.VideoMaterialGroupEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) p8).groupName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) p8).createTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) p8).updateTime)) {
                                if (this.allVideoDuration == ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) p8).allVideoDuration) {
                                    if (this.fileCount == ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) p8).fileCount) {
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
            return 1;
        }
    }

    public final long getAllVideoDuration()
    {
        return this.allVideoDuration;
    }

    public final boolean getChoose()
    {
        return this.choose;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final int getFileCount()
    {
        return this.fileCount;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_11 = (((Integer.hashCode(this.id) * 31) + this.groupName.hashCode()) * 31);
        int v1_6 = this.createTime;
        int v2 = 0;
        if (v1_6 != 0) {
            v1_0 = v1_6.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_11 + v1_0) * 31);
        int v1_1 = this.updateTime;
        if (v1_1 != 0) {
            v2 = v1_1.hashCode();
        }
        return (((((v0_2 + v2) * 31) + Long.hashCode(this.allVideoDuration)) * 31) + Integer.hashCode(this.fileCount));
    }

    public final void setAllVideoDuration(long p1)
    {
        this.allVideoDuration = p1;
        return;
    }

    public final void setChoose(boolean p1)
    {
        this.choose = p1;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setFileCount(int p1)
    {
        this.fileCount = p1;
        return;
    }

    public final void setGroupName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupName = p2;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.groupName;
        java.util.Date v2 = this.createTime;
        java.util.Date v3 = this.updateTime;
        long v4 = this.allVideoDuration;
        String v8_3 = this.fileCount;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("VideoMaterialGroupEntity(id=");
        v6_1.append(v0_0);
        v6_1.append(", groupName=");
        v6_1.append(v1);
        v6_1.append(", createTime=");
        v6_1.append(v2);
        v6_1.append(", updateTime=");
        v6_1.append(v3);
        v6_1.append(", allVideoDuration=");
        v6_1.append(v4);
        v6_1.append(", fileCount=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeInt(this.id);
        p3.writeString(this.groupName);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeLong(this.allVideoDuration);
        p3.writeInt(this.fileCount);
        return;
    }
}
