package com.yunke.repository.model;
public final class AiVisionChoiceModel {
    private final String finish_reason;
    private final int index;
    private final com.yunke.repository.model.AiVisionResponseMessageModel message;

    public AiVisionChoiceModel(int p2, com.yunke.repository.model.AiVisionResponseMessageModel p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "finish_reason");
        this.index = p2;
        this.message = p3;
        this.finish_reason = p4;
        return;
    }

    public synthetic AiVisionChoiceModel(int p1, com.yunke.repository.model.AiVisionResponseMessageModel p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionChoiceModel copy$default(com.yunke.repository.model.AiVisionChoiceModel p0, int p1, com.yunke.repository.model.AiVisionResponseMessageModel p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.index;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.finish_reason;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.index;
    }

    public final com.yunke.repository.model.AiVisionResponseMessageModel component2()
    {
        return this.message;
    }

    public final String component3()
    {
        return this.finish_reason;
    }

    public final com.yunke.repository.model.AiVisionChoiceModel copy(int p2, com.yunke.repository.model.AiVisionResponseMessageModel p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "finish_reason");
        return new com.yunke.repository.model.AiVisionChoiceModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiVisionChoiceModel)) {
                if (this.index == ((com.yunke.repository.model.AiVisionChoiceModel) p5).index) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.repository.model.AiVisionChoiceModel) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.finish_reason, ((com.yunke.repository.model.AiVisionChoiceModel) p5).finish_reason)) {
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

    public final String getFinish_reason()
    {
        return this.finish_reason;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final com.yunke.repository.model.AiVisionResponseMessageModel getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.index) * 31) + this.message.hashCode()) * 31) + this.finish_reason.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.index;
        com.yunke.repository.model.AiVisionResponseMessageModel v1 = this.message;
        String v2 = this.finish_reason;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiVisionChoiceModel(index=");
        v3_1.append(v0_0);
        v3_1.append(", message=");
        v3_1.append(v1);
        v3_1.append(", finish_reason=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
