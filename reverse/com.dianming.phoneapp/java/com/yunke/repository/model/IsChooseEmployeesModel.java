package com.yunke.repository.model;
public final class IsChooseEmployeesModel {
    private boolean isChoose;
    private String roodId;
    private String roodType;

    public IsChooseEmployeesModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public IsChooseEmployeesModel(String p2, boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roodId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "roodType");
        this.roodId = p2;
        this.isChoose = p3;
        this.roodType = p4;
        return;
    }

    public synthetic IsChooseEmployeesModel(String p2, boolean p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.IsChooseEmployeesModel copy$default(com.yunke.repository.model.IsChooseEmployeesModel p0, String p1, boolean p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.roodId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.isChoose;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.roodType;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.roodId;
    }

    public final boolean component2()
    {
        return this.isChoose;
    }

    public final String component3()
    {
        return this.roodType;
    }

    public final com.yunke.repository.model.IsChooseEmployeesModel copy(String p2, boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roodId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "roodType");
        return new com.yunke.repository.model.IsChooseEmployeesModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.IsChooseEmployeesModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roodId, ((com.yunke.repository.model.IsChooseEmployeesModel) p5).roodId)) {
                    if (this.isChoose == ((com.yunke.repository.model.IsChooseEmployeesModel) p5).isChoose) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roodType, ((com.yunke.repository.model.IsChooseEmployeesModel) p5).roodType)) {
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

    public final String getRoodId()
    {
        return this.roodId;
    }

    public final String getRoodType()
    {
        return this.roodType;
    }

    public int hashCode()
    {
        int vtmp1 = this.roodId.hashCode();
        int v1_1 = this.isChoose;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((((vtmp1 * 31) + v1_1) * 31) + this.roodType.hashCode());
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setRoodId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roodId = p2;
        return;
    }

    public final void setRoodType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roodType = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.roodId;
        boolean v1 = this.isChoose;
        String v2 = this.roodType;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("IsChooseEmployeesModel(roodId=");
        v3_1.append(v0_0);
        v3_1.append(", isChoose=");
        v3_1.append(v1);
        v3_1.append(", roodType=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
