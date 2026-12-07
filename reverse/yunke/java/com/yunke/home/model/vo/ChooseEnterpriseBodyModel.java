package com.yunke.home.model.vo;
public final class ChooseEnterpriseBodyModel {
    private String robot_id;
    private String use_status;

    public ChooseEnterpriseBodyModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ChooseEnterpriseBodyModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "use_status");
        this.robot_id = p2;
        this.use_status = p3;
        return;
    }

    public synthetic ChooseEnterpriseBodyModel(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = "1";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseEnterpriseBodyModel copy$default(com.yunke.home.model.vo.ChooseEnterpriseBodyModel p0, String p1, String p2, int p3, Object p4)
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

    public final String component2()
    {
        return this.use_status;
    }

    public final com.yunke.home.model.vo.ChooseEnterpriseBodyModel copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "use_status");
        com.yunke.home.model.vo.ChooseEnterpriseBodyModel v0_2 = new com.yunke.home.model.vo.ChooseEnterpriseBodyModel;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChooseEnterpriseBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robot_id, ((com.yunke.home.model.vo.ChooseEnterpriseBodyModel) p5).robot_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.use_status, ((com.yunke.home.model.vo.ChooseEnterpriseBodyModel) p5).use_status)) {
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

    public final String getUse_status()
    {
        return this.use_status;
    }

    public int hashCode()
    {
        return ((this.robot_id.hashCode() * 31) + this.use_status.hashCode());
    }

    public final void setRobot_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robot_id = p2;
        return;
    }

    public final void setUse_status(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.use_status = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robot_id;
        String v3_1 = this.use_status;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ChooseEnterpriseBodyModel(robot_id=");
        v1_1.append(v0_0);
        v1_1.append(", use_status=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
