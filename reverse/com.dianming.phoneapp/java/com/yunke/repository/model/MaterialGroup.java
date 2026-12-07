package com.yunke.repository.model;
public final class MaterialGroup {
    private final String companyId;
    private final String content;
    private final int end;
    private final String fileType;
    private final int groupId;
    private final int groupType;
    private final String id;
    private final String isAutoTran;
    private final int isCompanyMaterial;
    private final String isEffectiveTime;
    private final String isLimitRange;
    private final String materialType;
    private final int pageNum;
    private final int pageSize;
    private final int spaceType;
    private final int start;
    private final int status;
    private final int transmitCount;
    private final int type;
    private final int updateTimeL;

    public MaterialGroup(String p3, String p4, int p5, String p6, int p7, int p8, String p9, String p10, int p11, String p12, String p13, String p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "companyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "fileType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "isAutoTran");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "isEffectiveTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "isLimitRange");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "materialType");
        this.companyId = p3;
        this.content = p4;
        this.end = p5;
        this.fileType = p6;
        this.groupId = p7;
        this.groupType = p8;
        this.id = p9;
        this.isAutoTran = p10;
        this.isCompanyMaterial = p11;
        this.isEffectiveTime = p12;
        this.isLimitRange = p13;
        this.materialType = p14;
        this.pageNum = p15;
        this.pageSize = p16;
        this.spaceType = p17;
        this.start = p18;
        this.status = p19;
        this.transmitCount = p20;
        this.type = p21;
        this.updateTimeL = p22;
        return;
    }

    public static synthetic com.yunke.repository.model.MaterialGroup copy$default(com.yunke.repository.model.MaterialGroup p17, String p18, String p19, int p20, String p21, int p22, int p23, String p24, String p25, int p26, String p27, String p28, String p29, int p30, int p31, int p32, int p33, int p34, int p35, int p36, int p37, int p38, Object p39)
    {
        int v2_1;
        if ((p38 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.companyId;
        }
        String v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.content;
        }
        int v4_1;
        if ((p38 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.end;
        }
        String v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.fileType;
        }
        int v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.groupId;
        }
        int v7_1;
        if ((p38 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.groupType;
        }
        String v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.id;
        }
        String v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.isAutoTran;
        }
        int v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.isCompanyMaterial;
        }
        String v11_1;
        if ((p38 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.isEffectiveTime;
        }
        String v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isLimitRange;
        }
        String v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.materialType;
        }
        int v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.pageNum;
        }
        int v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.pageSize;
        }
        int v2_3;
        if ((p38 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.spaceType;
        }
        int v1_1;
        if ((p38 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.start;
        }
        int v1_2;
        if ((p38 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.status;
        }
        int v1_3;
        if ((p38 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.transmitCount;
        }
        int v1_4;
        if ((p38 & 262144) == 0) {
            v1_4 = p36;
        } else {
            v1_4 = p17.type;
        }
        int v37_1;
        int v38_1;
        if ((p38 & 524288) == 0) {
            v38_1 = p37;
            v37_1 = v1_4;
        } else {
            v37_1 = v1_4;
            v38_1 = p17.updateTimeL;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v1_3, v37_1, v38_1);
    }

    public final String component1()
    {
        return this.companyId;
    }

    public final String component10()
    {
        return this.isEffectiveTime;
    }

    public final String component11()
    {
        return this.isLimitRange;
    }

    public final String component12()
    {
        return this.materialType;
    }

    public final int component13()
    {
        return this.pageNum;
    }

    public final int component14()
    {
        return this.pageSize;
    }

    public final int component15()
    {
        return this.spaceType;
    }

    public final int component16()
    {
        return this.start;
    }

    public final int component17()
    {
        return this.status;
    }

    public final int component18()
    {
        return this.transmitCount;
    }

    public final int component19()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.content;
    }

    public final int component20()
    {
        return this.updateTimeL;
    }

    public final int component3()
    {
        return this.end;
    }

    public final String component4()
    {
        return this.fileType;
    }

    public final int component5()
    {
        return this.groupId;
    }

    public final int component6()
    {
        return this.groupType;
    }

    public final String component7()
    {
        return this.id;
    }

    public final String component8()
    {
        return this.isAutoTran;
    }

    public final int component9()
    {
        return this.isCompanyMaterial;
    }

    public final com.yunke.repository.model.MaterialGroup copy(String p23, String p24, int p25, String p26, int p27, int p28, String p29, String p30, int p31, String p32, String p33, String p34, int p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "companyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "fileType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "isAutoTran");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "isEffectiveTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "isLimitRange");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "materialType");
        return new com.yunke.repository.model.MaterialGroup(p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.MaterialGroup)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyId, ((com.yunke.repository.model.MaterialGroup) p5).companyId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.MaterialGroup) p5).content)) {
                        if (this.end == ((com.yunke.repository.model.MaterialGroup) p5).end) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileType, ((com.yunke.repository.model.MaterialGroup) p5).fileType)) {
                                if (this.groupId == ((com.yunke.repository.model.MaterialGroup) p5).groupId) {
                                    if (this.groupType == ((com.yunke.repository.model.MaterialGroup) p5).groupType) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.MaterialGroup) p5).id)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isAutoTran, ((com.yunke.repository.model.MaterialGroup) p5).isAutoTran)) {
                                                if (this.isCompanyMaterial == ((com.yunke.repository.model.MaterialGroup) p5).isCompanyMaterial) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isEffectiveTime, ((com.yunke.repository.model.MaterialGroup) p5).isEffectiveTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isLimitRange, ((com.yunke.repository.model.MaterialGroup) p5).isLimitRange)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialType, ((com.yunke.repository.model.MaterialGroup) p5).materialType)) {
                                                                if (this.pageNum == ((com.yunke.repository.model.MaterialGroup) p5).pageNum) {
                                                                    if (this.pageSize == ((com.yunke.repository.model.MaterialGroup) p5).pageSize) {
                                                                        if (this.spaceType == ((com.yunke.repository.model.MaterialGroup) p5).spaceType) {
                                                                            if (this.start == ((com.yunke.repository.model.MaterialGroup) p5).start) {
                                                                                if (this.status == ((com.yunke.repository.model.MaterialGroup) p5).status) {
                                                                                    if (this.transmitCount == ((com.yunke.repository.model.MaterialGroup) p5).transmitCount) {
                                                                                        if (this.type == ((com.yunke.repository.model.MaterialGroup) p5).type) {
                                                                                            if (this.updateTimeL == ((com.yunke.repository.model.MaterialGroup) p5).updateTimeL) {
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
            return 1;
        }
    }

    public final String getCompanyId()
    {
        return this.companyId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getEnd()
    {
        return this.end;
    }

    public final String getFileType()
    {
        return this.fileType;
    }

    public final int getGroupId()
    {
        return this.groupId;
    }

    public final int getGroupType()
    {
        return this.groupType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getMaterialType()
    {
        return this.materialType;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final int getSpaceType()
    {
        return this.spaceType;
    }

    public final int getStart()
    {
        return this.start;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getTransmitCount()
    {
        return this.transmitCount;
    }

    public final int getType()
    {
        return this.type;
    }

    public final int getUpdateTimeL()
    {
        return this.updateTimeL;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((((((((((this.companyId.hashCode() * 31) + this.content.hashCode()) * 31) + Integer.hashCode(this.end)) * 31) + this.fileType.hashCode()) * 31) + Integer.hashCode(this.groupId)) * 31) + Integer.hashCode(this.groupType)) * 31) + this.id.hashCode()) * 31) + this.isAutoTran.hashCode()) * 31) + Integer.hashCode(this.isCompanyMaterial)) * 31) + this.isEffectiveTime.hashCode()) * 31) + this.isLimitRange.hashCode()) * 31) + this.materialType.hashCode()) * 31) + Integer.hashCode(this.pageNum)) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.spaceType)) * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.transmitCount)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.updateTimeL));
    }

    public final String isAutoTran()
    {
        return this.isAutoTran;
    }

    public final int isCompanyMaterial()
    {
        return this.isCompanyMaterial;
    }

    public final String isEffectiveTime()
    {
        return this.isEffectiveTime;
    }

    public final String isLimitRange()
    {
        return this.isLimitRange;
    }

    public String toString()
    {
        String v1_0 = this.companyId;
        String v2 = this.content;
        int v3 = this.end;
        String v4 = this.fileType;
        int v5 = this.groupId;
        int v6 = this.groupType;
        String v7 = this.id;
        String v8 = this.isAutoTran;
        int v9 = this.isCompanyMaterial;
        String v10 = this.isEffectiveTime;
        String v11 = this.isLimitRange;
        String v12 = this.materialType;
        int v13 = this.pageNum;
        int v14 = this.pageSize;
        int v16 = this.spaceType;
        int v17 = this.start;
        int v18 = this.status;
        int v19 = this.transmitCount;
        int v20 = this.type;
        String v15_5 = this.updateTimeL;
        String v0_2 = new StringBuilder();
        int v21 = v15_5;
        v0_2.append("MaterialGroup(companyId=");
        v0_2.append(v1_0);
        v0_2.append(", content=");
        v0_2.append(v2);
        v0_2.append(", end=");
        v0_2.append(v3);
        v0_2.append(", fileType=");
        v0_2.append(v4);
        v0_2.append(", groupId=");
        v0_2.append(v5);
        v0_2.append(", groupType=");
        v0_2.append(v6);
        v0_2.append(", id=");
        v0_2.append(v7);
        v0_2.append(", isAutoTran=");
        v0_2.append(v8);
        v0_2.append(", isCompanyMaterial=");
        v0_2.append(v9);
        v0_2.append(", isEffectiveTime=");
        v0_2.append(v10);
        v0_2.append(", isLimitRange=");
        v0_2.append(v11);
        v0_2.append(", materialType=");
        v0_2.append(v12);
        v0_2.append(", pageNum=");
        v0_2.append(v13);
        v0_2.append(", pageSize=");
        v0_2.append(v14);
        v0_2.append(", spaceType=");
        v0_2.append(v16);
        v0_2.append(", start=");
        v0_2.append(v17);
        v0_2.append(", status=");
        v0_2.append(v18);
        v0_2.append(", transmitCount=");
        v0_2.append(v19);
        v0_2.append(", type=");
        v0_2.append(v20);
        v0_2.append(", updateTimeL=");
        v0_2.append(v21);
        v0_2.append(")");
        return v0_2.toString();
    }
}
