package com.yunke.repository.model;
public final class TokerRecordTimelinesModel {
    private final String content;
    private final String createTime;
    private final String keywords;
    private final int operator;
    private final String publicationTime;
    private final int type;

    public TokerRecordTimelinesModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public TokerRecordTimelinesModel(int p2, int p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "createTime");
        this.operator = p2;
        this.type = p3;
        this.content = p4;
        this.keywords = p5;
        this.publicationTime = p6;
        this.createTime = p7;
        return;
    }

    public synthetic TokerRecordTimelinesModel(int p2, int p3, String p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = "";
        }
        String v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = "";
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerRecordTimelinesModel copy$default(com.yunke.repository.model.TokerRecordTimelinesModel p0, int p1, int p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.operator;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.content;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.keywords;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.publicationTime;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.operator;
    }

    public final int component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.content;
    }

    public final String component4()
    {
        return this.keywords;
    }

    public final String component5()
    {
        return this.publicationTime;
    }

    public final String component6()
    {
        return this.createTime;
    }

    public final com.yunke.repository.model.TokerRecordTimelinesModel copy(int p9, int p10, String p11, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "createTime");
        return new com.yunke.repository.model.TokerRecordTimelinesModel(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerRecordTimelinesModel)) {
                if (this.operator == ((com.yunke.repository.model.TokerRecordTimelinesModel) p5).operator) {
                    if (this.type == ((com.yunke.repository.model.TokerRecordTimelinesModel) p5).type) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.TokerRecordTimelinesModel) p5).content)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.repository.model.TokerRecordTimelinesModel) p5).keywords)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.publicationTime, ((com.yunke.repository.model.TokerRecordTimelinesModel) p5).publicationTime)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.model.TokerRecordTimelinesModel) p5).createTime)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getKeywords()
    {
        return this.keywords;
    }

    public final int getOperator()
    {
        return this.operator;
    }

    public final String getPublicationTime()
    {
        return this.publicationTime;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((((Integer.hashCode(this.operator) * 31) + Integer.hashCode(this.type)) * 31) + this.content.hashCode()) * 31) + this.keywords.hashCode()) * 31) + this.publicationTime.hashCode()) * 31) + this.createTime.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.operator;
        int v1 = this.type;
        String v2 = this.content;
        String v3 = this.keywords;
        String v4 = this.publicationTime;
        String v5 = this.createTime;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TokerRecordTimelinesModel(operator=");
        v6_1.append(v0_0);
        v6_1.append(", type=");
        v6_1.append(v1);
        v6_1.append(", content=");
        v6_1.append(v2);
        v6_1.append(", keywords=");
        v6_1.append(v3);
        v6_1.append(", publicationTime=");
        v6_1.append(v4);
        v6_1.append(", createTime=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
