package com.yunke.common.net.entity;
public final class TokerProtectListEntity implements x2.b {
    private java.util.List customList;
    private java.util.List employeeList;
    private int employeeProtectSwitch;

    public TokerProtectListEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TokerProtectListEntity(int p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "employeeList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "customList");
        this.employeeProtectSwitch = p2;
        this.employeeList = p3;
        this.customList = p4;
        return;
    }

    public synthetic TokerProtectListEntity(int p1, java.util.List p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p4 & 4) != 0) {
            p3 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TokerProtectListEntity copy$default(com.yunke.common.net.entity.TokerProtectListEntity p0, int p1, java.util.List p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.employeeProtectSwitch;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.employeeList;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.customList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.employeeProtectSwitch;
    }

    public final java.util.List component2()
    {
        return this.employeeList;
    }

    public final java.util.List component3()
    {
        return this.customList;
    }

    public final com.yunke.common.net.entity.TokerProtectListEntity copy(int p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "employeeList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "customList");
        return new com.yunke.common.net.entity.TokerProtectListEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TokerProtectListEntity)) {
                if (this.employeeProtectSwitch == ((com.yunke.common.net.entity.TokerProtectListEntity) p5).employeeProtectSwitch) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.employeeList, ((com.yunke.common.net.entity.TokerProtectListEntity) p5).employeeList)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customList, ((com.yunke.common.net.entity.TokerProtectListEntity) p5).customList)) {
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

    public final java.util.List getCustomList()
    {
        return this.customList;
    }

    public final java.util.List getEmployeeList()
    {
        return this.employeeList;
    }

    public final int getEmployeeProtectSwitch()
    {
        return this.employeeProtectSwitch;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.employeeProtectSwitch) * 31) + this.employeeList.hashCode()) * 31) + this.customList.hashCode());
    }

    public final void setCustomList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customList = p2;
        return;
    }

    public final void setEmployeeList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.employeeList = p2;
        return;
    }

    public final void setEmployeeProtectSwitch(int p1)
    {
        this.employeeProtectSwitch = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TokerProtectListEntity(employeeProtectSwitch=");
        v0_1.append(this.employeeProtectSwitch);
        v0_1.append(", employeeList=");
        v0_1.append(this.employeeList);
        v0_1.append(", customList=");
        v0_1.append(this.customList);
        v0_1.append(41);
        return v0_1.toString();
    }
}
