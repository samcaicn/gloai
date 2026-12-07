package com.yunke.home.model.vo;
public final class IsChooseEmployeesModel {
    private boolean isChoose;
    private String roodId;

    public IsChooseEmployeesModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public IsChooseEmployeesModel(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roodId");
        this.roodId = p2;
        this.isChoose = p3;
        return;
    }

    public synthetic IsChooseEmployeesModel(String p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.vo.IsChooseEmployeesModel copy$default(com.yunke.home.model.vo.IsChooseEmployeesModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.roodId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.isChoose;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.roodId;
    }

    public final boolean component2()
    {
        return this.isChoose;
    }

    public final com.yunke.home.model.vo.IsChooseEmployeesModel copy(String p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "roodId");
        com.yunke.home.model.vo.IsChooseEmployeesModel v0_1 = new com.yunke.home.model.vo.IsChooseEmployeesModel;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.IsChooseEmployeesModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roodId, ((com.yunke.home.model.vo.IsChooseEmployeesModel) p5).roodId)) {
                    if (this.isChoose == ((com.yunke.home.model.vo.IsChooseEmployeesModel) p5).isChoose) {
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
            return 1;
        }
    }

    public final String getRoodId()
    {
        return this.roodId;
    }

    public int hashCode()
    {
        return ((this.roodId.hashCode() * 31) + Boolean.hashCode(this.isChoose));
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

    public String toString()
    {
        String v0_0 = this.roodId;
        String v3_1 = this.isChoose;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("IsChooseEmployeesModel(roodId=");
        v1_1.append(v0_0);
        v1_1.append(", isChoose=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
