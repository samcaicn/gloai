package com.yunke.home.model.response;
public final class ALBailianAddDocumentsResponse {
    private final String jobId;

    public ALBailianAddDocumentsResponse(String p1)
    {
        this.jobId = p1;
        return;
    }

    public static synthetic com.yunke.home.model.response.ALBailianAddDocumentsResponse copy$default(com.yunke.home.model.response.ALBailianAddDocumentsResponse p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.jobId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.jobId;
    }

    public final com.yunke.home.model.response.ALBailianAddDocumentsResponse copy(String p1)
    {
        this = new com.yunke.home.model.response.ALBailianAddDocumentsResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.response.ALBailianAddDocumentsResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.jobId, ((com.yunke.home.model.response.ALBailianAddDocumentsResponse) p4).jobId)) {
                    return 1;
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

    public final String getJobId()
    {
        return this.jobId;
    }

    public int hashCode()
    {
        int v0_1 = this.jobId;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.jobId;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ALBailianAddDocumentsResponse(jobId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
