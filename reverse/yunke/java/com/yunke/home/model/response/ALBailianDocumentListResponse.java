package com.yunke.home.model.response;
public final class ALBailianDocumentListResponse {
    private final java.util.List documents;

    public ALBailianDocumentListResponse(java.util.List p1)
    {
        this.documents = p1;
        return;
    }

    public static synthetic com.yunke.home.model.response.ALBailianDocumentListResponse copy$default(com.yunke.home.model.response.ALBailianDocumentListResponse p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.documents;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.documents;
    }

    public final com.yunke.home.model.response.ALBailianDocumentListResponse copy(java.util.List p1)
    {
        this = new com.yunke.home.model.response.ALBailianDocumentListResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.response.ALBailianDocumentListResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.documents, ((com.yunke.home.model.response.ALBailianDocumentListResponse) p4).documents)) {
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

    public final java.util.List getDocuments()
    {
        return this.documents;
    }

    public int hashCode()
    {
        int v0_1 = this.documents;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.documents;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ALBailianDocumentListResponse(documents=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
