package com.yunke.repository.model;
public final class IsChooseEmployeesErrorModel {
    private String errorMsg;
    private String roodType;

    public IsChooseEmployeesErrorModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public IsChooseEmployeesErrorModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "errorMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roodType");
        this.errorMsg = p2;
        this.roodType = p3;
        return;
    }

    public synthetic IsChooseEmployeesErrorModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.IsChooseEmployeesErrorModel copy$default(com.yunke.repository.model.IsChooseEmployeesErrorModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.errorMsg;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.roodType;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.errorMsg;
    }

    public final String component2()
    {
        return this.roodType;
    }

    public final com.yunke.repository.model.IsChooseEmployeesErrorModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "errorMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roodType");
        return new com.yunke.repository.model.IsChooseEmployeesErrorModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.IsChooseEmployeesErrorModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.errorMsg, ((com.yunke.repository.model.IsChooseEmployeesErrorModel) p5).errorMsg)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.roodType, ((com.yunke.repository.model.IsChooseEmployeesErrorModel) p5).roodType)) {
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

    public final String getErrorMsg()
    {
        return this.errorMsg;
    }

    public final String getRoodType()
    {
        return this.roodType;
    }

    public int hashCode()
    {
        return ((this.errorMsg.hashCode() * 31) + this.roodType.hashCode());
    }

    public final void setErrorMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.errorMsg = p2;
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
        String v0_0 = this.errorMsg;
        String v1 = this.roodType;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("IsChooseEmployeesErrorModel(errorMsg=");
        v2_1.append(v0_0);
        v2_1.append(", roodType=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
