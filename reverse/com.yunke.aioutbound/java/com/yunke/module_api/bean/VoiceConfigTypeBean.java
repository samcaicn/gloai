package com.yunke.module_api.bean;
public final class VoiceConfigTypeBean implements java.io.Serializable {
    public static final com.yunke.module_api.bean.VoiceConfigTypeBean$Companion Companion;
    private com.yunke.module_api.bean.VoiceConfigBean bairong;
    private com.yunke.module_api.bean.VoiceConfigBean doudou;
    private com.yunke.module_api.bean.VoiceConfigBean doudou2;
    private com.yunke.module_api.bean.VoiceConfigBean local_script;
    private com.yunke.module_api.bean.VoiceConfigBean tantan;
    private com.yunke.module_api.bean.VoiceConfigBean xiaoli;
    private com.yunke.module_api.bean.VoiceConfigBean xiaomi;
    private com.yunke.module_api.bean.VoiceConfigBean xiaoou;
    private com.yunke.module_api.bean.VoiceConfigBean xiaoou2;
    private com.yunke.module_api.bean.VoiceConfigBean xiaotian;

    static VoiceConfigTypeBean()
    {
        com.yunke.module_api.bean.VoiceConfigTypeBean.Companion = new com.yunke.module_api.bean.VoiceConfigTypeBean$Companion(0);
        return;
    }

    public VoiceConfigTypeBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public VoiceConfigTypeBean(com.yunke.module_api.bean.VoiceConfigBean p1, com.yunke.module_api.bean.VoiceConfigBean p2, com.yunke.module_api.bean.VoiceConfigBean p3, com.yunke.module_api.bean.VoiceConfigBean p4, com.yunke.module_api.bean.VoiceConfigBean p5, com.yunke.module_api.bean.VoiceConfigBean p6, com.yunke.module_api.bean.VoiceConfigBean p7, com.yunke.module_api.bean.VoiceConfigBean p8, com.yunke.module_api.bean.VoiceConfigBean p9, com.yunke.module_api.bean.VoiceConfigBean p10)
    {
        this.local_script = p1;
        this.xiaoli = p2;
        this.doudou = p3;
        this.doudou2 = p4;
        this.xiaoou = p5;
        this.xiaoou2 = p6;
        this.xiaotian = p7;
        this.xiaomi = p8;
        this.tantan = p9;
        this.bairong = p10;
        return;
    }

    public synthetic VoiceConfigTypeBean(com.yunke.module_api.bean.VoiceConfigBean p19, com.yunke.module_api.bean.VoiceConfigBean p20, com.yunke.module_api.bean.VoiceConfigBean p21, com.yunke.module_api.bean.VoiceConfigBean p22, com.yunke.module_api.bean.VoiceConfigBean p23, com.yunke.module_api.bean.VoiceConfigBean p24, com.yunke.module_api.bean.VoiceConfigBean p25, com.yunke.module_api.bean.VoiceConfigBean p26, com.yunke.module_api.bean.VoiceConfigBean p27, com.yunke.module_api.bean.VoiceConfigBean p28, int p29, kotlin.jvm.internal.DefaultConstructorMarker p30)
    {
        com.yunke.module_api.bean.VoiceConfigBean v2_0;
        if ((p29 & 1) == 0) {
            v2_0 = p19;
        } else {
            v2_0 = new com.yunke.module_api.bean.VoiceConfigBean("doubao", "zh_female_vv_uranus_bigtts", "活泼女声", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v3_0;
        if ((p29 & 2) == 0) {
            v3_0 = p20;
        } else {
            v3_0 = new com.yunke.module_api.bean.VoiceConfigBean("xiaoli", "longcheng_v2", "龙橙", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v4_1;
        if ((p29 & 4) == 0) {
            v4_1 = p21;
        } else {
            v4_1 = new com.yunke.module_api.bean.VoiceConfigBean("doubao", "zh_female_vv_uranus_bigtts", "活泼女声", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v5_2;
        if ((p29 & 8) == 0) {
            v5_2 = p22;
        } else {
            v5_2 = new com.yunke.module_api.bean.VoiceConfigBean("doubao", "zh_female_vv_uranus_bigtts", "活泼女声", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v6_4;
        if ((p29 & 16) == 0) {
            v6_4 = p23;
        } else {
            v6_4 = new com.yunke.module_api.bean.VoiceConfigBean("xiaoou", "Tina", "晨煦", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v7_5;
        if ((p29 & 32) == 0) {
            v7_5 = p24;
        } else {
            v7_5 = new com.yunke.module_api.bean.VoiceConfigBean("qwen-audio", "longanqian", "龙安茜", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v8_6;
        if ((p29 & 64) == 0) {
            v8_6 = p25;
        } else {
            v8_6 = new com.yunke.module_api.bean.VoiceConfigBean("xiaotian", "cedar", "小天", 0, 0, 0, 0, 1065353216);
        }
        com.yunke.module_api.bean.VoiceConfigBean v9_0;
        if ((p29 & 128) == 0) {
            v9_0 = p26;
        } else {
            v9_0 = new com.yunke.module_api.bean.VoiceConfigBean("xiaomi", "longcheng_v2", "龙橙", 0, 0, 0, 0, 1065353216);
        }
        int v1_2;
        if ((p29 & 256) == 0) {
            v1_2 = p27;
        } else {
            v1_2 = new com.yunke.module_api.bean.VoiceConfigBean;
            v1_2("doubao", "zh_female_vv_uranus_bigtts", "活泼女声", 0, 0, 0, 0, 1065772646);
        }
        com.yunke.module_api.bean.VoiceConfigBean v29_1;
        if ((p29 & 512) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = 0;
        }
        this(v2_0, v3_0, v4_1, v5_2, v6_4, v7_5, v8_6, v9_0, v1_2, v29_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceConfigTypeBean copy$default(com.yunke.module_api.bean.VoiceConfigTypeBean p0, com.yunke.module_api.bean.VoiceConfigBean p1, com.yunke.module_api.bean.VoiceConfigBean p2, com.yunke.module_api.bean.VoiceConfigBean p3, com.yunke.module_api.bean.VoiceConfigBean p4, com.yunke.module_api.bean.VoiceConfigBean p5, com.yunke.module_api.bean.VoiceConfigBean p6, com.yunke.module_api.bean.VoiceConfigBean p7, com.yunke.module_api.bean.VoiceConfigBean p8, com.yunke.module_api.bean.VoiceConfigBean p9, com.yunke.module_api.bean.VoiceConfigBean p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.local_script;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.xiaoli;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.doudou;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.doudou2;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.xiaoou;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.xiaoou2;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.xiaotian;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.xiaomi;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.tantan;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.bairong;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component1()
    {
        return this.local_script;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component10()
    {
        return this.bairong;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component2()
    {
        return this.xiaoli;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component3()
    {
        return this.doudou;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component4()
    {
        return this.doudou2;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component5()
    {
        return this.xiaoou;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component6()
    {
        return this.xiaoou2;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component7()
    {
        return this.xiaotian;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component8()
    {
        return this.xiaomi;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean component9()
    {
        return this.tantan;
    }

    public final com.yunke.module_api.bean.VoiceConfigTypeBean copy(com.yunke.module_api.bean.VoiceConfigBean p1, com.yunke.module_api.bean.VoiceConfigBean p2, com.yunke.module_api.bean.VoiceConfigBean p3, com.yunke.module_api.bean.VoiceConfigBean p4, com.yunke.module_api.bean.VoiceConfigBean p5, com.yunke.module_api.bean.VoiceConfigBean p6, com.yunke.module_api.bean.VoiceConfigBean p7, com.yunke.module_api.bean.VoiceConfigBean p8, com.yunke.module_api.bean.VoiceConfigBean p9, com.yunke.module_api.bean.VoiceConfigBean p10)
    {
        return new com.yunke.module_api.bean.VoiceConfigTypeBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.VoiceConfigTypeBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.local_script, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).local_script)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.xiaoli, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).xiaoli)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.doudou, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).doudou)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.doudou2, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).doudou2)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.xiaoou, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).xiaoou)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.xiaoou2, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).xiaoou2)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.xiaotian, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).xiaotian)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.xiaomi, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).xiaomi)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tantan, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).tantan)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bairong, ((com.yunke.module_api.bean.VoiceConfigTypeBean) p5).bairong)) {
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

    public final com.yunke.module_api.bean.VoiceConfigBean getBairong()
    {
        return this.bairong;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getByWorkModel(String p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                                                return this.doudou;
                                            } else {
                                                return this.bairong;
                                            }
                                        } else {
                                            return this.tantan;
                                        }
                                    } else {
                                        return this.xiaomi;
                                    }
                                } else {
                                    return this.xiaotian;
                                }
                            } else {
                                return this.xiaoou2;
                            }
                        } else {
                            return this.xiaoou;
                        }
                    } else {
                        return this.doudou2;
                    }
                } else {
                    return this.doudou;
                }
            } else {
                return this.xiaoli;
            }
        } else {
            return this.local_script;
        }
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getDoudou()
    {
        return this.doudou;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getDoudou2()
    {
        return this.doudou2;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getLocal_script()
    {
        return this.local_script;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getTantan()
    {
        return this.tantan;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getXiaoli()
    {
        return this.xiaoli;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getXiaomi()
    {
        return this.xiaomi;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getXiaoou()
    {
        return this.xiaoou;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getXiaoou2()
    {
        return this.xiaoou2;
    }

    public final com.yunke.module_api.bean.VoiceConfigBean getXiaotian()
    {
        return this.xiaotian;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.local_script;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_15 = this.xiaoli;
        if (v2_15 != 0) {
            v2_0 = v2_15.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.doudou;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.doudou2;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.xiaoou;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.xiaoou2;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.xiaotian;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.xiaomi;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.tantan;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v0_18 = ((v0_15 + v2_14) * 31);
        com.yunke.module_api.bean.VoiceConfigBean v3_1 = this.bairong;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_18 + v1);
    }

    public final void setBairong(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.bairong = p1;
        return;
    }

    public final void setByWorkModel(String p2, com.yunke.module_api.bean.VoiceConfigBean p3)
    {
        p3.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                                                this.doudou = p3;
                                                return;
                                            } else {
                                                this.bairong = p3;
                                                return;
                                            }
                                        } else {
                                            this.tantan = p3;
                                            return;
                                        }
                                    } else {
                                        this.xiaomi = p3;
                                        return;
                                    }
                                } else {
                                    this.xiaotian = p3;
                                    return;
                                }
                            } else {
                                this.xiaoou2 = p3;
                                return;
                            }
                        } else {
                            this.xiaoou = p3;
                            return;
                        }
                    } else {
                        this.doudou2 = p3;
                        return;
                    }
                } else {
                    this.doudou = p3;
                    return;
                }
            } else {
                this.xiaoli = p3;
                return;
            }
        } else {
            this.local_script = p3;
            return;
        }
    }

    public final void setDoudou(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.doudou = p1;
        return;
    }

    public final void setDoudou2(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.doudou2 = p1;
        return;
    }

    public final void setLocal_script(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.local_script = p1;
        return;
    }

    public final void setTantan(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.tantan = p1;
        return;
    }

    public final void setXiaoli(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.xiaoli = p1;
        return;
    }

    public final void setXiaomi(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.xiaomi = p1;
        return;
    }

    public final void setXiaoou(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.xiaoou = p1;
        return;
    }

    public final void setXiaoou2(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.xiaoou2 = p1;
        return;
    }

    public final void setXiaotian(com.yunke.module_api.bean.VoiceConfigBean p1)
    {
        this.xiaotian = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.local_script;
        com.yunke.module_api.bean.VoiceConfigBean v1 = this.xiaoli;
        com.yunke.module_api.bean.VoiceConfigBean v2 = this.doudou;
        com.yunke.module_api.bean.VoiceConfigBean v3 = this.doudou2;
        com.yunke.module_api.bean.VoiceConfigBean v4 = this.xiaoou;
        com.yunke.module_api.bean.VoiceConfigBean v5 = this.xiaoou2;
        com.yunke.module_api.bean.VoiceConfigBean v6 = this.xiaotian;
        com.yunke.module_api.bean.VoiceConfigBean v7 = this.xiaomi;
        com.yunke.module_api.bean.VoiceConfigBean v8 = this.tantan;
        String v11_3 = this.bairong;
        StringBuilder v9_1 = new StringBuilder("VoiceConfigTypeBean(local_script=");
        v9_1.append(v0_0);
        v9_1.append(", xiaoli=");
        v9_1.append(v1);
        v9_1.append(", doudou=");
        v9_1.append(v2);
        v9_1.append(", doudou2=");
        v9_1.append(v3);
        v9_1.append(", xiaoou=");
        v9_1.append(v4);
        v9_1.append(", xiaoou2=");
        v9_1.append(v5);
        v9_1.append(", xiaotian=");
        v9_1.append(v6);
        v9_1.append(", xiaomi=");
        v9_1.append(v7);
        v9_1.append(", tantan=");
        v9_1.append(v8);
        v9_1.append(", bairong=");
        v9_1.append(v11_3);
        v9_1.append(")");
        return v9_1.toString();
    }
}
