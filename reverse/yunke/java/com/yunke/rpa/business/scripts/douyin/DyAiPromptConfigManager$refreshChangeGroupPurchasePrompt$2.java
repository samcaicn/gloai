package com.yunke.rpa.business.scripts.douyin;
final class DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        String v3 = 0;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            timber.log.Timber$b v5_7 = new com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2$option$1(0);
            this.label = 1;
            p5 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v5_7, this, 1, 0);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        if (((com.yunke.live.model.info.OptionInfo) p5) != null) {
            kotlin.l v4_2 = ((com.yunke.live.model.info.OptionInfo) p5).getOptionValue();
            if (v4_2 != null) {
                v3 = kotlin.text.StringsKt__StringsKt.T0(v4_2).toString();
            }
        }
        if ((v3 != null) && (v3.length() != 0)) {
            com.yunke.rpa.business.scripts.douyin.d.b = v3;
            com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putString("app_dy_change_group_purchase_prompt", v3);
            kotlin.l v4_5 = new Object[0];
            timber.log.Timber.a.v("DY").k("远端团购切换提示词已更新", v4_5);
            return kotlin.l.a;
        } else {
            kotlin.l v4_7 = new Object[0];
            timber.log.Timber.a.v("DY").r("未获取到远端团购切换提示词，继续使用本地缓存或默认提示词", v4_7);
            return kotlin.l.a;
        }
    }
}
