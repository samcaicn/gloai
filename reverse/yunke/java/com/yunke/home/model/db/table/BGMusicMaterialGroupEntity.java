package com.yunke.home.model.db.table;
public final class BGMusicMaterialGroupEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.Date createTime;
    private String groupName;
    private long id;
    private int materialCount;
    private java.util.Date updateTime;
    private long voiceDuration;

    static BGMusicMaterialGroupEntity()
    {
        com.yunke.home.model.db.table.BGMusicMaterialGroupEntity.CREATOR = new com.yunke.home.model.db.table.BGMusicMaterialGroupEntity$Creator();
        return;
    }

    public BGMusicMaterialGroupEntity()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public BGMusicMaterialGroupEntity(long p2, String p4, java.util.Date p5, java.util.Date p6, int p7, long p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupName");
        this.id = p2;
        this.groupName = p4;
        this.createTime = p5;
        this.updateTime = p6;
        this.materialCount = p7;
        this.voiceDuration = p8;
        return;
    }

    public synthetic BGMusicMaterialGroupEntity(long p4, String p6, java.util.Date p7, java.util.Date p8, int p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p4 = 0;
        }
        if ((p12 & 2) != 0) {
            p6 = "";
        }
        if ((p12 & 4) != 0) {
            p7 = 0;
        }
        if ((p12 & 8) != 0) {
            p8 = 0;
        }
        if ((p12 & 16) != 0) {
            p9 = 0;
        }
        if ((p12 & 32) != 0) {
            p10 = 0;
        }
        this(p4, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.BGMusicMaterialGroupEntity copy$default(com.yunke.home.model.db.table.BGMusicMaterialGroupEntity p9, long p10, String p12, java.util.Date p13, java.util.Date p14, int p15, long p16, int p18, Object p19)
    {
        if ((p18 & 1) != 0) {
            p10 = p9.id;
        }
        if ((p18 & 2) != 0) {
            p12 = p9.groupName;
        }
        if ((p18 & 4) != 0) {
            p13 = p9.createTime;
        }
        if ((p18 & 8) != 0) {
            p14 = p9.updateTime;
        }
        if ((p18 & 16) != 0) {
            p15 = p9.materialCount;
        }
        long v7;
        if ((p18 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = p9.voiceDuration;
        }
        return p9.copy(p10, p12, p13, p14, p15, v7);
    }

    public final long component1()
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

    public final int component5()
    {
        return this.materialCount;
    }

    public final long component6()
    {
        return this.voiceDuration;
    }

    public final com.yunke.home.model.db.table.BGMusicMaterialGroupEntity copy(long p10, String p12, java.util.Date p13, java.util.Date p14, int p15, long p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "groupName");
        return new com.yunke.home.model.db.table.BGMusicMaterialGroupEntity(p10, p12, p13, p14, p15, p16);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.BGMusicMaterialGroupEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.BGMusicMaterialGroupEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.home.model.db.table.BGMusicMaterialGroupEntity) p8).groupName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.BGMusicMaterialGroupEntity) p8).createTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.BGMusicMaterialGroupEntity) p8).updateTime)) {
                                if (this.materialCount == ((com.yunke.home.model.db.table.BGMusicMaterialGroupEntity) p8).materialCount) {
                                    if (this.voiceDuration == ((com.yunke.home.model.db.table.BGMusicMaterialGroupEntity) p8).voiceDuration) {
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

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final long getId()
    {
        return this.id;
    }

    public final int getMaterialCount()
    {
        return this.materialCount;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final long getVoiceDuration()
    {
        return this.voiceDuration;
    }

    public int hashCode()
    {
        long v1_0;
        int v0_11 = (((Long.hashCode(this.id) * 31) + this.groupName.hashCode()) * 31);
        long v1_7 = this.createTime;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_0 = v1_7.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_11 + v1_0) * 31);
        long v1_1 = this.updateTime;
        if (v1_1 != 0) {
            v2 = v1_1.hashCode();
        }
        return (((((v0_2 + v2) * 31) + Integer.hashCode(this.materialCount)) * 31) + Long.hashCode(this.voiceDuration));
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setGroupName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupName = p2;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setMaterialCount(int p1)
    {
        this.materialCount = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setVoiceDuration(long p1)
    {
        this.voiceDuration = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v2 = this.groupName;
        java.util.Date v3 = this.createTime;
        java.util.Date v4 = this.updateTime;
        int v5 = this.materialCount;
        long v6 = this.voiceDuration;
        String v9_2 = new StringBuilder;
        v9_2();
        v9_2.append("BGMusicMaterialGroupEntity(id=");
        v9_2.append(v0_0);
        v9_2.append(", groupName=");
        v9_2.append(v2);
        v9_2.append(", createTime=");
        v9_2.append(v3);
        v9_2.append(", updateTime=");
        v9_2.append(v4);
        v9_2.append(", materialCount=");
        v9_2.append(v5);
        v9_2.append(", voiceDuration=");
        v9_2.append(v6);
        v9_2.append(")");
        return v9_2.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.groupName);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeInt(this.materialCount);
        p3.writeLong(this.voiceDuration);
        return;
    }
}
