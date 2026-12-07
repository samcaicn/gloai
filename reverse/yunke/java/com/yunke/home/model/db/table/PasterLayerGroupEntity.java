package com.yunke.home.model.db.table;
public final class PasterLayerGroupEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.Date createTime;
    private String groupName;
    private long id;
    private java.util.Date updateTime;

    static PasterLayerGroupEntity()
    {
        com.yunke.home.model.db.table.PasterLayerGroupEntity.CREATOR = new com.yunke.home.model.db.table.PasterLayerGroupEntity$Creator();
        return;
    }

    public PasterLayerGroupEntity()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public PasterLayerGroupEntity(long p2, String p4, java.util.Date p5, java.util.Date p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupName");
        this.id = p2;
        this.groupName = p4;
        this.createTime = p5;
        this.updateTime = p6;
        return;
    }

    public synthetic PasterLayerGroupEntity(long p7, String p9, java.util.Date p10, java.util.Date p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p7 = 0;
        }
        if ((p12 & 2) != 0) {
            p9 = "";
        }
        java.util.Date v4;
        if ((p12 & 4) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        java.util.Date v5;
        if ((p12 & 8) == 0) {
            v5 = p11;
        } else {
            v5 = 0;
        }
        this(p7, p9, v4, v5);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.PasterLayerGroupEntity copy$default(com.yunke.home.model.db.table.PasterLayerGroupEntity p6, long p7, String p9, java.util.Date p10, java.util.Date p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.id;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.groupName;
        }
        if ((p12 & 4) != 0) {
            p10 = p6.createTime;
        }
        if ((p12 & 8) != 0) {
            p11 = p6.updateTime;
        }
        return p6.copy(p7, p9, p10, p11);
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

    public final com.yunke.home.model.db.table.PasterLayerGroupEntity copy(long p7, String p9, java.util.Date p10, java.util.Date p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupName");
        return new com.yunke.home.model.db.table.PasterLayerGroupEntity(p7, p9, p10, p11);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.PasterLayerGroupEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.PasterLayerGroupEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.home.model.db.table.PasterLayerGroupEntity) p8).groupName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.PasterLayerGroupEntity) p8).createTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.PasterLayerGroupEntity) p8).updateTime)) {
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

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((Long.hashCode(this.id) * 31) + this.groupName.hashCode()) * 31);
        int v1_3 = this.createTime;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_7 + v1_0) * 31);
        java.util.Date v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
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
        String v6_3 = this.updateTime;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("PasterLayerGroupEntity(id=");
        v4_1.append(v0_0);
        v4_1.append(", groupName=");
        v4_1.append(v2);
        v4_1.append(", createTime=");
        v4_1.append(v3);
        v4_1.append(", updateTime=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.groupName);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        return;
    }
}
