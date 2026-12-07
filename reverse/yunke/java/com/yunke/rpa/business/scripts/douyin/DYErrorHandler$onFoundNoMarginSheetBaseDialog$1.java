package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundNoMarginSheetBaseDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$onFoundNoMarginSheetBaseDialog$1(com.yunke.rpa.business.scripts.douyin.b p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundNoMarginSheetBaseDialog$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundNoMarginSheetBaseDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v9_2;
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(500, this) != v0_0) {
                String v10_3 = com.yunke.rpa.util.By.a.y("违规通知");
                this.label = 2;
                p10 = v10_3.v(1000, this);
                if (p10 != v0_0) {
                    if (((com.yunke.rpa.model.UiObject) p10) != null) {
                        String v10_5 = this.this$0;
                        int v4_2 = new Object[0];
                        timber.log.Timber.a.a("发现违规通知", v4_2);
                        this.L$0 = v10_5;
                        this.label = 3;
                        if (com.yunke.rpa.business.scripts.douyin.b.a(v10_5, this) != v0_0) {
                            v9_2 = v10_5;
                            v9_2.getClass();
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1(v9_2, "违规通知", "内容请看截图", 0), 3, 0);
                        } else {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p10);
            } else {
                if (v1_0 == 2) {
                    kotlin.e.b(p10);
                } else {
                    if (v1_0 != 3) {
                        String v9_3 = new IllegalStateException;
                        v9_3("call to \'resume\' before \'invoke\' with coroutine");
                        throw v9_3;
                    } else {
                        v9_2 = ((com.yunke.rpa.business.scripts.douyin.b) this.L$0);
                        kotlin.e.b(p10);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
