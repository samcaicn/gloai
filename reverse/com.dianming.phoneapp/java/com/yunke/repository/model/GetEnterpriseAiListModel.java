package com.yunke.repository.model;
public final class GetEnterpriseAiListModel {
    private String icon;
    private String id;
    private boolean isSelected;
    private String logo;
    private String model_name;
    private String name;
    private String provider;
    private String remark;

    public GetEnterpriseAiListModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public GetEnterpriseAiListModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model_name");
        this.id = p2;
        this.name = p3;
        this.model_name = p4;
        this.remark = p5;
        this.provider = p6;
        this.icon = p7;
        this.logo = p8;
        this.isSelected = p9;
        return;
    }

    public synthetic GetEnterpriseAiListModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
        if ((p10 & 4) != 0) {
            p4 = "";
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.repository.model.GetEnterpriseAiListModel copy$default(com.yunke.repository.model.GetEnterpriseAiListModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.model_name;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.remark;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.provider;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.icon;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.logo;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.isSelected;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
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
        return this.model_name;
    }

    public final String component4()
    {
        return this.remark;
    }

    public final String component5()
    {
        return this.provider;
    }

    public final String component6()
    {
        return this.icon;
    }

    public final String component7()
    {
        return this.logo;
    }

    public final boolean component8()
    {
        return this.isSelected;
    }

    public final com.yunke.repository.model.GetEnterpriseAiListModel copy(String p11, String p12, String p13, String p14, String p15, String p16, String p17, boolean p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "model_name");
        return new com.yunke.repository.model.GetEnterpriseAiListModel(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetEnterpriseAiListModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_name, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).model_name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).remark)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.provider, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).provider)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).icon)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.logo, ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).logo)) {
                                            if (this.isSelected == ((com.yunke.repository.model.GetEnterpriseAiListModel) p5).isSelected) {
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

    public final String getModel_name()
    {
        return this.model_name;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getProvider()
    {
        return this.provider;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.model_name.hashCode()) * 31);
        int v1_1 = this.remark;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.provider;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.icon;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.logo;
        if (v1_7 != 0) {
            v2 = v1_7.hashCode();
        }
        int v1_9 = this.isSelected;
        if (v1_9 != 0) {
            v1_9 = 1;
        }
        return (((v0_10 + v2) * 31) + v1_9);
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

    public final void setModel_name(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_name = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setProvider(String p1)
    {
        this.provider = p1;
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
        String v2 = this.model_name;
        String v3 = this.remark;
        String v4 = this.provider;
        String v5 = this.icon;
        String v6 = this.logo;
        boolean v7 = this.isSelected;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("GetEnterpriseAiListModel(id=");
        v8_1.append(v0_0);
        v8_1.append(", name=");
        v8_1.append(v1);
        v8_1.append(", model_name=");
        v8_1.append(v2);
        v8_1.append(", remark=");
        v8_1.append(v3);
        v8_1.append(", provider=");
        v8_1.append(v4);
        v8_1.append(", icon=");
        v8_1.append(v5);
        v8_1.append(", logo=");
        v8_1.append(v6);
        v8_1.append(", isSelected=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
