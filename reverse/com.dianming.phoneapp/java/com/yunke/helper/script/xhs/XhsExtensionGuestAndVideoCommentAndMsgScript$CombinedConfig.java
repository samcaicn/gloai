package com.yunke.helper.script.xhs;
public final class XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig {
    public static final int i = 8;
    private final com.yunke.repository.model.TiktokTaskConfigModel a;
    private final String b;
    private final String c;
    private final int d;
    private final int e;
    private final long f;
    private final boolean g;
    private final boolean h;

    static XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig()
    {
        return;
    }

    public XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig(com.yunke.repository.model.TiktokTaskConfigModel p2, String p3, String p4, int p5, int p6, long p7, boolean p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "guestTaskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoCommentGetConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "privateMsgGetConfig");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p9;
        this.h = p10;
        return;
    }

    public synthetic XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig(com.yunke.repository.model.TiktokTaskConfigModel p13, String p14, String p15, int p16, int p17, long p18, boolean p20, boolean p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        int v6;
        if ((p22 & 8) == 0) {
            v6 = p16;
        } else {
            v6 = 3;
        }
        int v7;
        if ((p22 & 16) == 0) {
            v7 = p17;
        } else {
            v7 = 100;
        }
        long v8;
        if ((p22 & 32) == 0) {
            v8 = p18;
        } else {
            v8 = 3600000;
        }
        boolean v10;
        if ((p22 & 64) == 0) {
            v10 = p20;
        } else {
            v10 = 1;
        }
        com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig v2_1;
        String v4;
        boolean v11;
        String v5;
        com.yunke.repository.model.TiktokTaskConfigModel v3;
        if ((p22 & 128) == 0) {
            v11 = p21;
            v2_1 = this;
            v3 = p13;
            v4 = p14;
            v5 = p15;
        } else {
            v11 = 1;
            v3 = p13;
            v4 = p14;
            v5 = p15;
            v2_1 = this;
        }
        v2_1(v3, v4, v5, v6, v7, v8, v10, v11);
        return;
    }

    public static synthetic com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig j(com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig p0, com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, String p3, int p4, int p5, long p6, boolean p8, boolean p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p10 & 64) != 0) {
            p8 = p0.g;
        }
        if ((p10 & 128) != 0) {
            p9 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p5, p6, p8, p9);
    }

    public final com.yunke.repository.model.TiktokTaskConfigModel a()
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

    public final int d()
    {
        return this.d;
    }

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).c)) {
                            if (this.d == ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).d) {
                                if (this.e == ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).e) {
                                    if (this.f == ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).f) {
                                        if (this.g == ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).g) {
                                            if (this.h == ((com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig) p8).h) {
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

    public final long f()
    {
        return this.f;
    }

    public final boolean g()
    {
        return this.g;
    }

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v0_8 = ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + Long.hashCode(this.f));
        boolean v1_7 = this.g;
        boolean v2 = 1;
        if (v1_7) {
            v1_7 = 1;
        }
        boolean v1_8 = this.h;
        if (!v1_8) {
            v2 = v1_8;
        }
        return ((((v0_8 * 31) + v1_7) * 31) + v2);
    }

    public final com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig i(com.yunke.repository.model.TiktokTaskConfigModel p12, String p13, String p14, int p15, int p16, long p17, boolean p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "guestTaskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "videoCommentGetConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "privateMsgGetConfig");
        return new com.yunke.helper.script.xhs.XhsExtensionGuestAndVideoCommentAndMsgScript$CombinedConfig(p12, p13, p14, p15, p16, p17, p19, p20);
    }

    public final int k()
    {
        return this.e;
    }

    public final long l()
    {
        return this.f;
    }

    public final int m()
    {
        return this.d;
    }

    public final com.yunke.repository.model.TiktokTaskConfigModel n()
    {
        return this.a;
    }

    public final boolean o()
    {
        return this.h;
    }

    public final String p()
    {
        return this.c;
    }

    public final boolean q()
    {
        return this.g;
    }

    public final String r()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        int v3 = this.d;
        int v4 = this.e;
        long v5 = this.f;
        boolean v7 = this.g;
        boolean v8 = this.h;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("CombinedConfig(guestTaskConfig=");
        v9_1.append(v0_0);
        v9_1.append(", videoCommentGetConfig=");
        v9_1.append(v1);
        v9_1.append(", privateMsgGetConfig=");
        v9_1.append(v2);
        v9_1.append(", guestHitPerRound=");
        v9_1.append(v3);
        v9_1.append(", commentMax=");
        v9_1.append(v4);
        v9_1.append(", durationMaxMs=");
        v9_1.append(v5);
        v9_1.append(", videoCommentEnabled=");
        v9_1.append(v7);
        v9_1.append(", privateMsgEnabled=");
        v9_1.append(v8);
        v9_1.append(")");
        return v9_1.toString();
    }
}
