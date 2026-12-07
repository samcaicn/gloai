package com.yunke.guitask.api;
public final class MetaData {
    private final String company_code;
    private final String conversation_id;
    private final int max_length;
    private final String user_id;

    public MetaData(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        this.company_code = p2;
        this.conversation_id = p3;
        this.user_id = p4;
        this.max_length = p5;
        return;
    }

    public synthetic MetaData(String p1, String p2, String p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 5;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.guitask.api.MetaData copy$default(com.yunke.guitask.api.MetaData p0, String p1, String p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.company_code;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.conversation_id;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.user_id;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.max_length;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final String component2()
    {
        return this.conversation_id;
    }

    public final String component3()
    {
        return this.user_id;
    }

    public final int component4()
    {
        return this.max_length;
    }

    public final com.yunke.guitask.api.MetaData copy(String p1, String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "company_code");
        com.yunke.guitask.api.MetaData v0_1 = new com.yunke.guitask.api.MetaData;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.MetaData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.guitask.api.MetaData) p5).company_code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversation_id, ((com.yunke.guitask.api.MetaData) p5).conversation_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.guitask.api.MetaData) p5).user_id)) {
                            if (this.max_length == ((com.yunke.guitask.api.MetaData) p5).max_length) {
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

    public final String getConversation_id()
    {
        return this.conversation_id;
    }

    public final int getMax_length()
    {
        return this.max_length;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public int hashCode()
    {
        String v1_2;
        int v0_7 = (this.company_code.hashCode() * 31);
        String v1_1 = this.conversation_id;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_2 = ((v0_7 + v1_2) * 31);
        String v1_0 = this.user_id;
        if (v1_0 != null) {
            v2 = v1_0.hashCode();
        }
        return (((v0_2 + v2) * 31) + Integer.hashCode(this.max_length));
    }

    public String toString()
    {
        String v0_0 = this.company_code;
        String v1 = this.conversation_id;
        String v2 = this.user_id;
        String v5_3 = this.max_length;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("MetaData(company_code=");
        v3_1.append(v0_0);
        v3_1.append(", conversation_id=");
        v3_1.append(v1);
        v3_1.append(", user_id=");
        v3_1.append(v2);
        v3_1.append(", max_length=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
