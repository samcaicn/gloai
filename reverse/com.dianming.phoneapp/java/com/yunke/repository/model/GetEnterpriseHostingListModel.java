package com.yunke.repository.model;
public final class GetEnterpriseHostingListModel {
    private String icon;
    private String id;
    private String isCondition;
    private boolean isSelected;
    private String name;
    private String remark;
    private String taskType;
    private String taskTypeQ;
    private boolean type;

    public GetEnterpriseHostingListModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public GetEnterpriseHostingListModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "isCondition");
        this.id = p2;
        this.name = p3;
        this.remark = p4;
        this.icon = p5;
        this.taskType = p6;
        this.taskTypeQ = p7;
        this.isCondition = p8;
        this.isSelected = p9;
        this.type = p10;
        return;
    }

    public synthetic GetEnterpriseHostingListModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, boolean p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = "";
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        boolean v11_2;
        if ((p11 & 256) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.repository.model.GetEnterpriseHostingListModel copy$default(com.yunke.repository.model.GetEnterpriseHostingListModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, boolean p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.remark;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.icon;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.taskType;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.taskTypeQ;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.isCondition;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.isSelected;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.type;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.remark;
    }

    public final String component4()
    {
        return this.icon;
    }

    public final String component5()
    {
        return this.taskType;
    }

    public final String component6()
    {
        return this.taskTypeQ;
    }

    public final String component7()
    {
        return this.isCondition;
    }

    public final boolean component8()
    {
        return this.isSelected;
    }

    public final boolean component9()
    {
        return this.type;
    }

    public final com.yunke.repository.model.GetEnterpriseHostingListModel copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, boolean p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "isCondition");
        return new com.yunke.repository.model.GetEnterpriseHostingListModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetEnterpriseHostingListModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).remark)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).icon)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).taskType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskTypeQ, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).taskTypeQ)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCondition, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).isCondition)) {
                                            if (this.isSelected == ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).isSelected) {
                                                if (this.type == ((com.yunke.repository.model.GetEnterpriseHostingListModel) p5).type) {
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
            return 1;
        }
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getTaskTypeQ()
    {
        return this.taskTypeQ;
    }

    public final boolean getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_11 = ((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.remark.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.taskType.hashCode()) * 31) + this.taskTypeQ.hashCode()) * 31) + this.isCondition.hashCode());
        boolean v1_9 = this.isSelected;
        boolean v2 = 1;
        if (v1_9) {
            v1_9 = 1;
        }
        boolean v1_11 = this.type;
        if (!v1_11) {
            v2 = v1_11;
        }
        return ((((v0_11 * 31) + v1_9) * 31) + v2);
    }

    public final String isCondition()
    {
        return this.isCondition;
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setCondition(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.isCondition = p2;
        return;
    }

    public final void setIcon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.icon = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setRemark(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.remark = p2;
        return;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setTaskTypeQ(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskTypeQ = p2;
        return;
    }

    public final void setType(boolean p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.remark;
        String v3 = this.icon;
        String v4 = this.taskType;
        String v5 = this.taskTypeQ;
        String v6 = this.isCondition;
        boolean v7 = this.isSelected;
        boolean v8 = this.type;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("GetEnterpriseHostingListModel(id=");
        v9_0.append(v0_0);
        v9_0.append(", name=");
        v9_0.append(v1);
        v9_0.append(", remark=");
        v9_0.append(v2);
        v9_0.append(", icon=");
        v9_0.append(v3);
        v9_0.append(", taskType=");
        v9_0.append(v4);
        v9_0.append(", taskTypeQ=");
        v9_0.append(v5);
        v9_0.append(", isCondition=");
        v9_0.append(v6);
        v9_0.append(", isSelected=");
        v9_0.append(v7);
        v9_0.append(", type=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
