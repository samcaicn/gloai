package com.yunke.guitask.api;
public final class ParsedAction {
    private final String action;
    private final java.util.Map params;

    public ParsedAction(String p2, java.util.Map p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "params");
        this.action = p2;
        this.params = p3;
        return;
    }

    public synthetic ParsedAction(String p1, java.util.Map p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = kotlin.collections.e0.h();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.guitask.api.ParsedAction copy$default(com.yunke.guitask.api.ParsedAction p0, String p1, java.util.Map p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.action;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.params;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.action;
    }

    public final java.util.Map component2()
    {
        return this.params;
    }

    public final com.yunke.guitask.api.ParsedAction copy(String p1, java.util.Map p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "params");
        com.yunke.guitask.api.ParsedAction v0_2 = new com.yunke.guitask.api.ParsedAction;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.ParsedAction)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.action, ((com.yunke.guitask.api.ParsedAction) p5).action)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.params, ((com.yunke.guitask.api.ParsedAction) p5).params)) {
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

    public final String getAction()
    {
        return this.action;
    }

    public final java.util.Map getParams()
    {
        return this.params;
    }

    public int hashCode()
    {
        return ((this.action.hashCode() * 31) + this.params.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.action;
        String v3_1 = this.params;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ParsedAction(action=");
        v1_1.append(v0_0);
        v1_1.append(", params=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
