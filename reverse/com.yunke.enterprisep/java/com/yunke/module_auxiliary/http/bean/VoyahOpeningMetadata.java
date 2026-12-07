package com.yunke.module_auxiliary.http.bean;
public final class VoyahOpeningMetadata implements java.io.Serializable {
    private final String company_code;
    private final boolean is_opening;
    private final String phone;
    private final String user_id;

    public VoyahOpeningMetadata(String p2, String p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "company_code");
        this.user_id = p2;
        this.phone = p3;
        this.is_opening = p4;
        this.company_code = p5;
        return;
    }

    public synthetic VoyahOpeningMetadata(String p1, String p2, boolean p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 1;
        }
        if ((p5 & 8) != 0) {
            p4 = "voyah";
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata copy$default(com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata p0, String p1, String p2, boolean p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.user_id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.phone;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.is_opening;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.company_code;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.user_id;
    }

    public final String component2()
    {
        return this.phone;
    }

    public final boolean component3()
    {
        return this.is_opening;
    }

    public final String component4()
    {
        return this.company_code;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata copy(String p2, String p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "company_code");
        return new com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata) p5).user_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata) p5).phone)) {
                        if (this.is_opening == ((com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata) p5).is_opening) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata) p5).company_code)) {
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

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public int hashCode()
    {
        return (this.company_code.hashCode() + ((Boolean.hashCode(this.is_opening) + androidx.constraintlayout.core.motion.utils.a.d(this.phone, (this.user_id.hashCode() * 31), 31)) * 31));
    }

    public final boolean is_opening()
    {
        return this.is_opening;
    }

    public String toString()
    {
        boolean v2 = this.is_opening;
        String v3 = this.company_code;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("VoyahOpeningMetadata(user_id=", this.user_id, ", phone=", this.phone, ", is_opening=");
        v0_2.append(v2);
        v0_2.append(", company_code=");
        v0_2.append(v3);
        v0_2.append(")");
        return v0_2.toString();
    }
}
