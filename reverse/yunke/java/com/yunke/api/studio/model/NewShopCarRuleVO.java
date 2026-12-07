package com.yunke.api.studio.model;
public final class NewShopCarRuleVO {
    private boolean byDigitalGoodsOpen;
    private boolean byKeywordOpen;
    private java.util.List byKeywords;
    private Integer byMaterialType;
    private boolean byMaterialsOpen;
    private java.util.List byTime;
    private boolean byTimeOpen;
    private String componentId;
    private java.util.List digitalGoodsBindings;
    private com.yunke.api.live.model.LiveType liveType;
    private com.yunke.api.studio.model.ShopCarProductComponent productAudioComponent;
    private com.yunke.api.studio.model.ShopCarProductComponent productComponent1;
    private com.yunke.api.studio.model.ShopCarProductComponent productComponent2;
    private com.yunke.api.studio.model.ShopCarProductComponent productComponent3;
    private int type;

    public NewShopCarRuleVO(boolean p3, boolean p4, boolean p5, boolean p6, Integer p7, com.yunke.api.studio.model.ShopCarProductComponent p8, com.yunke.api.studio.model.ShopCarProductComponent p9, com.yunke.api.studio.model.ShopCarProductComponent p10, com.yunke.api.studio.model.ShopCarProductComponent p11, String p12, java.util.List p13, java.util.List p14, int p15, com.yunke.api.live.model.LiveType p16, java.util.List p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "liveType");
        this.byMaterialsOpen = p3;
        this.byTimeOpen = p4;
        this.byKeywordOpen = p5;
        this.byDigitalGoodsOpen = p6;
        this.byMaterialType = p7;
        this.productAudioComponent = p8;
        this.productComponent1 = p9;
        this.productComponent2 = p10;
        this.productComponent3 = p11;
        this.componentId = p12;
        this.byTime = p13;
        this.byKeywords = p14;
        this.type = p15;
        this.liveType = p16;
        this.digitalGoodsBindings = p17;
        return;
    }

    public synthetic NewShopCarRuleVO(boolean p20, boolean p21, boolean p22, boolean p23, Integer p24, com.yunke.api.studio.model.ShopCarProductComponent p25, com.yunke.api.studio.model.ShopCarProductComponent p26, com.yunke.api.studio.model.ShopCarProductComponent p27, com.yunke.api.studio.model.ShopCarProductComponent p28, String p29, java.util.List p30, java.util.List p31, int p32, com.yunke.api.live.model.LiveType p33, java.util.List p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        boolean v4;
        if ((p35 & 1) == 0) {
            v4 = p20;
        } else {
            v4 = 0;
        }
        boolean v5;
        if ((p35 & 2) == 0) {
            v5 = p21;
        } else {
            v5 = 0;
        }
        boolean v6;
        if ((p35 & 4) == 0) {
            v6 = p22;
        } else {
            v6 = 0;
        }
        boolean v7;
        if ((p35 & 8) == 0) {
            v7 = p23;
        } else {
            v7 = 0;
        }
        Integer v8;
        if ((p35 & 16) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v9;
        if ((p35 & 32) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v10;
        if ((p35 & 64) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v11;
        if ((p35 & 128) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v12;
        if ((p35 & 256) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p35 & 512) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        java.util.List v14;
        if ((p35 & 1024) == 0) {
            v14 = p30;
        } else {
            v14 = 0;
        }
        java.util.List v15;
        if ((p35 & 2048) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p35 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        java.util.List v18;
        com.yunke.api.live.model.LiveType v17;
        com.yunke.api.studio.model.NewShopCarRuleVO v3_1;
        if ((p35 & 16384) == 0) {
            v18 = p34;
            v3_1 = this;
            v17 = p33;
        } else {
            v18 = 0;
            v17 = p33;
            v3_1 = this;
        }
        v3_1(v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18);
        return;
    }

    public static synthetic com.yunke.api.studio.model.NewShopCarRuleVO copy$default(com.yunke.api.studio.model.NewShopCarRuleVO p16, boolean p17, boolean p18, boolean p19, boolean p20, Integer p21, com.yunke.api.studio.model.ShopCarProductComponent p22, com.yunke.api.studio.model.ShopCarProductComponent p23, com.yunke.api.studio.model.ShopCarProductComponent p24, com.yunke.api.studio.model.ShopCarProductComponent p25, String p26, java.util.List p27, java.util.List p28, int p29, com.yunke.api.live.model.LiveType p30, java.util.List p31, int p32, Object p33)
    {
        boolean v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.byMaterialsOpen;
        }
        boolean v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.byTimeOpen;
        }
        boolean v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.byKeywordOpen;
        }
        boolean v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.byDigitalGoodsOpen;
        }
        Integer v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.byMaterialType;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.productAudioComponent;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.productComponent1;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.productComponent2;
        }
        com.yunke.api.studio.model.ShopCarProductComponent v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.productComponent3;
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.componentId;
        }
        java.util.List v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.byTime;
        }
        java.util.List v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.byKeywords;
        }
        int v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.type;
        }
        com.yunke.api.live.model.LiveType v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.liveType;
        }
        java.util.List v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.digitalGoodsBindings;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final void clearDigitalGoodsBindings()
    {
        this.byDigitalGoodsOpen = 0;
        this.digitalGoodsBindings = 0;
        return;
    }

    public final void clearMaterialType()
    {
        this.byMaterialsOpen = 0;
        this.byMaterialType = 0;
        return;
    }

    public final boolean component1()
    {
        return this.byMaterialsOpen;
    }

    public final String component10()
    {
        return this.componentId;
    }

    public final java.util.List component11()
    {
        return this.byTime;
    }

    public final java.util.List component12()
    {
        return this.byKeywords;
    }

    public final int component13()
    {
        return this.type;
    }

    public final com.yunke.api.live.model.LiveType component14()
    {
        return this.liveType;
    }

    public final java.util.List component15()
    {
        return this.digitalGoodsBindings;
    }

    public final boolean component2()
    {
        return this.byTimeOpen;
    }

    public final boolean component3()
    {
        return this.byKeywordOpen;
    }

    public final boolean component4()
    {
        return this.byDigitalGoodsOpen;
    }

    public final Integer component5()
    {
        return this.byMaterialType;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent component6()
    {
        return this.productAudioComponent;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent component7()
    {
        return this.productComponent1;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent component8()
    {
        return this.productComponent2;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent component9()
    {
        return this.productComponent3;
    }

    public final com.yunke.api.studio.model.NewShopCarRuleVO copy(boolean p18, boolean p19, boolean p20, boolean p21, Integer p22, com.yunke.api.studio.model.ShopCarProductComponent p23, com.yunke.api.studio.model.ShopCarProductComponent p24, com.yunke.api.studio.model.ShopCarProductComponent p25, com.yunke.api.studio.model.ShopCarProductComponent p26, String p27, java.util.List p28, java.util.List p29, int p30, com.yunke.api.live.model.LiveType p31, java.util.List p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "liveType");
        return new com.yunke.api.studio.model.NewShopCarRuleVO(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.studio.model.NewShopCarRuleVO)) {
                if (this.byMaterialsOpen == ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byMaterialsOpen) {
                    if (this.byTimeOpen == ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byTimeOpen) {
                        if (this.byKeywordOpen == ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byKeywordOpen) {
                            if (this.byDigitalGoodsOpen == ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byDigitalGoodsOpen) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.byMaterialType, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byMaterialType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.productAudioComponent, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).productAudioComponent)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.productComponent1, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).productComponent1)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.productComponent2, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).productComponent2)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.productComponent3, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).productComponent3)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.componentId, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).componentId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.byTime, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byTime)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.byKeywords, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).byKeywords)) {
                                                                if (this.type == ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).type) {
                                                                    if (this.liveType == ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).liveType) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.digitalGoodsBindings, ((com.yunke.api.studio.model.NewShopCarRuleVO) p5).digitalGoodsBindings)) {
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
            return 1;
        }
    }

    public final boolean getByDigitalGoodsOpen()
    {
        return this.byDigitalGoodsOpen;
    }

    public final boolean getByKeywordOpen()
    {
        return this.byKeywordOpen;
    }

    public final java.util.List getByKeywords()
    {
        return this.byKeywords;
    }

    public final Integer getByMaterialType()
    {
        return this.byMaterialType;
    }

    public final boolean getByMaterialsOpen()
    {
        return this.byMaterialsOpen;
    }

    public final java.util.List getByTime()
    {
        return this.byTime;
    }

    public final boolean getByTimeOpen()
    {
        return this.byTimeOpen;
    }

    public final String getComponentId()
    {
        return this.componentId;
    }

    public final java.util.List getDigitalGoodsBindings()
    {
        return this.digitalGoodsBindings;
    }

    public final com.yunke.api.live.model.LiveType getLiveType()
    {
        return this.liveType;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductAudioComponent()
    {
        return this.productAudioComponent;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductComponent1()
    {
        return this.productComponent1;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductComponent2()
    {
        return this.productComponent2;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductComponent3()
    {
        return this.productComponent3;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((Boolean.hashCode(this.byMaterialsOpen) * 31) + Boolean.hashCode(this.byTimeOpen)) * 31) + Boolean.hashCode(this.byKeywordOpen)) * 31) + Boolean.hashCode(this.byDigitalGoodsOpen)) * 31);
        int v1_3 = this.byMaterialType;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_4 + v1_4) * 31);
        int v1_5 = this.productAudioComponent;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.productComponent1;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.productComponent2;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.productComponent3;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.componentId;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v1_18;
        int v0_18 = ((v0_16 + v1_15) * 31);
        int v1_17 = this.byTime;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_20;
        int v0_20 = ((v0_18 + v1_18) * 31);
        int v1_19 = this.byKeywords;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v0_28 = ((((((v0_20 + v1_20) * 31) + Integer.hashCode(this.type)) * 31) + this.liveType.hashCode()) * 31);
        java.util.List v3_1 = this.digitalGoodsBindings;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_28 + v2);
    }

    public final boolean isOpen()
    {
        if ((!this.byKeywordOpen) && ((!this.byTimeOpen) && ((!this.byMaterialsOpen) && (!this.byDigitalGoodsOpen)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void setByDigitalGoodsOpen(boolean p1)
    {
        this.byDigitalGoodsOpen = p1;
        return;
    }

    public final void setByKeywordOpen(boolean p1)
    {
        this.byKeywordOpen = p1;
        return;
    }

    public final void setByKeywords(java.util.List p1)
    {
        this.byKeywords = p1;
        return;
    }

    public final void setByMaterialType(Integer p1)
    {
        this.byMaterialType = p1;
        return;
    }

    public final void setByMaterialsOpen(boolean p1)
    {
        this.byMaterialsOpen = p1;
        return;
    }

    public final void setByTime(java.util.List p1)
    {
        this.byTime = p1;
        return;
    }

    public final void setByTimeOpen(boolean p1)
    {
        this.byTimeOpen = p1;
        return;
    }

    public final void setComponentId(String p1)
    {
        this.componentId = p1;
        return;
    }

    public final void setDigitalGoodsBindings(java.util.List p1)
    {
        this.digitalGoodsBindings = p1;
        return;
    }

    public final void setLiveType(com.yunke.api.live.model.LiveType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.liveType = p2;
        return;
    }

    public final void setProductAudioComponent(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.productAudioComponent = p1;
        return;
    }

    public final void setProductComponent1(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.productComponent1 = p1;
        return;
    }

    public final void setProductComponent2(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.productComponent2 = p1;
        return;
    }

    public final void setProductComponent3(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.productComponent3 = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        boolean v1 = this.byMaterialsOpen;
        boolean v2 = this.byTimeOpen;
        boolean v3 = this.byKeywordOpen;
        boolean v4 = this.byDigitalGoodsOpen;
        Integer v5 = this.byMaterialType;
        com.yunke.api.studio.model.ShopCarProductComponent v6 = this.productAudioComponent;
        com.yunke.api.studio.model.ShopCarProductComponent v7 = this.productComponent1;
        com.yunke.api.studio.model.ShopCarProductComponent v8 = this.productComponent2;
        com.yunke.api.studio.model.ShopCarProductComponent v9 = this.productComponent3;
        String v10 = this.componentId;
        java.util.List v11 = this.byTime;
        java.util.List v12 = this.byKeywords;
        int v13 = this.type;
        com.yunke.api.live.model.LiveType v14 = this.liveType;
        String v0_1 = this.digitalGoodsBindings;
        StringBuilder v15_1 = new StringBuilder();
        java.util.List v16_1 = v0_1;
        v15_1.append("NewShopCarRuleVO(byMaterialsOpen=");
        v15_1.append(v1);
        v15_1.append(", byTimeOpen=");
        v15_1.append(v2);
        v15_1.append(", byKeywordOpen=");
        v15_1.append(v3);
        v15_1.append(", byDigitalGoodsOpen=");
        v15_1.append(v4);
        v15_1.append(", byMaterialType=");
        v15_1.append(v5);
        v15_1.append(", productAudioComponent=");
        v15_1.append(v6);
        v15_1.append(", productComponent1=");
        v15_1.append(v7);
        v15_1.append(", productComponent2=");
        v15_1.append(v8);
        v15_1.append(", productComponent3=");
        v15_1.append(v9);
        v15_1.append(", componentId=");
        v15_1.append(v10);
        v15_1.append(", byTime=");
        v15_1.append(v11);
        v15_1.append(", byKeywords=");
        v15_1.append(v12);
        v15_1.append(", type=");
        v15_1.append(v13);
        v15_1.append(", liveType=");
        v15_1.append(v14);
        v15_1.append(", digitalGoodsBindings=");
        v15_1.append(v16_1);
        v15_1.append(")");
        return v15_1.toString();
    }
}
