package com.yunke.repository.db.table;
public final class HomeAddressModel {
    private final String labelName;
    private final int userCount;

    public HomeAddressModel(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labelName");
        this.labelName = p2;
        this.userCount = p3;
        return;
    }

    public synthetic HomeAddressModel(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.db.table.HomeAddressModel copy$default(com.yunke.repository.db.table.HomeAddressModel p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.labelName;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.userCount;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.labelName;
    }

    public final int component2()
    {
        return this.userCount;
    }

    public final com.yunke.repository.db.table.HomeAddressModel copy(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labelName");
        return new com.yunke.repository.db.table.HomeAddressModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.HomeAddressModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.labelName, ((com.yunke.repository.db.table.HomeAddressModel) p5).labelName)) {
                    if (this.userCount == ((com.yunke.repository.db.table.HomeAddressModel) p5).userCount) {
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
            return 1;
        }
    }

    public final String getLabelName()
    {
        return this.labelName;
    }

    public final int getUserCount()
    {
        return this.userCount;
    }

    public int hashCode()
    {
        return ((this.labelName.hashCode() * 31) + Integer.hashCode(this.userCount));
    }

    public String toString()
    {
        String v0_0 = this.labelName;
        int v1 = this.userCount;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("HomeAddressModel(labelName=");
        v2_1.append(v0_0);
        v2_1.append(", userCount=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
