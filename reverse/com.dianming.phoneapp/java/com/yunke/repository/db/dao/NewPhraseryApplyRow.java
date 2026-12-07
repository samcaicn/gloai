package com.yunke.repository.db.dao;
public final class NewPhraseryApplyRow {
    private final com.yunke.repository.db.table.NewPhraseryMaterialModel material;
    private final java.util.List texts;

    public NewPhraseryApplyRow(com.yunke.repository.db.table.NewPhraseryMaterialModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "material");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "texts");
        this.material = p2;
        this.texts = p3;
        return;
    }

    public static synthetic com.yunke.repository.db.dao.NewPhraseryApplyRow copy$default(com.yunke.repository.db.dao.NewPhraseryApplyRow p0, com.yunke.repository.db.table.NewPhraseryMaterialModel p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.material;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.texts;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.repository.db.table.NewPhraseryMaterialModel component1()
    {
        return this.material;
    }

    public final java.util.List component2()
    {
        return this.texts;
    }

    public final com.yunke.repository.db.dao.NewPhraseryApplyRow copy(com.yunke.repository.db.table.NewPhraseryMaterialModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "material");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "texts");
        return new com.yunke.repository.db.dao.NewPhraseryApplyRow(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.dao.NewPhraseryApplyRow)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.material, ((com.yunke.repository.db.dao.NewPhraseryApplyRow) p5).material)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.texts, ((com.yunke.repository.db.dao.NewPhraseryApplyRow) p5).texts)) {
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
            return 1;
        }
    }

    public final com.yunke.repository.db.table.NewPhraseryMaterialModel getMaterial()
    {
        return this.material;
    }

    public final java.util.List getTexts()
    {
        return this.texts;
    }

    public int hashCode()
    {
        return ((this.material.hashCode() * 31) + this.texts.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.material;
        java.util.List v1 = this.texts;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("NewPhraseryApplyRow(material=");
        v2_1.append(v0_0);
        v2_1.append(", texts=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
