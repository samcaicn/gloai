package com.yunke.home.model.db.table;
public final class KeywordEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.Date createTime;
    private int id;
    private String name;

    static KeywordEntity()
    {
        com.yunke.home.model.db.table.KeywordEntity.CREATOR = new com.yunke.home.model.db.table.KeywordEntity$Creator();
        return;
    }

    public KeywordEntity(int p2, String p3, java.util.Date p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.createTime = p4;
        return;
    }

    public synthetic KeywordEntity(int p1, String p2, java.util.Date p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.KeywordEntity copy$default(com.yunke.home.model.db.table.KeywordEntity p0, int p1, String p2, java.util.Date p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.createTime;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final java.util.Date component3()
    {
        return this.createTime;
    }

    public final com.yunke.home.model.db.table.KeywordEntity copy(int p1, String p2, java.util.Date p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.model.db.table.KeywordEntity v0_1 = new com.yunke.home.model.db.table.KeywordEntity;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.db.table.KeywordEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.KeywordEntity) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.table.KeywordEntity) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.KeywordEntity) p5).createTime)) {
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
            return 1;
        }
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31);
        int v2_2 = this.createTime;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v4_3 = this.createTime;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("KeywordEntity(id=");
        v2_1.append(v0_0);
        v2_1.append(", name=");
        v2_1.append(v1);
        v2_1.append(", createTime=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.id);
        p1.writeString(this.name);
        p1.writeSerializable(this.createTime);
        return;
    }
}
