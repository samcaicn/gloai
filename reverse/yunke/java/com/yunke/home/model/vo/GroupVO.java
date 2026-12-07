package com.yunke.home.model.vo;
public final class GroupVO implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String groupId;
    private String name;
    private final int type;

    static GroupVO()
    {
        com.yunke.home.model.vo.GroupVO.CREATOR = new com.yunke.home.model.vo.GroupVO$Creator();
        return;
    }

    public GroupVO(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupId");
        this.name = p2;
        this.groupId = p3;
        this.type = p4;
        return;
    }

    public synthetic GroupVO(String p1, String p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.vo.GroupVO copy$default(com.yunke.home.model.vo.GroupVO p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.groupId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.type;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.groupId;
    }

    public final int component3()
    {
        return this.type;
    }

    public final com.yunke.home.model.vo.GroupVO copy(String p1, String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupId");
        com.yunke.home.model.vo.GroupVO v0_2 = new com.yunke.home.model.vo.GroupVO;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GroupVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.GroupVO) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.home.model.vo.GroupVO) p5).groupId)) {
                        if (this.type == ((com.yunke.home.model.vo.GroupVO) p5).type) {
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

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((this.name.hashCode() * 31) + this.groupId.hashCode()) * 31) + Integer.hashCode(this.type));
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.groupId;
        String v4_3 = this.type;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GroupVO(name=");
        v2_1.append(v0_0);
        v2_1.append(", groupId=");
        v2_1.append(v1);
        v2_1.append(", type=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.name);
        p1.writeString(this.groupId);
        p1.writeInt(this.type);
        return;
    }
}
