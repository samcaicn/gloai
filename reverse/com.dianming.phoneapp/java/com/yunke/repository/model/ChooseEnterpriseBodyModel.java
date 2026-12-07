package com.yunke.repository.model;
public final class ChooseEnterpriseBodyModel {
    private String robotId;

    public ChooseEnterpriseBodyModel()
    {
        this(0, 1, 0);
        return;
    }

    public ChooseEnterpriseBodyModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        this.robotId = p2;
        return;
    }

    public synthetic ChooseEnterpriseBodyModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.ChooseEnterpriseBodyModel copy$default(com.yunke.repository.model.ChooseEnterpriseBodyModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.robotId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final com.yunke.repository.model.ChooseEnterpriseBodyModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        return new com.yunke.repository.model.ChooseEnterpriseBodyModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.ChooseEnterpriseBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.ChooseEnterpriseBodyModel) p4).robotId)) {
                    return 1;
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

    public int hashCode()
    {
        return this.robotId.hashCode();
    }

    public final void setRobotId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotId = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robotId;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ChooseEnterpriseBodyModel(robotId=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
