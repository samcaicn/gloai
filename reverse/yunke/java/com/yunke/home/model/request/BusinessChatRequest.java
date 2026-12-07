package com.yunke.home.model.request;
public final class BusinessChatRequest {
    private final java.util.List messages;
    private final com.yunke.home.model.request.BusinessChatMetadata metadata;
    private final String model;
    private final boolean stream;
    private final double temperature;

    public BusinessChatRequest(java.util.List p2, com.yunke.home.model.request.BusinessChatMetadata p3, String p4, boolean p5, double p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "metadata");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        this.messages = p2;
        this.metadata = p3;
        this.model = p4;
        this.stream = p5;
        this.temperature = p6;
        return;
    }

    public synthetic BusinessChatRequest(java.util.List p8, com.yunke.home.model.request.BusinessChatMetadata p9, String p10, boolean p11, double p12, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = 4604480259023595110;
        }
        this(p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.home.model.request.BusinessChatRequest copy$default(com.yunke.home.model.request.BusinessChatRequest p0, java.util.List p1, com.yunke.home.model.request.BusinessChatMetadata p2, String p3, boolean p4, double p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.messages;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.metadata;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.model;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.stream;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.temperature;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final java.util.List component1()
    {
        return this.messages;
    }

    public final com.yunke.home.model.request.BusinessChatMetadata component2()
    {
        return this.metadata;
    }

    public final String component3()
    {
        return this.model;
    }

    public final boolean component4()
    {
        return this.stream;
    }

    public final double component5()
    {
        return this.temperature;
    }

    public final com.yunke.home.model.request.BusinessChatRequest copy(java.util.List p8, com.yunke.home.model.request.BusinessChatMetadata p9, String p10, boolean p11, double p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "metadata");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        return new com.yunke.home.model.request.BusinessChatRequest(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.home.model.request.BusinessChatRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.home.model.request.BusinessChatRequest) p6).messages)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.home.model.request.BusinessChatRequest) p6).metadata)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.home.model.request.BusinessChatRequest) p6).model)) {
                            if (this.stream == ((com.yunke.home.model.request.BusinessChatRequest) p6).stream) {
                                if (Double.compare(this.temperature, ((com.yunke.home.model.request.BusinessChatRequest) p6).temperature) == 0) {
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

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final com.yunke.home.model.request.BusinessChatMetadata getMetadata()
    {
        return this.metadata;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final boolean getStream()
    {
        return this.stream;
    }

    public final double getTemperature()
    {
        return this.temperature;
    }

    public int hashCode()
    {
        return ((((((((this.messages.hashCode() * 31) + this.metadata.hashCode()) * 31) + this.model.hashCode()) * 31) + Boolean.hashCode(this.stream)) * 31) + Double.hashCode(this.temperature));
    }

    public String toString()
    {
        String v0_0 = this.messages;
        com.yunke.home.model.request.BusinessChatMetadata v1 = this.metadata;
        String v2 = this.model;
        boolean v3 = this.stream;
        double v4 = this.temperature;
        String v7_2 = new StringBuilder;
        v7_2();
        v7_2.append("BusinessChatRequest(messages=");
        v7_2.append(v0_0);
        v7_2.append(", metadata=");
        v7_2.append(v1);
        v7_2.append(", model=");
        v7_2.append(v2);
        v7_2.append(", stream=");
        v7_2.append(v3);
        v7_2.append(", temperature=");
        v7_2.append(v4);
        v7_2.append(")");
        return v7_2.toString();
    }
}
