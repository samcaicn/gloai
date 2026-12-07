package com.yunke.home.model.request;
public final class CreateScriptRequest {
    private final String anchor_feature;
    private final String audience;
    private final int num;
    private final String prompt;
    private final String rewrite_proportion;
    private final String style;

    public CreateScriptRequest(int p2, String p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "style");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "rewrite_proportion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "anchor_feature");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "audience");
        this.num = p2;
        this.prompt = p3;
        this.style = p4;
        this.rewrite_proportion = p5;
        this.anchor_feature = p6;
        this.audience = p7;
        return;
    }

    public final String getAnchor_feature()
    {
        return this.anchor_feature;
    }

    public final String getAudience()
    {
        return this.audience;
    }

    public final int getNum()
    {
        return this.num;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }

    public final String getRewrite_proportion()
    {
        return this.rewrite_proportion;
    }

    public final String getStyle()
    {
        return this.style;
    }
}
