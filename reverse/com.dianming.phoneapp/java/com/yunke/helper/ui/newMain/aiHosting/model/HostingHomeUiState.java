package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingHomeUiState {
    public static final int i;
    private final com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate a;
    private final Boolean b;
    private final String c;
    private final int d;
    private final String e;
    private final String f;
    private final String g;
    private final boolean h;

    static HostingHomeUiState()
    {
        return;
    }

    public HostingHomeUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public HostingHomeUiState(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate p2, Boolean p3, String p4, int p5, String p6, String p7, String p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "vipGate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "workTimeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "robotType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        return;
    }

    public synthetic HostingHomeUiState(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate p3, Boolean p4, String p5, int p6, String p7, String p8, String p9, boolean p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.a;
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = "";
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = "";
        }
        if ((p11 & 32) != 0) {
            p8 = "";
        }
        if ((p11 & 64) != 0) {
            p9 = "2";
        }
        int v10_1;
        int v8_1;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v4_1;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate v5_1;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate v7_1;
        String v12_5;
        String v9_1;
        String v11_2;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v6_1;
        if ((p11 & 128) == 0) {
            v12_5 = p10;
            v11_2 = p9;
            v9_1 = p7;
            v10_1 = p8;
            v7_1 = p5;
            v8_1 = p6;
            v5_1 = p3;
            v6_1 = p4;
            v4_1 = this;
        } else {
            v12_5 = 0;
            v10_1 = p8;
            v11_2 = p9;
            v8_1 = p6;
            v9_1 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = this;
            v5_1 = p3;
        }
        v4_1(v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_2, v12_5);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState j(com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p0, com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate p1, Boolean p2, String p3, int p4, String p5, String p6, String p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate a()
    {
        return this.a;
    }

    public final Boolean b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState)) {
                if (this.a == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) p5).h) {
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

    public final String f()
    {
        return this.f;
    }

    public final String g()
    {
        return this.g;
    }

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v1_12;
        int v0_10 = (this.a.hashCode() * 31);
        int v1_11 = this.b;
        if (v1_11 != 0) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_12 = (((((((((((v0_10 + v1_12) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        int v1_10 = this.h;
        if (v1_10 != 0) {
            v1_10 = 1;
        }
        return ((v0_12 * 31) + v1_10);
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState i(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate p11, Boolean p12, String p13, int p14, String p15, String p16, String p17, boolean p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "vipGate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "workTimeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "robotType");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public final int k()
    {
        return this.d;
    }

    public final String l()
    {
        return this.e;
    }

    public final String m()
    {
        return this.f;
    }

    public final String n()
    {
        return this.g;
    }

    public final Boolean o()
    {
        return this.b;
    }

    public final boolean p()
    {
        return this.h;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate q()
    {
        return this.a;
    }

    public final String r()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        Boolean v1 = this.b;
        String v2 = this.c;
        int v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        boolean v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("HostingHomeUiState(vipGate=");
        v8_1.append(v0_0);
        v8_1.append(", running=");
        v8_1.append(v1);
        v8_1.append(", workTimeText=");
        v8_1.append(v2);
        v8_1.append(", idleMinutes=");
        v8_1.append(v3);
        v8_1.append(", robotId=");
        v8_1.append(v4);
        v8_1.append(", robotName=");
        v8_1.append(v5);
        v8_1.append(", robotType=");
        v8_1.append(v6);
        v8_1.append(", toggling=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
