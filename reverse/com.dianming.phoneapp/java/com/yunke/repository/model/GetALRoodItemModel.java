package com.yunke.repository.model;
public final class GetALRoodItemModel {
    private String id;
    private String robotId;
    private String robotName;

    public GetALRoodItemModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public GetALRoodItemModel(String p1, String p2, String p3)
    {
        this.id = p1;
        this.robotId = p2;
        this.robotName = p3;
        return;
    }

    public synthetic GetALRoodItemModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.GetALRoodItemModel copy$default(com.yunke.repository.model.GetALRoodItemModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.robotId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.robotName;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.robotId;
    }

    public final String component3()
    {
        return this.robotName;
    }

    public final com.yunke.repository.model.GetALRoodItemModel copy(String p2, String p3, String p4)
    {
        return new com.yunke.repository.model.GetALRoodItemModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetALRoodItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetALRoodItemModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.GetALRoodItemModel) p5).robotId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotName, ((com.yunke.repository.model.GetALRoodItemModel) p5).robotName)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final String getRobotName()
    {
        return this.robotName;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        String v2_0;
        int v0_5 = (v0_4 * 31);
        String v2_2 = this.robotId;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v2_1 = this.robotName;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setRobotId(String p1)
    {
        this.robotId = p1;
        return;
    }

    public final void setRobotName(String p1)
    {
        this.robotName = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.robotId;
        String v2 = this.robotName;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetALRoodItemModel(id=");
        v3_1.append(v0_0);
        v3_1.append(", robotId=");
        v3_1.append(v1);
        v3_1.append(", robotName=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
