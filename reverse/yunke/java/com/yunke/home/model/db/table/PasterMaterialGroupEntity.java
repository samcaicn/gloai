package com.yunke.home.model.db.table;
public final class PasterMaterialGroupEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.Date createTime;
    private String groupName;
    private long id;
    private int materialPasterCount;
    private int materialSceneCount;
    private java.util.Date updateTime;

    static PasterMaterialGroupEntity()
    {
        com.yunke.home.model.db.table.PasterMaterialGroupEntity.CREATOR = new com.yunke.home.model.db.table.PasterMaterialGroupEntity$Creator();
        return;
    }

    public PasterMaterialGroupEntity()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public PasterMaterialGroupEntity(long p2, String p4, java.util.Date p5, java.util.Date p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupName");
        this.id = p2;
        this.groupName = p4;
        this.createTime = p5;
        this.updateTime = p6;
        this.materialSceneCount = p7;
        this.materialPasterCount = p8;
        return;
    }

    public synthetic PasterMaterialGroupEntity(long p9, String p11, java.util.Date p12, java.util.Date p13, int p14, int p15, int p16, kotlin.jvm.internal.DefaultConstructorMarker p17)
    {
        if ((p16 & 1) != 0) {
            p9 = 0;
        }
        if ((p16 & 2) != 0) {
            p11 = "";
        }
        java.util.Date v4;
        if ((p16 & 4) == 0) {
            v4 = p12;
        } else {
            v4 = 0;
        }
        java.util.Date v5;
        if ((p16 & 8) == 0) {
            v5 = p13;
        } else {
            v5 = 0;
        }
        int v6;
        if ((p16 & 16) == 0) {
            v6 = p14;
        } else {
            v6 = 0;
        }
        int v7;
        if ((p16 & 32) == 0) {
            v7 = p15;
        } else {
            v7 = 0;
        }
        this(p9, p11, v4, v5, v6, v7);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.PasterMaterialGroupEntity copy$default(com.yunke.home.model.db.table.PasterMaterialGroupEntity p8, long p9, String p11, java.util.Date p12, java.util.Date p13, int p14, int p15, int p16, Object p17)
    {
        if ((p16 & 1) != 0) {
            p9 = p8.id;
        }
        if ((p16 & 2) != 0) {
            p11 = p8.groupName;
        }
        if ((p16 & 4) != 0) {
            p12 = p8.createTime;
        }
        if ((p16 & 8) != 0) {
            p13 = p8.updateTime;
        }
        if ((p16 & 16) != 0) {
            p14 = p8.materialSceneCount;
        }
        if ((p16 & 32) != 0) {
            p15 = p8.materialPasterCount;
        }
        return p8.copy(p9, p11, p12, p13, p14, p15);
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
        return this.materialSceneCount;
    }

    public final int component6()
    {
        return this.materialPasterCount;
    }

    public final com.yunke.home.model.db.table.PasterMaterialGroupEntity copy(long p9, String p11, java.util.Date p12, java.util.Date p13, int p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "groupName");
        return new com.yunke.home.model.db.table.PasterMaterialGroupEntity(p9, p11, p12, p13, p14, p15);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.PasterMaterialGroupEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p8).groupName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p8).createTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p8).updateTime)) {
                                if (this.materialSceneCount == ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p8).materialSceneCount) {
                                    if (this.materialPasterCount == ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p8).materialPasterCount) {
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

    public final int getMaterialPasterCount()
    {
        return this.materialPasterCount;
    }

    public final int getMaterialSceneCount()
    {
        return this.materialSceneCount;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_11 = (((Long.hashCode(this.id) * 31) + this.groupName.hashCode()) * 31);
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
        return (((((v0_2 + v2) * 31) + Integer.hashCode(this.materialSceneCount)) * 31) + Integer.hashCode(this.materialPasterCount));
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

    public final void setMaterialPasterCount(int p1)
    {
        this.materialPasterCount = p1;
        return;
    }

    public final void setMaterialSceneCount(int p1)
    {
        this.materialSceneCount = p1;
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
        String v2 = this.groupName;
        java.util.Date v3 = this.createTime;
        java.util.Date v4 = this.updateTime;
        int v5 = this.materialSceneCount;
        String v8_3 = this.materialPasterCount;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("PasterMaterialGroupEntity(id=");
        v6_1.append(v0_0);
        v6_1.append(", groupName=");
        v6_1.append(v2);
        v6_1.append(", createTime=");
        v6_1.append(v3);
        v6_1.append(", updateTime=");
        v6_1.append(v4);
        v6_1.append(", materialSceneCount=");
        v6_1.append(v5);
        v6_1.append(", materialPasterCount=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.groupName);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeInt(this.materialSceneCount);
        p3.writeInt(this.materialPasterCount);
        return;
    }
}
