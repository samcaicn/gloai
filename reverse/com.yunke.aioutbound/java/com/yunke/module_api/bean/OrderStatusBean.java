package com.yunke.module_api.bean;
public final class OrderStatusBean implements java.io.Serializable {
    private final String accountName;
    private final Integer actualAmount;
    private final String clueSources;
    private final String companyCode;
    private final String createTime;
    private final String deductOrderId;
    private final String deductSubscriptionId;
    private final Integer effectiveType;
    private final String followUserId;
    private final String followUserName;
    private final String id;
    private final Integer invoiceStatus;
    private final String operatorId;
    private final String operatorName;
    private final String orderDetail;
    private final String orderNo;
    private final String packageId;
    private final Integer packageQuantity;
    private final Integer payMethod;
    private final Integer payType;
    private final Integer rechargePoints;
    private final String rechargeRemark;
    private final Integer rechargeType;
    private final String rechargeUserId;
    private final String rechargeUserName;
    private final Integer rechargeUserType;
    private final String recordTime;
    private final Integer status;
    private final String updateTime;
    private final String yidaCustomerName;
    private final String yidaFlowNo;
    private final String yidaGoodsName;
    private final String yidaSubOrderNo;

    public OrderStatusBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 1, 0);
        return;
    }

    public OrderStatusBean(String p1, String p2, String p3, Integer p4, String p5, String p6, String p7, String p8, String p9, Integer p10, String p11, String p12, String p13, Integer p14, Integer p15, Integer p16, Integer p17, String p18, Integer p19, Integer p20, Integer p21, Integer p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33)
    {
        this.id = p1;
        this.companyCode = p2;
        this.packageId = p3;
        this.packageQuantity = p4;
        this.deductSubscriptionId = p5;
        this.deductOrderId = p6;
        this.orderNo = p7;
        this.rechargeUserId = p8;
        this.rechargeUserName = p9;
        this.rechargeUserType = p10;
        this.operatorId = p11;
        this.operatorName = p12;
        this.accountName = p13;
        this.rechargeType = p14;
        this.effectiveType = p15;
        this.rechargePoints = p16;
        this.actualAmount = p17;
        this.rechargeRemark = p18;
        this.payMethod = p19;
        this.payType = p20;
        this.status = p21;
        this.invoiceStatus = p22;
        this.recordTime = p23;
        this.createTime = p24;
        this.updateTime = p25;
        this.followUserId = p26;
        this.followUserName = p27;
        this.clueSources = p28;
        this.yidaFlowNo = p29;
        this.yidaSubOrderNo = p30;
        this.yidaCustomerName = p31;
        this.yidaGoodsName = p32;
        this.orderDetail = p33;
        return;
    }

    public synthetic OrderStatusBean(String p34, String p35, String p36, Integer p37, String p38, String p39, String p40, String p41, String p42, Integer p43, String p44, String p45, String p46, Integer p47, Integer p48, Integer p49, Integer p50, String p51, Integer p52, Integer p53, Integer p54, Integer p55, String p56, String p57, String p58, String p59, String p60, String p61, String p62, String p63, String p64, String p65, String p66, int p67, int p68, kotlin.jvm.internal.DefaultConstructorMarker p69)
    {
        String v1_1;
        if ((p67 & 1) == 0) {
            v1_1 = p34;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p67 & 2) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = 0;
        }
        String v4_0;
        if ((p67 & 4) == 0) {
            v4_0 = p36;
        } else {
            v4_0 = 0;
        }
        Integer v5_1;
        if ((p67 & 8) == 0) {
            v5_1 = p37;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p67 & 16) == 0) {
            v6_1 = p38;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p67 & 32) == 0) {
            v7_1 = p39;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p67 & 64) == 0) {
            v8_1 = p40;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p67 & 128) == 0) {
            v9_1 = p41;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p67 & 256) == 0) {
            v10_1 = p42;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p67 & 512) == 0) {
            v11_1 = p43;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p67 & 1024) == 0) {
            v12_1 = p44;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p67 & 2048) == 0) {
            v13_1 = p45;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p67 & 4096) == 0) {
            v14_1 = p46;
        } else {
            v14_1 = 0;
        }
        Integer v15_1;
        if ((p67 & 8192) == 0) {
            v15_1 = p47;
        } else {
            v15_1 = 0;
        }
        Integer v2_1;
        if ((p67 & 16384) == 0) {
            v2_1 = p48;
        } else {
            v2_1 = 0;
        }
        Integer v16_2;
        if ((p67 & 32768) == 0) {
            v16_2 = p49;
        } else {
            v16_2 = 0;
        }
        Integer v17_2;
        if ((p67 & 65536) == 0) {
            v17_2 = p50;
        } else {
            v17_2 = 0;
        }
        String v18_2;
        if ((p67 & 131072) == 0) {
            v18_2 = p51;
        } else {
            v18_2 = 0;
        }
        Integer v19_2;
        if ((p67 & 262144) == 0) {
            v19_2 = p52;
        } else {
            v19_2 = 0;
        }
        Integer v20_2;
        if ((p67 & 524288) == 0) {
            v20_2 = p53;
        } else {
            v20_2 = 0;
        }
        Integer v21_2;
        if ((p67 & 1048576) == 0) {
            v21_2 = p54;
        } else {
            v21_2 = 0;
        }
        Integer v22_2;
        if ((p67 & 2097152) == 0) {
            v22_2 = p55;
        } else {
            v22_2 = 0;
        }
        String v23_0;
        if ((p67 & 4194304) == 0) {
            v23_0 = p56;
        } else {
            v23_0 = 0;
        }
        String v24_2;
        if ((p67 & 8388608) == 0) {
            v24_2 = p57;
        } else {
            v24_2 = 0;
        }
        String v25_2;
        if ((p67 & 16777216) == 0) {
            v25_2 = p58;
        } else {
            v25_2 = 0;
        }
        String v26_2;
        if ((p67 & 33554432) == 0) {
            v26_2 = p59;
        } else {
            v26_2 = 0;
        }
        String v27_2;
        if ((p67 & 67108864) == 0) {
            v27_2 = p60;
        } else {
            v27_2 = 0;
        }
        String v28_2;
        if ((p67 & 134217728) == 0) {
            v28_2 = p61;
        } else {
            v28_2 = 0;
        }
        String v29_2;
        if ((p67 & 268435456) == 0) {
            v29_2 = p62;
        } else {
            v29_2 = 0;
        }
        String v30_2;
        if ((p67 & 536870912) == 0) {
            v30_2 = p63;
        } else {
            v30_2 = 0;
        }
        String v31_2;
        if ((p67 & 1073741824) == 0) {
            v31_2 = p64;
        } else {
            v31_2 = 0;
        }
        String v0_2;
        if ((p67 & -2147483648) == 0) {
            v0_2 = p65;
        } else {
            v0_2 = 0;
        }
        String v67_1;
        if ((p68 & 1) == 0) {
            v67_1 = p66;
        } else {
            v67_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_2, v23_0, v24_2, v25_2, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v0_2, v67_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.OrderStatusBean copy$default(com.yunke.module_api.bean.OrderStatusBean p17, String p18, String p19, String p20, Integer p21, String p22, String p23, String p24, String p25, String p26, Integer p27, String p28, String p29, String p30, Integer p31, Integer p32, Integer p33, Integer p34, String p35, Integer p36, Integer p37, Integer p38, Integer p39, String p40, String p41, String p42, String p43, String p44, String p45, String p46, String p47, String p48, String p49, String p50, int p51, int p52, Object p53)
    {
        Integer v2_1;
        if ((p51 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p51 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.companyCode;
        }
        String v4_1;
        if ((p51 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.packageId;
        }
        Integer v5_1;
        if ((p51 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.packageQuantity;
        }
        String v6_1;
        if ((p51 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.deductSubscriptionId;
        }
        String v7_1;
        if ((p51 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.deductOrderId;
        }
        String v8_1;
        if ((p51 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.orderNo;
        }
        String v9_1;
        if ((p51 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.rechargeUserId;
        }
        String v10_1;
        if ((p51 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.rechargeUserName;
        }
        Integer v11_1;
        if ((p51 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.rechargeUserType;
        }
        String v12_1;
        if ((p51 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.operatorId;
        }
        String v13_1;
        if ((p51 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.operatorName;
        }
        String v14_1;
        if ((p51 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.accountName;
        }
        Integer v15_1;
        if ((p51 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.rechargeType;
        }
        Integer v2_3;
        if ((p51 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.effectiveType;
        }
        String v1_13;
        if ((p51 & 32768) == 0) {
            v1_13 = p33;
        } else {
            v1_13 = p17.rechargePoints;
        }
        String v1_14;
        String v19_2 = v1_13;
        if ((p51 & 65536) == 0) {
            v1_14 = p34;
        } else {
            v1_14 = p17.actualAmount;
        }
        String v1_15;
        String v20_2 = v1_14;
        if ((p51 & 131072) == 0) {
            v1_15 = p35;
        } else {
            v1_15 = p17.rechargeRemark;
        }
        String v1_16;
        String v21_2 = v1_15;
        if ((p51 & 262144) == 0) {
            v1_16 = p36;
        } else {
            v1_16 = p17.payMethod;
        }
        String v1_17;
        Integer v22_2 = v1_16;
        if ((p51 & 524288) == 0) {
            v1_17 = p37;
        } else {
            v1_17 = p17.payType;
        }
        String v1_18;
        String v23_2 = v1_17;
        if ((p51 & 1048576) == 0) {
            v1_18 = p38;
        } else {
            v1_18 = p17.status;
        }
        String v1_1;
        String v24_1 = v1_18;
        if ((p51 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.invoiceStatus;
        }
        String v1_2;
        String v25_1 = v1_1;
        if ((p51 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.recordTime;
        }
        String v1_3;
        String v26_1 = v1_2;
        if ((p51 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.createTime;
        }
        String v1_4;
        String v27_1 = v1_3;
        if ((p51 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.updateTime;
        }
        String v1_5;
        Integer v28_1 = v1_4;
        if ((p51 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.followUserId;
        }
        String v1_6;
        String v29_1 = v1_5;
        if ((p51 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.followUserName;
        }
        String v1_7;
        String v30_1 = v1_6;
        if ((p51 & 134217728) == 0) {
            v1_7 = p45;
        } else {
            v1_7 = p17.clueSources;
        }
        String v1_8;
        String v31_1 = v1_7;
        if ((p51 & 268435456) == 0) {
            v1_8 = p46;
        } else {
            v1_8 = p17.yidaFlowNo;
        }
        String v1_9;
        Integer v32_1 = v1_8;
        if ((p51 & 536870912) == 0) {
            v1_9 = p47;
        } else {
            v1_9 = p17.yidaSubOrderNo;
        }
        String v1_10;
        Integer v33_1 = v1_9;
        if ((p51 & 1073741824) == 0) {
            v1_10 = p48;
        } else {
            v1_10 = p17.yidaCustomerName;
        }
        String v1_11;
        Integer v34_1 = v1_10;
        if ((p51 & -2147483648) == 0) {
            v1_11 = p49;
        } else {
            v1_11 = p17.yidaGoodsName;
        }
        String v23_1;
        Integer v43_1;
        String v31_2;
        String v44_1;
        String v45_1;
        Integer v32_2;
        String v24_2;
        String v46_1;
        Integer v47_1;
        Integer v33_2;
        String v25_2;
        Integer v48_1;
        Integer v49_1;
        Integer v34_2;
        String v26_2;
        String v35_1;
        String v27_2;
        String v50_1;
        String v36_1;
        String v51_1;
        Integer v37_1;
        Integer v28_2;
        String v38_1;
        String v20_1;
        String v39_1;
        String v29_2;
        String v21_1;
        String v40_1;
        Integer v22_1;
        String v41_1;
        String v30_2;
        String v42_1;
        if ((p52 & 1) == 0) {
            v51_1 = p50;
            v50_1 = v1_11;
            v35_1 = v20_2;
            v36_1 = v21_2;
            v37_1 = v22_2;
            v38_1 = v23_2;
            v39_1 = v24_1;
            v40_1 = v25_1;
            v41_1 = v26_1;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v33_1;
            v49_1 = v34_1;
            v33_2 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_2 = v7_1;
            v25_2 = v8_1;
            v26_2 = v9_1;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v34_2 = v19_2;
        } else {
            v50_1 = v1_11;
            v51_1 = p17.orderDetail;
            v36_1 = v21_2;
            v37_1 = v22_2;
            v38_1 = v23_2;
            v39_1 = v24_1;
            v40_1 = v25_1;
            v41_1 = v26_1;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v33_1;
            v49_1 = v34_1;
            v33_2 = v2_3;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_2 = v7_1;
            v25_2 = v8_1;
            v26_2 = v9_1;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v34_2 = v19_2;
            v35_1 = v20_2;
            v20_1 = v3_1;
        }
        return p17.copy(v2_1, v20_1, v21_1, v22_1, v23_1, v24_2, v25_2, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v34_2, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49_1, v50_1, v51_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.rechargeUserType;
    }

    public final String component11()
    {
        return this.operatorId;
    }

    public final String component12()
    {
        return this.operatorName;
    }

    public final String component13()
    {
        return this.accountName;
    }

    public final Integer component14()
    {
        return this.rechargeType;
    }

    public final Integer component15()
    {
        return this.effectiveType;
    }

    public final Integer component16()
    {
        return this.rechargePoints;
    }

    public final Integer component17()
    {
        return this.actualAmount;
    }

    public final String component18()
    {
        return this.rechargeRemark;
    }

    public final Integer component19()
    {
        return this.payMethod;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final Integer component20()
    {
        return this.payType;
    }

    public final Integer component21()
    {
        return this.status;
    }

    public final Integer component22()
    {
        return this.invoiceStatus;
    }

    public final String component23()
    {
        return this.recordTime;
    }

    public final String component24()
    {
        return this.createTime;
    }

    public final String component25()
    {
        return this.updateTime;
    }

    public final String component26()
    {
        return this.followUserId;
    }

    public final String component27()
    {
        return this.followUserName;
    }

    public final String component28()
    {
        return this.clueSources;
    }

    public final String component29()
    {
        return this.yidaFlowNo;
    }

    public final String component3()
    {
        return this.packageId;
    }

    public final String component30()
    {
        return this.yidaSubOrderNo;
    }

    public final String component31()
    {
        return this.yidaCustomerName;
    }

    public final String component32()
    {
        return this.yidaGoodsName;
    }

    public final String component33()
    {
        return this.orderDetail;
    }

    public final Integer component4()
    {
        return this.packageQuantity;
    }

    public final String component5()
    {
        return this.deductSubscriptionId;
    }

    public final String component6()
    {
        return this.deductOrderId;
    }

    public final String component7()
    {
        return this.orderNo;
    }

    public final String component8()
    {
        return this.rechargeUserId;
    }

    public final String component9()
    {
        return this.rechargeUserName;
    }

    public final com.yunke.module_api.bean.OrderStatusBean copy(String p35, String p36, String p37, Integer p38, String p39, String p40, String p41, String p42, String p43, Integer p44, String p45, String p46, String p47, Integer p48, Integer p49, Integer p50, Integer p51, String p52, Integer p53, Integer p54, Integer p55, Integer p56, String p57, String p58, String p59, String p60, String p61, String p62, String p63, String p64, String p65, String p66, String p67)
    {
        return new com.yunke.module_api.bean.OrderStatusBean(p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61, p62, p63, p64, p65, p66, p67);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.OrderStatusBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.OrderStatusBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.OrderStatusBean) p5).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageId, ((com.yunke.module_api.bean.OrderStatusBean) p5).packageId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageQuantity, ((com.yunke.module_api.bean.OrderStatusBean) p5).packageQuantity)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.deductSubscriptionId, ((com.yunke.module_api.bean.OrderStatusBean) p5).deductSubscriptionId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.deductOrderId, ((com.yunke.module_api.bean.OrderStatusBean) p5).deductOrderId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderNo, ((com.yunke.module_api.bean.OrderStatusBean) p5).orderNo)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargeUserId, ((com.yunke.module_api.bean.OrderStatusBean) p5).rechargeUserId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargeUserName, ((com.yunke.module_api.bean.OrderStatusBean) p5).rechargeUserName)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargeUserType, ((com.yunke.module_api.bean.OrderStatusBean) p5).rechargeUserType)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.operatorId, ((com.yunke.module_api.bean.OrderStatusBean) p5).operatorId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.operatorName, ((com.yunke.module_api.bean.OrderStatusBean) p5).operatorName)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.accountName, ((com.yunke.module_api.bean.OrderStatusBean) p5).accountName)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargeType, ((com.yunke.module_api.bean.OrderStatusBean) p5).rechargeType)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.effectiveType, ((com.yunke.module_api.bean.OrderStatusBean) p5).effectiveType)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargePoints, ((com.yunke.module_api.bean.OrderStatusBean) p5).rechargePoints)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.actualAmount, ((com.yunke.module_api.bean.OrderStatusBean) p5).actualAmount)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rechargeRemark, ((com.yunke.module_api.bean.OrderStatusBean) p5).rechargeRemark)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.payMethod, ((com.yunke.module_api.bean.OrderStatusBean) p5).payMethod)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.payType, ((com.yunke.module_api.bean.OrderStatusBean) p5).payType)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.OrderStatusBean) p5).status)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.invoiceStatus, ((com.yunke.module_api.bean.OrderStatusBean) p5).invoiceStatus)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.module_api.bean.OrderStatusBean) p5).recordTime)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.OrderStatusBean) p5).createTime)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.module_api.bean.OrderStatusBean) p5).updateTime)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.followUserId, ((com.yunke.module_api.bean.OrderStatusBean) p5).followUserId)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.followUserName, ((com.yunke.module_api.bean.OrderStatusBean) p5).followUserName)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.clueSources, ((com.yunke.module_api.bean.OrderStatusBean) p5).clueSources)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.yidaFlowNo, ((com.yunke.module_api.bean.OrderStatusBean) p5).yidaFlowNo)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.yidaSubOrderNo, ((com.yunke.module_api.bean.OrderStatusBean) p5).yidaSubOrderNo)) {
                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.yidaCustomerName, ((com.yunke.module_api.bean.OrderStatusBean) p5).yidaCustomerName)) {
                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.yidaGoodsName, ((com.yunke.module_api.bean.OrderStatusBean) p5).yidaGoodsName)) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderDetail, ((com.yunke.module_api.bean.OrderStatusBean) p5).orderDetail)) {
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

    public final String getAccountName()
    {
        return this.accountName;
    }

    public final Integer getActualAmount()
    {
        return this.actualAmount;
    }

    public final String getClueSources()
    {
        return this.clueSources;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getDeductOrderId()
    {
        return this.deductOrderId;
    }

    public final String getDeductSubscriptionId()
    {
        return this.deductSubscriptionId;
    }

    public final Integer getEffectiveType()
    {
        return this.effectiveType;
    }

    public final String getFollowUserId()
    {
        return this.followUserId;
    }

    public final String getFollowUserName()
    {
        return this.followUserName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final Integer getInvoiceStatus()
    {
        return this.invoiceStatus;
    }

    public final String getOperatorId()
    {
        return this.operatorId;
    }

    public final String getOperatorName()
    {
        return this.operatorName;
    }

    public final String getOrderDetail()
    {
        return this.orderDetail;
    }

    public final String getOrderNo()
    {
        return this.orderNo;
    }

    public final String getPackageId()
    {
        return this.packageId;
    }

    public final Integer getPackageQuantity()
    {
        return this.packageQuantity;
    }

    public final Integer getPayMethod()
    {
        return this.payMethod;
    }

    public final Integer getPayType()
    {
        return this.payType;
    }

    public final Integer getRechargePoints()
    {
        return this.rechargePoints;
    }

    public final String getRechargeRemark()
    {
        return this.rechargeRemark;
    }

    public final Integer getRechargeType()
    {
        return this.rechargeType;
    }

    public final String getRechargeUserId()
    {
        return this.rechargeUserId;
    }

    public final String getRechargeUserName()
    {
        return this.rechargeUserName;
    }

    public final Integer getRechargeUserType()
    {
        return this.rechargeUserType;
    }

    public final String getRecordTime()
    {
        return this.recordTime;
    }

    public final Integer getStatus()
    {
        return this.status;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getYidaCustomerName()
    {
        return this.yidaCustomerName;
    }

    public final String getYidaFlowNo()
    {
        return this.yidaFlowNo;
    }

    public final String getYidaGoodsName()
    {
        return this.yidaGoodsName;
    }

    public final String getYidaSubOrderNo()
    {
        return this.yidaSubOrderNo;
    }

    public int hashCode()
    {
        int v0_46;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_46 = v0_0.hashCode();
        } else {
            v0_46 = 0;
        }
        int v2_0;
        int v0_53 = (v0_46 * 31);
        int v2_52 = this.companyCode;
        if (v2_52 != 0) {
            v2_0 = v2_52.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_22;
        int v0_10 = ((v0_53 + v2_0) * 31);
        int v2_12 = this.packageId;
        if (v2_12 != 0) {
            v2_22 = v2_12.hashCode();
        } else {
            v2_22 = 0;
        }
        int v2_39;
        int v0_32 = ((v0_10 + v2_22) * 31);
        int v2_34 = this.packageQuantity;
        if (v2_34 != 0) {
            v2_39 = v2_34.hashCode();
        } else {
            v2_39 = 0;
        }
        int v2_41;
        int v0_43 = ((v0_32 + v2_39) * 31);
        int v2_40 = this.deductSubscriptionId;
        if (v2_40 != 0) {
            v2_41 = v2_40.hashCode();
        } else {
            v2_41 = 0;
        }
        int v2_43;
        int v0_45 = ((v0_43 + v2_41) * 31);
        int v2_42 = this.deductOrderId;
        if (v2_42 != 0) {
            v2_43 = v2_42.hashCode();
        } else {
            v2_43 = 0;
        }
        int v2_45;
        int v0_48 = ((v0_45 + v2_43) * 31);
        int v2_44 = this.orderNo;
        if (v2_44 != 0) {
            v2_45 = v2_44.hashCode();
        } else {
            v2_45 = 0;
        }
        int v2_47;
        int v0_50 = ((v0_48 + v2_45) * 31);
        int v2_46 = this.rechargeUserId;
        if (v2_46 != 0) {
            v2_47 = v2_46.hashCode();
        } else {
            v2_47 = 0;
        }
        int v2_49;
        int v0_52 = ((v0_50 + v2_47) * 31);
        int v2_48 = this.rechargeUserName;
        if (v2_48 != 0) {
            v2_49 = v2_48.hashCode();
        } else {
            v2_49 = 0;
        }
        int v2_51;
        int v0_55 = ((v0_52 + v2_49) * 31);
        int v2_50 = this.rechargeUserType;
        if (v2_50 != 0) {
            v2_51 = v2_50.hashCode();
        } else {
            v2_51 = 0;
        }
        int v2_54;
        int v0_57 = ((v0_55 + v2_51) * 31);
        int v2_53 = this.operatorId;
        if (v2_53 != 0) {
            v2_54 = v2_53.hashCode();
        } else {
            v2_54 = 0;
        }
        int v2_56;
        int v0_59 = ((v0_57 + v2_54) * 31);
        int v2_55 = this.operatorName;
        if (v2_55 != 0) {
            v2_56 = v2_55.hashCode();
        } else {
            v2_56 = 0;
        }
        int v2_58;
        int v0_61 = ((v0_59 + v2_56) * 31);
        int v2_57 = this.accountName;
        if (v2_57 != 0) {
            v2_58 = v2_57.hashCode();
        } else {
            v2_58 = 0;
        }
        int v2_60;
        int v0_63 = ((v0_61 + v2_58) * 31);
        int v2_59 = this.rechargeType;
        if (v2_59 != 0) {
            v2_60 = v2_59.hashCode();
        } else {
            v2_60 = 0;
        }
        int v2_1;
        int v0_65 = ((v0_63 + v2_60) * 31);
        int v2_61 = this.effectiveType;
        if (v2_61 != 0) {
            v2_1 = v2_61.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_65 + v2_1) * 31);
        int v2_2 = this.rechargePoints;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_4 = ((v0_2 + v2_3) * 31);
        int v2_4 = this.actualAmount;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_6 = ((v0_4 + v2_5) * 31);
        int v2_6 = this.rechargeRemark;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_9 = ((v0_6 + v2_7) * 31);
        int v2_8 = this.payMethod;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_12 = ((v0_9 + v2_9) * 31);
        int v2_10 = this.payType;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_14;
        int v0_14 = ((v0_12 + v2_11) * 31);
        int v2_13 = this.status;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_16 = ((v0_14 + v2_14) * 31);
        int v2_15 = this.invoiceStatus;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_18;
        int v0_18 = ((v0_16 + v2_16) * 31);
        int v2_17 = this.recordTime;
        if (v2_17 != 0) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        int v2_20;
        int v0_20 = ((v0_18 + v2_18) * 31);
        int v2_19 = this.createTime;
        if (v2_19 != 0) {
            v2_20 = v2_19.hashCode();
        } else {
            v2_20 = 0;
        }
        int v2_23;
        int v0_22 = ((v0_20 + v2_20) * 31);
        int v2_21 = this.updateTime;
        if (v2_21 != 0) {
            v2_23 = v2_21.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v0_24 = ((v0_22 + v2_23) * 31);
        int v2_24 = this.followUserId;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_27;
        int v0_26 = ((v0_24 + v2_25) * 31);
        int v2_26 = this.followUserName;
        if (v2_26 != 0) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v2_29;
        int v0_28 = ((v0_26 + v2_27) * 31);
        int v2_28 = this.clueSources;
        if (v2_28 != 0) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        int v2_31;
        int v0_31 = ((v0_28 + v2_29) * 31);
        int v2_30 = this.yidaFlowNo;
        if (v2_30 != 0) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        int v2_33;
        int v0_34 = ((v0_31 + v2_31) * 31);
        int v2_32 = this.yidaSubOrderNo;
        if (v2_32 != 0) {
            v2_33 = v2_32.hashCode();
        } else {
            v2_33 = 0;
        }
        int v2_36;
        int v0_36 = ((v0_34 + v2_33) * 31);
        int v2_35 = this.yidaCustomerName;
        if (v2_35 != 0) {
            v2_36 = v2_35.hashCode();
        } else {
            v2_36 = 0;
        }
        int v2_38;
        int v0_38 = ((v0_36 + v2_36) * 31);
        int v2_37 = this.yidaGoodsName;
        if (v2_37 != 0) {
            v2_38 = v2_37.hashCode();
        } else {
            v2_38 = 0;
        }
        int v0_40 = ((v0_38 + v2_38) * 31);
        String v3_1 = this.orderDetail;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_40 + v1);
    }

    public String toString()
    {
        String v3_5 = this.packageId;
        String v4_5 = this.packageQuantity;
        String v5 = this.deductSubscriptionId;
        String v6 = this.deductOrderId;
        String v7 = this.orderNo;
        String v8 = this.rechargeUserId;
        String v9 = this.rechargeUserName;
        Integer v10 = this.rechargeUserType;
        String v11 = this.operatorId;
        String v12 = this.operatorName;
        Integer v14 = this.rechargeType;
        Integer v16 = this.effectiveType;
        Integer v17 = this.rechargePoints;
        Integer v18 = this.actualAmount;
        String v19 = this.rechargeRemark;
        Integer v20 = this.payMethod;
        Integer v21 = this.payType;
        Integer v22 = this.status;
        Integer v23 = this.invoiceStatus;
        String v24 = this.recordTime;
        String v25 = this.createTime;
        String v26 = this.updateTime;
        String v27 = this.followUserId;
        String v28 = this.followUserName;
        String v29 = this.clueSources;
        String v30 = this.yidaFlowNo;
        String v31 = this.yidaSubOrderNo;
        String v32 = this.yidaCustomerName;
        String v35_1 = this.orderDetail;
        String v33 = this.yidaGoodsName;
        String v34 = this.accountName;
        String v0_4 = qq0.m("OrderStatusBean(id=", this.id, ", companyCode=", this.companyCode, ", packageId=");
        qq0.w(v0_4, v3_5, ", packageQuantity=", v4_5, ", deductSubscriptionId=");
        qq0.x(v0_4, v5, ", deductOrderId=", v6, ", orderNo=");
        qq0.x(v0_4, v7, ", rechargeUserId=", v8, ", rechargeUserName=");
        qq0.w(v0_4, v9, ", rechargeUserType=", v10, ", operatorId=");
        qq0.x(v0_4, v11, ", operatorName=", v12, ", accountName=");
        qq0.w(v0_4, v34, ", rechargeType=", v14, ", effectiveType=");
        s12.x(v0_4, v16, ", rechargePoints=", v17, ", actualAmount=");
        qq0.u(v0_4, v18, ", rechargeRemark=", v19, ", payMethod=");
        s12.x(v0_4, v20, ", payType=", v21, ", status=");
        s12.x(v0_4, v22, ", invoiceStatus=", v23, ", recordTime=");
        qq0.x(v0_4, v24, ", createTime=", v25, ", updateTime=");
        qq0.x(v0_4, v26, ", followUserId=", v27, ", followUserName=");
        qq0.x(v0_4, v28, ", clueSources=", v29, ", yidaFlowNo=");
        qq0.x(v0_4, v30, ", yidaSubOrderNo=", v31, ", yidaCustomerName=");
        qq0.x(v0_4, v32, ", yidaGoodsName=", v33, ", orderDetail=");
        return ee.k(v0_4, v35_1, ")");
    }
}
