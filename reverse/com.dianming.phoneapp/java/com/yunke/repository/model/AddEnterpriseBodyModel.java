package com.yunke.repository.model;
public final class AddEnterpriseBodyModel {
    private int created_type;
    private String introduction;
    private String name;
    private String robot_id;

    public AddEnterpriseBodyModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public AddEnterpriseBodyModel(String p2, int p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "introduction");
        this.robot_id = p2;
        this.created_type = p3;
        this.name = p4;
        this.introduction = p5;
        return;
    }

    public synthetic AddEnterpriseBodyModel(String p2, int p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.AddEnterpriseBodyModel copy$default(com.yunke.repository.model.AddEnterpriseBodyModel p0, String p1, int p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.robot_id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.created_type;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.introduction;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.robot_id;
    }

    public final int component2()
    {
        return this.created_type;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.introduction;
    }

    public final com.yunke.repository.model.AddEnterpriseBodyModel copy(String p2, int p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "introduction");
        return new com.yunke.repository.model.AddEnterpriseBodyModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AddEnterpriseBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robot_id, ((com.yunke.repository.model.AddEnterpriseBodyModel) p5).robot_id)) {
                    if (this.created_type == ((com.yunke.repository.model.AddEnterpriseBodyModel) p5).created_type) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.AddEnterpriseBodyModel) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.introduction, ((com.yunke.repository.model.AddEnterpriseBodyModel) p5).introduction)) {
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

    public final String getIntroduction()
    {
        return this.introduction;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRobot_id()
    {
        return this.robot_id;
    }

    public int hashCode()
    {
        return ((((((this.robot_id.hashCode() * 31) + Integer.hashCode(this.created_type)) * 31) + this.name.hashCode()) * 31) + this.introduction.hashCode());
    }

    public final void setCreated_type(int p1)
    {
        this.created_type = p1;
        return;
    }

    public final void setIntroduction(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.introduction = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setRobot_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robot_id = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robot_id;
        int v1 = this.created_type;
        String v2 = this.name;
        String v3 = this.introduction;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AddEnterpriseBodyModel(robot_id=");
        v4_1.append(v0_0);
        v4_1.append(", created_type=");
        v4_1.append(v1);
        v4_1.append(", name=");
        v4_1.append(v2);
        v4_1.append(", introduction=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
