package com.yunke.helper.ui.aitalk.viewModel;
public final class AITalkViewModel$Intent$SetAlpha implements com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent {
    public static final int b;
    private final float a;

    static AITalkViewModel$Intent$SetAlpha()
    {
        return;
    }

    public AITalkViewModel$Intent$SetAlpha(float p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha c(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha p0, float p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final float a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha b(float p2)
    {
        return new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha(p2);
    }

    public final float d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha)) {
                if (Float.compare(this.a, ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha) p4).a) == 0) {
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
        return Float.hashCode(this.a);
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("SetAlpha(alpha=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
