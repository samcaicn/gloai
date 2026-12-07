package com.yunke.helper.assistreply.model;
public final class AssistUiState {
    public static final int f;
    private final com.yunke.helper.assistreply.session.AssistSessionState a;
    private final String b;
    private final com.yunke.helper.assistreply.model.PanelForm c;
    private final String d;
    private final boolean e;

    static AssistUiState()
    {
        return;
    }

    public AssistUiState()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public AssistUiState(com.yunke.helper.assistreply.session.AssistSessionState p2, String p3, com.yunke.helper.assistreply.model.PanelForm p4, String p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "statusText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "panelForm");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic AssistUiState(com.yunke.helper.assistreply.session.AssistSessionState p1, String p2, com.yunke.helper.assistreply.model.PanelForm p3, String p4, boolean p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p1 = com.yunke.helper.assistreply.session.AssistSessionState.a;
        }
        if ((p6 & 2) != 0) {
            p2 = "";
        }
        if ((p6 & 4) != 0) {
            p3 = com.yunke.helper.assistreply.model.PanelForm.a;
        }
        if ((p6 & 8) != 0) {
            p4 = 0;
        }
        if ((p6 & 16) != 0) {
            p5 = 0;
        }
        this(p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.helper.assistreply.model.AssistUiState g(com.yunke.helper.assistreply.model.AssistUiState p0, com.yunke.helper.assistreply.session.AssistSessionState p1, String p2, com.yunke.helper.assistreply.model.PanelForm p3, String p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final com.yunke.helper.assistreply.session.AssistSessionState a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.helper.assistreply.model.PanelForm c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.assistreply.model.AssistUiState)) {
                if (this.a == ((com.yunke.helper.assistreply.model.AssistUiState) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.model.AssistUiState) p5).b)) {
                        if (this.c == ((com.yunke.helper.assistreply.model.AssistUiState) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.assistreply.model.AssistUiState) p5).d)) {
                                if (this.e == ((com.yunke.helper.assistreply.model.AssistUiState) p5).e) {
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

    public final com.yunke.helper.assistreply.model.AssistUiState f(com.yunke.helper.assistreply.session.AssistSessionState p8, String p9, com.yunke.helper.assistreply.model.PanelForm p10, String p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "statusText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "panelForm");
        return new com.yunke.helper.assistreply.model.AssistUiState(p8, p9, p10, p11, p12);
    }

    public final boolean h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31);
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_3 = this.e;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        return (((v0_2 + v1_2) * 31) + v1_3);
    }

    public final com.yunke.helper.assistreply.model.PanelForm i()
    {
        return this.c;
    }

    public final String j()
    {
        return this.d;
    }

    public final com.yunke.helper.assistreply.session.AssistSessionState k()
    {
        return this.a;
    }

    public final String l()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.yunke.helper.assistreply.model.PanelForm v2 = this.c;
        String v3 = this.d;
        boolean v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("AssistUiState(state=");
        v5_1.append(v0_0);
        v5_1.append(", statusText=");
        v5_1.append(v1);
        v5_1.append(", panelForm=");
        v5_1.append(v2);
        v5_1.append(", sessionTitle=");
        v5_1.append(v3);
        v5_1.append(", crossIsGroup=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
