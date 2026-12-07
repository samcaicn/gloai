package com.yunke.repository.db.table;
public final class NewPhraseryMaterialModel {
    private final Integer groupId;
    private final String groupName;
    private final String id;
    private final String materialEndTime;
    private final String materialStartTime;
    private final int materialTimeEnabled;
    private final String payload;
    private final Integer phraseryType;
    private final Integer supportMoments;
    private final String title;
    private final String updateTime;
    private final String userId;

    public NewPhraseryMaterialModel(String p2, String p3, String p4, Integer p5, String p6, Integer p7, Integer p8, int p9, String p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "payload");
        this.id = p2;
        this.userId = p3;
        this.title = p4;
        this.groupId = p5;
        this.groupName = p6;
        this.phraseryType = p7;
        this.supportMoments = p8;
        this.materialTimeEnabled = p9;
        this.materialStartTime = p10;
        this.materialEndTime = p11;
        this.payload = p12;
        this.updateTime = p13;
        return;
    }

    public synthetic NewPhraseryMaterialModel(String p13, String p14, String p15, Integer p16, String p17, Integer p18, Integer p19, int p20, String p21, String p22, String p23, String p24, int p25, kotlin.jvm.internal.DefaultConstructorMarker p26)
    {
        String v2 = "";
        if ((p25 & 2) != 0) {
            p14 = "";
        }
        String v1_2;
        if ((p25 & 4) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = "";
        }
        Integer v3_0;
        if ((p25 & 8) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 0;
        }
        String v5_1;
        if ((p25 & 16) == 0) {
            v5_1 = p17;
        } else {
            v5_1 = 0;
        }
        Integer v6_1;
        if ((p25 & 32) == 0) {
            v6_1 = p18;
        } else {
            v6_1 = 0;
        }
        Integer v7_1;
        if ((p25 & 64) == 0) {
            v7_1 = p19;
        } else {
            v7_1 = 0;
        }
        int v8_1;
        if ((p25 & 128) == 0) {
            v8_1 = p20;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p25 & 256) == 0) {
            v9_1 = p21;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p25 & 512) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = 0;
        }
        if ((p25 & 1024) == 0) {
            v2 = p23;
        }
        if ((p25 & 2048) == 0) {
            p26 = p24;
        } else {
            p26 = 0;
        }
        this(p13, p14, v1_2, v3_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v2, p26);
        return;
    }

    public static synthetic com.yunke.repository.db.table.NewPhraseryMaterialModel copy$default(com.yunke.repository.db.table.NewPhraseryMaterialModel p0, String p1, String p2, String p3, Integer p4, String p5, Integer p6, Integer p7, int p8, String p9, String p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.title;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.groupId;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.groupName;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.phraseryType;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.supportMoments;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.materialTimeEnabled;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.materialStartTime;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.materialEndTime;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.payload;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.materialEndTime;
    }

    public final String component11()
    {
        return this.payload;
    }

    public final String component12()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.title;
    }

    public final Integer component4()
    {
        return this.groupId;
    }

    public final String component5()
    {
        return this.groupName;
    }

    public final Integer component6()
    {
        return this.phraseryType;
    }

    public final Integer component7()
    {
        return this.supportMoments;
    }

    public final int component8()
    {
        return this.materialTimeEnabled;
    }

    public final String component9()
    {
        return this.materialStartTime;
    }

    public final com.yunke.repository.db.table.NewPhraseryMaterialModel copy(String p15, String p16, String p17, Integer p18, String p19, Integer p20, Integer p21, int p22, String p23, String p24, String p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "payload");
        return new com.yunke.repository.db.table.NewPhraseryMaterialModel(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.NewPhraseryMaterialModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).title)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).groupId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).groupName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryType, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).phraseryType)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.supportMoments, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).supportMoments)) {
                                            if (this.materialTimeEnabled == ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).materialTimeEnabled) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialStartTime, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).materialStartTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialEndTime, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).materialEndTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.payload, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).payload)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p5).updateTime)) {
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
            return 1;
        }
    }

    public final Integer getGroupId()
    {
        return this.groupId;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getMaterialEndTime()
    {
        return this.materialEndTime;
    }

    public final String getMaterialStartTime()
    {
        return this.materialStartTime;
    }

    public final int getMaterialTimeEnabled()
    {
        return this.materialTimeEnabled;
    }

    public final String getPayload()
    {
        return this.payload;
    }

    public final Integer getPhraseryType()
    {
        return this.phraseryType;
    }

    public final Integer getSupportMoments()
    {
        return this.supportMoments;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        String v1_2;
        int v0_2 = (((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.title.hashCode()) * 31);
        String v1_1 = this.groupId;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        String v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        String v1_3 = this.groupName;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        String v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        String v1_5 = this.phraseryType;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        String v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        String v1_7 = this.supportMoments;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        String v1_13;
        int v0_14 = ((((v0_10 + v1_8) * 31) + Integer.hashCode(this.materialTimeEnabled)) * 31);
        String v1_12 = this.materialStartTime;
        if (v1_12 != null) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        String v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        String v1_14 = this.materialEndTime;
        if (v1_14 != null) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v0_20 = ((((v0_16 + v1_15) * 31) + this.payload.hashCode()) * 31);
        String v1_19 = this.updateTime;
        if (v1_19 != null) {
            v2 = v1_19.hashCode();
        }
        return (v0_20 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.userId;
        String v2 = this.title;
        Integer v3 = this.groupId;
        String v4 = this.groupName;
        Integer v5 = this.phraseryType;
        Integer v6 = this.supportMoments;
        int v7 = this.materialTimeEnabled;
        String v8 = this.materialStartTime;
        String v9 = this.materialEndTime;
        String v10 = this.payload;
        String v11 = this.updateTime;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("NewPhraseryMaterialModel(id=");
        v12_1.append(v0_0);
        v12_1.append(", userId=");
        v12_1.append(v1);
        v12_1.append(", title=");
        v12_1.append(v2);
        v12_1.append(", groupId=");
        v12_1.append(v3);
        v12_1.append(", groupName=");
        v12_1.append(v4);
        v12_1.append(", phraseryType=");
        v12_1.append(v5);
        v12_1.append(", supportMoments=");
        v12_1.append(v6);
        v12_1.append(", materialTimeEnabled=");
        v12_1.append(v7);
        v12_1.append(", materialStartTime=");
        v12_1.append(v8);
        v12_1.append(", materialEndTime=");
        v12_1.append(v9);
        v12_1.append(", payload=");
        v12_1.append(v10);
        v12_1.append(", updateTime=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }
}
