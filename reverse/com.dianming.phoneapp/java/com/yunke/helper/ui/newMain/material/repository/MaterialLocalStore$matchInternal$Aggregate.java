package com.yunke.helper.ui.newMain.material.repository;
public final class MaterialLocalStore$matchInternal$Aggregate {
    private final int a;
    private final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType b;
    private final java.util.List c;

    public MaterialLocalStore$matchInternal$Aggregate(int p2, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bestFieldType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "matchedTexts");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate e(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate p0, int p1, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final int a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType b()
    {
        return this.b;
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate d(int p2, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bestFieldType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "matchedTexts");
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate)) {
                if (this.a == ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate) p5).a) {
                    if (this.b == ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate) p5).c)) {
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

    public final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType f()
    {
        return this.b;
    }

    public final int g()
    {
        return this.a;
    }

    public final java.util.List h()
    {
        return this.c;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType v1 = this.b;
        java.util.List v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("Aggregate(bestScore=");
        v3_1.append(v0_0);
        v3_1.append(", bestFieldType=");
        v3_1.append(v1);
        v3_1.append(", matchedTexts=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
