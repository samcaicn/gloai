package com.yunke.helper.ui.aitalk.viewModel;
public final class AITalkViewModel$UiState {
    public static final int d;
    private final boolean a;
    private final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode b;
    private final float c;

    static AITalkViewModel$UiState()
    {
        return;
    }

    public AITalkViewModel$UiState()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AITalkViewModel$UiState(boolean p2, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode p3, float p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "collapseMode");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic AITalkViewModel$UiState(boolean p1, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode p2, float p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 2) != 0) {
            p2 = com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.a;
        }
        if ((p4 & 4) != 0) {
            p3 = 1065353216;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState e(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState p0, boolean p1, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode p2, float p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final boolean a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode b()
    {
        return this.b;
    }

    public final float c()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState d(boolean p2, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode p3, float p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "collapseMode");
        return new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState)) {
                if (this.a == ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState) p5).a) {
                    if (this.b == ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState) p5).b) {
                        if (Float.compare(this.c, ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState) p5).c) == 0) {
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
            return 1;
        }
    }

    public final float f()
    {
        return this.c;
    }

    public final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode g()
    {
        return this.b;
    }

    public final boolean h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        return ((((v0_0 * 31) + this.b.hashCode()) * 31) + Float.hashCode(this.c));
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode v1 = this.b;
        float v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("UiState(collapsed=");
        v3_1.append(v0_0);
        v3_1.append(", collapseMode=");
        v3_1.append(v1);
        v3_1.append(", alpha=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
