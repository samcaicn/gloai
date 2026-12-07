package com.yunke.api.home.model;
public final class PublicVoiceSearchFields {
    private final java.util.List ages;
    private final java.util.List categories;
    private final java.util.List genders;
    private final java.util.List languages;

    public PublicVoiceSearchFields()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public PublicVoiceSearchFields(java.util.List p1, java.util.List p2, java.util.List p3, java.util.List p4)
    {
        this.genders = p1;
        this.ages = p2;
        this.languages = p3;
        this.categories = p4;
        return;
    }

    public synthetic PublicVoiceSearchFields(java.util.List p2, java.util.List p3, java.util.List p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.api.home.model.PublicVoiceSearchFields copy$default(com.yunke.api.home.model.PublicVoiceSearchFields p0, java.util.List p1, java.util.List p2, java.util.List p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.genders;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.ages;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.languages;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.categories;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final java.util.List component1()
    {
        return this.genders;
    }

    public final java.util.List component2()
    {
        return this.ages;
    }

    public final java.util.List component3()
    {
        return this.languages;
    }

    public final java.util.List component4()
    {
        return this.categories;
    }

    public final com.yunke.api.home.model.PublicVoiceSearchFields copy(java.util.List p1, java.util.List p2, java.util.List p3, java.util.List p4)
    {
        this = new com.yunke.api.home.model.PublicVoiceSearchFields;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.PublicVoiceSearchFields)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.genders, ((com.yunke.api.home.model.PublicVoiceSearchFields) p5).genders)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.ages, ((com.yunke.api.home.model.PublicVoiceSearchFields) p5).ages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.languages, ((com.yunke.api.home.model.PublicVoiceSearchFields) p5).languages)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.categories, ((com.yunke.api.home.model.PublicVoiceSearchFields) p5).categories)) {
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

    public final java.util.List getAges()
    {
        return this.ages;
    }

    public final java.util.List getCategories()
    {
        return this.categories;
    }

    public final java.util.List getGenders()
    {
        return this.genders;
    }

    public final java.util.List getLanguages()
    {
        return this.languages;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.genders;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.ages;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.languages;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v3_1 = this.categories;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.genders;
        java.util.List v1 = this.ages;
        java.util.List v2 = this.languages;
        String v5_3 = this.categories;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PublicVoiceSearchFields(genders=");
        v3_1.append(v0_0);
        v3_1.append(", ages=");
        v3_1.append(v1);
        v3_1.append(", languages=");
        v3_1.append(v2);
        v3_1.append(", categories=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
