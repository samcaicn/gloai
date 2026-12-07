package com.yunke.rpa.business.scripts.aiimg.model;
public final class AiVisionUsageModel {
    private final int completion_tokens;
    private final int prompt_tokens;
    private final int total_tokens;

    public AiVisionUsageModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AiVisionUsageModel(int p1, int p2, int p3)
    {
        this.prompt_tokens = p1;
        this.completion_tokens = p2;
        this.total_tokens = p3;
        return;
    }

    public synthetic AiVisionUsageModel(int p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel copy$default(com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.prompt_tokens;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.completion_tokens;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.total_tokens;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.prompt_tokens;
    }

    public final int component2()
    {
        return this.completion_tokens;
    }

    public final int component3()
    {
        return this.total_tokens;
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel copy(int p1, int p2, int p3)
    {
        this = new com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel)) {
                if (this.prompt_tokens == ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel) p5).prompt_tokens) {
                    if (this.completion_tokens == ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel) p5).completion_tokens) {
                        if (this.total_tokens == ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionUsageModel) p5).total_tokens) {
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

    public final int getCompletion_tokens()
    {
        return this.completion_tokens;
    }

    public final int getPrompt_tokens()
    {
        return this.prompt_tokens;
    }

    public final int getTotal_tokens()
    {
        return this.total_tokens;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.total_tokens) + com.yunke.live.business.avsync.i.a(this.completion_tokens, (Integer.hashCode(this.prompt_tokens) * 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.prompt_tokens;
        int v1 = this.completion_tokens;
        String v4_3 = this.total_tokens;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("AiVisionUsageModel(prompt_tokens=");
        v2_1.append(v0_0);
        v2_1.append(", completion_tokens=");
        v2_1.append(v1);
        v2_1.append(", total_tokens=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
