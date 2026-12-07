package com.yunke.repository.model;
public final class AiVisionContentItemModel {
    private String company_code;

    public AiVisionContentItemModel()
    {
        this(0, 1, 0);
        return;
    }

    public AiVisionContentItemModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        this.company_code = p2;
        return;
    }

    public synthetic AiVisionContentItemModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "eym3mb";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionContentItemModel copy$default(com.yunke.repository.model.AiVisionContentItemModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.company_code;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final com.yunke.repository.model.AiVisionContentItemModel copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        return new com.yunke.repository.model.AiVisionContentItemModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.AiVisionContentItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.AiVisionContentItemModel) p4).company_code)) {
                    return 1;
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

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public int hashCode()
    {
        return this.company_code.hashCode();
    }

    public final void setCompany_code(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.company_code = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.company_code;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("AiVisionContentItemModel(company_code=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
