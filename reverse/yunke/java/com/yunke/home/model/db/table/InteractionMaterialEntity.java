package com.yunke.home.model.db.table;
public final class InteractionMaterialEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.home.model.db.table.InteractionMaterialEntity$Companion Companion = None;
    public static final int TYPE_COMMENT = 3;
    public static final int TYPE_ENTER = 0;
    public static final int TYPE_FOLLOW = 2;
    public static final int TYPE_GIFT = 6;
    public static final int TYPE_LIKE = 1;
    public static final int TYPE_STOP_LIVE = 5;
    public static final int TYPE_TIMER_ACTION = 4;
    private final java.util.Date createTime;
    private int groupId;
    private final long id;
    private String keyword;
    private int livePlatform;
    private String name;
    private int order;
    private String reply;
    private int type;
    private java.util.Date updateTime;

    static InteractionMaterialEntity()
    {
        com.yunke.home.model.db.table.InteractionMaterialEntity.Companion = new com.yunke.home.model.db.table.InteractionMaterialEntity$Companion(0);
        com.yunke.home.model.db.table.InteractionMaterialEntity.CREATOR = new com.yunke.home.model.db.table.InteractionMaterialEntity$Creator();
        return;
    }

    public InteractionMaterialEntity(long p2, int p4, int p5, String p6, java.util.Date p7, java.util.Date p8, String p9, int p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        this.id = p2;
        this.groupId = p4;
        this.type = p5;
        this.name = p6;
        this.createTime = p7;
        this.updateTime = p8;
        this.keyword = p9;
        this.order = p10;
        this.reply = p11;
        this.livePlatform = p12;
        return;
    }

    public synthetic InteractionMaterialEntity(long p16, int p18, int p19, String p20, java.util.Date p21, java.util.Date p22, String p23, int p24, String p25, int p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        long v4;
        if ((p27 & 1) == 0) {
            v4 = p16;
        } else {
            v4 = 0;
        }
        int v6;
        if ((p27 & 2) == 0) {
            v6 = p18;
        } else {
            v6 = 0;
        }
        String v11;
        if ((p27 & 64) == 0) {
            v11 = p23;
        } else {
            v11 = 0;
        }
        int v12;
        if ((p27 & 128) == 0) {
            v12 = p24;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p27 & 256) == 0) {
            v13 = p25;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p27 & 512) == 0) {
            v14 = p26;
        } else {
            v14 = com.yunke.api.live.model.LivePlatform.DY.getValue();
        }
        this(v4, v6, p19, p20, p21, p22, v11, v12, v13, v14);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.InteractionMaterialEntity copy$default(com.yunke.home.model.db.table.InteractionMaterialEntity p12, long p13, int p15, int p16, String p17, java.util.Date p18, java.util.Date p19, String p20, int p21, String p22, int p23, int p24, Object p25)
    {
        if ((p24 & 1) != 0) {
            p13 = p12.id;
        }
        if ((p24 & 2) != 0) {
            p15 = p12.groupId;
        }
        int v4;
        if ((p24 & 4) == 0) {
            v4 = p16;
        } else {
            v4 = p12.type;
        }
        String v5;
        if ((p24 & 8) == 0) {
            v5 = p17;
        } else {
            v5 = p12.name;
        }
        java.util.Date v6;
        if ((p24 & 16) == 0) {
            v6 = p18;
        } else {
            v6 = p12.createTime;
        }
        java.util.Date v7;
        if ((p24 & 32) == 0) {
            v7 = p19;
        } else {
            v7 = p12.updateTime;
        }
        String v8;
        if ((p24 & 64) == 0) {
            v8 = p20;
        } else {
            v8 = p12.keyword;
        }
        int v9;
        if ((p24 & 128) == 0) {
            v9 = p21;
        } else {
            v9 = p12.order;
        }
        String v10;
        if ((p24 & 256) == 0) {
            v10 = p22;
        } else {
            v10 = p12.reply;
        }
        int v11;
        if ((p24 & 512) == 0) {
            v11 = p23;
        } else {
            v11 = p12.livePlatform;
        }
        return p12.copy(p13, p15, v4, v5, v6, v7, v8, v9, v10, v11);
    }

    public final long component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.livePlatform;
    }

    public final int component2()
    {
        return this.groupId;
    }

    public final int component3()
    {
        return this.type;
    }

    public final String component4()
    {
        return this.name;
    }

    public final java.util.Date component5()
    {
        return this.createTime;
    }

    public final java.util.Date component6()
    {
        return this.updateTime;
    }

    public final String component7()
    {
        return this.keyword;
    }

    public final int component8()
    {
        return this.order;
    }

    public final String component9()
    {
        return this.reply;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialEntity copy(long p13, int p15, int p16, String p17, java.util.Date p18, java.util.Date p19, String p20, int p21, String p22, int p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "name");
        return new com.yunke.home.model.db.table.InteractionMaterialEntity(p13, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.InteractionMaterialEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).id) {
                    if (this.groupId == ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).groupId) {
                        if (this.type == ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).type) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).createTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).updateTime)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).keyword)) {
                                            if (this.order == ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).order) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).reply)) {
                                                    if (this.livePlatform == ((com.yunke.home.model.db.table.InteractionMaterialEntity) p8).livePlatform) {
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
            return 1;
        }
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final int getLivePlatform()
    {
        return this.livePlatform;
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

    public final int getType()
    {
        return this.type;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        String v1_4;
        int v0_4 = (((((((Long.hashCode(this.id) * 31) + Integer.hashCode(this.groupId)) * 31) + Integer.hashCode(this.type)) * 31) + this.name.hashCode()) * 31);
        String v1_3 = this.createTime;
        int v2 = 0;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        String v1_6;
        int v0_7 = ((v0_4 + v1_4) * 31);
        String v1_5 = this.updateTime;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        String v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        String v1_7 = this.keyword;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_14 = ((((v0_10 + v1_8) * 31) + Integer.hashCode(this.order)) * 31);
        String v1_12 = this.reply;
        if (v1_12 != null) {
            v2 = v1_12.hashCode();
        }
        return (((v0_14 + v2) * 31) + Integer.hashCode(this.livePlatform));
    }

    public final void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setKeyword(String p1)
    {
        this.keyword = p1;
        return;
    }

    public final void setLivePlatform(int p1)
    {
        this.livePlatform = p1;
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

    public String toString()
    {
        String v0_0 = this.id;
        int v2 = this.groupId;
        int v3 = this.type;
        String v4 = this.name;
        java.util.Date v5 = this.createTime;
        java.util.Date v6 = this.updateTime;
        String v7 = this.keyword;
        int v8 = this.order;
        String v9 = this.reply;
        String v12_3 = this.livePlatform;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("InteractionMaterialEntity(id=");
        v10_1.append(v0_0);
        v10_1.append(", groupId=");
        v10_1.append(v2);
        v10_1.append(", type=");
        v10_1.append(v3);
        v10_1.append(", name=");
        v10_1.append(v4);
        v10_1.append(", createTime=");
        v10_1.append(v5);
        v10_1.append(", updateTime=");
        v10_1.append(v6);
        v10_1.append(", keyword=");
        v10_1.append(v7);
        v10_1.append(", order=");
        v10_1.append(v8);
        v10_1.append(", reply=");
        v10_1.append(v9);
        v10_1.append(", livePlatform=");
        v10_1.append(v12_3);
        v10_1.append(")");
        return v10_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeInt(this.groupId);
        p3.writeInt(this.type);
        p3.writeString(this.name);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeString(this.keyword);
        p3.writeInt(this.order);
        p3.writeString(this.reply);
        p3.writeInt(this.livePlatform);
        return;
    }
}
