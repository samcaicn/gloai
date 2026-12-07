package com.yunke.home.model.vo;
public final class RelationBodyModel {
    private int created_type;
    private String other_id;
    private String robot_id;
    private int type;

    public RelationBodyModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public RelationBodyModel(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "other_id");
        this.robot_id = p2;
        this.other_id = p3;
        this.type = p4;
        this.created_type = p5;
        return;
    }

    public synthetic RelationBodyModel(String p2, String p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "1";
        }
        if ((p6 & 4) != 0) {
            p4 = 1;
        }
        if ((p6 & 8) != 0) {
            p5 = 1;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.vo.RelationBodyModel copy$default(com.yunke.home.model.vo.RelationBodyModel p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.robot_id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.other_id;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.created_type;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.robot_id;
    }

    public final String component2()
    {
        return this.other_id;
    }

    public final int component3()
    {
        return this.type;
    }

    public final int component4()
    {
        return this.created_type;
    }

    public final com.yunke.home.model.vo.RelationBodyModel copy(String p1, String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "other_id");
        com.yunke.home.model.vo.RelationBodyModel v0_2 = new com.yunke.home.model.vo.RelationBodyModel;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.RelationBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robot_id, ((com.yunke.home.model.vo.RelationBodyModel) p5).robot_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.other_id, ((com.yunke.home.model.vo.RelationBodyModel) p5).other_id)) {
                        if (this.type == ((com.yunke.home.model.vo.RelationBodyModel) p5).type) {
                            if (this.created_type == ((com.yunke.home.model.vo.RelationBodyModel) p5).created_type) {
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

    public final int getCreated_type()
    {
        return this.created_type;
    }

    public final String getOther_id()
    {
        return this.other_id;
    }

    public final String getRobot_id()
    {
        return this.robot_id;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((this.robot_id.hashCode() * 31) + this.other_id.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.created_type));
    }

    public final void setCreated_type(int p1)
    {
        this.created_type = p1;
        return;
    }

    public final void setOther_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.other_id = p2;
        return;
    }

    public final void setRobot_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robot_id = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robot_id;
        String v1 = this.other_id;
        int v2 = this.type;
        String v5_3 = this.created_type;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("RelationBodyModel(robot_id=");
        v3_1.append(v0_0);
        v3_1.append(", other_id=");
        v3_1.append(v1);
        v3_1.append(", type=");
        v3_1.append(v2);
        v3_1.append(", created_type=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
