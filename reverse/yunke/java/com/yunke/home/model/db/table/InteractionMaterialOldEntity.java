package com.yunke.home.model.db.table;
public final class InteractionMaterialOldEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.Date createTime;
    private int duration;
    private String fileName;
    private final int groupId;
    private final int id;
    private String keyword;
    private String name;
    private int order;
    private String reply;
    private long size;
    private int type;
    private java.util.Date updateTime;
    private String url;

    static InteractionMaterialOldEntity()
    {
        com.yunke.home.model.db.table.InteractionMaterialOldEntity.CREATOR = new com.yunke.home.model.db.table.InteractionMaterialOldEntity$Creator();
        return;
    }

    public InteractionMaterialOldEntity(int p2, int p3, int p4, int p5, String p6, String p7, java.util.Date p8, java.util.Date p9, long p10, String p12, String p13, int p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        this.id = p2;
        this.groupId = p3;
        this.type = p4;
        this.duration = p5;
        this.name = p6;
        this.url = p7;
        this.createTime = p8;
        this.updateTime = p9;
        this.size = p10;
        this.keyword = p12;
        this.fileName = p13;
        this.order = p14;
        this.reply = p15;
        return;
    }

    public synthetic InteractionMaterialOldEntity(int p19, int p20, int p21, int p22, String p23, String p24, java.util.Date p25, java.util.Date p26, long p27, String p29, String p30, int p31, String p32, int p33, kotlin.jvm.internal.DefaultConstructorMarker p34)
    {
        int v4;
        if ((p33 & 1) == 0) {
            v4 = p19;
        } else {
            v4 = 0;
        }
        int v5;
        if ((p33 & 2) == 0) {
            v5 = p20;
        } else {
            v5 = 0;
        }
        long v12;
        if ((p33 & 256) == 0) {
            v12 = p27;
        } else {
            v12 = 0;
        }
        String v14;
        if ((p33 & 512) == 0) {
            v14 = p29;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p33 & 1024) == 0) {
            v15 = p30;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p33 & 2048) == 0) {
            v16 = p31;
        } else {
            v16 = 0;
        }
        int v6_1;
        java.util.Date v11;
        String v8;
        java.util.Date v10;
        String v9;
        int v7;
        com.yunke.home.model.db.table.InteractionMaterialOldEntity v3_1;
        String v17;
        if ((p33 & 4096) == 0) {
            v17 = p32;
            v3_1 = this;
            v6_1 = p21;
            v7 = p22;
            v8 = p23;
            v9 = p24;
            v10 = p25;
            v11 = p26;
        } else {
            v17 = 0;
            v6_1 = p21;
            v7 = p22;
            v8 = p23;
            v9 = p24;
            v10 = p25;
            v11 = p26;
            v3_1 = this;
        }
        v3_1(v4, v5, v6_1, v7, v8, v9, v10, v11, v12, v14, v15, v16, v17);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.InteractionMaterialOldEntity copy$default(com.yunke.home.model.db.table.InteractionMaterialOldEntity p14, int p15, int p16, int p17, int p18, String p19, String p20, java.util.Date p21, java.util.Date p22, long p23, String p25, String p26, int p27, String p28, int p29, Object p30)
    {
        int v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.id;
        }
        int v2_1;
        if ((p29 & 2) == 0) {
            v2_1 = p16;
        } else {
            v2_1 = p14.groupId;
        }
        int v3_0;
        if ((p29 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.type;
        }
        int v4_1;
        if ((p29 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.duration;
        }
        String v5_1;
        if ((p29 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.name;
        }
        String v6_1;
        if ((p29 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.url;
        }
        java.util.Date v7_1;
        if ((p29 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.createTime;
        }
        java.util.Date v8_1;
        if ((p29 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.updateTime;
        }
        long v9_1;
        if ((p29 & 256) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.size;
        }
        String v11_1;
        if ((p29 & 512) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = p14.keyword;
        }
        String v12_1;
        if ((p29 & 1024) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = p14.fileName;
        }
        int v13_1;
        if ((p29 & 2048) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.order;
        }
        String v29_1;
        if ((p29 & 4096) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.reply;
        }
        return p14.copy(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v11_1, v12_1, v13_1, v29_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.keyword;
    }

    public final String component11()
    {
        return this.fileName;
    }

    public final int component12()
    {
        return this.order;
    }

    public final String component13()
    {
        return this.reply;
    }

    public final int component2()
    {
        return this.groupId;
    }

    public final int component3()
    {
        return this.type;
    }

    public final int component4()
    {
        return this.duration;
    }

    public final String component5()
    {
        return this.name;
    }

    public final String component6()
    {
        return this.url;
    }

    public final java.util.Date component7()
    {
        return this.createTime;
    }

    public final java.util.Date component8()
    {
        return this.updateTime;
    }

    public final long component9()
    {
        return this.size;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialOldEntity copy(int p17, int p18, int p19, int p20, String p21, String p22, java.util.Date p23, java.util.Date p24, long p25, String p27, String p28, int p29, String p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "url");
        return new com.yunke.home.model.db.table.InteractionMaterialOldEntity(p17, p18, p19, p20, p21, p22, p23, p24, p25, p27, p28, p29, p30);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.InteractionMaterialOldEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).id) {
                    if (this.groupId == ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).groupId) {
                        if (this.type == ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).type) {
                            if (this.duration == ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).duration) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).name)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).url)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).createTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).updateTime)) {
                                                if (this.size == ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).size) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).keyword)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).fileName)) {
                                                            if (this.order == ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).order) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.home.model.db.table.InteractionMaterialOldEntity) p8).reply)) {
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

    public final int getDuration()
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

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final long getSize()
    {
        return this.size;
    }

    public final int getType()
    {
        return this.type;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v1_8;
        int v0_9 = (((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.groupId)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.duration)) * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31);
        int v1_7 = this.createTime;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_9 + v1_8) * 31);
        int v1_9 = this.updateTime;
        if (v1_9 != 0) {
            v1_11 = v1_9.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_14;
        int v0_16 = ((((v0_12 + v1_11) * 31) + Long.hashCode(this.size)) * 31);
        int v1_13 = this.keyword;
        if (v1_13 != 0) {
            v1_14 = v1_13.hashCode();
        } else {
            v1_14 = 0;
        }
        int v1_16;
        int v0_18 = ((v0_16 + v1_14) * 31);
        int v1_15 = this.fileName;
        if (v1_15 != 0) {
            v1_16 = v1_15.hashCode();
        } else {
            v1_16 = 0;
        }
        int v0_22 = ((((v0_18 + v1_16) * 31) + Integer.hashCode(this.order)) * 31);
        String v5_1 = this.reply;
        if (v5_1 != null) {
            v2 = v5_1.hashCode();
        }
        return (v0_22 + v2);
    }

    public final void setDuration(int p1)
    {
        this.duration = p1;
        return;
    }

    public final void setFileName(String p1)
    {
        this.fileName = p1;
        return;
    }

    public final void setKeyword(String p1)
    {
        this.keyword = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setReply(String p1)
    {
        this.reply = p1;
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

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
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
        int v2 = this.type;
        int v3 = this.duration;
        String v4 = this.name;
        String v5 = this.url;
        java.util.Date v6 = this.createTime;
        java.util.Date v7 = this.updateTime;
        long v8 = this.size;
        String v10 = this.keyword;
        String v11 = this.fileName;
        int v12 = this.order;
        String v15_1 = this.reply;
        StringBuilder v13_1 = new StringBuilder();
        v13_1.append("InteractionMaterialOldEntity(id=");
        v13_1.append(v0_0);
        v13_1.append(", groupId=");
        v13_1.append(v1);
        v13_1.append(", type=");
        v13_1.append(v2);
        v13_1.append(", duration=");
        v13_1.append(v3);
        v13_1.append(", name=");
        v13_1.append(v4);
        v13_1.append(", url=");
        v13_1.append(v5);
        v13_1.append(", createTime=");
        v13_1.append(v6);
        v13_1.append(", updateTime=");
        v13_1.append(v7);
        v13_1.append(", size=");
        v13_1.append(v8);
        v13_1.append(", keyword=");
        v13_1.append(v10);
        v13_1.append(", fileName=");
        v13_1.append(v11);
        v13_1.append(", order=");
        v13_1.append(v12);
        v13_1.append(", reply=");
        v13_1.append(v15_1);
        v13_1.append(")");
        return v13_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeInt(this.id);
        p3.writeInt(this.groupId);
        p3.writeInt(this.type);
        p3.writeInt(this.duration);
        p3.writeString(this.name);
        p3.writeString(this.url);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeLong(this.size);
        p3.writeString(this.keyword);
        p3.writeString(this.fileName);
        p3.writeInt(this.order);
        p3.writeString(this.reply);
        return;
    }
}
