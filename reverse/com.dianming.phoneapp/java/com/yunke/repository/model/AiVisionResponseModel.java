package com.yunke.repository.model;
public final class AiVisionResponseModel {
    private final java.util.List choices;
    private final long created;
    private final String id;
    private final String model;
    private final com.yunke.repository.model.AiVisionUsageModel usage;

    public AiVisionResponseModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public AiVisionResponseModel(String p2, long p3, String p5, java.util.List p6, com.yunke.repository.model.AiVisionUsageModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "choices");
        this.id = p2;
        this.created = p3;
        this.model = p5;
        this.choices = p6;
        this.usage = p7;
        return;
    }

    public synthetic AiVisionResponseModel(String p2, long p3, String p5, java.util.List p6, com.yunke.repository.model.AiVisionUsageModel p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p8 & 16) != 0) {
            p7 = 0;
        }
        this(p2, p3, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.repository.model.AiVisionResponseModel copy$default(com.yunke.repository.model.AiVisionResponseModel p0, String p1, long p2, String p4, java.util.List p5, com.yunke.repository.model.AiVisionUsageModel p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.created;
        }
        if ((p7 & 4) != 0) {
            p4 = p0.model;
        }
        if ((p7 & 8) != 0) {
            p5 = p0.choices;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.usage;
        }
        return p0.copy(p1, p2, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final long component2()
    {
        return this.created;
    }

    public final String component3()
    {
        return this.model;
    }

    public final java.util.List component4()
    {
        return this.choices;
    }

    public final com.yunke.repository.model.AiVisionUsageModel component5()
    {
        return this.usage;
    }

    public final com.yunke.repository.model.AiVisionResponseModel copy(String p9, long p10, String p12, java.util.List p13, com.yunke.repository.model.AiVisionUsageModel p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "choices");
        return new com.yunke.repository.model.AiVisionResponseModel(p9, p10, p12, p13, p14);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.model.AiVisionResponseModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.AiVisionResponseModel) p8).id)) {
                    if (this.created == ((com.yunke.repository.model.AiVisionResponseModel) p8).created) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.repository.model.AiVisionResponseModel) p8).model)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.choices, ((com.yunke.repository.model.AiVisionResponseModel) p8).choices)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.usage, ((com.yunke.repository.model.AiVisionResponseModel) p8).usage)) {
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

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public final long getCreated()
    {
        return this.created;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final com.yunke.repository.model.AiVisionUsageModel getUsage()
    {
        return this.usage;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((this.id.hashCode() * 31) + Long.hashCode(this.created)) * 31) + this.model.hashCode()) * 31) + this.choices.hashCode()) * 31);
        int v1_3 = this.usage;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        return (v0_4 + v1_4);
    }

    public String toString()
    {
        String v0_0 = this.id;
        long v1 = this.created;
        String v3 = this.model;
        java.util.List v4 = this.choices;
        com.yunke.repository.model.AiVisionUsageModel v5 = this.usage;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("AiVisionResponseModel(id=");
        v6_1.append(v0_0);
        v6_1.append(", created=");
        v6_1.append(v1);
        v6_1.append(", model=");
        v6_1.append(v3);
        v6_1.append(", choices=");
        v6_1.append(v4);
        v6_1.append(", usage=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
