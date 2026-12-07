package com.yunke.repository.model;
public final class GetChooseEnterpriseBodyModel implements java.io.Serializable {
    private int hours;
    private int isForceEnable;
    private boolean isModify;
    private String robotId;
    private String robotName;
    private String robotType;
    private int status;
    private int type;

    public GetChooseEnterpriseBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public GetChooseEnterpriseBodyModel(String p2, String p3, int p4, int p5, int p6, int p7, boolean p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "robotType");
        this.robotId = p2;
        this.robotName = p3;
        this.status = p4;
        this.hours = p5;
        this.type = p6;
        this.isForceEnable = p7;
        this.isModify = p8;
        this.robotType = p9;
        return;
    }

    public synthetic GetChooseEnterpriseBodyModel(String p2, String p3, int p4, int p5, int p6, int p7, boolean p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
        if ((p10 & 4) != 0) {
            p4 = 2;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 1;
        }
        if ((p10 & 32) != 0) {
            p7 = -1;
        }
        if ((p10 & 64) != 0) {
            p8 = 1;
        }
        if ((p10 & 128) != 0) {
            p9 = "2";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel copy$default(com.yunke.repository.model.GetChooseEnterpriseBodyModel p0, String p1, String p2, int p3, int p4, int p5, int p6, boolean p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.robotId;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.robotName;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.status;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.hours;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.type;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.isForceEnable;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.isModify;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.robotType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final String component2()
    {
        return this.robotName;
    }

    public final int component3()
    {
        return this.status;
    }

    public final int component4()
    {
        return this.hours;
    }

    public final int component5()
    {
        return this.type;
    }

    public final int component6()
    {
        return this.isForceEnable;
    }

    public final boolean component7()
    {
        return this.isModify;
    }

    public final String component8()
    {
        return this.robotType;
    }

    public final com.yunke.repository.model.GetChooseEnterpriseBodyModel copy(String p11, String p12, int p13, int p14, int p15, int p16, boolean p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "robotType");
        return new com.yunke.repository.model.GetChooseEnterpriseBodyModel(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetChooseEnterpriseBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).robotId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotName, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).robotName)) {
                        if (this.status == ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).status) {
                            if (this.hours == ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).hours) {
                                if (this.type == ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).type) {
                                    if (this.isForceEnable == ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).isForceEnable) {
                                        if (this.isModify == ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).isModify) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotType, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5).robotType)) {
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

    public final int getHours()
    {
        return this.hours;
    }

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final String getRobotName()
    {
        return this.robotName;
    }

    public final String getRobotType()
    {
        return this.robotType;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_8 = ((((((((((this.robotId.hashCode() * 31) + this.robotName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.hours)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.isForceEnable));
        int v1_7 = this.isModify;
        if (v1_7 != 0) {
            v1_7 = 1;
        }
        return ((((v0_8 * 31) + v1_7) * 31) + this.robotType.hashCode());
    }

    public final int isForceEnable()
    {
        return this.isForceEnable;
    }

    public final boolean isModify()
    {
        return this.isModify;
    }

    public final void setForceEnable(int p1)
    {
        this.isForceEnable = p1;
        return;
    }

    public final void setHours(int p1)
    {
        this.hours = p1;
        return;
    }

    public final void setModify(boolean p1)
    {
        this.isModify = p1;
        return;
    }

    public final void setRobotId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotId = p2;
        return;
    }

    public final void setRobotName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotName = p2;
        return;
    }

    public final void setRobotType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotType = p2;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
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
        String v1 = this.robotName;
        int v2 = this.status;
        int v3 = this.hours;
        int v4 = this.type;
        int v5 = this.isForceEnable;
        boolean v6 = this.isModify;
        String v7 = this.robotType;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("GetChooseEnterpriseBodyModel(robotId=");
        v8_1.append(v0_0);
        v8_1.append(", robotName=");
        v8_1.append(v1);
        v8_1.append(", status=");
        v8_1.append(v2);
        v8_1.append(", hours=");
        v8_1.append(v3);
        v8_1.append(", type=");
        v8_1.append(v4);
        v8_1.append(", isForceEnable=");
        v8_1.append(v5);
        v8_1.append(", isModify=");
        v8_1.append(v6);
        v8_1.append(", robotType=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
