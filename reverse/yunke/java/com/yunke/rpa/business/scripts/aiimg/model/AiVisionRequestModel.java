package com.yunke.rpa.business.scripts.aiimg.model;
public final class AiVisionRequestModel {
    private final int max_tokens;
    private final java.util.List messages;
    private com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel metadata;
    private final String model;

    public AiVisionRequestModel(String p2, java.util.List p3, com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "messages");
        this.model = p2;
        this.messages = p3;
        this.metadata = p4;
        this.max_tokens = p5;
        return;
    }

    public synthetic AiVisionRequestModel(String p1, java.util.List p2, com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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

    public static synthetic com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel copy$default(com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel p0, String p1, java.util.List p2, com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel p3, int p4, int p5, Object p6)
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

    public final com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel component3()
    {
        return this.metadata;
    }

    public final int component4()
    {
        return this.max_tokens;
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel copy(String p1, java.util.List p2, com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel v0_2 = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel) p5).model)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.messages, ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel) p5).messages)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel) p5).metadata)) {
                            if (this.max_tokens == ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel) p5).max_tokens) {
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

    public final com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel getMetadata()
    {
        return this.metadata;
    }

    public final String getModel()
    {
        return this.model;
    }

    public int hashCode()
    {
        int v0_1;
        int v1_5 = ((this.messages.hashCode() + (this.model.hashCode() * 31)) * 31);
        int v0_4 = this.metadata;
        if (v0_4 != 0) {
            v0_1 = v0_4.hashCode();
        } else {
            v0_1 = 0;
        }
        return (Integer.hashCode(this.max_tokens) + ((v1_5 + v0_1) * 31));
    }

    public final void setMetadata(com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel p1)
    {
        this.metadata = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.model;
        java.util.List v1 = this.messages;
        com.yunke.rpa.business.scripts.aiimg.model.AiVisionContentItemModel v2 = this.metadata;
        String v5_3 = this.max_tokens;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiVisionRequestModel(model=");
        v3_1.append(v0_0);
        v3_1.append(", messages=");
        v3_1.append(v1);
        v3_1.append(", metadata=");
        v3_1.append(v2);
        v3_1.append(", max_tokens=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
