package com.yunke.api.home.model;
public final class PostInsertNumber {
    private String description;
    private String logo;
    private String name;
    private int personCreate;
    private String robotId;
    private int robotType;

    public PostInsertNumber()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public PostInsertNumber(String p2, String p3, String p4, String p5, int p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "description");
        this.robotId = p2;
        this.name = p3;
        this.description = p4;
        this.logo = p5;
        this.personCreate = p6;
        this.robotType = p7;
        return;
    }

    public synthetic PostInsertNumber(String p2, String p3, String p4, String p5, int p6, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 5;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.api.home.model.PostInsertNumber copy$default(com.yunke.api.home.model.PostInsertNumber p0, String p1, String p2, String p3, String p4, int p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.robotId;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.description;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.logo;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.personCreate;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.robotType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.description;
    }

    public final String component4()
    {
        return this.logo;
    }

    public final int component5()
    {
        return this.personCreate;
    }

    public final int component6()
    {
        return this.robotType;
    }

    public final com.yunke.api.home.model.PostInsertNumber copy(String p8, String p9, String p10, String p11, int p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "description");
        return new com.yunke.api.home.model.PostInsertNumber(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.PostInsertNumber)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.api.home.model.PostInsertNumber) p5).robotId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.home.model.PostInsertNumber) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.api.home.model.PostInsertNumber) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.logo, ((com.yunke.api.home.model.PostInsertNumber) p5).logo)) {
                                if (this.personCreate == ((com.yunke.api.home.model.PostInsertNumber) p5).personCreate) {
                                    if (this.robotType == ((com.yunke.api.home.model.PostInsertNumber) p5).robotType) {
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
            return 1;
        }
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getLogo()
    {
        return this.logo;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getPersonCreate()
    {
        return this.personCreate;
    }

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final int getRobotType()
    {
        return this.robotType;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.robotId.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31);
        int v1_1 = this.logo;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (((((v0_2 + v1_2) * 31) + Integer.hashCode(this.personCreate)) * 31) + Integer.hashCode(this.robotType));
    }

    public final void setDescription(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.description = p2;
        return;
    }

    public final void setLogo(String p1)
    {
        this.logo = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPersonCreate(int p1)
    {
        this.personCreate = p1;
        return;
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

    public String toString()
    {
        String v0_0 = this.robotId;
        String v1 = this.name;
        String v2 = this.description;
        String v3 = this.logo;
        int v4 = this.personCreate;
        String v7_3 = this.robotType;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("PostInsertNumber(robotId=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", description=");
        v5_1.append(v2);
        v5_1.append(", logo=");
        v5_1.append(v3);
        v5_1.append(", personCreate=");
        v5_1.append(v4);
        v5_1.append(", robotType=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
