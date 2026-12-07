package com.yunke.repository.model;
public final class ChooseEnterpriseBodyModelType {
    private String robotId;
    private int robotType;
    private int type;

    public ChooseEnterpriseBodyModelType()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ChooseEnterpriseBodyModelType(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        this.robotId = p2;
        this.type = p3;
        this.robotType = p4;
        return;
    }

    public synthetic ChooseEnterpriseBodyModelType(String p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "";
        }
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 2;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.ChooseEnterpriseBodyModelType copy$default(com.yunke.repository.model.ChooseEnterpriseBodyModelType p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.robotId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.robotType;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final int component2()
    {
        return this.type;
    }

    public final int component3()
    {
        return this.robotType;
    }

    public final com.yunke.repository.model.ChooseEnterpriseBodyModelType copy(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        return new com.yunke.repository.model.ChooseEnterpriseBodyModelType(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ChooseEnterpriseBodyModelType)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.ChooseEnterpriseBodyModelType) p5).robotId)) {
                    if (this.type == ((com.yunke.repository.model.ChooseEnterpriseBodyModelType) p5).type) {
                        if (this.robotType == ((com.yunke.repository.model.ChooseEnterpriseBodyModelType) p5).robotType) {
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

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final int getRobotType()
    {
        return this.robotType;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((this.robotId.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.robotType));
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

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robotId;
        int v1 = this.type;
        int v2 = this.robotType;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChooseEnterpriseBodyModelType(robotId=");
        v3_1.append(v0_0);
        v3_1.append(", type=");
        v3_1.append(v1);
        v3_1.append(", robotType=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
