package com.yunke.repository.model;
public final class GetCommentContentModel {
    private String analysisSubType;
    private String analysisType;
    private String batchId;
    private String content;
    private String executeId;
    private java.util.List msgReplys;
    private String robotId;
    private String robotType;
    private String taskKey;
    private String taskType;
    private String title;
    private int version;

    public GetCommentContentModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public GetCommentContentModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, java.util.List p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "analysisType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "analysisSubType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "executeId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "msgReplys");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskType");
        this.version = p2;
        this.analysisType = p3;
        this.analysisSubType = p4;
        this.title = p5;
        this.executeId = p6;
        this.batchId = p7;
        this.robotId = p8;
        this.robotType = p9;
        this.content = p10;
        this.msgReplys = p11;
        this.taskType = p12;
        this.taskKey = p13;
        return;
    }

    public synthetic GetCommentContentModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, java.util.List p11, String p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = 1;
        }
        if ((p14 & 2) != 0) {
            p3 = "";
        }
        if ((p14 & 4) != 0) {
            p4 = "";
        }
        if ((p14 & 8) != 0) {
            p5 = "";
        }
        if ((p14 & 16) != 0) {
            p6 = "";
        }
        if ((p14 & 32) != 0) {
            p7 = "";
        }
        if ((p14 & 64) != 0) {
            p8 = "";
        }
        if ((p14 & 128) != 0) {
            p9 = "";
        }
        if ((p14 & 256) != 0) {
            p10 = "";
        }
        if ((p14 & 512) != 0) {
            p11 = new java.util.ArrayList();
        }
        if ((p14 & 1024) != 0) {
            p12 = "";
        }
        if ((p14 & 2048) != 0) {
            p13 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.repository.model.GetCommentContentModel copy$default(com.yunke.repository.model.GetCommentContentModel p0, int p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, java.util.List p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.version;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.analysisType;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.analysisSubType;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.title;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.executeId;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.batchId;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.robotId;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.robotType;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.content;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.msgReplys;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.taskType;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.taskKey;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final int component1()
    {
        return this.version;
    }

    public final java.util.List component10()
    {
        return this.msgReplys;
    }

    public final String component11()
    {
        return this.taskType;
    }

    public final String component12()
    {
        return this.taskKey;
    }

    public final String component2()
    {
        return this.analysisType;
    }

    public final String component3()
    {
        return this.analysisSubType;
    }

    public final String component4()
    {
        return this.title;
    }

    public final String component5()
    {
        return this.executeId;
    }

    public final String component6()
    {
        return this.batchId;
    }

    public final String component7()
    {
        return this.robotId;
    }

    public final String component8()
    {
        return this.robotType;
    }

    public final String component9()
    {
        return this.content;
    }

    public final com.yunke.repository.model.GetCommentContentModel copy(int p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, java.util.List p24, String p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "analysisType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "analysisSubType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "executeId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "msgReplys");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "taskType");
        return new com.yunke.repository.model.GetCommentContentModel(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetCommentContentModel)) {
                if (this.version == ((com.yunke.repository.model.GetCommentContentModel) p5).version) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.analysisType, ((com.yunke.repository.model.GetCommentContentModel) p5).analysisType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.analysisSubType, ((com.yunke.repository.model.GetCommentContentModel) p5).analysisSubType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.GetCommentContentModel) p5).title)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeId, ((com.yunke.repository.model.GetCommentContentModel) p5).executeId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.GetCommentContentModel) p5).batchId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.GetCommentContentModel) p5).robotId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotType, ((com.yunke.repository.model.GetCommentContentModel) p5).robotType)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.GetCommentContentModel) p5).content)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgReplys, ((com.yunke.repository.model.GetCommentContentModel) p5).msgReplys)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.repository.model.GetCommentContentModel) p5).taskType)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.GetCommentContentModel) p5).taskKey)) {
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

    public final String getAnalysisSubType()
    {
        return this.analysisSubType;
    }

    public final String getAnalysisType()
    {
        return this.analysisType;
    }

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getExecuteId()
    {
        return this.executeId;
    }

    public final java.util.List getMsgReplys()
    {
        return this.msgReplys;
    }

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final String getRobotType()
    {
        return this.robotType;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getVersion()
    {
        return this.version;
    }

    public int hashCode()
    {
        int v1_19;
        int v0_20 = (((((((((((((((((((((Integer.hashCode(this.version) * 31) + this.analysisType.hashCode()) * 31) + this.analysisSubType.hashCode()) * 31) + this.title.hashCode()) * 31) + this.executeId.hashCode()) * 31) + this.batchId.hashCode()) * 31) + this.robotId.hashCode()) * 31) + this.robotType.hashCode()) * 31) + this.content.hashCode()) * 31) + this.msgReplys.hashCode()) * 31) + this.taskType.hashCode()) * 31);
        int v1_18 = this.taskKey;
        if (v1_18 != 0) {
            v1_19 = v1_18.hashCode();
        } else {
            v1_19 = 0;
        }
        return (v0_20 + v1_19);
    }

    public final void setAnalysisSubType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.analysisSubType = p2;
        return;
    }

    public final void setAnalysisType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.analysisType = p2;
        return;
    }

    public final void setBatchId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.batchId = p2;
        return;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setExecuteId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.executeId = p2;
        return;
    }

    public final void setMsgReplys(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgReplys = p2;
        return;
    }

    public final void setRobotId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotId = p2;
        return;
    }

    public final void setRobotType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotType = p2;
        return;
    }

    public final void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public final void setVersion(int p1)
    {
        this.version = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.version;
        String v1 = this.analysisType;
        String v2 = this.analysisSubType;
        String v3 = this.title;
        String v4 = this.executeId;
        String v5 = this.batchId;
        String v6 = this.robotId;
        String v7 = this.robotType;
        String v8 = this.content;
        java.util.List v9 = this.msgReplys;
        String v10 = this.taskType;
        String v11 = this.taskKey;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("GetCommentContentModel(version=");
        v12_1.append(v0_0);
        v12_1.append(", analysisType=");
        v12_1.append(v1);
        v12_1.append(", analysisSubType=");
        v12_1.append(v2);
        v12_1.append(", title=");
        v12_1.append(v3);
        v12_1.append(", executeId=");
        v12_1.append(v4);
        v12_1.append(", batchId=");
        v12_1.append(v5);
        v12_1.append(", robotId=");
        v12_1.append(v6);
        v12_1.append(", robotType=");
        v12_1.append(v7);
        v12_1.append(", content=");
        v12_1.append(v8);
        v12_1.append(", msgReplys=");
        v12_1.append(v9);
        v12_1.append(", taskType=");
        v12_1.append(v10);
        v12_1.append(", taskKey=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }
}
