package com.yunke.home.model.db.table;
public final class BGMusicMaterialEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.Date createTime;
    private String fileName;
    private String filePath;
    private long groupId;
    private long id;
    private boolean isPlaying;
    private int order;
    private int playDuration;
    private java.util.Date updateTime;
    private long voiceDuration;

    static BGMusicMaterialEntity()
    {
        com.yunke.home.model.db.table.BGMusicMaterialEntity.CREATOR = new com.yunke.home.model.db.table.BGMusicMaterialEntity$Creator();
        return;
    }

    public BGMusicMaterialEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public BGMusicMaterialEntity(long p2, long p4, String p6, String p7, java.util.Date p8, java.util.Date p9, long p10, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "filePath");
        this.id = p2;
        this.groupId = p4;
        this.fileName = p6;
        this.filePath = p7;
        this.createTime = p8;
        this.updateTime = p9;
        this.voiceDuration = p10;
        this.order = p12;
        return;
    }

    public synthetic BGMusicMaterialEntity(long p11, long p13, String p15, String p16, java.util.Date p17, java.util.Date p18, long p19, int p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        long v2 = 0;
        if ((p22 & 1) != 0) {
            p11 = 0;
        }
        long v4;
        if ((p22 & 2) == 0) {
            v4 = p13;
        } else {
            v4 = 0;
        }
        String v1_1;
        String v6 = "";
        if ((p22 & 4) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = "";
        }
        if ((p22 & 8) == 0) {
            v6 = p16;
        }
        java.util.Date v7_2;
        java.util.Date v8 = 0;
        if ((p22 & 16) == 0) {
            v7_2 = p17;
        } else {
            v7_2 = 0;
        }
        if ((p22 & 32) == 0) {
            v8 = p18;
        }
        if ((p22 & 64) == 0) {
            v2 = p19;
        }
        int v22_1;
        if ((p22 & 128) == 0) {
            v22_1 = p21;
        } else {
            v22_1 = 99;
        }
        this(p11, v4, v1_1, v6, v7_2, v8, v2, v22_1);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.BGMusicMaterialEntity copy$default(com.yunke.home.model.db.table.BGMusicMaterialEntity p12, long p13, long p15, String p17, String p18, java.util.Date p19, java.util.Date p20, long p21, int p23, int p24, Object p25)
    {
        if ((p24 & 1) != 0) {
            p13 = p12.id;
        }
        long v3;
        if ((p24 & 2) == 0) {
            v3 = p15;
        } else {
            v3 = p12.groupId;
        }
        String v5;
        if ((p24 & 4) == 0) {
            v5 = p17;
        } else {
            v5 = p12.fileName;
        }
        String v6;
        if ((p24 & 8) == 0) {
            v6 = p18;
        } else {
            v6 = p12.filePath;
        }
        java.util.Date v7;
        if ((p24 & 16) == 0) {
            v7 = p19;
        } else {
            v7 = p12.createTime;
        }
        java.util.Date v8;
        if ((p24 & 32) == 0) {
            v8 = p20;
        } else {
            v8 = p12.updateTime;
        }
        long v9;
        if ((p24 & 64) == 0) {
            v9 = p21;
        } else {
            v9 = p12.voiceDuration;
        }
        int v11;
        if ((p24 & 128) == 0) {
            v11 = p23;
        } else {
            v11 = p12.order;
        }
        return p12.copy(p13, v3, v5, v6, v7, v8, v9, v11);
    }

    public final long component1()
    {
        return this.id;
    }

    public final long component2()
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
        return this.voiceDuration;
    }

    public final int component8()
    {
        return this.order;
    }

    public final com.yunke.home.model.db.table.BGMusicMaterialEntity copy(long p13, long p15, String p17, String p18, java.util.Date p19, java.util.Date p20, long p21, int p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "filePath");
        return new com.yunke.home.model.db.table.BGMusicMaterialEntity(p13, p15, p17, p18, p19, p20, p21, p23);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.BGMusicMaterialEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).id) {
                    if (this.groupId == ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).groupId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).fileName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.filePath, ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).filePath)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).createTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).updateTime)) {
                                        if (this.voiceDuration == ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).voiceDuration) {
                                            if (this.order == ((com.yunke.home.model.db.table.BGMusicMaterialEntity) p8).order) {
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
            return 1;
        }
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getFileName()
    {
        return this.fileName;
    }

    public final String getFilePath()
    {
        return this.filePath;
    }

    public final long getGroupId()
    {
        return this.groupId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final int getPlayDuration()
    {
        return this.playDuration;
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
        int v1_4;
        int v0_4 = (((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.groupId)) * 31) + this.fileName.hashCode()) * 31) + this.filePath.hashCode()) * 31);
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
        return (((((v0_7 + v2) * 31) + Long.hashCode(this.voiceDuration)) * 31) + Integer.hashCode(this.order));
    }

    public final boolean isPlaying()
    {
        return this.isPlaying;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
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

    public final void setGroupId(long p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setPlayDuration(int p1)
    {
        this.playDuration = p1;
        return;
    }

    public final void setPlaying(boolean p1)
    {
        this.isPlaying = p1;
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
        long v2 = this.groupId;
        String v4 = this.fileName;
        String v5 = this.filePath;
        java.util.Date v6 = this.createTime;
        java.util.Date v7 = this.updateTime;
        long v8 = this.voiceDuration;
        String v12_3 = this.order;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("BGMusicMaterialEntity(id=");
        v10_1.append(v0_0);
        v10_1.append(", groupId=");
        v10_1.append(v2);
        v10_1.append(", fileName=");
        v10_1.append(v4);
        v10_1.append(", filePath=");
        v10_1.append(v5);
        v10_1.append(", createTime=");
        v10_1.append(v6);
        v10_1.append(", updateTime=");
        v10_1.append(v7);
        v10_1.append(", voiceDuration=");
        v10_1.append(v8);
        v10_1.append(", order=");
        v10_1.append(v12_3);
        v10_1.append(")");
        return v10_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeLong(this.groupId);
        p3.writeString(this.fileName);
        p3.writeString(this.filePath);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeLong(this.voiceDuration);
        p3.writeInt(this.order);
        return;
    }
}
