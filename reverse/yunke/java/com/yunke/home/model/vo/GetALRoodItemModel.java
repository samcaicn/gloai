package com.yunke.home.model.vo;
public final class GetALRoodItemModel {
    private String id;
    private String robotId;
    private String robotName;
    private final int robotType;

    public GetALRoodItemModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GetALRoodItemModel(String p1, String p2, String p3, int p4)
    {
        this.id = p1;
        this.robotId = p2;
        this.robotName = p3;
        this.robotType = p4;
        return;
    }

    public synthetic GetALRoodItemModel(String p2, String p3, String p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = 3;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.vo.GetALRoodItemModel copy$default(com.yunke.home.model.vo.GetALRoodItemModel p0, String p1, String p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.robotId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.robotName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.robotType;
        }
        return p0.copy(p1, p2, p3, p4);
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

    public final int component4()
    {
        return this.robotType;
    }

    public final com.yunke.home.model.vo.GetALRoodItemModel copy(String p1, String p2, String p3, int p4)
    {
        this = new com.yunke.home.model.vo.GetALRoodItemModel;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GetALRoodItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.vo.GetALRoodItemModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.home.model.vo.GetALRoodItemModel) p5).robotId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotName, ((com.yunke.home.model.vo.GetALRoodItemModel) p5).robotName)) {
                            if (this.robotType == ((com.yunke.home.model.vo.GetALRoodItemModel) p5).robotType) {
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

    public final int getRobotType()
    {
        return this.robotType;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        String v2_0;
        int v0_7 = (v0_6 * 31);
        String v2_2 = this.robotId;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_7 + v2_0) * 31);
        String v2_1 = this.robotName;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (((v0_2 + v1) * 31) + Integer.hashCode(this.robotType));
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
        String v5_3 = this.robotType;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetALRoodItemModel(id=");
        v3_1.append(v0_0);
        v3_1.append(", robotId=");
        v3_1.append(v1);
        v3_1.append(", robotName=");
        v3_1.append(v2);
        v3_1.append(", robotType=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
