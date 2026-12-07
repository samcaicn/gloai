package com.yunke.home.ui.digitalperson;
public final class CarouselProgress {
    public final com.yunke.home.ui.digitalperson.CarouselProgress$Phase a;
    public final String b;
    public final String c;

    public CarouselProgress(com.yunke.home.ui.digitalperson.CarouselProgress$Phase p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "genProgress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final com.yunke.home.ui.digitalperson.CarouselProgress$Phase a()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.digitalperson.CarouselProgress)) {
                if (this.a == ((com.yunke.home.ui.digitalperson.CarouselProgress) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.digitalperson.CarouselProgress) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.digitalperson.CarouselProgress) p5).c)) {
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

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("CarouselProgress(phase=");
        v2_1.append(v0_0);
        v2_1.append(", genProgress=");
        v2_1.append(v1);
        v2_1.append(", message=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
