package com.yunke.api.live.model;
public final class TaskDialog {
    private final int keywordFlag;
    private final int materialFlag;
    private final String materialType;
    private final int timeFlag;
    private final int type;

    public TaskDialog(int p2, int p3, int p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "materialType");
        this.type = p2;
        this.keywordFlag = p3;
        this.timeFlag = p4;
        this.materialFlag = p5;
        this.materialType = p6;
        return;
    }

    public static synthetic com.yunke.api.live.model.TaskDialog copy$default(com.yunke.api.live.model.TaskDialog p0, int p1, int p2, int p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.keywordFlag;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.timeFlag;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.materialFlag;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.materialType;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.type;
    }

    public final int component2()
    {
        return this.keywordFlag;
    }

    public final int component3()
    {
        return this.timeFlag;
    }

    public final int component4()
    {
        return this.materialFlag;
    }

    public final String component5()
    {
        return this.materialType;
    }

    public final com.yunke.api.live.model.TaskDialog copy(int p7, int p8, int p9, int p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "materialType");
        return new com.yunke.api.live.model.TaskDialog(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.TaskDialog)) {
                if (this.type == ((com.yunke.api.live.model.TaskDialog) p5).type) {
                    if (this.keywordFlag == ((com.yunke.api.live.model.TaskDialog) p5).keywordFlag) {
                        if (this.timeFlag == ((com.yunke.api.live.model.TaskDialog) p5).timeFlag) {
                            if (this.materialFlag == ((com.yunke.api.live.model.TaskDialog) p5).materialFlag) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialType, ((com.yunke.api.live.model.TaskDialog) p5).materialType)) {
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

    public final int getKeywordFlag()
    {
        return this.keywordFlag;
    }

    public final int getMaterialFlag()
    {
        return this.materialFlag;
    }

    public final String getMaterialType()
    {
        return this.materialType;
    }

    public final int getTimeFlag()
    {
        return this.timeFlag;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.keywordFlag)) * 31) + Integer.hashCode(this.timeFlag)) * 31) + Integer.hashCode(this.materialFlag)) * 31) + this.materialType.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.type;
        int v1 = this.keywordFlag;
        int v2 = this.timeFlag;
        int v3 = this.materialFlag;
        String v6_3 = this.materialType;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("TaskDialog(type=");
        v4_1.append(v0_0);
        v4_1.append(", keywordFlag=");
        v4_1.append(v1);
        v4_1.append(", timeFlag=");
        v4_1.append(v2);
        v4_1.append(", materialFlag=");
        v4_1.append(v3);
        v4_1.append(", materialType=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
