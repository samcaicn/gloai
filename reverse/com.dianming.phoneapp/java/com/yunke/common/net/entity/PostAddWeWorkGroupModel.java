package com.yunke.common.net.entity;
public final class PostAddWeWorkGroupModel {
    private String addScene;
    private java.util.List doMansElement;
    private String endTime;
    private java.util.List groups;
    private String joinNotice;
    private String materialSource;
    private String startTime;
    private String taskName;
    private int taskType;
    private String taskTypeQ;

    public PostAddWeWorkGroupModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public PostAddWeWorkGroupModel(String p2, String p3, int p4, String p5, java.util.List p6, String p7, String p8, String p9, String p10, java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "addScene");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "materialSource");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "joinNotice");
        this.addScene = p2;
        this.taskTypeQ = p3;
        this.taskType = p4;
        this.taskName = p5;
        this.doMansElement = p6;
        this.materialSource = p7;
        this.startTime = p8;
        this.endTime = p9;
        this.joinNotice = p10;
        this.groups = p11;
        return;
    }

    public synthetic PostAddWeWorkGroupModel(String p3, String p4, int p5, String p6, java.util.List p7, String p8, String p9, String p10, String p11, java.util.List p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p3 = "APP";
        }
        if ((p13 & 2) != 0) {
            p4 = "2";
        }
        if ((p13 & 4) != 0) {
            p5 = 25;
        }
        if ((p13 & 8) != 0) {
            p6 = "";
        }
        if ((p13 & 16) != 0) {
            p7 = 0;
        }
        if ((p13 & 32) != 0) {
            p8 = "0";
        }
        if ((p13 & 64) != 0) {
            p9 = "";
        }
        if ((p13 & 128) != 0) {
            p10 = "";
        }
        if ((p13 & 256) != 0) {
            p11 = "";
        }
        String v14_7;
        String v13_2;
        String v5_1;
        int v9_1;
        String v7_1;
        com.yunke.common.net.entity.PostAddWeWorkGroupModel v4_1;
        String v10_1;
        String v12_1;
        com.yunke.common.net.entity.PostAddWeWorkGroupModel v6_1;
        String v8_1;
        int v11_1;
        if ((p13 & 512) == 0) {
            v14_7 = p12;
            v13_2 = p11;
            v11_1 = p9;
            v12_1 = p10;
            v9_1 = p7;
            v10_1 = p8;
            v7_1 = p5;
            v8_1 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v4_1 = this;
        } else {
            v14_7 = 0;
            v12_1 = p10;
            v13_2 = p11;
            v10_1 = p8;
            v11_1 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = this;
            v5_1 = p3;
        }
        v4_1(v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_2, v14_7);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PostAddWeWorkGroupModel copy$default(com.yunke.common.net.entity.PostAddWeWorkGroupModel p0, String p1, String p2, int p3, String p4, java.util.List p5, String p6, String p7, String p8, String p9, java.util.List p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.addScene;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.taskTypeQ;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.taskType;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.taskName;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.doMansElement;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.materialSource;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.startTime;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.endTime;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.joinNotice;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.groups;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String component1()
    {
        return this.addScene;
    }

    public final java.util.List component10()
    {
        return this.groups;
    }

    public final String component2()
    {
        return this.taskTypeQ;
    }

    public final int component3()
    {
        return this.taskType;
    }

    public final String component4()
    {
        return this.taskName;
    }

    public final java.util.List component5()
    {
        return this.doMansElement;
    }

    public final String component6()
    {
        return this.materialSource;
    }

    public final String component7()
    {
        return this.startTime;
    }

    public final String component8()
    {
        return this.endTime;
    }

    public final String component9()
    {
        return this.joinNotice;
    }

    public final com.yunke.common.net.entity.PostAddWeWorkGroupModel copy(String p13, String p14, int p15, String p16, java.util.List p17, String p18, String p19, String p20, String p21, java.util.List p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "addScene");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "materialSource");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "joinNotice");
        return new com.yunke.common.net.entity.PostAddWeWorkGroupModel(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.PostAddWeWorkGroupModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.addScene, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).addScene)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskTypeQ, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).taskTypeQ)) {
                        if (this.taskType == ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).taskType) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).taskName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.doMansElement, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).doMansElement)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialSource, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).materialSource)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).startTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).endTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.joinNotice, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).joinNotice)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groups, ((com.yunke.common.net.entity.PostAddWeWorkGroupModel) p5).groups)) {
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
            return 1;
        }
    }

    public final String getAddScene()
    {
        return this.addScene;
    }

    public final java.util.List getDoMansElement()
    {
        return this.doMansElement;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final java.util.List getGroups()
    {
        return this.groups;
    }

    public final String getJoinNotice()
    {
        return this.joinNotice;
    }

    public final String getMaterialSource()
    {
        return this.materialSource;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final int getTaskType()
    {
        return this.taskType;
    }

    public final String getTaskTypeQ()
    {
        return this.taskTypeQ;
    }

    public int hashCode()
    {
        java.util.List v1_4;
        int v0_4 = (((((((this.addScene.hashCode() * 31) + this.taskTypeQ.hashCode()) * 31) + Integer.hashCode(this.taskType)) * 31) + this.taskName.hashCode()) * 31);
        java.util.List v1_3 = this.doMansElement;
        int v2 = 0;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_16 = ((((((((((v0_4 + v1_4) * 31) + this.materialSource.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.joinNotice.hashCode()) * 31);
        java.util.List v1_14 = this.groups;
        if (v1_14 != null) {
            v2 = v1_14.hashCode();
        }
        return (v0_16 + v2);
    }

    public final void setAddScene(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.addScene = p2;
        return;
    }

    public final void setDoMansElement(java.util.List p1)
    {
        this.doMansElement = p1;
        return;
    }

    public final void setEndTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endTime = p2;
        return;
    }

    public final void setGroups(java.util.List p1)
    {
        this.groups = p1;
        return;
    }

    public final void setJoinNotice(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.joinNotice = p2;
        return;
    }

    public final void setMaterialSource(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialSource = p2;
        return;
    }

    public final void setStartTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.startTime = p2;
        return;
    }

    public final void setTaskName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskName = p2;
        return;
    }

    public final void setTaskType(int p1)
    {
        this.taskType = p1;
        return;
    }

    public final void setTaskTypeQ(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskTypeQ = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PostAddWeWorkGroupModel(addScene=");
        v0_1.append(this.addScene);
        v0_1.append(", taskTypeQ=");
        v0_1.append(this.taskTypeQ);
        v0_1.append(", taskType=");
        v0_1.append(this.taskType);
        v0_1.append(", taskName=");
        v0_1.append(this.taskName);
        v0_1.append(", doMansElement=");
        v0_1.append(this.doMansElement);
        v0_1.append(", materialSource=");
        v0_1.append(this.materialSource);
        v0_1.append(", startTime=");
        v0_1.append(this.startTime);
        v0_1.append(", endTime=");
        v0_1.append(this.endTime);
        v0_1.append(", joinNotice=");
        v0_1.append(this.joinNotice);
        v0_1.append(", groups=");
        v0_1.append(this.groups);
        v0_1.append(41);
        return v0_1.toString();
    }
}
