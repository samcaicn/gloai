package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingPlatformSettingUiState {
    public static final int f = 8;
    private final java.util.List a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState e;

    static HostingPlatformSettingUiState()
    {
        return;
    }

    public HostingPlatformSettingUiState()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public HostingPlatformSettingUiState(java.util.List p2, boolean p3, boolean p4, boolean p5, com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rows");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic HostingPlatformSettingUiState(java.util.List p2, boolean p3, boolean p4, boolean p5, com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState g(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState p0, java.util.List p1, boolean p2, boolean p3, boolean p4, com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p5, int p6, Object p7)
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

    public final java.util.List a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final boolean d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) p5).c) {
                            if (this.d == ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) p5).e)) {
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

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState f(java.util.List p8, boolean p9, boolean p10, boolean p11, com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "rows");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState(p8, p9, p10, p11, p12);
    }

    public final boolean h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        int v1_4 = this.b;
        boolean v2 = 1;
        if (v1_4 != 0) {
            v1_4 = 1;
        }
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        int v1_1 = this.d;
        if (v1_1 == 0) {
            v2 = v1_1;
        }
        int v1_3;
        int v0_4 = (((((((vtmp1 * 31) + v1_4) * 31) + v1_0) * 31) + v2) * 31);
        int v1_2 = this.e;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        return (v0_4 + v1_3);
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState i()
    {
        return this.e;
    }

    public final boolean j()
    {
        return this.b;
    }

    public final java.util.List k()
    {
        return this.a;
    }

    public final boolean l()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("HostingPlatformSettingUiState(rows=");
        v5_1.append(v0_0);
        v5_1.append(", occlusionBlock=");
        v5_1.append(v1);
        v5_1.append(", motoDevice=");
        v5_1.append(v2);
        v5_1.append(", showMsgReplySheet=");
        v5_1.append(v3);
        v5_1.append(", msgReplyForm=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
