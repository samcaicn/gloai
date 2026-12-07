package com.yunke.rpa.business.scripts.douyin;
final class DyAiPromptConfigManager$liveApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$liveApi$2 INSTANCE;

    static DyAiPromptConfigManager$liveApi$2()
    {
        com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$liveApi$2.INSTANCE = new com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$liveApi$2();
        return;
    }

    public DyAiPromptConfigManager$liveApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.live.data.b invoke()
    {
        return ((com.yunke.live.data.b) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.live.data.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
