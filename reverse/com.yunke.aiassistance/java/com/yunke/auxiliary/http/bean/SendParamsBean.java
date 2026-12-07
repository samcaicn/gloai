package com.yunke.auxiliary.http.bean;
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

    public synthetic SendParamsBean(boolean p1, double p2, java.util.List p4, kotlin.Metadata p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p1 = 1;
        }
        if ((p6 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2, p4, p5);
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.SendParamsBean copy$default(com.yunke.auxiliary.http.bean.SendParamsBean p0, boolean p1, double p2, java.util.List p4, kotlin.Metadata p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.stream;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.temperature;
        }
        if ((p6 & 4) != 0) {
            p4 = p0.messages;
        }
        if ((p6 & 8) != 0) {
            p5 = p0.metadata;
        }
        return p0.copy(p1, p2, p4, p5);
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

    public final com.yunke.auxiliary.http.bean.SendParamsBean copy(boolean p8, double p9, java.util.List p11, kotlin.Metadata p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "metadata");
        return new com.yunke.auxiliary.http.bean.SendParamsBean(p8, p9, p11, p12);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.auxiliary.http.bean.SendParamsBean)) {
                if (this.stream == ((com.yunke.auxiliary.http.bean.SendParamsBean) p8).stream) {
                    if (Double.compare(this.temperature, ((com.yunke.auxiliary.http.bean.SendParamsBean) p8).temperature) == 0) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.auxiliary.http.bean.SendParamsBean) p8).messages)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.auxiliary.http.bean.SendParamsBean) p8).metadata)) {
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
        return ((((((Boolean.hashCode(this.stream) * 31) + Double.hashCode(this.temperature)) * 31) + this.messages.hashCode()) * 31) + this.metadata.hashCode());
    }

    public String toString()
    {
        return new StringBuilder("SendParamsBean(stream=").append(this.stream).append(", temperature=").append(this.temperature).append(", messages=").append(this.messages).append(", metadata=").append(this.metadata).append(")").toString();
    }
}
