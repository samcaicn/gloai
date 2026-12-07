package com.yunke.home.model.vo;
public final class GetEnterpriseAiListModel {
    private String icon;
    private String id;
    private boolean isSelected;
    private String logo;
    private String name;
    private String remark;

    public GetEnterpriseAiListModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public GetEnterpriseAiListModel(String p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.remark = p4;
        this.icon = p5;
        this.logo = p6;
        this.isSelected = p7;
        return;
    }

    public synthetic GetEnterpriseAiListModel(String p2, String p3, String p4, String p5, String p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.home.model.vo.GetEnterpriseAiListModel copy$default(com.yunke.home.model.vo.GetEnterpriseAiListModel p0, String p1, String p2, String p3, String p4, String p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.remark;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.icon;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.logo;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.isSelected;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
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
        return this.logo;
    }

    public final boolean component6()
    {
        return this.isSelected;
    }

    public final com.yunke.home.model.vo.GetEnterpriseAiListModel copy(String p8, String p9, String p10, String p11, String p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        return new com.yunke.home.model.vo.GetEnterpriseAiListModel(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GetEnterpriseAiListModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.vo.GetEnterpriseAiListModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.GetEnterpriseAiListModel) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.home.model.vo.GetEnterpriseAiListModel) p5).remark)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.home.model.vo.GetEnterpriseAiListModel) p5).icon)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.logo, ((com.yunke.home.model.vo.GetEnterpriseAiListModel) p5).logo)) {
                                    if (this.isSelected == ((com.yunke.home.model.vo.GetEnterpriseAiListModel) p5).isSelected) {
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

    public final String getIcon()
    {
        return this.icon;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLogo()
    {
        return this.logo;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public int hashCode()
    {
        String v1_0;
        int v0_11 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        String v1_6 = this.remark;
        int v2 = 0;
        if (v1_6 != null) {
            v1_0 = v1_6.hashCode();
        } else {
            v1_0 = 0;
        }
        String v1_2;
        int v0_2 = ((v0_11 + v1_0) * 31);
        String v1_1 = this.icon;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_5 = ((v0_2 + v1_2) * 31);
        String v1_3 = this.logo;
        if (v1_3 != null) {
            v2 = v1_3.hashCode();
        }
        return (((v0_5 + v2) * 31) + Boolean.hashCode(this.isSelected));
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setIcon(String p1)
    {
        this.icon = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setLogo(String p1)
    {
        this.logo = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.remark;
        String v3 = this.icon;
        String v4 = this.logo;
        String v7_3 = this.isSelected;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("GetEnterpriseAiListModel(id=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", remark=");
        v5_1.append(v2);
        v5_1.append(", icon=");
        v5_1.append(v3);
        v5_1.append(", logo=");
        v5_1.append(v4);
        v5_1.append(", isSelected=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
