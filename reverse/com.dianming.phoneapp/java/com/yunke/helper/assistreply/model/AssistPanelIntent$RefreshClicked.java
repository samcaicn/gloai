package com.yunke.helper.assistreply.model;
public final class AssistPanelIntent$RefreshClicked extends com.yunke.helper.assistreply.model.AssistPanelIntent {
    public static final int c;
    private final String b;

    static AssistPanelIntent$RefreshClicked()
    {
        return;
    }

    public AssistPanelIntent$RefreshClicked(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "suggestionId");
        super(0);
        super.b = p2;
        return;
    }

    public static synthetic com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked c(com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.b;
        }
        return p0.b(p1);
    }

    public final String a()
    {
        return this.b;
    }

    public final com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "suggestionId");
        return new com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked(p2);
    }

    public final String d()
    {
        return this.b;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked) p4).b)) {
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
        return this.b.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("RefreshClicked(suggestionId=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
