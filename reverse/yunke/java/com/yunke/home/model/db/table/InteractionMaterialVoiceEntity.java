package com.yunke.home.model.db.table;
public final class InteractionMaterialVoiceEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.Date createTime;
    private long duration;
    private String fileName;
    private int groupId;
    private final int id;
    private long interactionMid;
    private long size;
    private int type;
    private String url;

    static InteractionMaterialVoiceEntity()
    {
        com.yunke.home.model.db.table.InteractionMaterialVoiceEntity.CREATOR = new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity$Creator();
        return;
    }

    public InteractionMaterialVoiceEntity(int p2, int p3, long p4, long p6, String p8, long p9, String p11, java.util.Date p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        this.id = p2;
        this.groupId = p3;
        this.interactionMid = p4;
        this.duration = p6;
        this.url = p8;
        this.size = p9;
        this.fileName = p11;
        this.createTime = p12;
        this.type = p13;
        return;
    }

    public synthetic InteractionMaterialVoiceEntity(int p17, int p18, long p19, long p21, String p23, long p24, String p26, java.util.Date p27, int p28, int p29, kotlin.jvm.internal.DefaultConstructorMarker p30)
    {
        int v4;
        if ((p29 & 1) == 0) {
            v4 = p17;
        } else {
            v4 = 0;
        }
        int v5;
        if ((p29 & 2) == 0) {
            v5 = p18;
        } else {
            v5 = 0;
        }
        long v8_0;
        if ((p29 & 4) == 0) {
            v8_0 = p19;
        } else {
            v8_0 = 0;
        }
        long v11;
        if ((p29 & 32) == 0) {
            v11 = p24;
        } else {
            v11 = 0;
        }
        String v13;
        if ((p29 & 64) == 0) {
            v13 = p26;
        } else {
            v13 = 0;
        }
        int v15;
        if ((p29 & 256) == 0) {
            v15 = p28;
        } else {
            v15 = 0;
        }
        this(v4, v5, v8_0, p21, p23, v11, v13, p27, v15);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.InteractionMaterialVoiceEntity copy$default(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p0, int p1, int p2, long p3, long p5, String p7, long p8, String p10, java.util.Date p11, int p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.groupId;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.interactionMid;
        }
        if ((p13 & 8) != 0) {
            p5 = p0.duration;
        }
        if ((p13 & 16) != 0) {
            p7 = p0.url;
        }
        if ((p13 & 32) != 0) {
            p8 = p0.size;
        }
        if ((p13 & 64) != 0) {
            p10 = p0.fileName;
        }
        if ((p13 & 128) != 0) {
            p11 = p0.createTime;
        }
        if ((p13 & 256) != 0) {
            p12 = p0.type;
        }
        return p0.copy(p1, p2, p3, p5, p7, p8, p10, p11, p12);
    }

    public final int component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.groupId;
    }

    public final long component3()
    {
        return this.interactionMid;
    }

    public final long component4()
    {
        return this.duration;
    }

    public final String component5()
    {
        return this.url;
    }

    public final long component6()
    {
        return this.size;
    }

    public final String component7()
    {
        return this.fileName;
    }

    public final java.util.Date component8()
    {
        return this.createTime;
    }

    public final int component9()
    {
        return this.type;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialVoiceEntity copy(int p14, int p15, long p16, long p18, String p20, long p21, String p23, java.util.Date p24, int p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "url");
        return new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity(p14, p15, p16, p18, p20, p21, p23, p24, p25);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.InteractionMaterialVoiceEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).id) {
                    if (this.groupId == ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).groupId) {
                        if (this.interactionMid == ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).interactionMid) {
                            if (this.duration == ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).duration) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).url)) {
                                    if (this.size == ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).size) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).fileName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).createTime)) {
                                                if (this.type == ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p8).type) {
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

    public final long getDuration()
    {
        return this.duration;
    }

    public final String getFileName()
    {
        return this.fileName;
    }

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final int getId()
    {
        return this.id;
    }

    public final long getInteractionMid()
    {
        return this.interactionMid;
    }

    public final long getSize()
    {
        return this.size;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        java.util.Date v1_8;
        int v0_9 = (((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.groupId)) * 31) + Long.hashCode(this.interactionMid)) * 31) + Long.hashCode(this.duration)) * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.size)) * 31);
        java.util.Date v1_7 = this.fileName;
        int v2 = 0;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_12 = ((v0_9 + v1_8) * 31);
        java.util.Date v1_9 = this.createTime;
        if (v1_9 != null) {
            v2 = v1_9.hashCode();
        }
        return (((v0_12 + v2) * 31) + Integer.hashCode(this.type));
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setFileName(String p1)
    {
        this.fileName = p1;
        return;
    }

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setInteractionMid(long p1)
    {
        this.interactionMid = p1;
        return;
    }

    public final void setSize(long p1)
    {
        this.size = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        int v1 = this.groupId;
        long v2 = this.interactionMid;
        long v4 = this.duration;
        String v6 = this.url;
        long v7 = this.size;
        String v9 = this.fileName;
        java.util.Date v10 = this.createTime;
        String v13_3 = this.type;
        StringBuilder v11_0 = new StringBuilder();
        v11_0.append("InteractionMaterialVoiceEntity(id=");
        v11_0.append(v0_0);
        v11_0.append(", groupId=");
        v11_0.append(v1);
        v11_0.append(", interactionMid=");
        v11_0.append(v2);
        v11_0.append(", duration=");
        v11_0.append(v4);
        v11_0.append(", url=");
        v11_0.append(v6);
        v11_0.append(", size=");
        v11_0.append(v7);
        v11_0.append(", fileName=");
        v11_0.append(v9);
        v11_0.append(", createTime=");
        v11_0.append(v10);
        v11_0.append(", type=");
        v11_0.append(v13_3);
        v11_0.append(")");
        return v11_0.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeInt(this.id);
        p3.writeInt(this.groupId);
        p3.writeLong(this.interactionMid);
        p3.writeLong(this.duration);
        p3.writeString(this.url);
        p3.writeLong(this.size);
        p3.writeString(this.fileName);
        p3.writeSerializable(this.createTime);
        p3.writeInt(this.type);
        return;
    }
}
