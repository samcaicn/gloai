package com.yunke.home.model.vo;
public final class EnterpriseAiContentModel {
    private String career;
    private String name;
    private String phone;

    public EnterpriseAiContentModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public EnterpriseAiContentModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "career");
        this.name = p2;
        this.phone = p3;
        this.career = p4;
        return;
    }

    public synthetic EnterpriseAiContentModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.EnterpriseAiContentModel copy$default(com.yunke.home.model.vo.EnterpriseAiContentModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.phone;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.career;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.phone;
    }

    public final String component3()
    {
        return this.career;
    }

    public final com.yunke.home.model.vo.EnterpriseAiContentModel copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "career");
        com.yunke.home.model.vo.EnterpriseAiContentModel v0_3 = new com.yunke.home.model.vo.EnterpriseAiContentModel;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.EnterpriseAiContentModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.EnterpriseAiContentModel) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.home.model.vo.EnterpriseAiContentModel) p5).phone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.career, ((com.yunke.home.model.vo.EnterpriseAiContentModel) p5).career)) {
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

    public final String getCareer()
    {
        return this.career;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public int hashCode()
    {
        return ((((this.name.hashCode() * 31) + this.phone.hashCode()) * 31) + this.career.hashCode());
    }

    public final void setCareer(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.career = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPhone(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.phone = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.phone;
        String v4_3 = this.career;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("EnterpriseAiContentModel(name=");
        v2_1.append(v0_0);
        v2_1.append(", phone=");
        v2_1.append(v1);
        v2_1.append(", career=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
