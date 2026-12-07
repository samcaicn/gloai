package com.yunke.repository.model;
public final class ChooseEnterpriseBodyNewModel {
    private String robotId;
    private int robotType;

    public ChooseEnterpriseBodyNewModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ChooseEnterpriseBodyNewModel(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        this.robotId = p2;
        this.robotType = p3;
        return;
    }

    public synthetic ChooseEnterpriseBodyNewModel(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 2;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.ChooseEnterpriseBodyNewModel copy$default(com.yunke.repository.model.ChooseEnterpriseBodyNewModel p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.robotId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.robotType;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final int component2()
    {
        return this.robotType;
    }

    public final com.yunke.repository.model.ChooseEnterpriseBodyNewModel copy(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        return new com.yunke.repository.model.ChooseEnterpriseBodyNewModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ChooseEnterpriseBodyNewModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.ChooseEnterpriseBodyNewModel) p5).robotId)) {
                    if (this.robotType == ((com.yunke.repository.model.ChooseEnterpriseBodyNewModel) p5).robotType) {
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

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final int getRobotType()
    {
        return this.robotType;
    }

    public int hashCode()
    {
        return ((this.robotId.hashCode() * 31) + Integer.hashCode(this.robotType));
    }

    public final void setRobotId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotId = p2;
        return;
    }

    public final void setRobotType(int p1)
    {
        this.robotType = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robotId;
        int v1 = this.robotType;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ChooseEnterpriseBodyNewModel(robotId=");
        v2_1.append(v0_0);
        v2_1.append(", robotType=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
