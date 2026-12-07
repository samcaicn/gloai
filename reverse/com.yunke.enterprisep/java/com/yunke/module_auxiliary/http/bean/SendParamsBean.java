package com.yunke.module_auxiliary.http.bean;
public final class SendParamsBean implements java.io.Serializable {
    private final java.util.List messages;
    private final kotlin.Metadata metadata;
    private final boolean stream;
    private final double temperature;

    public SendParamsBean(boolean p2, double p3, java.util.List p5, kotlin.Metadata p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "metadata");
        this.stream = p2;
        this.temperature = p3;
        this.messages = p5;
        this.metadata = p6;
        return;
    }

    public synthetic SendParamsBean(boolean p7, double p8, java.util.List p10, kotlin.Metadata p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p7 = 1;
        }
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        this(p7, p8, p10, p11);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.SendParamsBean copy$default(com.yunke.module_auxiliary.http.bean.SendParamsBean p3, boolean p4, double p5, java.util.List p7, kotlin.Metadata p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p4 = p3.stream;
        }
        if ((p9 & 2) != 0) {
            p5 = p3.temperature;
        }
        if ((p9 & 4) != 0) {
            p7 = p3.messages;
        }
        if ((p9 & 8) != 0) {
            p8 = p3.metadata;
        }
        return p3.copy(p4, p5, p7, p8);
    }

    public final boolean component1()
    {
        return this.stream;
    }

    public final double component2()
    {
        return this.temperature;
    }

    public final java.util.List component3()
    {
        return this.messages;
    }

    public final kotlin.Metadata component4()
    {
        return this.metadata;
    }

    public final com.yunke.module_auxiliary.http.bean.SendParamsBean copy(boolean p8, double p9, java.util.List p11, kotlin.Metadata p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "metadata");
        com.yunke.module_auxiliary.http.bean.SendParamsBean v0_2 = new com.yunke.module_auxiliary.http.bean.SendParamsBean;
        v0_2(p8, p9, p11, p12);
        return v0_2;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_auxiliary.http.bean.SendParamsBean)) {
                if (this.stream == ((com.yunke.module_auxiliary.http.bean.SendParamsBean) p8).stream) {
                    if (Double.compare(this.temperature, ((com.yunke.module_auxiliary.http.bean.SendParamsBean) p8).temperature) == 0) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.module_auxiliary.http.bean.SendParamsBean) p8).messages)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.module_auxiliary.http.bean.SendParamsBean) p8).metadata)) {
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

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final kotlin.Metadata getMetadata()
    {
        return this.metadata;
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
        return (this.metadata.hashCode() + ((this.messages.hashCode() + ((Double.hashCode(this.temperature) + (Boolean.hashCode(this.stream) * 31)) * 31)) * 31));
    }

    public String toString()
    {
        String v0_0 = this.stream;
        double v1 = this.temperature;
        java.util.List v3 = this.messages;
        kotlin.Metadata v4 = this.metadata;
        StringBuilder v5_1 = new StringBuilder("SendParamsBean(stream=");
        v5_1.append(v0_0);
        v5_1.append(", temperature=");
        v5_1.append(v1);
        v5_1.append(", messages=");
        v5_1.append(v3);
        v5_1.append(", metadata=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
