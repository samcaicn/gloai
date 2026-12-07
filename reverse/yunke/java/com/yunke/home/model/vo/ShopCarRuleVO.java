package com.yunke.home.model.vo;
public final class ShopCarRuleVO {
    private java.util.List byAudioMaterials;
    private java.util.List byBackMaterials;
    private java.util.List byFrontMaterials;
    private boolean byKeywordOpen;
    private java.util.List byKeywords;
    private Integer byMaterialType;
    private boolean byMaterialsOpen;
    private java.util.List byTime;
    private boolean byTimeOpen;
    private com.yunke.api.live.model.LiveType liveType;
    private int type;

    public ShopCarRuleVO(boolean p2, boolean p3, boolean p4, Integer p5, java.util.List p6, java.util.List p7, java.util.List p8, java.util.List p9, java.util.List p10, int p11, com.yunke.api.live.model.LiveType p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "liveType");
        this.byMaterialsOpen = p2;
        this.byTimeOpen = p3;
        this.byKeywordOpen = p4;
        this.byMaterialType = p5;
        this.byAudioMaterials = p6;
        this.byFrontMaterials = p7;
        this.byBackMaterials = p8;
        this.byTime = p9;
        this.byKeywords = p10;
        this.type = p11;
        this.liveType = p12;
        return;
    }

    public synthetic ShopCarRuleVO(boolean p3, boolean p4, boolean p5, Integer p6, java.util.List p7, java.util.List p8, java.util.List p9, java.util.List p10, java.util.List p11, int p12, com.yunke.api.live.model.LiveType p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = 0;
        }
        if ((p14 & 2) != 0) {
            p4 = 0;
        }
        if ((p14 & 4) != 0) {
            p5 = 0;
        }
        if ((p14 & 8) != 0) {
            p6 = 0;
        }
        if ((p14 & 16) != 0) {
            p7 = 0;
        }
        if ((p14 & 32) != 0) {
            p8 = 0;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ShopCarRuleVO copy$default(com.yunke.home.model.vo.ShopCarRuleVO p0, boolean p1, boolean p2, boolean p3, Integer p4, java.util.List p5, java.util.List p6, java.util.List p7, java.util.List p8, java.util.List p9, int p10, com.yunke.api.live.model.LiveType p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.byMaterialsOpen;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.byTimeOpen;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.byKeywordOpen;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.byMaterialType;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.byAudioMaterials;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.byFrontMaterials;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.byBackMaterials;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.byTime;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.byKeywords;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.type;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.liveType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final void clearMaterialType()
    {
        this.byMaterialsOpen = 0;
        this.byMaterialType = 0;
        this.byBackMaterials = 0;
        this.byFrontMaterials = 0;
        this.byAudioMaterials = 0;
        return;
    }

    public final boolean component1()
    {
        return this.byMaterialsOpen;
    }

    public final int component10()
    {
        return this.type;
    }

    public final com.yunke.api.live.model.LiveType component11()
    {
        return this.liveType;
    }

    public final boolean component2()
    {
        return this.byTimeOpen;
    }

    public final boolean component3()
    {
        return this.byKeywordOpen;
    }

    public final Integer component4()
    {
        return this.byMaterialType;
    }

    public final java.util.List component5()
    {
        return this.byAudioMaterials;
    }

    public final java.util.List component6()
    {
        return this.byFrontMaterials;
    }

    public final java.util.List component7()
    {
        return this.byBackMaterials;
    }

    public final java.util.List component8()
    {
        return this.byTime;
    }

    public final java.util.List component9()
    {
        return this.byKeywords;
    }

    public final com.yunke.home.model.vo.ShopCarRuleVO copy(boolean p13, boolean p14, boolean p15, Integer p16, java.util.List p17, java.util.List p18, java.util.List p19, java.util.List p20, java.util.List p21, int p22, com.yunke.api.live.model.LiveType p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "liveType");
        return new com.yunke.home.model.vo.ShopCarRuleVO(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public final java.util.List deepCopy(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "originalList");
        java.util.ArrayList v7_1 = new java.util.ArrayList;
        v7_1(kotlin.collections.p.t(p8, 10));
        java.util.Iterator v8_1 = p8.iterator();
        while (v8_1.hasNext()) {
            v7_1.add(com.yunke.home.model.vo.ShopCarProductVO.copy$default(((com.yunke.home.model.vo.ShopCarProductVO) v8_1.next()), 0, 0, 0, 7, 0));
        }
        return v7_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ShopCarRuleVO)) {
                if (this.byMaterialsOpen == ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byMaterialsOpen) {
                    if (this.byTimeOpen == ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byTimeOpen) {
                        if (this.byKeywordOpen == ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byKeywordOpen) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.byMaterialType, ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byMaterialType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.byAudioMaterials, ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byAudioMaterials)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.byFrontMaterials, ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byFrontMaterials)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.byBackMaterials, ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byBackMaterials)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.byTime, ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.byKeywords, ((com.yunke.home.model.vo.ShopCarRuleVO) p5).byKeywords)) {
                                                    if (this.type == ((com.yunke.home.model.vo.ShopCarRuleVO) p5).type) {
                                                        if (this.liveType == ((com.yunke.home.model.vo.ShopCarRuleVO) p5).liveType) {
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
            return 1;
        }
    }

    public final java.util.List getByAudioMaterials()
    {
        return this.byAudioMaterials;
    }

    public final java.util.List getByBackMaterials()
    {
        return this.byBackMaterials;
    }

    public final java.util.List getByFrontMaterials()
    {
        return this.byFrontMaterials;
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

    public final com.yunke.api.live.model.LiveType getLiveType()
    {
        return this.liveType;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((Boolean.hashCode(this.byMaterialsOpen) * 31) + Boolean.hashCode(this.byTimeOpen)) * 31) + Boolean.hashCode(this.byKeywordOpen)) * 31);
        int v1_1 = this.byMaterialType;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.byAudioMaterials;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.byFrontMaterials;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.byBackMaterials;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.byTime;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.byKeywords;
        if (v1_12 != 0) {
            v2 = v1_12.hashCode();
        }
        return (((((v0_14 + v2) * 31) + Integer.hashCode(this.type)) * 31) + this.liveType.hashCode());
    }

    public final boolean isOpen()
    {
        if ((!this.byKeywordOpen) && ((!this.byTimeOpen) && (!this.byMaterialsOpen))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void setByAudioMaterials(java.util.List p1)
    {
        this.byAudioMaterials = p1;
        return;
    }

    public final void setByBackMaterials(java.util.List p1)
    {
        this.byBackMaterials = p1;
        return;
    }

    public final void setByFrontMaterials(java.util.List p1)
    {
        this.byFrontMaterials = p1;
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

    public final void setLiveType(com.yunke.api.live.model.LiveType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.liveType = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.byMaterialsOpen;
        boolean v1 = this.byTimeOpen;
        boolean v2 = this.byKeywordOpen;
        Integer v3 = this.byMaterialType;
        java.util.List v4 = this.byAudioMaterials;
        java.util.List v5 = this.byFrontMaterials;
        java.util.List v6 = this.byBackMaterials;
        java.util.List v7 = this.byTime;
        java.util.List v8 = this.byKeywords;
        int v9 = this.type;
        String v12_1 = this.liveType;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("ShopCarRuleVO(byMaterialsOpen=");
        v10_1.append(v0_0);
        v10_1.append(", byTimeOpen=");
        v10_1.append(v1);
        v10_1.append(", byKeywordOpen=");
        v10_1.append(v2);
        v10_1.append(", byMaterialType=");
        v10_1.append(v3);
        v10_1.append(", byAudioMaterials=");
        v10_1.append(v4);
        v10_1.append(", byFrontMaterials=");
        v10_1.append(v5);
        v10_1.append(", byBackMaterials=");
        v10_1.append(v6);
        v10_1.append(", byTime=");
        v10_1.append(v7);
        v10_1.append(", byKeywords=");
        v10_1.append(v8);
        v10_1.append(", type=");
        v10_1.append(v9);
        v10_1.append(", liveType=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }
}
