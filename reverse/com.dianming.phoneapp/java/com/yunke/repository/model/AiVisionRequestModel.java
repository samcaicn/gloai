package com.yunke.repository.model;
public final class AiVisionRequestModel {
    private final int max_tokens;
    private final java.util.List messages;
    private com.yunke.repository.model.AiVisionContentItemModel metadata;
    private final String model;

    public AiVisionRequestModel(String p2, java.util.List p3, com.yunke.repository.model.AiVisionContentItemModel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        this.model = p2;
        this.messages = p3;
        this.metadata = p4;
        this.max_tokens = p5;
        return;
    }

    public synthetic AiVisionRequestModel(String p1, java.util.List p2, com.yunke.repository.model.AiVisionContentItemModel p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = "qwen2.5-vl-instruct";
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        if ((p5 & 8) != 0) {
            p4 = 1000;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionRequestModel copy$default(com.yunke.repository.model.AiVisionRequestModel p0, String p1, java.util.List p2, com.yunke.repository.model.AiVisionContentItemModel p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.model;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.messages;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.metadata;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.max_tokens;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.model;
    }

    public final java.util.List component2()
    {
        return this.messages;
    }

    public final com.yunke.repository.model.AiVisionContentItemModel component3()
    {
        return this.metadata;
    }

    public final int component4()
    {
        return this.max_tokens;
    }

    public final com.yunke.repository.model.AiVisionRequestModel copy(String p2, java.util.List p3, com.yunke.repository.model.AiVisionContentItemModel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        return new com.yunke.repository.model.AiVisionRequestModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiVisionRequestModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.repository.model.AiVisionRequestModel) p5).model)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.repository.model.AiVisionRequestModel) p5).messages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.repository.model.AiVisionRequestModel) p5).metadata)) {
                            if (this.max_tokens == ((com.yunke.repository.model.AiVisionRequestModel) p5).max_tokens) {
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

    public final int getMax_tokens()
    {
        return this.max_tokens;
    }

    public final java.util.List getMessages()
    {
        return this.messages;
    }

    public final com.yunke.repository.model.AiVisionContentItemModel getMetadata()
    {
        return this.metadata;
    }

    public final String getModel()
    {
        return this.model;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((this.model.hashCode() * 31) + this.messages.hashCode()) * 31);
        int v1_5 = this.metadata;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((v0_7 + v1_0) * 31) + Integer.hashCode(this.max_tokens));
    }

    public final void setMetadata(com.yunke.repository.model.AiVisionContentItemModel p1)
    {
        this.metadata = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.model;
        java.util.List v1 = this.messages;
        com.yunke.repository.model.AiVisionContentItemModel v2 = this.metadata;
        int v3 = this.max_tokens;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AiVisionRequestModel(model=");
        v4_1.append(v0_0);
        v4_1.append(", messages=");
        v4_1.append(v1);
        v4_1.append(", metadata=");
        v4_1.append(v2);
        v4_1.append(", max_tokens=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
