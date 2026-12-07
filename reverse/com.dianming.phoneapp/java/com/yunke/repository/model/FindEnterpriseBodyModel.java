package com.yunke.repository.model;
public final class FindEnterpriseBodyModel {
    private String robot_id;
    private int use_status;

    public FindEnterpriseBodyModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public FindEnterpriseBodyModel(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        this.robot_id = p2;
        this.use_status = p3;
        return;
    }

    public synthetic FindEnterpriseBodyModel(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.FindEnterpriseBodyModel copy$default(com.yunke.repository.model.FindEnterpriseBodyModel p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.robot_id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.use_status;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.robot_id;
    }

    public final int component2()
    {
        return this.use_status;
    }

    public final com.yunke.repository.model.FindEnterpriseBodyModel copy(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        return new com.yunke.repository.model.FindEnterpriseBodyModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.FindEnterpriseBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robot_id, ((com.yunke.repository.model.FindEnterpriseBodyModel) p5).robot_id)) {
                    if (this.use_status == ((com.yunke.repository.model.FindEnterpriseBodyModel) p5).use_status) {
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

    public final String getRobot_id()
    {
        return this.robot_id;
    }

    public final int getUse_status()
    {
        return this.use_status;
    }

    public int hashCode()
    {
        return ((this.robot_id.hashCode() * 31) + Integer.hashCode(this.use_status));
    }

    public final void setRobot_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robot_id = p2;
        return;
    }

    public final void setUse_status(int p1)
    {
        this.use_status = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robot_id;
        int v1 = this.use_status;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("FindEnterpriseBodyModel(robot_id=");
        v2_1.append(v0_0);
        v2_1.append(", use_status=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
