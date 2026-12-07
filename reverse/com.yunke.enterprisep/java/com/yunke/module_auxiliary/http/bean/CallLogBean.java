package com.yunke.module_auxiliary.http.bean;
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
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
        return;
    }

    public CallLogBean(String p6, String p7, String p8, String p9, int p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, boolean p18, boolean p19, boolean p20, String p21, String p22, long p23, String p25, String p26, String p27, int p28, String p29, boolean p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "dateString");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "intention");
        this._id = p6;
        this.number = p7;
        this.date = p8;
        this.typeList = p9;
        this.type = p10;
        this.name = p11;
        this.geocodedLocation = p12;
        this.dataType = p13;
        this.title = p14;
        this.company = p15;
        this.dayGroup = p16;
        this.deleteIdList = p17;
        this.needNet = p18;
        this.needHide = p19;
        this.needCommit = p20;
        this.userName = p21;
        this.userKey = p22;
        this.datelong = p23;
        this.dateString = p25;
        this.simka = p26;
        this.moshenghao = p27;
        this.count = p28;
        this.intention = p29;
        this.isAICall = p30;
        return;
    }

    public synthetic CallLogBean(String p28, String p29, String p30, String p31, int p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, boolean p42, String p43, String p44, long p45, String p47, String p48, String p49, int p50, String p51, boolean p52, int p53, kotlin.jvm.internal.DefaultConstructorMarker p54)
    {
        String v1_1;
        if ((p53 & 1) == 0) {
            v1_1 = p28;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p53 & 2) == 0) {
            v3_1 = p29;
        } else {
            v3_1 = 0;
        }
        String v4_0;
        if ((p53 & 4) == 0) {
            v4_0 = p30;
        } else {
            v4_0 = 0;
        }
        String v5_1;
        if ((p53 & 8) == 0) {
            v5_1 = p31;
        } else {
            v5_1 = 0;
        }
        int v6_1;
        if ((p53 & 16) == 0) {
            v6_1 = p32;
        } else {
            v6_1 = 0;
        }
        String v8_1;
        if ((p53 & 32) == 0) {
            v8_1 = p33;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p53 & 64) == 0) {
            v9_1 = p34;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p53 & 128) == 0) {
            v10_1 = p35;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p53 & 256) == 0) {
            v11_1 = p36;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p53 & 512) == 0) {
            v12_1 = p37;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p53 & 1024) == 0) {
            v13_1 = p38;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p53 & 2048) == 0) {
            v14_1 = p39;
        } else {
            v14_1 = 0;
        }
        boolean v15_1;
        if ((p53 & 4096) == 0) {
            v15_1 = p40;
        } else {
            v15_1 = 0;
        }
        boolean v2_1;
        if ((p53 & 8192) == 0) {
            v2_1 = p41;
        } else {
            v2_1 = 0;
        }
        boolean v7_1;
        if ((p53 & 16384) == 0) {
            v7_1 = p42;
        } else {
            v7_1 = 0;
        }
        String v16_2;
        if ((p53 & 32768) == 0) {
            v16_2 = p43;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p53 & 65536) == 0) {
            v17_2 = p44;
        } else {
            v17_2 = 0;
        }
        long v18_2;
        if ((p53 & 131072) == 0) {
            v18_2 = p45;
        } else {
            v18_2 = 0;
        }
        String v20_2;
        String v21 = "";
        if ((p53 & 262144) == 0) {
            v20_2 = p47;
        } else {
            v20_2 = "";
        }
        String v22_2;
        if ((p53 & 524288) == 0) {
            v22_2 = p48;
        } else {
            v22_2 = 0;
        }
        String v23_2;
        if ((p53 & 1048576) == 0) {
            v23_2 = p49;
        } else {
            v23_2 = 0;
        }
        int v24_2;
        boolean v25 = 1;
        if ((p53 & 2097152) == 0) {
            v24_2 = p50;
        } else {
            v24_2 = 1;
        }
        if ((p53 & 4194304) == 0) {
            v21 = p51;
        }
        if ((p53 & 8388608) == 0) {
            v25 = p52;
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v7_1, v16_2, v17_2, v18_2, v20_2, v22_2, v23_2, v24_2, v21, v25);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CallLogBean copy$default(com.yunke.module_auxiliary.http.bean.CallLogBean p17, String p18, String p19, String p20, String p21, int p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, boolean p30, boolean p31, boolean p32, String p33, String p34, long p35, String p37, String p38, String p39, int p40, String p41, boolean p42, int p43, Object p44)
    {
        String v2_1;
        if ((p43 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17._id;
        }
        String v3_1;
        if ((p43 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.number;
        }
        String v4_1;
        if ((p43 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.date;
        }
        String v5_1;
        if ((p43 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.typeList;
        }
        int v6_1;
        if ((p43 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.type;
        }
        String v7_1;
        if ((p43 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.name;
        }
        String v8_1;
        if ((p43 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.geocodedLocation;
        }
        String v9_1;
        if ((p43 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.dataType;
        }
        String v10_1;
        if ((p43 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.title;
        }
        String v11_1;
        if ((p43 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.company;
        }
        String v12_1;
        if ((p43 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.dayGroup;
        }
        String v13_1;
        if ((p43 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.deleteIdList;
        }
        String v14_1;
        if ((p43 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.needNet;
        }
        String v15_3;
        if ((p43 & 8192) == 0) {
            v15_3 = p31;
        } else {
            v15_3 = p17.needHide;
        }
        String v15_5;
        if ((p43 & 16384) == 0) {
            v15_5 = p32;
        } else {
            v15_5 = p17.needCommit;
        }
        String v15_6;
        if ((p43 & 32768) == 0) {
            v15_6 = p33;
        } else {
            v15_6 = p17.userName;
        }
        String v15_7;
        if ((p43 & 65536) == 0) {
            v15_7 = p34;
        } else {
            v15_7 = p17.userKey;
        }
        String v14_2;
        if ((p43 & 131072) == 0) {
            v14_2 = p35;
        } else {
            v14_2 = p17.datelong;
        }
        String v14_3;
        if ((p43 & 262144) == 0) {
            v14_3 = p37;
        } else {
            v14_3 = p17.dateString;
        }
        String v15_10;
        if ((524288 & p43) == 0) {
            v15_10 = p38;
        } else {
            v15_10 = p17.simka;
        }
        String v15_11;
        if ((p43 & 1048576) == 0) {
            v15_11 = p39;
        } else {
            v15_11 = p17.moshenghao;
        }
        String v15_0;
        if ((p43 & 2097152) == 0) {
            v15_0 = p40;
        } else {
            v15_0 = p17.count;
        }
        String v15_1;
        if ((p43 & 4194304) == 0) {
            v15_1 = p41;
        } else {
            v15_1 = p17.intention;
        }
        boolean v1_2;
        if ((p43 & 8388608) == 0) {
            v1_2 = p42;
        } else {
            v1_2 = p17.isAICall;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_3, v15_5, v15_6, v15_7, v14_2, v14_3, v15_10, v15_11, v15_0, v15_1, v1_2);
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

    public final com.yunke.module_auxiliary.http.bean.CallLogBean copy(String p28, String p29, String p30, String p31, int p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, boolean p42, String p43, String p44, long p45, String p47, String p48, String p49, int p50, String p51, boolean p52)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "dateString");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "intention");
        com.yunke.module_auxiliary.http.bean.CallLogBean v26 = new com.yunke.module_auxiliary.http.bean.CallLogBean;
        v26(p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p47, p48, p49, p50, p51, p52);
        return v26;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_auxiliary.http.bean.CallLogBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this._id, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8)._id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.number, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).number)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).date)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.typeList, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).typeList)) {
                                if (this.type == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).type) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).name)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.geocodedLocation, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).geocodedLocation)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dataType, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).dataType)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).title)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).company)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dayGroup, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).dayGroup)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.deleteIdList, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).deleteIdList)) {
                                                                if (this.needNet == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).needNet) {
                                                                    if (this.needHide == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).needHide) {
                                                                        if (this.needCommit == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).needCommit) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).userName)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userKey, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).userKey)) {
                                                                                    if (this.datelong == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).datelong) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dateString, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).dateString)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.simka, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).simka)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.moshenghao, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).moshenghao)) {
                                                                                                    if (this.count == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).count) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.intention, ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).intention)) {
                                                                                                            if (this.isAICall == ((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).isAICall) {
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
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_21 = v0_0.hashCode();
        } else {
            v0_21 = 0;
        }
        int v2_0;
        int v0_28 = (v0_21 * 31);
        int v2_30 = this.number;
        if (v2_30 != 0) {
            v2_0 = v2_30.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_13;
        int v0_10 = ((v0_28 + v2_0) * 31);
        int v2_12 = this.date;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_16 = ((v0_10 + v2_13) * 31);
        int v2_14 = this.typeList;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v0_20;
        int v2_19 = ((Integer.hashCode(this.type) + ((v0_16 + v2_15) * 31)) * 31);
        int v0_19 = this.name;
        if (v0_19 != 0) {
            v0_20 = v0_19.hashCode();
        } else {
            v0_20 = 0;
        }
        int v0_23;
        int v2_21 = ((v2_19 + v0_20) * 31);
        int v0_22 = this.geocodedLocation;
        if (v0_22 != 0) {
            v0_23 = v0_22.hashCode();
        } else {
            v0_23 = 0;
        }
        int v0_25;
        int v2_23 = ((v2_21 + v0_23) * 31);
        int v0_24 = this.dataType;
        if (v0_24 != 0) {
            v0_25 = v0_24.hashCode();
        } else {
            v0_25 = 0;
        }
        int v0_27;
        int v2_25 = ((v2_23 + v0_25) * 31);
        int v0_26 = this.title;
        if (v0_26 != 0) {
            v0_27 = v0_26.hashCode();
        } else {
            v0_27 = 0;
        }
        int v0_30;
        int v2_27 = ((v2_25 + v0_27) * 31);
        int v0_29 = this.company;
        if (v0_29 != 0) {
            v0_30 = v0_29.hashCode();
        } else {
            v0_30 = 0;
        }
        int v0_32;
        int v2_29 = ((v2_27 + v0_30) * 31);
        int v0_31 = this.dayGroup;
        if (v0_31 != 0) {
            v0_32 = v0_31.hashCode();
        } else {
            v0_32 = 0;
        }
        int v0_34;
        int v2_32 = ((v2_29 + v0_32) * 31);
        int v0_33 = this.deleteIdList;
        if (v0_33 != 0) {
            v0_34 = v0_33.hashCode();
        } else {
            v0_34 = 0;
        }
        int v2_1;
        int v0_42 = ((Boolean.hashCode(this.needCommit) + ((Boolean.hashCode(this.needHide) + ((Boolean.hashCode(this.needNet) + ((v2_32 + v0_34) * 31)) * 31)) * 31)) * 31);
        int v2_39 = this.userName;
        if (v2_39 != 0) {
            v2_1 = v2_39.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_42 + v2_1) * 31);
        int v2_2 = this.userKey;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_9;
        int v0_6 = androidx.constraintlayout.core.motion.utils.a.d(this.dateString, ((Long.hashCode(this.datelong) + ((v0_2 + v2_3) * 31)) * 31), 31);
        int v2_8 = this.simka;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v0_9 = ((v0_6 + v2_9) * 31);
        int v2_10 = this.moshenghao;
        if (v2_10 != 0) {
            v1_0 = v2_10.hashCode();
        }
        return (Boolean.hashCode(this.isAICall) + androidx.constraintlayout.core.motion.utils.a.d(this.intention, ((Integer.hashCode(this.count) + ((v0_9 + v1_0) * 31)) * 31), 31));
    }

    public final boolean isAICall()
    {
        return this.isAICall;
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

    public final void setDateString(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.dateString = p2;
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

    public final void setIntention(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.intention = p2;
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
        boolean v13 = this.needNet;
        boolean v16 = this.needCommit;
        String v17 = this.userName;
        boolean v18 = this.needHide;
        String v19 = this.userKey;
        long v20 = this.datelong;
        String v22 = this.dateString;
        String v23 = this.moshenghao;
        int v24 = this.count;
        String v25 = this.intention;
        boolean v26 = this.isAICall;
        String v27 = this.simka;
        String v0_3 = androidx.constraintlayout.core.motion.utils.a.u("CallLogBean(_id=", this._id, ", number=", this.number, ", date=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_3, v3_0, ", typeList=", v4_0, ", type=");
        v0_3.append(v5);
        v0_3.append(", name=");
        v0_3.append(v6);
        v0_3.append(", geocodedLocation=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_3, v7, ", dataType=", v8, ", title=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_3, v9, ", company=", v10, ", dayGroup=");
        androidx.constraintlayout.core.motion.utils.a.z(v0_3, v11, ", deleteIdList=", v12, ", needNet=");
        v0_3.append(v13);
        v0_3.append(", needHide=");
        v0_3.append(v18);
        v0_3.append(", needCommit=");
        v0_3.append(v16);
        v0_3.append(", userName=");
        v0_3.append(v17);
        v0_3.append(", userKey=");
        v0_3.append(v19);
        v0_3.append(", datelong=");
        v0_3.append(v20);
        androidx.constraintlayout.core.motion.utils.a.z(v0_3, ", dateString=", v22, ", simka=", v27);
        v0_3.append(", moshenghao=");
        v0_3.append(v23);
        v0_3.append(", count=");
        v0_3.append(v24);
        v0_3.append(", intention=");
        v0_3.append(v25);
        v0_3.append(", isAICall=");
        v0_3.append(v26);
        v0_3.append(")");
        return v0_3.toString();
    }
}
