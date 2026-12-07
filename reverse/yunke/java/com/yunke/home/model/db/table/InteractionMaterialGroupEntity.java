package com.yunke.home.model.db.table;
public final class InteractionMaterialGroupEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.Date createTime;
    private String groupName;
    private final int id;
    private java.util.Date updateTime;

    static InteractionMaterialGroupEntity()
    {
        com.yunke.home.model.db.table.InteractionMaterialGroupEntity.CREATOR = new com.yunke.home.model.db.table.InteractionMaterialGroupEntity$Creator();
        return;
    }

    public InteractionMaterialGroupEntity()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public InteractionMaterialGroupEntity(int p2, String p3, java.util.Date p4, java.util.Date p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupName");
        this.id = p2;
        this.groupName = p3;
        this.createTime = p4;
        this.updateTime = p5;
        return;
    }

    public synthetic InteractionMaterialGroupEntity(int p2, String p3, java.util.Date p4, java.util.Date p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.InteractionMaterialGroupEntity copy$default(com.yunke.home.model.db.table.InteractionMaterialGroupEntity p0, int p1, String p2, java.util.Date p3, java.util.Date p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.groupName;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.createTime;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4);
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

    public final com.yunke.home.model.db.table.InteractionMaterialGroupEntity copy(int p1, String p2, java.util.Date p3, java.util.Date p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupName");
        com.yunke.home.model.db.table.InteractionMaterialGroupEntity v0_1 = new com.yunke.home.model.db.table.InteractionMaterialGroupEntity;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.db.table.InteractionMaterialGroupEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) p5).groupName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) p5).createTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) p5).updateTime)) {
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
        int v0_7 = (((Integer.hashCode(this.id) * 31) + this.groupName.hashCode()) * 31);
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
        String v5_3 = this.updateTime;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("InteractionMaterialGroupEntity(id=");
        v3_1.append(v0_0);
        v3_1.append(", groupName=");
        v3_1.append(v1);
        v3_1.append(", createTime=");
        v3_1.append(v2);
        v3_1.append(", updateTime=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.id);
        p1.writeString(this.groupName);
        p1.writeSerializable(this.createTime);
        p1.writeSerializable(this.updateTime);
        return;
    }
}
