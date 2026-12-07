package com.yunke.home.model.db.table;
public final class PasterLayerConfigEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int canvasHeight;
    private int canvasWidth;
    private String configJson;
    private java.util.Date createTime;
    private long groupId;
    private long id;
    private int layerCount;
    private int order;
    private String pasterName;
    private int ratioType;
    private String thumbnailPath;
    private java.util.Date updateTime;

    static PasterLayerConfigEntity()
    {
        com.yunke.home.model.db.table.PasterLayerConfigEntity.CREATOR = new com.yunke.home.model.db.table.PasterLayerConfigEntity$Creator();
        return;
    }

    public PasterLayerConfigEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public PasterLayerConfigEntity(long p2, String p4, long p5, String p7, int p8, int p9, int p10, int p11, String p12, java.util.Date p13, java.util.Date p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pasterName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "configJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "thumbnailPath");
        this.id = p2;
        this.pasterName = p4;
        this.groupId = p5;
        this.configJson = p7;
        this.layerCount = p8;
        this.canvasWidth = p9;
        this.canvasHeight = p10;
        this.ratioType = p11;
        this.thumbnailPath = p12;
        this.createTime = p13;
        this.updateTime = p14;
        return;
    }

    public synthetic PasterLayerConfigEntity(long p15, String p17, long p18, String p20, int p21, int p22, int p23, int p24, String p25, java.util.Date p26, java.util.Date p27, int p28, kotlin.jvm.internal.DefaultConstructorMarker p29)
    {
        long v4;
        long v2 = 0;
        if ((p28 & 1) == 0) {
            v4 = p15;
        } else {
            v4 = 0;
        }
        String v1_1;
        String v6 = "";
        if ((p28 & 2) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "";
        }
        if ((p28 & 4) == 0) {
            v2 = p18;
        }
        String v7_2;
        if ((p28 & 8) == 0) {
            v7_2 = p20;
        } else {
            v7_2 = "";
        }
        int v8_1;
        int v9 = 0;
        if ((p28 & 16) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = 0;
        }
        int v10_1;
        if ((p28 & 32) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = 1080;
        }
        int v11_1;
        if ((p28 & 64) == 0) {
            v11_1 = p23;
        } else {
            v11_1 = 1920;
        }
        if ((p28 & 128) == 0) {
            v9 = p24;
        }
        if ((p28 & 256) == 0) {
            v6 = p25;
        }
        java.util.Date v12_3;
        if ((p28 & 512) == 0) {
            v12_3 = p26;
        } else {
            v12_3 = 0;
        }
        java.util.Date v28_1;
        if ((p28 & 1024) == 0) {
            v28_1 = p27;
        } else {
            v28_1 = 0;
        }
        this(v4, v1_1, v2, v7_2, v8_1, v10_1, v11_1, v9, v6, v12_3, v28_1);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity copy$default(com.yunke.home.model.db.table.PasterLayerConfigEntity p13, long p14, String p16, long p17, String p19, int p20, int p21, int p22, int p23, String p24, java.util.Date p25, java.util.Date p26, int p27, Object p28)
    {
        long v1_1;
        if ((p27 & 1) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = p13.id;
        }
        String v3_1;
        if ((p27 & 2) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p13.pasterName;
        }
        long v4_0;
        if ((p27 & 4) == 0) {
            v4_0 = p17;
        } else {
            v4_0 = p13.groupId;
        }
        String v6_1;
        if ((p27 & 8) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p13.configJson;
        }
        int v7_1;
        if ((p27 & 16) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p13.layerCount;
        }
        int v8_1;
        if ((p27 & 32) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p13.canvasWidth;
        }
        int v9_1;
        if ((p27 & 64) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p13.canvasHeight;
        }
        int v10_1;
        if ((p27 & 128) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p13.ratioType;
        }
        String v11_1;
        if ((p27 & 256) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p13.thumbnailPath;
        }
        java.util.Date v12_1;
        if ((p27 & 512) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = p13.createTime;
        }
        java.util.Date v27_1;
        if ((p27 & 1024) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = p13.updateTime;
        }
        return p13.copy(v1_1, v3_1, v4_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
    }

    public static synthetic void getOrder$annotations()
    {
        return;
    }

    public final long component1()
    {
        return this.id;
    }

    public final java.util.Date component10()
    {
        return this.createTime;
    }

    public final java.util.Date component11()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.pasterName;
    }

    public final long component3()
    {
        return this.groupId;
    }

    public final String component4()
    {
        return this.configJson;
    }

    public final int component5()
    {
        return this.layerCount;
    }

    public final int component6()
    {
        return this.canvasWidth;
    }

    public final int component7()
    {
        return this.canvasHeight;
    }

    public final int component8()
    {
        return this.ratioType;
    }

    public final String component9()
    {
        return this.thumbnailPath;
    }

    public final com.yunke.home.model.db.table.PasterLayerConfigEntity copy(long p15, String p17, long p18, String p20, int p21, int p22, int p23, int p24, String p25, java.util.Date p26, java.util.Date p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "pasterName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "configJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "thumbnailPath");
        return new com.yunke.home.model.db.table.PasterLayerConfigEntity(p15, p17, p18, p20, p21, p22, p23, p24, p25, p26, p27);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.PasterLayerConfigEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterName, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).pasterName)) {
                        if (this.groupId == ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).groupId) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.configJson, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).configJson)) {
                                if (this.layerCount == ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).layerCount) {
                                    if (this.canvasWidth == ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).canvasWidth) {
                                        if (this.canvasHeight == ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).canvasHeight) {
                                            if (this.ratioType == ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).ratioType) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thumbnailPath, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).thumbnailPath)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).createTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p8).updateTime)) {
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
            return 1;
        }
    }

    public final int getCanvasHeight()
    {
        return this.canvasHeight;
    }

    public final int getCanvasWidth()
    {
        return this.canvasWidth;
    }

    public final String getConfigJson()
    {
        return this.configJson;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final long getGroupId()
    {
        return this.groupId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final int getLayerCount()
    {
        return this.layerCount;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final String getPasterName()
    {
        return this.pasterName;
    }

    public final int getRatioType()
    {
        return this.ratioType;
    }

    public final String getThumbnailPath()
    {
        return this.thumbnailPath;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_15;
        int v0_16 = (((((((((((((((((Long.hashCode(this.id) * 31) + this.pasterName.hashCode()) * 31) + Long.hashCode(this.groupId)) * 31) + this.configJson.hashCode()) * 31) + Integer.hashCode(this.layerCount)) * 31) + Integer.hashCode(this.canvasWidth)) * 31) + Integer.hashCode(this.canvasHeight)) * 31) + Integer.hashCode(this.ratioType)) * 31) + this.thumbnailPath.hashCode()) * 31);
        int v1_14 = this.createTime;
        int v2 = 0;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v0_18 = ((v0_16 + v1_15) * 31);
        java.util.Date v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_18 + v2);
    }

    public final void setCanvasHeight(int p1)
    {
        this.canvasHeight = p1;
        return;
    }

    public final void setCanvasWidth(int p1)
    {
        this.canvasWidth = p1;
        return;
    }

    public final void setConfigJson(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.configJson = p2;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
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

    public final void setLayerCount(int p1)
    {
        this.layerCount = p1;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setPasterName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pasterName = p2;
        return;
    }

    public final void setRatioType(int p1)
    {
        this.ratioType = p1;
        return;
    }

    public final void setThumbnailPath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thumbnailPath = p2;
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
        String v2 = this.pasterName;
        long v3 = this.groupId;
        String v5 = this.configJson;
        int v6 = this.layerCount;
        int v7 = this.canvasWidth;
        int v8 = this.canvasHeight;
        int v9 = this.ratioType;
        String v10 = this.thumbnailPath;
        java.util.Date v11 = this.createTime;
        String v14_1 = this.updateTime;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("PasterLayerConfigEntity(id=");
        v12_1.append(v0_0);
        v12_1.append(", pasterName=");
        v12_1.append(v2);
        v12_1.append(", groupId=");
        v12_1.append(v3);
        v12_1.append(", configJson=");
        v12_1.append(v5);
        v12_1.append(", layerCount=");
        v12_1.append(v6);
        v12_1.append(", canvasWidth=");
        v12_1.append(v7);
        v12_1.append(", canvasHeight=");
        v12_1.append(v8);
        v12_1.append(", ratioType=");
        v12_1.append(v9);
        v12_1.append(", thumbnailPath=");
        v12_1.append(v10);
        v12_1.append(", createTime=");
        v12_1.append(v11);
        v12_1.append(", updateTime=");
        v12_1.append(v14_1);
        v12_1.append(")");
        return v12_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.pasterName);
        p3.writeLong(this.groupId);
        p3.writeString(this.configJson);
        p3.writeInt(this.layerCount);
        p3.writeInt(this.canvasWidth);
        p3.writeInt(this.canvasHeight);
        p3.writeInt(this.ratioType);
        p3.writeString(this.thumbnailPath);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        return;
    }
}
