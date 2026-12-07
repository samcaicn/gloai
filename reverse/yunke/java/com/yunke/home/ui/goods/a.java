package com.yunke.home.ui.goods;
public final class a {
    public final String a;
    public final java.util.List b;

    public a(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "firstLevel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "secondLevels");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.goods.a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.goods.a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.goods.a) p5).b)) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("DouyinCategory(firstLevel=");
        v1_1.append(v0_0);
        v1_1.append(", secondLevels=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
