package com.yunke.module_auxiliary.http.bean;
public final class AnalysisBean implements java.io.Serializable {
    private final java.util.List choices;
    private final String id;

    public AnalysisBean(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.choices = p3;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.AnalysisBean copy$default(com.yunke.module_auxiliary.http.bean.AnalysisBean p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.choices;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final java.util.List component2()
    {
        return this.choices;
    }

    public final com.yunke.module_auxiliary.http.bean.AnalysisBean copy(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.module_auxiliary.http.bean.AnalysisBean(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.AnalysisBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_auxiliary.http.bean.AnalysisBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.choices, ((com.yunke.module_auxiliary.http.bean.AnalysisBean) p5).choices)) {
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

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_2 = (this.id.hashCode() * 31);
        int v1_0 = this.choices;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (v0_2 + v1_1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        java.util.List v1 = this.choices;
        StringBuilder v2_1 = new StringBuilder("AnalysisBean(id=");
        v2_1.append(v0_0);
        v2_1.append(", choices=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
