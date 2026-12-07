package com.yunke.common.net.entity.gpt;
public final class GptQuestionEntity {
    private String a;
    private boolean b;

    public GptQuestionEntity()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GptQuestionEntity(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic GptQuestionEntity(String p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.gpt.GptQuestionEntity d(com.yunke.common.net.entity.gpt.GptQuestionEntity p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.b;
    }

    public final com.yunke.common.net.entity.gpt.GptQuestionEntity c(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        return new com.yunke.common.net.entity.gpt.GptQuestionEntity(p2, p3);
    }

    public final String e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.gpt.GptQuestionEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.common.net.entity.gpt.GptQuestionEntity) p5).a)) {
                    if (this.b == ((com.yunke.common.net.entity.gpt.GptQuestionEntity) p5).b) {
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

    public final boolean f()
    {
        return this.b;
    }

    public final void g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void h(boolean p1)
    {
        this.b = p1;
        return;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        int v1 = this.b;
        if (v1 != 0) {
            v1 = 1;
        }
        return ((vtmp1 * 31) + v1);
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GptQuestionEntity(name=");
        v0_1.append(this.a);
        v0_1.append(", selector=");
        v0_1.append(this.b);
        v0_1.append(41);
        return v0_1.toString();
    }
}
