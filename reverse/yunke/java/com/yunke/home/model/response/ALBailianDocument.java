package com.yunke.home.model.response;
public final class ALBailianDocument {
    private final String documentId;
    private final String documentName;
    private final String documentType;
    private final Long size;
    private final String status;

    public ALBailianDocument(String p2, String p3, String p4, String p5, Long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "documentId");
        this.documentId = p2;
        this.documentName = p3;
        this.documentType = p4;
        this.status = p5;
        this.size = p6;
        return;
    }

    public static synthetic com.yunke.home.model.response.ALBailianDocument copy$default(com.yunke.home.model.response.ALBailianDocument p0, String p1, String p2, String p3, String p4, Long p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.documentId;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.documentName;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.documentType;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.status;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.size;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.documentId;
    }

    public final String component2()
    {
        return this.documentName;
    }

    public final String component3()
    {
        return this.documentType;
    }

    public final String component4()
    {
        return this.status;
    }

    public final Long component5()
    {
        return this.size;
    }

    public final com.yunke.home.model.response.ALBailianDocument copy(String p7, String p8, String p9, String p10, Long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "documentId");
        return new com.yunke.home.model.response.ALBailianDocument(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.ALBailianDocument)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.documentId, ((com.yunke.home.model.response.ALBailianDocument) p5).documentId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.documentName, ((com.yunke.home.model.response.ALBailianDocument) p5).documentName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.documentType, ((com.yunke.home.model.response.ALBailianDocument) p5).documentType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.home.model.response.ALBailianDocument) p5).status)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.size, ((com.yunke.home.model.response.ALBailianDocument) p5).size)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getDocumentId()
    {
        return this.documentId;
    }

    public final String getDocumentName()
    {
        return this.documentName;
    }

    public final String getDocumentType()
    {
        return this.documentType;
    }

    public final Long getSize()
    {
        return this.size;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v1_5;
        int v0_8 = (this.documentId.hashCode() * 31);
        int v1_4 = this.documentName;
        int v2 = 0;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_5) * 31);
        int v1_0 = this.documentType;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.status;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_7 = ((v0_4 + v1_3) * 31);
        Long v3_1 = this.size;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public String toString()
    {
        String v0_0 = this.documentId;
        String v1 = this.documentName;
        String v2 = this.documentType;
        String v3 = this.status;
        String v6_3 = this.size;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ALBailianDocument(documentId=");
        v4_1.append(v0_0);
        v4_1.append(", documentName=");
        v4_1.append(v1);
        v4_1.append(", documentType=");
        v4_1.append(v2);
        v4_1.append(", status=");
        v4_1.append(v3);
        v4_1.append(", size=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
