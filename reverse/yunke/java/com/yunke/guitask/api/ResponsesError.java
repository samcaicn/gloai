package com.yunke.guitask.api;
public final class ResponsesError {
    private final String message;
    private final String type;

    public ResponsesError()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ResponsesError(String p1, String p2)
    {
        this.message = p1;
        this.type = p2;
        return;
    }

    public synthetic ResponsesError(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.guitask.api.ResponsesError copy$default(com.yunke.guitask.api.ResponsesError p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.message;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.type;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.message;
    }

    public final String component2()
    {
        return this.type;
    }

    public final com.yunke.guitask.api.ResponsesError copy(String p1, String p2)
    {
        this = new com.yunke.guitask.api.ResponsesError;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ResponsesError)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.guitask.api.ResponsesError) p5).message)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.guitask.api.ResponsesError) p5).type)) {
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

    public final String getMessage()
    {
        return this.message;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.message;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.type;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.message;
        String v3_1 = this.type;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ResponsesError(message=");
        v1_1.append(v0_0);
        v1_1.append(", type=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
