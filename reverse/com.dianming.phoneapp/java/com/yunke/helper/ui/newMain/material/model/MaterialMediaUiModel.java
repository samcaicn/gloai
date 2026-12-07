package com.yunke.helper.ui.newMain.material.model;
public final class MaterialMediaUiModel {
    public static final int b;
    private final String a;

    static MaterialMediaUiModel()
    {
        return;
    }

    public MaterialMediaUiModel()
    {
        this(0, 1, 0);
        return;
    }

    public MaterialMediaUiModel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mediaUrl");
        this.a = p2;
        return;
    }

    public synthetic MaterialMediaUiModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel c(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mediaUrl");
        return new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(p2);
    }

    public final String d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) p4).a)) {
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

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("MaterialMediaUiModel(mediaUrl=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
