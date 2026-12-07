package com.yunke.repository.model;
public final class TaskTakeNotesHistoryModel {
    private String content;
    private String equipmentName;
    private long taskEndTime;
    private String taskName;
    private long taskStartTime;
    private int taskType;
    private String terraceName;

    public TaskTakeNotesHistoryModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public TaskTakeNotesHistoryModel(String p2, String p3, String p4, long p5, long p7, int p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "terraceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "equipmentName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        this.taskName = p2;
        this.terraceName = p3;
        this.equipmentName = p4;
        this.taskStartTime = p5;
        this.taskEndTime = p7;
        this.taskType = p9;
        this.content = p10;
        return;
    }

    public synthetic TaskTakeNotesHistoryModel(String p4, String p5, String p6, long p7, long p9, int p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p4 = "";
        }
        if ((p13 & 2) != 0) {
            p5 = "";
        }
        if ((p13 & 4) != 0) {
            p6 = "";
        }
        if ((p13 & 8) != 0) {
            p7 = 0;
        }
        if ((p13 & 16) != 0) {
            p9 = 0;
        }
        if ((p13 & 32) != 0) {
            p11 = 0;
        }
        String v13_2;
        if ((p13 & 64) == 0) {
            v13_2 = p12;
        } else {
            v13_2 = "";
        }
        this(p4, p5, p6, p7, p9, p11, v13_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TaskTakeNotesHistoryModel copy$default(com.yunke.repository.model.TaskTakeNotesHistoryModel p0, String p1, String p2, String p3, long p4, long p6, int p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.taskName;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.terraceName;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.equipmentName;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.taskStartTime;
        }
        if ((p10 & 16) != 0) {
            p6 = p0.taskEndTime;
        }
        if ((p10 & 32) != 0) {
            p8 = p0.taskType;
        }
        if ((p10 & 64) != 0) {
            p9 = p0.content;
        }
        return p0.copy(p1, p2, p3, p4, p6, p8, p9);
    }

    public final String component1()
    {
        return this.taskName;
    }

    public final String component2()
    {
        return this.terraceName;
    }

    public final String component3()
    {
        return this.equipmentName;
    }

    public final long component4()
    {
        return this.taskStartTime;
    }

    public final long component5()
    {
        return this.taskEndTime;
    }

    public final int component6()
    {
        return this.taskType;
    }

    public final String component7()
    {
        return this.content;
    }

    public final com.yunke.repository.model.TaskTakeNotesHistoryModel copy(String p12, String p13, String p14, long p15, long p17, int p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "terraceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "equipmentName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "content");
        return new com.yunke.repository.model.TaskTakeNotesHistoryModel(p12, p13, p14, p15, p17, p19, p20);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.model.TaskTakeNotesHistoryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).taskName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.terraceName, ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).terraceName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.equipmentName, ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).equipmentName)) {
                            if (this.taskStartTime == ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).taskStartTime) {
                                if (this.taskEndTime == ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).taskEndTime) {
                                    if (this.taskType == ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).taskType) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.TaskTakeNotesHistoryModel) p8).content)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getEquipmentName()
    {
        return this.equipmentName;
    }

    public final long getTaskEndTime()
    {
        return this.taskEndTime;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final long getTaskStartTime()
    {
        return this.taskStartTime;
    }

    public final int getTaskType()
    {
        return this.taskType;
    }

    public final String getTerraceName()
    {
        return this.terraceName;
    }

    public int hashCode()
    {
        return ((((((((((((this.taskName.hashCode() * 31) + this.terraceName.hashCode()) * 31) + this.equipmentName.hashCode()) * 31) + Long.hashCode(this.taskStartTime)) * 31) + Long.hashCode(this.taskEndTime)) * 31) + Integer.hashCode(this.taskType)) * 31) + this.content.hashCode());
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setEquipmentName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.equipmentName = p2;
        return;
    }

    public final void setTaskEndTime(long p1)
    {
        this.taskEndTime = p1;
        return;
    }

    public final void setTaskName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskName = p2;
        return;
    }

    public final void setTaskStartTime(long p1)
    {
        this.taskStartTime = p1;
        return;
    }

    public final void setTaskType(int p1)
    {
        this.taskType = p1;
        return;
    }

    public final void setTerraceName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.terraceName = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.taskName;
        String v1 = this.terraceName;
        String v2 = this.equipmentName;
        long v3 = this.taskStartTime;
        long v5 = this.taskEndTime;
        int v7 = this.taskType;
        String v8 = this.content;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("TaskTakeNotesHistoryModel(taskName=");
        v9_1.append(v0_0);
        v9_1.append(", terraceName=");
        v9_1.append(v1);
        v9_1.append(", equipmentName=");
        v9_1.append(v2);
        v9_1.append(", taskStartTime=");
        v9_1.append(v3);
        v9_1.append(", taskEndTime=");
        v9_1.append(v5);
        v9_1.append(", taskType=");
        v9_1.append(v7);
        v9_1.append(", content=");
        v9_1.append(v8);
        v9_1.append(")");
        return v9_1.toString();
    }
}
