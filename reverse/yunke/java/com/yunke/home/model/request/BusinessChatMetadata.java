package com.yunke.home.model.request;
public final class BusinessChatMetadata {
    private final String business_id;
    private final String company_code;
    private final String conversation_id;
    private final int max_length;
    private final String user_id;

    public BusinessChatMetadata(String p2, int p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "business_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "user_id");
        this.company_code = p2;
        this.max_length = p3;
        this.conversation_id = p4;
        this.business_id = p5;
        this.user_id = p6;
        return;
    }

    public synthetic BusinessChatMetadata(String p7, int p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.home.model.request.BusinessChatMetadata copy$default(com.yunke.home.model.request.BusinessChatMetadata p0, String p1, int p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.company_code;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.max_length;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.conversation_id;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.business_id;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.user_id;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.company_code;
    }

    public final int component2()
    {
        return this.max_length;
    }

    public final String component3()
    {
        return this.conversation_id;
    }

    public final String component4()
    {
        return this.business_id;
    }

    public final String component5()
    {
        return this.user_id;
    }

    public final com.yunke.home.model.request.BusinessChatMetadata copy(String p7, int p8, String p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "business_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "user_id");
        return new com.yunke.home.model.request.BusinessChatMetadata(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.BusinessChatMetadata)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.home.model.request.BusinessChatMetadata) p5).company_code)) {
                    if (this.max_length == ((com.yunke.home.model.request.BusinessChatMetadata) p5).max_length) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversation_id, ((com.yunke.home.model.request.BusinessChatMetadata) p5).conversation_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.home.model.request.BusinessChatMetadata) p5).business_id)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.home.model.request.BusinessChatMetadata) p5).user_id)) {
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

    public final String getBusiness_id()
    {
        return this.business_id;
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
        int v1_0;
        int v0_9 = (((this.company_code.hashCode() * 31) + Integer.hashCode(this.max_length)) * 31);
        int v1_5 = this.conversation_id;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((((v0_9 + v1_0) * 31) + this.business_id.hashCode()) * 31) + this.user_id.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.company_code;
        int v1 = this.max_length;
        String v2 = this.conversation_id;
        String v3 = this.business_id;
        String v6_3 = this.user_id;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("BusinessChatMetadata(company_code=");
        v4_1.append(v0_0);
        v4_1.append(", max_length=");
        v4_1.append(v1);
        v4_1.append(", conversation_id=");
        v4_1.append(v2);
        v4_1.append(", business_id=");
        v4_1.append(v3);
        v4_1.append(", user_id=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
