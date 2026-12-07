package com.yunke.repository.entity;
public final class NewPhraseryMatchRaw {
    private final int fieldType;
    private final String materialId;
    private final String text;

    public NewPhraseryMatchRaw(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        this.materialId = p2;
        this.fieldType = p3;
        this.text = p4;
        return;
    }

    public static synthetic com.yunke.repository.entity.NewPhraseryMatchRaw copy$default(com.yunke.repository.entity.NewPhraseryMatchRaw p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.materialId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.fieldType;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.text;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.materialId;
    }

    public final int component2()
    {
        return this.fieldType;
    }

    public final String component3()
    {
        return this.text;
    }

    public final com.yunke.repository.entity.NewPhraseryMatchRaw copy(String p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        return new com.yunke.repository.entity.NewPhraseryMatchRaw(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.entity.NewPhraseryMatchRaw)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.repository.entity.NewPhraseryMatchRaw) p5).materialId)) {
                    if (this.fieldType == ((com.yunke.repository.entity.NewPhraseryMatchRaw) p5).fieldType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.repository.entity.NewPhraseryMatchRaw) p5).text)) {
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
            return 1;
        }
    }

    public final int getFieldType()
    {
        return this.fieldType;
    }

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        return ((((this.materialId.hashCode() * 31) + Integer.hashCode(this.fieldType)) * 31) + this.text.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.materialId;
        int v1 = this.fieldType;
        String v2 = this.text;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("NewPhraseryMatchRaw(materialId=");
        v3_1.append(v0_0);
        v3_1.append(", fieldType=");
        v3_1.append(v1);
        v3_1.append(", text=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
