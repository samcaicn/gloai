package com.yunke.home.model.response;
public final class BusinessChatResponse {
    private final java.util.List choices;
    private final com.yunke.home.model.response.BusinessChatResponseMetadata metadata;
    private final String model;

    public BusinessChatResponse(String p2, java.util.List p3, com.yunke.home.model.response.BusinessChatResponseMetadata p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "choices");
        this.model = p2;
        this.choices = p3;
        this.metadata = p4;
        return;
    }

    public synthetic BusinessChatResponse(String p1, java.util.List p2, com.yunke.home.model.response.BusinessChatResponseMetadata p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.response.BusinessChatResponse copy$default(com.yunke.home.model.response.BusinessChatResponse p0, String p1, java.util.List p2, com.yunke.home.model.response.BusinessChatResponseMetadata p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.model;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.choices;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.metadata;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.model;
    }

    public final java.util.List component2()
    {
        return this.choices;
    }

    public final com.yunke.home.model.response.BusinessChatResponseMetadata component3()
    {
        return this.metadata;
    }

    public final com.yunke.home.model.response.BusinessChatResponse copy(String p1, java.util.List p2, com.yunke.home.model.response.BusinessChatResponseMetadata p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "choices");
        com.yunke.home.model.response.BusinessChatResponse v0_2 = new com.yunke.home.model.response.BusinessChatResponse;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.BusinessChatResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.home.model.response.BusinessChatResponse) p5).model)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.choices, ((com.yunke.home.model.response.BusinessChatResponse) p5).choices)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.home.model.response.BusinessChatResponse) p5).metadata)) {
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

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public final com.yunke.home.model.response.BusinessChatResponseMetadata getMetadata()
    {
        return this.metadata;
    }

    public final String getModel()
    {
        return this.model;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((this.model.hashCode() * 31) + this.choices.hashCode()) * 31);
        int v2_2 = this.metadata;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.model;
        java.util.List v1 = this.choices;
        String v4_3 = this.metadata;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("BusinessChatResponse(model=");
        v2_1.append(v0_0);
        v2_1.append(", choices=");
        v2_1.append(v1);
        v2_1.append(", metadata=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
