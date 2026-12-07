package com.yunke.module_api.bean;
public final class CallLogBean implements java.io.Serializable {
    private String _id;
    private String company;
    private int count;
    private String dataType;
    private String date;
    private String dateString;
    private long datelong;
    private String dayGroup;
    private String deleteIdList;
    private String geocodedLocation;
    private String intention;
    private boolean isAICall;
    private boolean isSipCall;
    private String moshenghao;
    private String name;
    private boolean needCommit;
    private boolean needHide;
    private boolean needNet;
    private String number;
    private String simka;
    private String title;
    private int type;
    private String typeList;
    private String userKey;
    private String userName;

    public CallLogBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554431, 0);
        return;
    }

    public CallLogBean(String p1, String p2, String p3, String p4, int p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, boolean p13, boolean p14, boolean p15, String p16, String p17, long p18, String p20, String p21, String p22, int p23, String p24, boolean p25, boolean p26)
    {
        p20.getClass();
        p24.getClass();
        this._id = p1;
        this.number = p2;
        this.date = p3;
        this.typeList = p4;
        this.type = p5;
        this.name = p6;
        this.geocodedLocation = p7;
        this.dataType = p8;
        this.title = p9;
        this.company = p10;
        this.dayGroup = p11;
        this.deleteIdList = p12;
        this.needNet = p13;
        this.needHide = p14;
        this.needCommit = p15;
        this.userName = p16;
        this.userKey = p17;
        this.datelong = p18;
        this.dateString = p20;
        this.simka = p21;
        this.moshenghao = p22;
        this.count = p23;
        this.intention = p24;
        this.isAICall = p25;
        this.isSipCall = p26;
        return;
    }

    public synthetic CallLogBean(String p28, String p29, String p30, String p31, int p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, boolean p42, String p43, String p44, long p45, String p47, String p48, String p49, int p50, String p51, boolean p52, boolean p53, int p54, kotlin.jvm.internal.DefaultConstructorMarker p55)
    {
        String v1_1;
        if ((p54 & 1) == 0) {
            v1_1 = p28;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p54 & 2) == 0) {
            v3_1 = p29;
        } else {
            v3_1 = 0;
        }
        String v4_0;
        if ((p54 & 4) == 0) {
            v4_0 = p30;
        } else {
            v4_0 = 0;
        }
        String v5_1;
        if ((p54 & 8) == 0) {
            v5_1 = p31;
        } else {
            v5_1 = 0;
        }
        int v6_1;
        if ((p54 & 16) == 0) {
            v6_1 = p32;
        } else {
            v6_1 = 0;
        }
        String v8_1;
        if ((p54 & 32) == 0) {
            v8_1 = p33;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p54 & 64) == 0) {
            v9_1 = p34;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p54 & 128) == 0) {
            v10_1 = p35;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p54 & 256) == 0) {
            v11_1 = p36;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p54 & 512) == 0) {
            v12_1 = p37;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p54 & 1024) == 0) {
            v13_1 = p38;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p54 & 2048) == 0) {
            v14_1 = p39;
        } else {
            v14_1 = 0;
        }
        boolean v15_1;
        if ((p54 & 4096) == 0) {
            v15_1 = p40;
        } else {
            v15_1 = 0;
        }
        boolean v2_1;
        if ((p54 & 8192) == 0) {
            v2_1 = p41;
        } else {
            v2_1 = 0;
        }
        boolean v7_1;
        if ((p54 & 16384) == 0) {
            v7_1 = p42;
        } else {
            v7_1 = 0;
        }
        String v16_2;
        if ((p54 & 32768) == 0) {
            v16_2 = p43;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p54 & 65536) == 0) {
            v17_2 = p44;
        } else {
            v17_2 = 0;
        }
        long v18_2;
        if ((p54 & 131072) == 0) {
            v18_2 = p45;
        } else {
            v18_2 = 0;
        }
        String v20_2;
        String v21 = "";
        if ((p54 & 262144) == 0) {
            v20_2 = p47;
        } else {
            v20_2 = "";
        }
        String v22_2;
        if ((p54 & 524288) == 0) {
            v22_2 = p48;
        } else {
            v22_2 = 0;
        }
        String v23_2;
        if ((p54 & 1048576) == 0) {
            v23_2 = p49;
        } else {
            v23_2 = 0;
        }
        int v24_2;
        boolean v25 = 1;
        if ((p54 & 2097152) == 0) {
            v24_2 = p50;
        } else {
            v24_2 = 1;
        }
        if ((p54 & 4194304) == 0) {
            v21 = p51;
        }
        if ((p54 & 8388608) == 0) {
            v25 = p52;
        }
        boolean v54_1;
        if ((p54 & 16777216) == 0) {
            v54_1 = p53;
        } else {
            v54_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v7_1, v16_2, v17_2, v18_2, v20_2, v22_2, v23_2, v24_2, v21, v25, v54_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallLogBean copy$default(com.yunke.module_api.bean.CallLogBean p17, String p18, String p19, String p20, String p21, int p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, boolean p30, boolean p31, boolean p32, String p33, String p34, long p35, String p37, String p38, String p39, int p40, String p41, boolean p42, boolean p43, int p44, Object p45)
    {
        String v2_1;
        if ((p44 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17._id;
        }
        String v3_1;
        if ((p44 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.number;
        }
        String v4_1;
        if ((p44 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.date;
        }
        String v5_1;
        if ((p44 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.typeList;
        }
        int v6_1;
        if ((p44 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.type;
        }
        String v7_1;
        if ((p44 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.name;
        }
        String v8_1;
        if ((p44 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.geocodedLocation;
        }
        String v9_1;
        if ((p44 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.dataType;
        }
        String v10_1;
        if ((p44 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.title;
        }
        String v11_1;
        if ((p44 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.company;
        }
        String v12_1;
        if ((p44 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.dayGroup;
        }
        String v13_1;
        if ((p44 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.deleteIdList;
        }
        boolean v14_1;
        if ((p44 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.needNet;
        }
        boolean v15_1;
        if ((p44 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.needHide;
        }
        String v2_3;
        if ((p44 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.needCommit;
        }
        boolean v1_5;
        if ((p44 & 32768) == 0) {
            v1_5 = p33;
        } else {
            v1_5 = p17.userName;
        }
        boolean v1_6;
        if ((p44 & 65536) == 0) {
            v1_6 = p34;
        } else {
            v1_6 = p17.userKey;
        }
        boolean v1_7;
        if ((p44 & 131072) == 0) {
            v1_7 = p35;
        } else {
            v1_7 = p17.datelong;
        }
        boolean v1_8;
        if ((p44 & 262144) == 0) {
            v1_8 = p37;
        } else {
            v1_8 = p17.dateString;
        }
        String v2_6;
        if ((p44 & 524288) == 0) {
            v2_6 = p38;
        } else {
            v2_6 = p17.simka;
        }
        boolean v1_9;
        if ((p44 & 1048576) == 0) {
            v1_9 = p39;
        } else {
            v1_9 = p17.moshenghao;
        }
        boolean v1_1;
        if ((p44 & 2097152) == 0) {
            v1_1 = p40;
        } else {
            v1_1 = p17.count;
        }
        boolean v1_2;
        if ((p44 & 4194304) == 0) {
            v1_2 = p41;
        } else {
            v1_2 = p17.intention;
        }
        boolean v1_3;
        if ((p44 & 8388608) == 0) {
            v1_3 = p42;
        } else {
            v1_3 = p17.isAICall;
        }
        boolean v44_1;
        boolean v43_1;
        if ((p44 & 16777216) == 0) {
            v44_1 = p43;
            v43_1 = v1_3;
        } else {
            v43_1 = v1_3;
            v44_1 = p17.isSipCall;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_5, v1_6, v1_7, v1_8, v2_6, v1_9, v1_1, v1_2, v43_1, v44_1);
    }

    public final String component1()
    {
        return this._id;
    }

    public final String component10()
    {
        return this.company;
    }

    public final String component11()
    {
        return this.dayGroup;
    }

    public final String component12()
    {
        return this.deleteIdList;
    }

    public final boolean component13()
    {
        return this.needNet;
    }

    public final boolean component14()
    {
        return this.needHide;
    }

    public final boolean component15()
    {
        return this.needCommit;
    }

    public final String component16()
    {
        return this.userName;
    }

    public final String component17()
    {
        return this.userKey;
    }

    public final long component18()
    {
        return this.datelong;
    }

    public final String component19()
    {
        return this.dateString;
    }

    public final String component2()
    {
        return this.number;
    }

    public final String component20()
    {
        return this.simka;
    }

    public final String component21()
    {
        return this.moshenghao;
    }

    public final int component22()
    {
        return this.count;
    }

    public final String component23()
    {
        return this.intention;
    }

    public final boolean component24()
    {
        return this.isAICall;
    }

    public final boolean component25()
    {
        return this.isSipCall;
    }

    public final String component3()
    {
        return this.date;
    }

    public final String component4()
    {
        return this.typeList;
    }

    public final int component5()
    {
        return this.type;
    }

    public final String component6()
    {
        return this.name;
    }

    public final String component7()
    {
        return this.geocodedLocation;
    }

    public final String component8()
    {
        return this.dataType;
    }

    public final String component9()
    {
        return this.title;
    }

    public final com.yunke.module_api.bean.CallLogBean copy(String p28, String p29, String p30, String p31, int p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, boolean p42, String p43, String p44, long p45, String p47, String p48, String p49, int p50, String p51, boolean p52, boolean p53)
    {
        p47.getClass();
        p51.getClass();
        return new com.yunke.module_api.bean.CallLogBean(p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p47, p48, p49, p50, p51, p52, p53);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.CallLogBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this._id, ((com.yunke.module_api.bean.CallLogBean) p8)._id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.number, ((com.yunke.module_api.bean.CallLogBean) p8).number)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.module_api.bean.CallLogBean) p8).date)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.typeList, ((com.yunke.module_api.bean.CallLogBean) p8).typeList)) {
                                if (this.type == ((com.yunke.module_api.bean.CallLogBean) p8).type) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.CallLogBean) p8).name)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.geocodedLocation, ((com.yunke.module_api.bean.CallLogBean) p8).geocodedLocation)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataType, ((com.yunke.module_api.bean.CallLogBean) p8).dataType)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.CallLogBean) p8).title)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.CallLogBean) p8).company)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dayGroup, ((com.yunke.module_api.bean.CallLogBean) p8).dayGroup)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.deleteIdList, ((com.yunke.module_api.bean.CallLogBean) p8).deleteIdList)) {
                                                                if (this.needNet == ((com.yunke.module_api.bean.CallLogBean) p8).needNet) {
                                                                    if (this.needHide == ((com.yunke.module_api.bean.CallLogBean) p8).needHide) {
                                                                        if (this.needCommit == ((com.yunke.module_api.bean.CallLogBean) p8).needCommit) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_api.bean.CallLogBean) p8).userName)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userKey, ((com.yunke.module_api.bean.CallLogBean) p8).userKey)) {
                                                                                    if (this.datelong == ((com.yunke.module_api.bean.CallLogBean) p8).datelong) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dateString, ((com.yunke.module_api.bean.CallLogBean) p8).dateString)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.simka, ((com.yunke.module_api.bean.CallLogBean) p8).simka)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.moshenghao, ((com.yunke.module_api.bean.CallLogBean) p8).moshenghao)) {
                                                                                                    if (this.count == ((com.yunke.module_api.bean.CallLogBean) p8).count) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.intention, ((com.yunke.module_api.bean.CallLogBean) p8).intention)) {
                                                                                                            if (this.isAICall == ((com.yunke.module_api.bean.CallLogBean) p8).isAICall) {
                                                                                                                if (this.isSipCall == ((com.yunke.module_api.bean.CallLogBean) p8).isSipCall) {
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

    public final String getCompany()
    {
        return this.company;
    }

    public final int getCount()
    {
        return this.count;
    }

    public final String getDataType()
    {
        return this.dataType;
    }

    public final String getDate()
    {
        return this.date;
    }

    public final String getDateString()
    {
        return this.dateString;
    }

    public final long getDatelong()
    {
        return this.datelong;
    }

    public final String getDayGroup()
    {
        return this.dayGroup;
    }

    public final String getDeleteIdList()
    {
        return this.deleteIdList;
    }

    public final String getGeocodedLocation()
    {
        return this.geocodedLocation;
    }

    public final String getIntention()
    {
        return this.intention;
    }

    public final String getMoshenghao()
    {
        return this.moshenghao;
    }

    public final String getName()
    {
        return this.name;
    }

    public final boolean getNeedCommit()
    {
        return this.needCommit;
    }

    public final boolean getNeedHide()
    {
        return this.needHide;
    }

    public final boolean getNeedNet()
    {
        return this.needNet;
    }

    public final String getNumber()
    {
        return this.number;
    }

    public final String getSimka()
    {
        return this.simka;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getTypeList()
    {
        return this.typeList;
    }

    public final String getUserKey()
    {
        return this.userKey;
    }

    public final String getUserName()
    {
        return this.userName;
    }

    public final String get_id()
    {
        return this._id;
    }

    public int hashCode()
    {
        int v0_21;
        int v0_0 = this._id;
        boolean v1_0 = 0;
        if (v0_0 != 0) {
            v0_21 = v0_0.hashCode();
        } else {
            v0_21 = 0;
        }
        String v3_3;
        int v0_30 = (v0_21 * 31);
        String v3_26 = this.number;
        if (v3_26 != null) {
            v3_3 = v3_26.hashCode();
        } else {
            v3_3 = 0;
        }
        String v3_8;
        int v0_13 = ((v0_30 + v3_3) * 31);
        String v3_7 = this.date;
        if (v3_7 != null) {
            v3_8 = v3_7.hashCode();
        } else {
            v3_8 = 0;
        }
        String v3_10;
        int v0_15 = ((v0_13 + v3_8) * 31);
        String v3_9 = this.typeList;
        if (v3_9 != null) {
            v3_10 = v3_9.hashCode();
        } else {
            v3_10 = 0;
        }
        String v3_13;
        int v0_18 = s12.c(this.type, ((v0_15 + v3_10) * 31), 31);
        String v3_12 = this.name;
        if (v3_12 != null) {
            v3_13 = v3_12.hashCode();
        } else {
            v3_13 = 0;
        }
        String v3_15;
        int v0_20 = ((v0_18 + v3_13) * 31);
        String v3_14 = this.geocodedLocation;
        if (v3_14 != null) {
            v3_15 = v3_14.hashCode();
        } else {
            v3_15 = 0;
        }
        String v3_17;
        int v0_23 = ((v0_20 + v3_15) * 31);
        String v3_16 = this.dataType;
        if (v3_16 != null) {
            v3_17 = v3_16.hashCode();
        } else {
            v3_17 = 0;
        }
        String v3_19;
        int v0_25 = ((v0_23 + v3_17) * 31);
        String v3_18 = this.title;
        if (v3_18 != null) {
            v3_19 = v3_18.hashCode();
        } else {
            v3_19 = 0;
        }
        String v3_21;
        int v0_27 = ((v0_25 + v3_19) * 31);
        String v3_20 = this.company;
        if (v3_20 != null) {
            v3_21 = v3_20.hashCode();
        } else {
            v3_21 = 0;
        }
        String v3_23;
        int v0_29 = ((v0_27 + v3_21) * 31);
        String v3_22 = this.dayGroup;
        if (v3_22 != null) {
            v3_23 = v3_22.hashCode();
        } else {
            v3_23 = 0;
        }
        String v3_25;
        int v0_32 = ((v0_29 + v3_23) * 31);
        String v3_24 = this.deleteIdList;
        if (v3_24 != null) {
            v3_25 = v3_24.hashCode();
        } else {
            v3_25 = 0;
        }
        String v3_31;
        int v0_37 = qq0.c(qq0.c(qq0.c(((v0_32 + v3_25) * 31), 31, this.needNet), 31, this.needHide), 31, this.needCommit);
        String v3_30 = this.userName;
        if (v3_30 != null) {
            v3_31 = v3_30.hashCode();
        } else {
            v3_31 = 0;
        }
        String v3_0;
        int v0_39 = ((v0_37 + v3_31) * 31);
        String v3_32 = this.userKey;
        if (v3_32 != null) {
            v3_0 = v3_32.hashCode();
        } else {
            v3_0 = 0;
        }
        String v3_5;
        int v0_4 = ax3.b(ee.b(((v0_39 + v3_0) * 31), 31, this.datelong), 31, this.dateString);
        String v3_4 = this.simka;
        if (v3_4 != null) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        int v0_6 = ((v0_4 + v3_5) * 31);
        String v3_6 = this.moshenghao;
        if (v3_6 != null) {
            v1_0 = v3_6.hashCode();
        }
        return (Boolean.hashCode(this.isSipCall) + qq0.c(ax3.b(s12.c(this.count, ((v0_6 + v1_0) * 31), 31), 31, this.intention), 31, this.isAICall));
    }

    public final boolean isAICall()
    {
        return this.isAICall;
    }

    public final boolean isSipCall()
    {
        return this.isSipCall;
    }

    public final void setAICall(boolean p1)
    {
        this.isAICall = p1;
        return;
    }

    public final void setCompany(String p1)
    {
        this.company = p1;
        return;
    }

    public final void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public final void setDataType(String p1)
    {
        this.dataType = p1;
        return;
    }

    public final void setDate(String p1)
    {
        this.date = p1;
        return;
    }

    public final void setDateString(String p1)
    {
        p1.getClass();
        this.dateString = p1;
        return;
    }

    public final void setDatelong(long p1)
    {
        this.datelong = p1;
        return;
    }

    public final void setDayGroup(String p1)
    {
        this.dayGroup = p1;
        return;
    }

    public final void setDeleteIdList(String p1)
    {
        this.deleteIdList = p1;
        return;
    }

    public final void setGeocodedLocation(String p1)
    {
        this.geocodedLocation = p1;
        return;
    }

    public final void setIntention(String p1)
    {
        p1.getClass();
        this.intention = p1;
        return;
    }

    public final void setMoshenghao(String p1)
    {
        this.moshenghao = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public final void setNeedCommit(boolean p1)
    {
        this.needCommit = p1;
        return;
    }

    public final void setNeedHide(boolean p1)
    {
        this.needHide = p1;
        return;
    }

    public final void setNeedNet(boolean p1)
    {
        this.needNet = p1;
        return;
    }

    public final void setNumber(String p1)
    {
        this.number = p1;
        return;
    }

    public final void setSimka(String p1)
    {
        this.simka = p1;
        return;
    }

    public final void setSipCall(boolean p1)
    {
        this.isSipCall = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setTypeList(String p1)
    {
        this.typeList = p1;
        return;
    }

    public final void setUserKey(String p1)
    {
        this.userKey = p1;
        return;
    }

    public final void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }

    public final void set_id(String p1)
    {
        this._id = p1;
        return;
    }

    public String toString()
    {
        String v3_0 = this.date;
        String v4_0 = this.typeList;
        int v5 = this.type;
        String v6 = this.name;
        String v7 = this.geocodedLocation;
        String v8 = this.dataType;
        String v9 = this.title;
        String v10 = this.company;
        String v11 = this.dayGroup;
        String v12 = this.deleteIdList;
        boolean v16 = this.needCommit;
        String v17 = this.userName;
        String v15_2 = this.userKey;
        boolean v18 = this.needNet;
        boolean v19 = this.needHide;
        long v20 = this.datelong;
        String v22 = this.dateString;
        String v23 = this.moshenghao;
        int v24 = this.count;
        String v25 = this.intention;
        boolean v28_1 = this.isSipCall;
        boolean v26 = this.isAICall;
        String v27 = this.simka;
        String v0_4 = qq0.m("CallLogBean(_id=", this._id, ", number=", this.number, ", date=");
        qq0.x(v0_4, v3_0, ", typeList=", v4_0, ", type=");
        qq0.t(v0_4, v5, ", name=", v6, ", geocodedLocation=");
        qq0.x(v0_4, v7, ", dataType=", v8, ", title=");
        qq0.x(v0_4, v9, ", company=", v10, ", dayGroup=");
        qq0.x(v0_4, v11, ", deleteIdList=", v12, ", needNet=");
        qq0.z(v0_4, v18, ", needHide=", v19, ", needCommit=");
        v0_4.append(v16);
        v0_4.append(", userName=");
        v0_4.append(v17);
        v0_4.append(", userKey=");
        v0_4.append(v15_2);
        v0_4.append(", datelong=");
        v0_4.append(v20);
        qq0.x(v0_4, ", dateString=", v22, ", simka=", v27);
        v0_4.append(", moshenghao=");
        v0_4.append(v23);
        v0_4.append(", count=");
        v0_4.append(v24);
        v0_4.append(", intention=");
        v0_4.append(v25);
        v0_4.append(", isAICall=");
        v0_4.append(v26);
        v0_4.append(", isSipCall=");
        v0_4.append(v28_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
