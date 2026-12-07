package com.yunke.rpa.business.scripts.aiimg.model;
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

    public static synthetic com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel copy$default(com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel p0, String p1, int p2, Object p3)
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

    public final com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "company_code");
        com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel v0_1 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel) p4).company_code)) {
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
        String v2_1 = this.company_code;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("AiVisionContentItemModel(company_code=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
