package com.yunke.rpa.business.scripts.douyin;
public final class d {
    public static final com.yunke.rpa.business.scripts.douyin.d a;
    public static volatile String b;
    public static final kotlin.c c;

    static d()
    {
        com.yunke.rpa.business.scripts.douyin.d.a = new com.yunke.rpa.business.scripts.douyin.d();
        com.yunke.rpa.business.scripts.douyin.d.c = kotlin.d.a(com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$liveApi$2.INSTANCE);
        return;
    }

    public d()
    {
        return;
    }

    public static String b(int p5)
    {
        String v0_1 = new StringBuilder();
        StringBuilder v1_7 = new StringBuilder();
        v1_7.append("当前已经在抖音直播间的底部白色【团购/直播商品】面板中，请点击第");
        v1_7.append(p5);
        v1_7.append("个团购商品右侧的【讲解】按钮完成切换。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_7.toString(), "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "这是 GUI 点击任务，不是看图说话：禁止输出界面描述、商品清单或信息整理；每轮必须输出 Thought + Action。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "页面识别依据：面板标题一般为【直播商品(n)】，面板内可能有【发粉丝券】【团购福袋】【管理商品】【设置】【默认】【高曝光】【高点击】【高订单】【高成交】和商品卡片，商品卡片右侧按钮为【讲解】。", "append(...)", 10, "append(...)");
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("目标：只操作底部白色团购商品面板里的商品讲解按钮，完成第");
        v1_4.append(p5);
        v1_4.append("个团购商品的讲解切换。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_4.toString(), "append(...)", 10, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("### 执行步骤：");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("1. 先确认底部白色团购面板是否已打开：若看不到【直播商品(n)】标题和商品列表，说明团购面板已关闭，立即调用 finished(content=\'失败：团购面板已关闭\') 结束任务，不要点击【团购】重新打开，也不要按返回键或 Home 键。");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        StringBuilder v1_11 = new StringBuilder();
        v1_11.append("2. 先读取【直播商品(n)】数量；如果商品数量小于");
        v1_11.append(p5);
        v1_11.append("，调用 finished(content=\'失败：商品数量不足\') 结束任务，不要再点任何按钮。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_11.toString(), "append(...)", 10, "append(...)");
        StringBuilder v1_14 = new StringBuilder();
        v1_14.append("3. 在底部白色团购商品面板内的商品列表区域查找第");
        v1_14.append(p5);
        v1_14.append("个商品；若当前屏幕未看到，只能在【直播商品(n)】标题下方的商品列表内小幅上下滑动，禁止在面板标题栏、直播画面或面板外滑动；若滑动后面板收起或看不到【直播商品(n)】标题，立即调用 finished(content=\'失败：团购面板已关闭\') 结束任务。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_14.toString(), "append(...)", 10, "append(...)");
        StringBuilder v1_17 = new StringBuilder();
        v1_17.append("4. 如果第");
        v1_17.append(p5);
        v1_17.append("个商品已经处于讲解中，先点击该商品卡片内的【取消】/【结束讲解】；等待状态恢复后，只点击同一商品卡片内的【讲解】一次。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_17.toString(), "append(...)", 10, "append(...)");
        StringBuilder v1_20 = new StringBuilder();
        v1_20.append("5. 如果第");
        v1_20.append(p5);
        v1_20.append("个商品未讲解，直接点击该商品卡片右侧的【讲解】按钮一次。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_20.toString(), "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "6. 点击讲解后若出现与商品讲解相关的确认弹框，只能点击【确定】【确认】【继续讲解】等确认讲解按钮；若出现关播相关弹框，点击【取消】并调用 finished(content=\'失败：出现关播弹框\') 结束任务。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "7. 确认讲解切换成功后，直接调用 finished(content=\'成功\') 结束任务；不需要关闭团购面板，也不需要按返回键或 Home 键，也不要再描述页面。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "### 面板状态约束", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 任务全程要求团购面板保持打开；若面板已关闭或操作过程中被收起，立即调用 finished(content=\'失败：团购面板已关闭\') 结束任务。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 禁止点击底部【团购】入口重新打开面板；面板关闭即视为任务失败，直接结束。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 若找不到目标商品或【讲解】按钮，调用 finished(content=\'失败：找不到目标商品\') 结束任务。", "append(...)", 10, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("### 系统按键约束（最高优先级，必须遵守）");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("- 严禁使用 press_home()；任务全程必须保持在抖音直播间内，不得返回桌面或退出 App。");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 严禁使用 press_back() 或返回键；按返回键不能恢复团购面板，反而可能退出直播、关闭面板或离开当前页面。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 任务完成或失败时，只能调用 finished(content=\'...\') 结束，不要自行按返回键或 Home 键收尾。", "append(...)", 10, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("### 强约束");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append("- 只允许操作底部白色团购商品面板内的元素，尤其是商品卡片右侧【讲解】按钮。");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 禁止点击直播画面区域、顶部状态栏、右上角电源/关闭图标、观众数按钮、性能状态条、点歌按钮、头像、团购装饰、小黄车外的任何直播控制入口。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 看到【关播】【结束直播】【确定关播】【关闭直播】【我要关播】【下播】【结束本场直播】等字样时，绝对不能点【确定】；只能点【取消】或调用 finished(content=\'失败\') 结束任务。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 不要点击【设置】，不要点击【管理商品】，不要进入其他页面，不要返回桌面。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 不要为了关闭面板去点击右上角或直播画面上的任何关闭/电源按钮。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 不要重复点击同一个讲解按钮；点击讲解一次后等待结果。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 如果找不到目标商品或目标按钮，调用 finished(content=\'失败\') 结束任务，不要尝试关播、下播、退出直播、按返回键或返回桌面。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 不要为了回到抖音主界面，点击确定关播。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 点击讲解成功后下一轮必须 finished(content=\'成功\')，禁止继续总结直播间信息。", "append(...)", 10, "append(...)");
        v0_1.append("- 禁止只输出界面分析/商品清单；每轮必须包含可执行的 Action。");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        String v5_14 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_14, "toString(...)");
        return v5_14;
    }

    public static String c(String p7, int p8)
    {
        String v2 = String.valueOf(p8);
        String v7_1 = kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(p7, "{{index}}", v2, 0, 4, 0), "{{INDEX}}", v2, int v3, int v4, int v5), "{index}", v2, 0, 4, 0), "{INDEX}", v2, 0, 4, 0), "${index}", v2, 0, 4, 0), "${INDEX}", v2, 0, 4, 0);
        if (kotlin.jvm.internal.Intrinsics.areEqual(v7_1, p7)) {
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("当前目标：切换第");
            v0_7.append(p8);
            v0_7.append("个团购商品讲解。\n");
            v0_7.append(v7_1);
            v7_1 = v0_7.toString();
        }
        return v7_1;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        Object[] v0_2;
        if (!(p5 instanceof com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$1(this, p5);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$1) p5);
            String v1_4 = ((com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$1) p5).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$1) p5).label = (v1_4 - -2147483648);
            }
        }
        kotlin.l v4_1 = v0_2.result;
        timber.log.Timber$b v5_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v4_1);
                kotlin.l v4_2 = kotlinx.coroutines.x0.b();
                String v1_3 = new com.yunke.rpa.business.scripts.douyin.DyAiPromptConfigManager$refreshChangeGroupPurchasePrompt$2(0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v4_2, v1_3, v0_2) == v5_1) {
                    return v5_1;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v4_4 = new IllegalStateException;
                    v4_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_4;
                } else {
                    kotlin.e.b(v4_1);
                }
            }
        } catch (kotlin.l v4_5) {
            Object[] v0_5 = new Object[0];
            timber.log.Timber.a.v("DY").t(v4_5, "获取远端团购切换提示词失败", v0_5);
        }
        return kotlin.l.a;
    }
}
