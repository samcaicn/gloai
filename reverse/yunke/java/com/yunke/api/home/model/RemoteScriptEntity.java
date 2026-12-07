package com.yunke.api.home.model;
public final class RemoteScriptEntity {
    private final String content;
    private final long createTime;
    private final String discounts;
    private final String firstCategory;
    private final long goodsId;
    private final String goodsName;
    private final int goodsPrice;
    private final long id;
    private final int order;
    private final int originPrice;
    private final String roomId;
    private final String saleTips;
    private final String salesGuarantee;
    private final String secondCategory;
    private final String taskId;

    public RemoteScriptEntity(long p2, String p4, String p5, String p6, long p7, String p9, int p10, int p11, String p12, String p13, String p14, String p15, String p16, int p17, long p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "content");
        this.id = p2;
        this.taskId = p4;
        this.roomId = p5;
        this.content = p6;
        this.goodsId = p7;
        this.goodsName = p9;
        this.goodsPrice = p10;
        this.originPrice = p11;
        this.firstCategory = p12;
        this.secondCategory = p13;
        this.saleTips = p14;
        this.discounts = p15;
        this.salesGuarantee = p16;
        this.order = p17;
        this.createTime = p18;
        return;
    }

    public synthetic RemoteScriptEntity(long p24, String p26, String p27, String p28, long p29, String p31, int p32, int p33, String p34, String p35, String p36, String p37, String p38, int p39, long p40, int p42, kotlin.jvm.internal.DefaultConstructorMarker p43)
    {
        long v5;
        if ((p42 & 1) == 0) {
            v5 = p24;
        } else {
            v5 = 0;
        }
        long v10;
        if ((p42 & 16) == 0) {
            v10 = p29;
        } else {
            v10 = 0;
        }
        String v12;
        if ((p42 & 32) == 0) {
            v12 = p31;
        } else {
            v12 = 0;
        }
        int v13;
        if ((p42 & 64) == 0) {
            v13 = p32;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p42 & 128) == 0) {
            v14 = p33;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p42 & 256) == 0) {
            v15 = p34;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p42 & 512) == 0) {
            v16 = p35;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p42 & 1024) == 0) {
            v17 = p36;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p42 & 2048) == 0) {
            v18 = p37;
        } else {
            v18 = 0;
        }
        String v19;
        if ((p42 & 4096) == 0) {
            v19 = p38;
        } else {
            v19 = 0;
        }
        int v20;
        if ((p42 & 8192) == 0) {
            v20 = p39;
        } else {
            v20 = 0;
        }
        long v21;
        if ((p42 & 16384) == 0) {
            v21 = p40;
        } else {
            v21 = System.currentTimeMillis();
        }
        this(v5, p26, p27, p28, v10, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21);
        return;
    }

    public static synthetic com.yunke.api.home.model.RemoteScriptEntity copy$default(com.yunke.api.home.model.RemoteScriptEntity p18, long p19, String p21, String p22, String p23, long p24, String p26, int p27, int p28, String p29, String p30, String p31, String p32, String p33, int p34, long p35, int p37, Object p38)
    {
        String v2_1;
        if ((p37 & 1) == 0) {
            v2_1 = p19;
        } else {
            v2_1 = p18.id;
        }
        String v4_1;
        if ((p37 & 2) == 0) {
            v4_1 = p21;
        } else {
            v4_1 = p18.taskId;
        }
        String v5_1;
        if ((p37 & 4) == 0) {
            v5_1 = p22;
        } else {
            v5_1 = p18.roomId;
        }
        String v6_1;
        if ((p37 & 8) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = p18.content;
        }
        long v7_1;
        if ((p37 & 16) == 0) {
            v7_1 = p24;
        } else {
            v7_1 = p18.goodsId;
        }
        String v9_1;
        if ((p37 & 32) == 0) {
            v9_1 = p26;
        } else {
            v9_1 = p18.goodsName;
        }
        int v10_1;
        if ((p37 & 64) == 0) {
            v10_1 = p27;
        } else {
            v10_1 = p18.goodsPrice;
        }
        int v11_1;
        if ((p37 & 128) == 0) {
            v11_1 = p28;
        } else {
            v11_1 = p18.originPrice;
        }
        String v12_1;
        if ((p37 & 256) == 0) {
            v12_1 = p29;
        } else {
            v12_1 = p18.firstCategory;
        }
        String v13_1;
        if ((p37 & 512) == 0) {
            v13_1 = p30;
        } else {
            v13_1 = p18.secondCategory;
        }
        String v14_1;
        if ((p37 & 1024) == 0) {
            v14_1 = p31;
        } else {
            v14_1 = p18.saleTips;
        }
        String v15_1;
        if ((p37 & 2048) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = p18.discounts;
        }
        String v2_3;
        if ((p37 & 4096) == 0) {
            v2_3 = p33;
        } else {
            v2_3 = p18.salesGuarantee;
        }
        int v3_1;
        if ((p37 & 8192) == 0) {
            v3_1 = p34;
        } else {
            v3_1 = p18.order;
        }
        String v34_1;
        long v36;
        if ((p37 & 16384) == 0) {
            v36 = p35;
            v34_1 = v2_3;
        } else {
            v34_1 = v2_3;
            v36 = p18.createTime;
        }
        return p18.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v34_1, v3_1, v36);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.secondCategory;
    }

    public final String component11()
    {
        return this.saleTips;
    }

    public final String component12()
    {
        return this.discounts;
    }

    public final String component13()
    {
        return this.salesGuarantee;
    }

    public final int component14()
    {
        return this.order;
    }

    public final long component15()
    {
        return this.createTime;
    }

    public final String component2()
    {
        return this.taskId;
    }

    public final String component3()
    {
        return this.roomId;
    }

    public final String component4()
    {
        return this.content;
    }

    public final long component5()
    {
        return this.goodsId;
    }

    public final String component6()
    {
        return this.goodsName;
    }

    public final int component7()
    {
        return this.goodsPrice;
    }

    public final int component8()
    {
        return this.originPrice;
    }

    public final String component9()
    {
        return this.firstCategory;
    }

    public final com.yunke.api.home.model.RemoteScriptEntity copy(long p21, String p23, String p24, String p25, long p26, String p28, int p29, int p30, String p31, String p32, String p33, String p34, String p35, int p36, long p37)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "content");
        return new com.yunke.api.home.model.RemoteScriptEntity(p21, p23, p24, p25, p26, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.home.model.RemoteScriptEntity)) {
                if (this.id == ((com.yunke.api.home.model.RemoteScriptEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.api.home.model.RemoteScriptEntity) p8).taskId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.api.home.model.RemoteScriptEntity) p8).roomId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.api.home.model.RemoteScriptEntity) p8).content)) {
                                if (this.goodsId == ((com.yunke.api.home.model.RemoteScriptEntity) p8).goodsId) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsName, ((com.yunke.api.home.model.RemoteScriptEntity) p8).goodsName)) {
                                        if (this.goodsPrice == ((com.yunke.api.home.model.RemoteScriptEntity) p8).goodsPrice) {
                                            if (this.originPrice == ((com.yunke.api.home.model.RemoteScriptEntity) p8).originPrice) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstCategory, ((com.yunke.api.home.model.RemoteScriptEntity) p8).firstCategory)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.secondCategory, ((com.yunke.api.home.model.RemoteScriptEntity) p8).secondCategory)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.saleTips, ((com.yunke.api.home.model.RemoteScriptEntity) p8).saleTips)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.discounts, ((com.yunke.api.home.model.RemoteScriptEntity) p8).discounts)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesGuarantee, ((com.yunke.api.home.model.RemoteScriptEntity) p8).salesGuarantee)) {
                                                                    if (this.order == ((com.yunke.api.home.model.RemoteScriptEntity) p8).order) {
                                                                        if (this.createTime == ((com.yunke.api.home.model.RemoteScriptEntity) p8).createTime) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getDiscounts()
    {
        return this.discounts;
    }

    public final String getFirstCategory()
    {
        return this.firstCategory;
    }

    public final long getGoodsId()
    {
        return this.goodsId;
    }

    public final String getGoodsName()
    {
        return this.goodsName;
    }

    public final int getGoodsPrice()
    {
        return this.goodsPrice;
    }

    public final long getId()
    {
        return this.id;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final int getOriginPrice()
    {
        return this.originPrice;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getSaleTips()
    {
        return this.saleTips;
    }

    public final String getSalesGuarantee()
    {
        return this.salesGuarantee;
    }

    public final String getSecondCategory()
    {
        return this.secondCategory;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        long v1_6;
        int v0_7 = (((((((((Long.hashCode(this.id) * 31) + this.taskId.hashCode()) * 31) + this.roomId.hashCode()) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.goodsId)) * 31);
        long v1_5 = this.goodsName;
        int v2 = 0;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        long v1_13;
        int v0_14 = ((((((v0_7 + v1_6) * 31) + Integer.hashCode(this.goodsPrice)) * 31) + Integer.hashCode(this.originPrice)) * 31);
        long v1_12 = this.firstCategory;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        long v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        long v1_14 = this.secondCategory;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        long v1_17;
        int v0_18 = ((v0_16 + v1_15) * 31);
        long v1_16 = this.saleTips;
        if (v1_16 != 0) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        long v1_20;
        int v0_20 = ((v0_18 + v1_17) * 31);
        long v1_19 = this.discounts;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v0_22 = ((v0_20 + v1_20) * 31);
        long v1_21 = this.salesGuarantee;
        if (v1_21 != 0) {
            v2 = v1_21.hashCode();
        }
        return (((((v0_22 + v2) * 31) + Integer.hashCode(this.order)) * 31) + Long.hashCode(this.createTime));
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v3 = this.taskId;
        String v4 = this.roomId;
        String v5 = this.content;
        long v6 = this.goodsId;
        String v8 = this.goodsName;
        int v9 = this.goodsPrice;
        int v10 = this.originPrice;
        String v11 = this.firstCategory;
        String v12 = this.secondCategory;
        String v13 = this.saleTips;
        String v16 = this.salesGuarantee;
        String v17 = this.discounts;
        int v18 = this.order;
        String v14_1 = this.createTime;
        String v0_2 = new StringBuilder();
        long v19 = v14_1;
        v0_2.append("RemoteScriptEntity(id=");
        v0_2.append(v1_0);
        v0_2.append(", taskId=");
        v0_2.append(v3);
        v0_2.append(", roomId=");
        v0_2.append(v4);
        v0_2.append(", content=");
        v0_2.append(v5);
        v0_2.append(", goodsId=");
        v0_2.append(v6);
        v0_2.append(", goodsName=");
        v0_2.append(v8);
        v0_2.append(", goodsPrice=");
        v0_2.append(v9);
        v0_2.append(", originPrice=");
        v0_2.append(v10);
        v0_2.append(", firstCategory=");
        v0_2.append(v11);
        v0_2.append(", secondCategory=");
        v0_2.append(v12);
        v0_2.append(", saleTips=");
        v0_2.append(v13);
        v0_2.append(", discounts=");
        v0_2.append(v17);
        v0_2.append(", salesGuarantee=");
        v0_2.append(v16);
        v0_2.append(", order=");
        v0_2.append(v18);
        v0_2.append(", createTime=");
        v0_2.append(v19);
        v0_2.append(")");
        return v0_2.toString();
    }
}
