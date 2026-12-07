package com.yunke.helper.assistreply.repository;
final class RealAssistAiRepository$ApiErrorBody {
    private final Integer code;
    private final String message;
    private final Boolean success;

    public RealAssistAiRepository$ApiErrorBody()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public RealAssistAiRepository$ApiErrorBody(Integer p1, String p2, Boolean p3)
    {
        this.code = p1;
        this.message = p2;
        this.success = p3;
        return;
    }

    public synthetic RealAssistAiRepository$ApiErrorBody(Integer p2, String p3, Boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody copy$default(com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody p0, Integer p1, String p2, Boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.success;
        }
        return p0.copy(p1, p2, p3);
    }

    public final Integer component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final Boolean component3()
    {
        return this.success;
    }

    public final com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody copy(Integer p2, String p3, Boolean p4)
    {
        return new com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.success, ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody) p5).success)) {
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

    public final Integer getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final Boolean getSuccess()
    {
        return this.success;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.code;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        Boolean v2_0;
        int v0_5 = (v0_4 * 31);
        Boolean v2_2 = this.message;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        Boolean v2_1 = this.success;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.code;
        String v1 = this.message;
        Boolean v2 = this.success;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ApiErrorBody(code=");
        v3_1.append(v0_0);
        v3_1.append(", message=");
        v3_1.append(v1);
        v3_1.append(", success=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
