package com.yunke.repository.model;
public final class GetWorksBackItemModel {
    private String fileName;
    private String id;

    public GetWorksBackItemModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GetWorksBackItemModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fileName");
        this.id = p2;
        this.fileName = p3;
        return;
    }

    public synthetic GetWorksBackItemModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.GetWorksBackItemModel copy$default(com.yunke.repository.model.GetWorksBackItemModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.fileName;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.fileName;
    }

    public final com.yunke.repository.model.GetWorksBackItemModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fileName");
        return new com.yunke.repository.model.GetWorksBackItemModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetWorksBackItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetWorksBackItemModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.repository.model.GetWorksBackItemModel) p5).fileName)) {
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

    public final String getFileName()
    {
        return this.fileName;
    }

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return ((this.id.hashCode() * 31) + this.fileName.hashCode());
    }

    public final void setFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileName = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.fileName;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("GetWorksBackItemModel(id=");
        v2_1.append(v0_0);
        v2_1.append(", fileName=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
