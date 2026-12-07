package com.yunke.repository.model;
public final class GetEnterpriseDetailsModel {
    private String alert;
    private String company_code;
    private int created_type;
    private String custom_form;
    private final java.util.List file_relation;
    private String icon;
    private int library_again_switch;
    private float library_match;
    private int library_match_num;
    private int model;
    private String model_icon;
    private String model_logo;
    private String model_name;
    private String name;
    private int relation_library_type;
    private String robot_id;
    private int unreply_script_switch;
    private String user_id;

    public GetEnterpriseDetailsModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        return;
    }

    public GetEnterpriseDetailsModel(String p6, String p7, String p8, String p9, String p10, int p11, String p12, String p13, String p14, float p15, int p16, int p17, int p18, String p19, int p20, String p21, int p22, java.util.List p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "custom_form");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model_icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "alert");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "model_logo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "file_relation");
        this.icon = p6;
        this.custom_form = p7;
        this.robot_id = p8;
        this.company_code = p9;
        this.model_icon = p10;
        this.created_type = p11;
        this.user_id = p12;
        this.alert = p13;
        this.name = p14;
        this.library_match = p15;
        this.library_again_switch = p16;
        this.unreply_script_switch = p17;
        this.library_match_num = p18;
        this.model_name = p19;
        this.model = p20;
        this.model_logo = p21;
        this.relation_library_type = p22;
        this.file_relation = p23;
        return;
    }

    public synthetic GetEnterpriseDetailsModel(String p19, String p20, String p21, String p22, String p23, int p24, String p25, String p26, String p27, float p28, int p29, int p30, int p31, String p32, int p33, String p34, int p35, java.util.List p36, int p37, kotlin.jvm.internal.DefaultConstructorMarker p38)
    {
        int v1_1;
        String v2 = "";
        if ((p37 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p37 & 2) == 0) {
            v3_1 = p20;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p37 & 4) == 0) {
            v4_1 = p21;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p37 & 8) == 0) {
            v5_1 = p22;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p37 & 16) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = "";
        }
        int v7_1;
        int v8 = 1;
        if ((p37 & 32) == 0) {
            v7_1 = p24;
        } else {
            v7_1 = 1;
        }
        String v9_1;
        if ((p37 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p37 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p37 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = "";
        }
        float v12_1;
        if ((p37 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = 1061158912;
        }
        int v13_1;
        if ((p37 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = 1;
        }
        if ((p37 & 2048) == 0) {
            v8 = p30;
        }
        int v14_2;
        if ((p37 & 4096) == 0) {
            v14_2 = p31;
        } else {
            v14_2 = 5;
        }
        String v15_1;
        if ((p37 & 8192) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = "";
        }
        int v1_3;
        int v16 = 0;
        if ((p37 & 16384) == 0) {
            v1_3 = p33;
        } else {
            v1_3 = 0;
        }
        if ((p37 & 32768) == 0) {
            v2 = p34;
        }
        if ((p37 & 65536) == 0) {
            v16 = p35;
        }
        java.util.List v37_1;
        if ((p37 & 131072) == 0) {
            v37_1 = p36;
        } else {
            v37_1 = new java.util.ArrayList();
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v8, v14_2, v15_1, v1_3, v2, v16, v37_1);
        return;
    }

    public static synthetic com.yunke.repository.model.GetEnterpriseDetailsModel copy$default(com.yunke.repository.model.GetEnterpriseDetailsModel p17, String p18, String p19, String p20, String p21, String p22, int p23, String p24, String p25, String p26, float p27, int p28, int p29, int p30, String p31, int p32, String p33, int p34, java.util.List p35, int p36, Object p37)
    {
        int v2_1;
        if ((p36 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.icon;
        }
        String v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.custom_form;
        }
        String v4_1;
        if ((p36 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.robot_id;
        }
        String v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.company_code;
        }
        String v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.model_icon;
        }
        int v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.created_type;
        }
        String v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.user_id;
        }
        String v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.alert;
        }
        String v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.name;
        }
        float v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.library_match;
        }
        int v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.library_again_switch;
        }
        int v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.unreply_script_switch;
        }
        int v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.library_match_num;
        }
        String v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.model_name;
        }
        int v2_3;
        if ((p36 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.model;
        }
        java.util.List v1_1;
        if ((p36 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.model_logo;
        }
        java.util.List v1_2;
        if ((p36 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.relation_library_type;
        }
        int v36_1;
        java.util.List v35_1;
        if ((p36 & 131072) == 0) {
            v36_1 = p35;
            v35_1 = v1_2;
        } else {
            v35_1 = v1_2;
            v36_1 = p17.file_relation;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v35_1, v36_1);
    }

    public final String component1()
    {
        return this.icon;
    }

    public final float component10()
    {
        return this.library_match;
    }

    public final int component11()
    {
        return this.library_again_switch;
    }

    public final int component12()
    {
        return this.unreply_script_switch;
    }

    public final int component13()
    {
        return this.library_match_num;
    }

    public final String component14()
    {
        return this.model_name;
    }

    public final int component15()
    {
        return this.model;
    }

    public final String component16()
    {
        return this.model_logo;
    }

    public final int component17()
    {
        return this.relation_library_type;
    }

    public final java.util.List component18()
    {
        return this.file_relation;
    }

    public final String component2()
    {
        return this.custom_form;
    }

    public final String component3()
    {
        return this.robot_id;
    }

    public final String component4()
    {
        return this.company_code;
    }

    public final String component5()
    {
        return this.model_icon;
    }

    public final int component6()
    {
        return this.created_type;
    }

    public final String component7()
    {
        return this.user_id;
    }

    public final String component8()
    {
        return this.alert;
    }

    public final String component9()
    {
        return this.name;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsModel copy(String p21, String p22, String p23, String p24, String p25, int p26, String p27, String p28, String p29, float p30, int p31, int p32, int p33, String p34, int p35, String p36, int p37, java.util.List p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "custom_form");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "robot_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "model_icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "user_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "alert");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "model_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "model_logo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "file_relation");
        return new com.yunke.repository.model.GetEnterpriseDetailsModel(p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetEnterpriseDetailsModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).icon)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.custom_form, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).custom_form)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robot_id, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).robot_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).company_code)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_icon, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).model_icon)) {
                                    if (this.created_type == ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).created_type) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_id, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).user_id)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.alert, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).alert)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).name)) {
                                                    if (Float.compare(this.library_match, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).library_match) == 0) {
                                                        if (this.library_again_switch == ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).library_again_switch) {
                                                            if (this.unreply_script_switch == ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).unreply_script_switch) {
                                                                if (this.library_match_num == ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).library_match_num) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_name, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).model_name)) {
                                                                        if (this.model == ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).model) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.model_logo, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).model_logo)) {
                                                                                if (this.relation_library_type == ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).relation_library_type) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.file_relation, ((com.yunke.repository.model.GetEnterpriseDetailsModel) p5).file_relation)) {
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

    public final String getAlert()
    {
        return this.alert;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final int getCreated_type()
    {
        return this.created_type;
    }

    public final String getCustom_form()
    {
        return this.custom_form;
    }

    public final java.util.List getFile_relation()
    {
        return this.file_relation;
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final int getLibrary_again_switch()
    {
        return this.library_again_switch;
    }

    public final float getLibrary_match()
    {
        return this.library_match;
    }

    public final int getLibrary_match_num()
    {
        return this.library_match_num;
    }

    public final int getModel()
    {
        return this.model;
    }

    public final String getModel_icon()
    {
        return this.model_icon;
    }

    public final String getModel_logo()
    {
        return this.model_logo;
    }

    public final String getModel_name()
    {
        return this.model_name;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getRelation_library_type()
    {
        return this.relation_library_type;
    }

    public final String getRobot_id()
    {
        return this.robot_id;
    }

    public final int getUnreply_script_switch()
    {
        return this.unreply_script_switch;
    }

    public final String getUser_id()
    {
        return this.user_id;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.icon.hashCode() * 31) + this.custom_form.hashCode()) * 31) + this.robot_id.hashCode()) * 31);
        int v1_1 = this.company_code;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (((((((((((((((((((((((((((((v0_2 + v1_2) * 31) + this.model_icon.hashCode()) * 31) + Integer.hashCode(this.created_type)) * 31) + this.user_id.hashCode()) * 31) + this.alert.hashCode()) * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.library_match)) * 31) + Integer.hashCode(this.library_again_switch)) * 31) + Integer.hashCode(this.unreply_script_switch)) * 31) + Integer.hashCode(this.library_match_num)) * 31) + this.model_name.hashCode()) * 31) + Integer.hashCode(this.model)) * 31) + this.model_logo.hashCode()) * 31) + Integer.hashCode(this.relation_library_type)) * 31) + this.file_relation.hashCode());
    }

    public final void setAlert(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.alert = p2;
        return;
    }

    public final void setCompany_code(String p1)
    {
        this.company_code = p1;
        return;
    }

    public final void setCreated_type(int p1)
    {
        this.created_type = p1;
        return;
    }

    public final void setCustom_form(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.custom_form = p2;
        return;
    }

    public final void setIcon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.icon = p2;
        return;
    }

    public final void setLibrary_again_switch(int p1)
    {
        this.library_again_switch = p1;
        return;
    }

    public final void setLibrary_match(float p1)
    {
        this.library_match = p1;
        return;
    }

    public final void setLibrary_match_num(int p1)
    {
        this.library_match_num = p1;
        return;
    }

    public final void setModel(int p1)
    {
        this.model = p1;
        return;
    }

    public final void setModel_icon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_icon = p2;
        return;
    }

    public final void setModel_logo(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.model_logo = p2;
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

    public final void setRelation_library_type(int p1)
    {
        this.relation_library_type = p1;
        return;
    }

    public final void setRobot_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robot_id = p2;
        return;
    }

    public final void setUnreply_script_switch(int p1)
    {
        this.unreply_script_switch = p1;
        return;
    }

    public final void setUser_id(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.user_id = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.icon;
        String v2 = this.custom_form;
        String v3 = this.robot_id;
        String v4 = this.company_code;
        String v5 = this.model_icon;
        int v6 = this.created_type;
        String v7 = this.user_id;
        String v8 = this.alert;
        String v9 = this.name;
        float v10 = this.library_match;
        int v11 = this.library_again_switch;
        int v12 = this.unreply_script_switch;
        int v13 = this.library_match_num;
        String v14 = this.model_name;
        int v16 = this.model;
        String v17 = this.model_logo;
        int v18 = this.relation_library_type;
        String v15_3 = this.file_relation;
        String v0_2 = new StringBuilder();
        java.util.List v19 = v15_3;
        v0_2.append("GetEnterpriseDetailsModel(icon=");
        v0_2.append(v1_0);
        v0_2.append(", custom_form=");
        v0_2.append(v2);
        v0_2.append(", robot_id=");
        v0_2.append(v3);
        v0_2.append(", company_code=");
        v0_2.append(v4);
        v0_2.append(", model_icon=");
        v0_2.append(v5);
        v0_2.append(", created_type=");
        v0_2.append(v6);
        v0_2.append(", user_id=");
        v0_2.append(v7);
        v0_2.append(", alert=");
        v0_2.append(v8);
        v0_2.append(", name=");
        v0_2.append(v9);
        v0_2.append(", library_match=");
        v0_2.append(v10);
        v0_2.append(", library_again_switch=");
        v0_2.append(v11);
        v0_2.append(", unreply_script_switch=");
        v0_2.append(v12);
        v0_2.append(", library_match_num=");
        v0_2.append(v13);
        v0_2.append(", model_name=");
        v0_2.append(v14);
        v0_2.append(", model=");
        v0_2.append(v16);
        v0_2.append(", model_logo=");
        v0_2.append(v17);
        v0_2.append(", relation_library_type=");
        v0_2.append(v18);
        v0_2.append(", file_relation=");
        v0_2.append(v19);
        v0_2.append(")");
        return v0_2.toString();
    }
}
