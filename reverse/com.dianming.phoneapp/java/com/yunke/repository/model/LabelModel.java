package com.yunke.repository.model;
public final class LabelModel {
    private final boolean selected;
    private final String title;

    public LabelModel(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        this.title = p2;
        this.selected = p3;
        return;
    }

    public static synthetic com.yunke.repository.model.LabelModel copy$default(com.yunke.repository.model.LabelModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.selected;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final boolean component2()
    {
        return this.selected;
    }

    public final com.yunke.repository.model.LabelModel copy(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        return new com.yunke.repository.model.LabelModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.LabelModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.LabelModel) p5).title)) {
                    if (this.selected == ((com.yunke.repository.model.LabelModel) p5).selected) {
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

    public final boolean getSelected()
    {
        return this.selected;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int vtmp1 = this.title.hashCode();
        int v1 = this.selected;
        if (v1 != 0) {
            v1 = 1;
        }
        return ((vtmp1 * 31) + v1);
    }

    public String toString()
    {
        String v0_0 = this.title;
        boolean v1 = this.selected;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("LabelModel(title=");
        v2_1.append(v0_0);
        v2_1.append(", selected=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
