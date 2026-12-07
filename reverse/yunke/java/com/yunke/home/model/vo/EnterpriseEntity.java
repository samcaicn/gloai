package com.yunke.home.model.vo;
public final class EnterpriseEntity {
    private String alert;
    private String create_user_id;
    private String icon;
    private String introduction;
    private boolean isChoose;
    private String name;
    private int robotType;
    private String robot_id;
    private String update_time;
    private int user_status;

    public EnterpriseEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public EnterpriseEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, int p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "create_user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "update_time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "introduction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "alert");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "icon");
        this.robot_id = p2;
        this.name = p3;
        this.create_user_id = p4;
        this.update_time = p5;
        this.introduction = p6;
        this.alert = p7;
        this.icon = p8;
        this.isChoose = p9;
        this.user_status = p10;
        this.robotType = p11;
        return;
    }

    public synthetic EnterpriseEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, int p10, int p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p2 = "";
        }
        if ((p12 & 2) != 0) {
            p3 = "";
        }
        if ((p12 & 4) != 0) {
            p4 = "";
        }
        if ((p12 & 8) != 0) {
            p5 = "";
        }
        if ((p12 & 16) != 0) {
            p6 = "";
        }
        if ((p12 & 32) != 0) {
            p7 = "";
        }
        if ((p12 & 64) != 0) {
            p8 = "";
        }
        if ((p12 & 128) != 0) {
            p9 = 0;
        }
        if ((p12 & 256) != 0) {
            p10 = -1;
        }
        if ((p12 & 512) != 0) {
            p11 = 2;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.home.model.vo.EnterpriseEntity copy$default(com.yunke.home.model.vo.EnterpriseEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, int p9, int p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.robot_id;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.create_user_id;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.update_time;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.introduction;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.alert;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.icon;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.isChoose;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.user_status;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.robotType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.robot_id;
    }

    public final int component10()
    {
        return this.robotType;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.create_user_id;
    }

    public final String component4()
    {
        return this.update_time;
    }

    public final String component5()
    {
        return this.introduction;
    }

    public final String component6()
    {
        return this.alert;
    }

    public final String component7()
    {
        return this.icon;
    }

    public final boolean component8()
    {
        return this.isChoose;
    }

    public final int component9()
    {
        return this.user_status;
    }

    public final com.yunke.home.model.vo.EnterpriseEntity copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, boolean p19, int p20, int p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "create_user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "update_time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "introduction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "alert");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "icon");
        return new com.yunke.home.model.vo.EnterpriseEntity(p12, p13, p14, p15, p16, p17, p18, p19, p20, p21);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.EnterpriseEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robot_id, ((com.yunke.home.model.vo.EnterpriseEntity) p5).robot_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.EnterpriseEntity) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.create_user_id, ((com.yunke.home.model.vo.EnterpriseEntity) p5).create_user_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.update_time, ((com.yunke.home.model.vo.EnterpriseEntity) p5).update_time)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.introduction, ((com.yunke.home.model.vo.EnterpriseEntity) p5).introduction)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.alert, ((com.yunke.home.model.vo.EnterpriseEntity) p5).alert)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.home.model.vo.EnterpriseEntity) p5).icon)) {
                                            if (this.isChoose == ((com.yunke.home.model.vo.EnterpriseEntity) p5).isChoose) {
                                                if (this.user_status == ((com.yunke.home.model.vo.EnterpriseEntity) p5).user_status) {
                                                    if (this.robotType == ((com.yunke.home.model.vo.EnterpriseEntity) p5).robotType) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAlert()
    {
        return this.alert;
    }

    public final String getCreate_user_id()
    {
        return this.create_user_id;
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final String getIntroduction()
    {
        return this.introduction;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getRobotType()
    {
        return this.robotType;
    }

    public final String getRobot_id()
    {
        return this.robot_id;
    }

    public final String getUpdate_time()
    {
        return this.update_time;
    }

    public final int getUser_status()
    {
        return this.user_status;
    }

    public int hashCode()
    {
        return ((((((((((((((((((this.robot_id.hashCode() * 31) + this.name.hashCode()) * 31) + this.create_user_id.hashCode()) * 31) + this.update_time.hashCode()) * 31) + this.introduction.hashCode()) * 31) + this.alert.hashCode()) * 31) + this.icon.hashCode()) * 31) + Boolean.hashCode(this.isChoose)) * 31) + Integer.hashCode(this.user_status)) * 31) + Integer.hashCode(this.robotType));
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setAlert(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.alert = p2;
        return;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setCreate_user_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.create_user_id = p2;
        return;
    }

    public final void setIcon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.icon = p2;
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

    public final void setRobotType(int p1)
    {
        this.robotType = p1;
        return;
    }

    public final void setRobot_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robot_id = p2;
        return;
    }

    public final void setUpdate_time(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.update_time = p2;
        return;
    }

    public final void setUser_status(int p1)
    {
        this.user_status = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.robot_id;
        String v1 = this.name;
        String v2 = this.create_user_id;
        String v3 = this.update_time;
        String v4 = this.introduction;
        String v5 = this.alert;
        String v6 = this.icon;
        boolean v7 = this.isChoose;
        int v8 = this.user_status;
        String v11_3 = this.robotType;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("EnterpriseEntity(robot_id=");
        v9_1.append(v0_0);
        v9_1.append(", name=");
        v9_1.append(v1);
        v9_1.append(", create_user_id=");
        v9_1.append(v2);
        v9_1.append(", update_time=");
        v9_1.append(v3);
        v9_1.append(", introduction=");
        v9_1.append(v4);
        v9_1.append(", alert=");
        v9_1.append(v5);
        v9_1.append(", icon=");
        v9_1.append(v6);
        v9_1.append(", isChoose=");
        v9_1.append(v7);
        v9_1.append(", user_status=");
        v9_1.append(v8);
        v9_1.append(", robotType=");
        v9_1.append(v11_3);
        v9_1.append(")");
        return v9_1.toString();
    }
}
