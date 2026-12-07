package com.yunke.module_auxiliary.http.bean;
public final class VoyahChatRequest implements java.io.Serializable {
    private final java.util.List messages;
    private final com.yunke.module_auxiliary.http.bean.VoyahChatMetadata metadata;
    private final String model;
    private final boolean stream;
    private final int temperature;

    public VoyahChatRequest(boolean p2, String p3, int p4, java.util.List p5, com.yunke.module_auxiliary.http.bean.VoyahChatMetadata p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "metadata");
        this.stream = p2;
        this.model = p3;
        this.temperature = p4;
        this.messages = p5;
        this.metadata = p6;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahChatRequest copy$default(com.yunke.module_auxiliary.http.bean.VoyahChatRequest p3, boolean p4, String p5, int p6, java.util.List p7, com.yunke.module_auxiliary.http.bean.VoyahChatMetadata p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p4 = p3.stream;
        }
        if ((p9 & 2) != 0) {
            p5 = p3.model;
        }
        if ((p9 & 4) != 0) {
            p6 = p3.temperature;
        }
        if ((p9 & 8) != 0) {
            p7 = p3.messages;
        }
        if ((p9 & 16) != 0) {
            p8 = p3.metadata;
        }
        return p3.copy(p4, p5, p6, p7, p8);
    }

    public final boolean component1()
    {
        return this.stream;
    }

    public final String component2()
    {
        return this.model;
    }

    public final int component3()
    {
        return this.temperature;
    }

    public final java.util.List component4()
    {
        return this.messages;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatMetadata component5()
    {
        return this.metadata;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatRequest copy(boolean p8, String p9, int p10, java.util.List p11, com.yunke.module_auxiliary.http.bean.VoyahChatMetadata p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "metadata");
        com.yunke.module_auxiliary.http.bean.VoyahChatRequest v0_3 = new com.yunke.module_auxiliary.http.bean.VoyahChatRequest;
        v0_3(p8, p9, p10, p11, p12);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.VoyahChatRequest)) {
                if (this.stream == ((com.yunke.module_auxiliary.http.bean.VoyahChatRequest) p5).stream) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.module_auxiliary.http.bean.VoyahChatRequest) p5).model)) {
                        if (this.temperature == ((com.yunke.module_auxiliary.http.bean.VoyahChatRequest) p5).temperature) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.module_auxiliary.http.bean.VoyahChatRequest) p5).messages)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.module_auxiliary.http.bean.VoyahChatRequest) p5).metadata)) {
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

    public final com.yunke.module_auxiliary.http.bean.VoyahChatMetadata getMetadata()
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

    public final int getTemperature()
    {
        return this.temperature;
    }

    public int hashCode()
    {
        return (this.metadata.hashCode() + ((this.messages.hashCode() + ((Integer.hashCode(this.temperature) + androidx.constraintlayout.core.motion.utils.a.d(this.model, (Boolean.hashCode(this.stream) * 31), 31)) * 31)) * 31));
    }

    public String toString()
    {
        String v0_0 = this.stream;
        String v1 = this.model;
        int v2 = this.temperature;
        java.util.List v3 = this.messages;
        com.yunke.module_auxiliary.http.bean.VoyahChatMetadata v4 = this.metadata;
        StringBuilder v5_1 = new StringBuilder("VoyahChatRequest(stream=");
        v5_1.append(v0_0);
        v5_1.append(", model=");
        v5_1.append(v1);
        v5_1.append(", temperature=");
        v5_1.append(v2);
        v5_1.append(", messages=");
        v5_1.append(v3);
        v5_1.append(", metadata=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
