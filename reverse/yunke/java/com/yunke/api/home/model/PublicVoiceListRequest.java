package com.yunke.api.home.model;
public final class PublicVoiceListRequest {
    private final String age;
    private final String category;
    private final String gender;
    private final String language;
    private final String name;

    public PublicVoiceListRequest()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public PublicVoiceListRequest(String p1, String p2, String p3, String p4, String p5)
    {
        this.name = p1;
        this.gender = p2;
        this.age = p3;
        this.language = p4;
        this.category = p5;
        return;
    }

    public synthetic PublicVoiceListRequest(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.api.home.model.PublicVoiceListRequest copy$default(com.yunke.api.home.model.PublicVoiceListRequest p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.gender;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.age;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.language;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.category;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.gender;
    }

    public final String component3()
    {
        return this.age;
    }

    public final String component4()
    {
        return this.language;
    }

    public final String component5()
    {
        return this.category;
    }

    public final com.yunke.api.home.model.PublicVoiceListRequest copy(String p1, String p2, String p3, String p4, String p5)
    {
        return new com.yunke.api.home.model.PublicVoiceListRequest(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.PublicVoiceListRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.home.model.PublicVoiceListRequest) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.gender, ((com.yunke.api.home.model.PublicVoiceListRequest) p5).gender)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.age, ((com.yunke.api.home.model.PublicVoiceListRequest) p5).age)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.language, ((com.yunke.api.home.model.PublicVoiceListRequest) p5).language)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.category, ((com.yunke.api.home.model.PublicVoiceListRequest) p5).category)) {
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
            return 1;
        }
    }

    public final String getAge()
    {
        return this.age;
    }

    public final String getCategory()
    {
        return this.category;
    }

    public final String getGender()
    {
        return this.gender;
    }

    public final String getLanguage()
    {
        return this.language;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.name;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.gender;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.age;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.language;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.category;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.gender;
        String v2 = this.age;
        String v3 = this.language;
        String v6_3 = this.category;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("PublicVoiceListRequest(name=");
        v4_1.append(v0_0);
        v4_1.append(", gender=");
        v4_1.append(v1);
        v4_1.append(", age=");
        v4_1.append(v2);
        v4_1.append(", language=");
        v4_1.append(v3);
        v4_1.append(", category=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
