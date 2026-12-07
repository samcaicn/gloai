package com.yunke.helper.ui.newMain;
public final class MineUiState {
    public static final int i;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final com.yunke.helper.ui.newMain.model.MineVipTier f;
    private final java.util.List g;
    private final java.util.List h;

    static MineUiState()
    {
        return;
    }

    public MineUiState()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public MineUiState(String p2, String p3, String p4, String p5, String p6, com.yunke.helper.ui.newMain.model.MineVipTier p7, java.util.List p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "vipTypeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "vipEndTimeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "vipTier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "commonFunctions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "otherFunctions");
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

    public synthetic MineUiState(String p2, String p3, String p4, String p5, String p6, com.yunke.helper.ui.newMain.model.MineVipTier p7, java.util.List p8, java.util.List p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = "";
        }
        if ((p10 & 16) != 0) {
            p6 = "";
        }
        if ((p10 & 32) != 0) {
            p7 = com.yunke.helper.ui.newMain.model.MineVipTier.f;
        }
        if ((p10 & 64) != 0) {
            p8 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p10 & 128) != 0) {
            p9 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.MineUiState j(com.yunke.helper.ui.newMain.MineUiState p0, String p1, String p2, String p3, String p4, String p5, com.yunke.helper.ui.newMain.model.MineVipTier p6, java.util.List p7, java.util.List p8, int p9, Object p10)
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

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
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
            if ((p5 instanceof com.yunke.helper.ui.newMain.MineUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.MineUiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.MineUiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.MineUiState) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.MineUiState) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.MineUiState) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.MineUiState) p5).f) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.MineUiState) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.ui.newMain.MineUiState) p5).h)) {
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

    public final com.yunke.helper.ui.newMain.model.MineVipTier f()
    {
        return this.f;
    }

    public final java.util.List g()
    {
        return this.g;
    }

    public final java.util.List h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_15 = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31);
        int v1_13 = this.c;
        if (v1_13 != 0) {
            v1_0 = v1_13.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((((((((((v0_15 + v1_0) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode());
    }

    public final com.yunke.helper.ui.newMain.MineUiState i(String p11, String p12, String p13, String p14, String p15, com.yunke.helper.ui.newMain.model.MineVipTier p16, java.util.List p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "company");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "vipTypeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "vipEndTimeText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "vipTier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "commonFunctions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "otherFunctions");
        return new com.yunke.helper.ui.newMain.MineUiState(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public final String k()
    {
        return this.c;
    }

    public final java.util.List l()
    {
        return this.g;
    }

    public final String m()
    {
        return this.b;
    }

    public final String n()
    {
        return this.a;
    }

    public final java.util.List o()
    {
        return this.h;
    }

    public final String p()
    {
        return this.e;
    }

    public final com.yunke.helper.ui.newMain.model.MineVipTier q()
    {
        return this.f;
    }

    public final String r()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        com.yunke.helper.ui.newMain.model.MineVipTier v5 = this.f;
        java.util.List v6 = this.g;
        java.util.List v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("MineUiState(nickname=");
        v8_1.append(v0_0);
        v8_1.append(", company=");
        v8_1.append(v1);
        v8_1.append(", avatarUrl=");
        v8_1.append(v2);
        v8_1.append(", vipTypeText=");
        v8_1.append(v3);
        v8_1.append(", vipEndTimeText=");
        v8_1.append(v4);
        v8_1.append(", vipTier=");
        v8_1.append(v5);
        v8_1.append(", commonFunctions=");
        v8_1.append(v6);
        v8_1.append(", otherFunctions=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
