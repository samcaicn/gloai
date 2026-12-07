package com.yunke.repository.model;
public final class AgentDatasetInfo implements java.io.Serializable {
    private java.util.List documents;
    private String id;
    private String name;
    private String source;

    public AgentDatasetInfo()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public AgentDatasetInfo(String p2, String p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "documents");
        this.id = p2;
        this.name = p3;
        this.source = p4;
        this.documents = p5;
        return;
    }

    public synthetic AgentDatasetInfo(String p2, String p3, String p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.AgentDatasetInfo copy$default(com.yunke.repository.model.AgentDatasetInfo p0, String p1, String p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.source;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.documents;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.source;
    }

    public final java.util.List component4()
    {
        return this.documents;
    }

    public final com.yunke.repository.model.AgentDatasetInfo copy(String p2, String p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "documents");
        return new com.yunke.repository.model.AgentDatasetInfo(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AgentDatasetInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.AgentDatasetInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.AgentDatasetInfo) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.AgentDatasetInfo) p5).source)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.documents, ((com.yunke.repository.model.AgentDatasetInfo) p5).documents)) {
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

    public final java.util.List getDocuments()
    {
        return this.documents;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSource()
    {
        return this.source;
    }

    public int hashCode()
    {
        return ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.source.hashCode()) * 31) + this.documents.hashCode());
    }

    public final void setDocuments(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.documents = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setSource(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.source = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.source;
        java.util.List v3 = this.documents;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AgentDatasetInfo(id=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", source=");
        v4_1.append(v2);
        v4_1.append(", documents=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
