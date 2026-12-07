package com.yunke.home.model.vo;
public final class ChooseRobotVO implements java.io.Serializable {
    private boolean isFromOnly;
    private String robotId;
    private String robotName;
    private int robotType;

    public ChooseRobotVO()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public ChooseRobotVO(String p1, int p2, String p3, boolean p4)
    {
        this.robotId = p1;
        this.robotType = p2;
        this.robotName = p3;
        this.isFromOnly = p4;
        return;
    }

    public synthetic ChooseRobotVO(String p2, int p3, String p4, boolean p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 1;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseRobotVO copy$default(com.yunke.home.model.vo.ChooseRobotVO p0, String p1, int p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.robotId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.robotType;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.robotName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.isFromOnly;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final int component2()
    {
        return this.robotType;
    }

    public final String component3()
    {
        return this.robotName;
    }

    public final boolean component4()
    {
        return this.isFromOnly;
    }

    public final com.yunke.home.model.vo.ChooseRobotVO copy(String p1, int p2, String p3, boolean p4)
    {
        this = new com.yunke.home.model.vo.ChooseRobotVO;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChooseRobotVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.home.model.vo.ChooseRobotVO) p5).robotId)) {
                    if (this.robotType == ((com.yunke.home.model.vo.ChooseRobotVO) p5).robotType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotName, ((com.yunke.home.model.vo.ChooseRobotVO) p5).robotName)) {
                            if (this.isFromOnly == ((com.yunke.home.model.vo.ChooseRobotVO) p5).isFromOnly) {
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
        int v0_0 = this.robotId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v0_2 = (((v0_6 * 31) + Integer.hashCode(this.robotType)) * 31);
        String v2_0 = this.robotName;
        if (v2_0 != null) {
            v1 = v2_0.hashCode();
        }
        return (((v0_2 + v1) * 31) + Boolean.hashCode(this.isFromOnly));
    }

    public final boolean isFromOnly()
    {
        return this.isFromOnly;
    }

    public final void setFromOnly(boolean p1)
    {
        this.isFromOnly = p1;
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

    public final void setRobotType(int p1)
    {
        this.robotType = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robotId;
        int v1 = this.robotType;
        String v2 = this.robotName;
        String v5_3 = this.isFromOnly;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChooseRobotVO(robotId=");
        v3_1.append(v0_0);
        v3_1.append(", robotType=");
        v3_1.append(v1);
        v3_1.append(", robotName=");
        v3_1.append(v2);
        v3_1.append(", isFromOnly=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
