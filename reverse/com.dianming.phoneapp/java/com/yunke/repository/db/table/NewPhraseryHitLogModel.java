package com.yunke.repository.db.table;
public final class NewPhraseryHitLogModel {
    private final int fieldType;
    private final long hitTime;
    private final int id;
    private final String matchedText;
    private final String materialId;
    private final String messageDigest;
    private final String userId;

    public NewPhraseryHitLogModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public NewPhraseryHitLogModel(int p2, String p3, String p4, int p5, String p6, String p7, long p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "matchedText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "messageDigest");
        this.id = p2;
        this.userId = p3;
        this.materialId = p4;
        this.fieldType = p5;
        this.matchedText = p6;
        this.messageDigest = p7;
        this.hitTime = p8;
        return;
    }

    public synthetic NewPhraseryHitLogModel(int p3, String p4, String p5, int p6, String p7, String p8, long p9, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = 0;
        }
        if ((p11 & 2) != 0) {
            p4 = "";
        }
        if ((p11 & 4) != 0) {
            p5 = "";
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = "";
        }
        if ((p11 & 32) != 0) {
            p8 = "";
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.repository.db.table.NewPhraseryHitLogModel copy$default(com.yunke.repository.db.table.NewPhraseryHitLogModel p0, int p1, String p2, String p3, int p4, String p5, String p6, long p7, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.materialId;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.fieldType;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.matchedText;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.messageDigest;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.hitTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.materialId;
    }

    public final int component4()
    {
        return this.fieldType;
    }

    public final String component5()
    {
        return this.matchedText;
    }

    public final String component6()
    {
        return this.messageDigest;
    }

    public final long component7()
    {
        return this.hitTime;
    }

    public final com.yunke.repository.db.table.NewPhraseryHitLogModel copy(int p11, String p12, String p13, int p14, String p15, String p16, long p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "matchedText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "messageDigest");
        return new com.yunke.repository.db.table.NewPhraseryHitLogModel(p11, p12, p13, p14, p15, p16, p17);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.NewPhraseryHitLogModel)) {
                if (this.id == ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).materialId)) {
                            if (this.fieldType == ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).fieldType) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.matchedText, ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).matchedText)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.messageDigest, ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).messageDigest)) {
                                        if (this.hitTime == ((com.yunke.repository.db.table.NewPhraseryHitLogModel) p8).hitTime) {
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
            return 1;
        }
    }

    public final int getFieldType()
    {
        return this.fieldType;
    }

    public final long getHitTime()
    {
        return this.hitTime;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMatchedText()
    {
        return this.matchedText;
    }

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final String getMessageDigest()
    {
        return this.messageDigest;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return ((((((((((((Integer.hashCode(this.id) * 31) + this.userId.hashCode()) * 31) + this.materialId.hashCode()) * 31) + Integer.hashCode(this.fieldType)) * 31) + this.matchedText.hashCode()) * 31) + this.messageDigest.hashCode()) * 31) + Long.hashCode(this.hitTime));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.userId;
        String v2 = this.materialId;
        int v3 = this.fieldType;
        String v4 = this.matchedText;
        String v5 = this.messageDigest;
        long v6 = this.hitTime;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("NewPhraseryHitLogModel(id=");
        v8_1.append(v0_0);
        v8_1.append(", userId=");
        v8_1.append(v1);
        v8_1.append(", materialId=");
        v8_1.append(v2);
        v8_1.append(", fieldType=");
        v8_1.append(v3);
        v8_1.append(", matchedText=");
        v8_1.append(v4);
        v8_1.append(", messageDigest=");
        v8_1.append(v5);
        v8_1.append(", hitTime=");
        v8_1.append(v6);
        v8_1.append(")");
        return v8_1.toString();
    }
}
