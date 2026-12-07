package com.yunke.guitask.config;
public final class GuiDoubaoModelConfigManager {
    public static final com.yunke.guitask.config.GuiDoubaoModelConfigManager a;
    public static final kotlin.c b;

    static GuiDoubaoModelConfigManager()
    {
        com.yunke.guitask.config.GuiDoubaoModelConfigManager.a = new com.yunke.guitask.config.GuiDoubaoModelConfigManager();
        com.yunke.guitask.config.GuiDoubaoModelConfigManager.b = kotlin.d.a(com.yunke.guitask.config.GuiDoubaoModelConfigManager$miscApi$2.INSTANCE);
        return;
    }

    private GuiDoubaoModelConfigManager()
    {
        return;
    }

    public static final synthetic com.yunke.guitask.api.b a(com.yunke.guitask.config.GuiDoubaoModelConfigManager p0)
    {
        return p0.e();
    }

    public static final synthetic y.d b(com.yunke.guitask.config.GuiDoubaoModelConfigManager p0)
    {
        return p0.f();
    }

    public final String c()
    {
        try {
            String v3_1 = ((String) this.f().d("app_gui_doubao_model", new com.yunke.guitask.config.GuiDoubaoModelConfigManager$getCachedDoubaoModel$$inlined$getEntity$1().getType()));
        } catch (Exception) {
            return 0;
        }
        if (v3_1 == null) {
            return 0;
        } else {
            String v3_3 = kotlin.text.StringsKt__StringsKt.T0(v3_1).toString();
            if (v3_3 == null) {
                return 0;
            } else {
                String v3_4 = kotlin.text.StringsKt__StringsKt.p0(v3_3, "\"");
                if ((v3_4 == null) || (kotlin.text.StringsKt__StringsKt.W(v3_4))) {
                    return 0;
                } else {
                    return v3_4;
                }
            }
        }
    }

    public final String d()
    {
        String v0_1 = this.c();
        if (v0_1 == null) {
            v0_1 = "doubao-seed-2-0-mini-260428";
        }
        return v0_1;
    }

    public final com.yunke.guitask.api.b e()
    {
        return ((com.yunke.guitask.api.b) com.yunke.guitask.config.GuiDoubaoModelConfigManager.b.getValue());
    }

    public final y.d f()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
    }

    public final Object g(kotlin.coroutines.c p5)
    {
        Object[] v0_2;
        if (!(p5 instanceof com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$1)) {
            v0_2 = new com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$1(this, p5);
        } else {
            v0_2 = ((com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$1) p5);
            String v1_2 = ((com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$1) p5).label = (v1_2 - -2147483648);
            }
        }
        timber.log.Timber$b v5_1 = v0_2.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v5_1);
                if (this.c() == null) {
                    kotlin.l v4_2 = kotlinx.coroutines.x0.b();
                    timber.log.Timber$b v5_3 = new com.yunke.guitask.config.GuiDoubaoModelConfigManager$refreshDoubaoModel$2(0);
                    v0_2.label = 1;
                    if (kotlinx.coroutines.g.e(v4_2, v5_3, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.l.a;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v4_5 = new IllegalStateException;
                    v4_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_5;
                } else {
                    kotlin.e.b(v5_1);
                }
            }
        } catch (kotlin.l v4_6) {
            Object[] v0_5 = new Object[0];
            timber.log.Timber.a.v("GuiDoubaoModelConfig").t(v4_6, "获取远端 GUI 豆包模型失败", v0_5);
        }
        return kotlin.l.a;
    }
}
