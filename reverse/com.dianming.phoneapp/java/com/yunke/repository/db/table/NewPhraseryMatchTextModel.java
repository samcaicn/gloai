package com.yunke.repository.db.table;
public final class NewPhraseryMatchTextModel {
    private final int fieldType;
    private final int id;
    private final String materialId;
    private final String text;
    private final String userId;

    public NewPhraseryMatchTextModel()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public NewPhraseryMatchTextModel(int p2, String p3, String p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        this.id = p2;
        this.userId = p3;
        this.materialId = p4;
        this.fieldType = p5;
        this.text = p6;
        return;
    }

    public synthetic NewPhraseryMatchTextModel(int p3, String p4, String p5, int p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = 0;
        }
        if ((p8 & 2) != 0) {
            p4 = "";
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        String v8_2;
        if ((p8 & 16) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = "";
        }
        this(p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.repository.db.table.NewPhraseryMatchTextModel copy$default(com.yunke.repository.db.table.NewPhraseryMatchTextModel p0, int p1, String p2, String p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.materialId;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.fieldType;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.text;
        }
        return p0.copy(p1, p2, p3, p4, p5);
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
        return this.text;
    }

    public final com.yunke.repository.db.table.NewPhraseryMatchTextModel copy(int p8, String p9, String p10, int p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "text");
        return new com.yunke.repository.db.table.NewPhraseryMatchTextModel(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.NewPhraseryMatchTextModel)) {
                if (this.id == ((com.yunke.repository.db.table.NewPhraseryMatchTextModel) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.NewPhraseryMatchTextModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.repository.db.table.NewPhraseryMatchTextModel) p5).materialId)) {
                            if (this.fieldType == ((com.yunke.repository.db.table.NewPhraseryMatchTextModel) p5).fieldType) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.repository.db.table.NewPhraseryMatchTextModel) p5).text)) {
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
            return 1;
        }
    }

    public final int getFieldType()
    {
        return this.fieldType;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.id) * 31) + this.userId.hashCode()) * 31) + this.materialId.hashCode()) * 31) + Integer.hashCode(this.fieldType)) * 31) + this.text.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.userId;
        String v2 = this.materialId;
        int v3 = this.fieldType;
        String v4 = this.text;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("NewPhraseryMatchTextModel(id=");
        v5_1.append(v0_0);
        v5_1.append(", userId=");
        v5_1.append(v1);
        v5_1.append(", materialId=");
        v5_1.append(v2);
        v5_1.append(", fieldType=");
        v5_1.append(v3);
        v5_1.append(", text=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
