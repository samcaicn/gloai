package com.yunke.helper.assistreply.repository;
public final class AiGenerateChunk$Error extends com.yunke.helper.assistreply.repository.AiGenerateChunk {
    public static final int d;
    private final int b;
    private final String c;

    static AiGenerateChunk$Error()
    {
        return;
    }

    public AiGenerateChunk$Error(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(0);
        super.b = p2;
        super.c = p3;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.repository.AiGenerateChunk$Error d(com.yunke.helper.assistreply.repository.AiGenerateChunk$Error p0, int p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.c;
        }
        return p0.c(p1, p2);
    }

    public final int a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final com.yunke.helper.assistreply.repository.AiGenerateChunk$Error c(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        return new com.yunke.helper.assistreply.repository.AiGenerateChunk$Error(p2, p3);
    }

    public final int e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.repository.AiGenerateChunk$Error)) {
                if (this.b == ((com.yunke.helper.assistreply.repository.AiGenerateChunk$Error) p5).b) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.assistreply.repository.AiGenerateChunk$Error) p5).c)) {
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

    public final String f()
    {
        return this.c;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.b) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Error(code=");
        v2_1.append(v0_0);
        v2_1.append(", message=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
