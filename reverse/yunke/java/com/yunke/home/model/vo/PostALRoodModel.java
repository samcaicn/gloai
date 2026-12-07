package com.yunke.home.model.vo;
public final class PostALRoodModel {
    private int pageNum;
    private int pageSize;
    private String robotStatus;
    private String robotType;

    public PostALRoodModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public PostALRoodModel(int p2, int p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotStatus");
        this.pageNum = p2;
        this.pageSize = p3;
        this.robotType = p4;
        this.robotStatus = p5;
        return;
    }

    public synthetic PostALRoodModel(int p1, int p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 1;
        }
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = "3";
        }
        if ((p5 & 8) != 0) {
            p4 = "1";
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.PostALRoodModel copy$default(com.yunke.home.model.vo.PostALRoodModel p0, int p1, int p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.pageNum;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.pageSize;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.robotType;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.robotStatus;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.pageNum;
    }

    public final int component2()
    {
        return this.pageSize;
    }

    public final String component3()
    {
        return this.robotType;
    }

    public final String component4()
    {
        return this.robotStatus;
    }

    public final com.yunke.home.model.vo.PostALRoodModel copy(int p1, int p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "robotStatus");
        com.yunke.home.model.vo.PostALRoodModel v0_2 = new com.yunke.home.model.vo.PostALRoodModel;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.PostALRoodModel)) {
                if (this.pageNum == ((com.yunke.home.model.vo.PostALRoodModel) p5).pageNum) {
                    if (this.pageSize == ((com.yunke.home.model.vo.PostALRoodModel) p5).pageSize) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotType, ((com.yunke.home.model.vo.PostALRoodModel) p5).robotType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotStatus, ((com.yunke.home.model.vo.PostALRoodModel) p5).robotStatus)) {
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

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final String getRobotStatus()
    {
        return this.robotStatus;
    }

    public final String getRobotType()
    {
        return this.robotType;
    }

    public int hashCode()
    {
        return ((((((Integer.hashCode(this.pageNum) * 31) + Integer.hashCode(this.pageSize)) * 31) + this.robotType.hashCode()) * 31) + this.robotStatus.hashCode());
    }

    public final void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setRobotStatus(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotStatus = p2;
        return;
    }

    public final void setRobotType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotType = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.pageNum;
        int v1 = this.pageSize;
        String v2 = this.robotType;
        String v5_3 = this.robotStatus;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PostALRoodModel(pageNum=");
        v3_1.append(v0_0);
        v3_1.append(", pageSize=");
        v3_1.append(v1);
        v3_1.append(", robotType=");
        v3_1.append(v2);
        v3_1.append(", robotStatus=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
