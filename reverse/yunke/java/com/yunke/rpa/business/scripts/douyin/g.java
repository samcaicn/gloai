package com.yunke.rpa.business.scripts.douyin;
public final class g {
    public static final com.yunke.rpa.business.scripts.douyin.g a;
    public static volatile String b;
    public static final kotlin.c c;

    static g()
    {
        com.yunke.rpa.business.scripts.douyin.g.a = new com.yunke.rpa.business.scripts.douyin.g();
        com.yunke.rpa.business.scripts.douyin.g.c = kotlin.d.a(com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$liveApi$2.INSTANCE);
        return;
    }

    public g()
    {
        return;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        Object[] v0_2;
        if (!(p5 instanceof com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$refreshDyHookParams$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$refreshDyHookParams$1(this, p5);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$refreshDyHookParams$1) p5);
            String v1_4 = ((com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$refreshDyHookParams$1) p5).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$refreshDyHookParams$1) p5).label = (v1_4 - -2147483648);
            }
        }
        kotlin.l v4_1 = v0_2.result;
        timber.log.Timber$b v5_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v4_1);
                kotlin.l v4_2 = kotlinx.coroutines.x0.b();
                String v1_3 = new com.yunke.rpa.business.scripts.douyin.DyHookConfigManager$refreshDyHookParams$2(0);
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
            timber.log.Timber.a.v("DY").t(v4_5, "获取远端抖音Hook参数失败", v0_5);
        }
        return kotlin.l.a;
    }
}
