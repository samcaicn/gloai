package com.yunke.repository.model;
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

    public static synthetic com.yunke.repository.model.AiVisionUsageModel copy$default(com.yunke.repository.model.AiVisionUsageModel p0, int p1, int p2, int p3, int p4, Object p5)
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

    public final com.yunke.repository.model.AiVisionUsageModel copy(int p2, int p3, int p4)
    {
        return new com.yunke.repository.model.AiVisionUsageModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AiVisionUsageModel)) {
                if (this.prompt_tokens == ((com.yunke.repository.model.AiVisionUsageModel) p5).prompt_tokens) {
                    if (this.completion_tokens == ((com.yunke.repository.model.AiVisionUsageModel) p5).completion_tokens) {
                        if (this.total_tokens == ((com.yunke.repository.model.AiVisionUsageModel) p5).total_tokens) {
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
        return ((((Integer.hashCode(this.prompt_tokens) * 31) + Integer.hashCode(this.completion_tokens)) * 31) + Integer.hashCode(this.total_tokens));
    }

    public String toString()
    {
        String v0_0 = this.prompt_tokens;
        int v1 = this.completion_tokens;
        int v2 = this.total_tokens;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("AiVisionUsageModel(prompt_tokens=");
        v3_1.append(v0_0);
        v3_1.append(", completion_tokens=");
        v3_1.append(v1);
        v3_1.append(", total_tokens=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
