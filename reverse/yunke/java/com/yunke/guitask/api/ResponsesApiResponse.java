package com.yunke.guitask.api;
public final class ResponsesApiResponse {
    private final com.yunke.guitask.api.ResponsesError error;
    private final String id;
    private final java.util.List output;
    private final String status;

    public ResponsesApiResponse()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public ResponsesApiResponse(String p1, String p2, java.util.List p3, com.yunke.guitask.api.ResponsesError p4)
    {
        this.id = p1;
        this.status = p2;
        this.output = p3;
        this.error = p4;
        return;
    }

    public synthetic ResponsesApiResponse(String p2, String p3, java.util.List p4, com.yunke.guitask.api.ResponsesError p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.guitask.api.ResponsesApiResponse copy$default(com.yunke.guitask.api.ResponsesApiResponse p0, String p1, String p2, java.util.List p3, com.yunke.guitask.api.ResponsesError p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.status;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.output;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.error;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.status;
    }

    public final java.util.List component3()
    {
        return this.output;
    }

    public final com.yunke.guitask.api.ResponsesError component4()
    {
        return this.error;
    }

    public final com.yunke.guitask.api.ResponsesApiResponse copy(String p1, String p2, java.util.List p3, com.yunke.guitask.api.ResponsesError p4)
    {
        this = new com.yunke.guitask.api.ResponsesApiResponse;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ResponsesApiResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.guitask.api.ResponsesApiResponse) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.guitask.api.ResponsesApiResponse) p5).status)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.output, ((com.yunke.guitask.api.ResponsesApiResponse) p5).output)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.guitask.api.ResponsesApiResponse) p5).error)) {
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
            return 1;
        }
    }

    public final com.yunke.guitask.api.ResponsesError getError()
    {
        return this.error;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getOutput()
    {
        return this.output;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.status;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.output;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        com.yunke.guitask.api.ResponsesError v3_1 = this.error;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.status;
        java.util.List v2 = this.output;
        String v5_3 = this.error;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ResponsesApiResponse(id=");
        v3_1.append(v0_0);
        v3_1.append(", status=");
        v3_1.append(v1);
        v3_1.append(", output=");
        v3_1.append(v2);
        v3_1.append(", error=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
