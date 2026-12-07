package com.yunke.rpa.business.scripts.xhs;
final class XHSErrorHandler$onFoundAlphaEmceeWarningDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic CharSequence $text;
    int label;
    final synthetic com.yunke.rpa.business.scripts.xhs.a this$0;

    public XHSErrorHandler$onFoundAlphaEmceeWarningDialog$1(com.yunke.rpa.business.scripts.xhs.a p1, CharSequence p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$text = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.xhs.XHSErrorHandler$onFoundAlphaEmceeWarningDialog$1(this.this$0, this.$text, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.xhs.XHSErrorHandler$onFoundAlphaEmceeWarningDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        timber.log.Timber$a v10;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = this.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(p12);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1500, this) != v0_0) {
                    String v12_2 = this.this$0;
                    long v1_0 = this.$text;
                    String v12_3;
                    com.yunke.api.live.errlog.ErrorLogUploadRepository v4_1 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                    com.yunke.base.YKAppContext v5_1 = com.yunke.base.YKAppContext.Companion.getContext();
                    String v6 = v12_2.a;
                    if (v1_0 == 0) {
                        v12_3 = 0;
                    } else {
                        v12_3 = v1_0.toString();
                    }
                    com.yunke.rpa.model.UiObject v9 = v12_3;
                    this.label = 2;
                    v10 = this;
                    if (v4_1.i(v5_1, v6, com.yunke.api.live.model.LivePlatform.XHS, "platform_warning", v9, this) != v0_0) {
                        Object v11_3 = com.yunke.rpa.util.ByKt.a.j("知道了");
                        v10.label = 3;
                        p12 = v11_3.v(2000, v10);
                        if (p12 != v0_0) {
                            if (((com.yunke.rpa.model.UiObject) p12) != null) {
                                ((com.yunke.rpa.model.UiObject) p12).clicks();
                                Object[] v0_3 = new Object[0];
                                timber.log.Timber.a.a("点击 知道了", v0_3);
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p12);
                } else {
                    if (v1_1 == 2) {
                        kotlin.e.b(p12);
                        v10 = this;
                    } else {
                        if (v1_1 != 3) {
                            Object v11_4 = new IllegalStateException;
                            v11_4("call to \'resume\' before \'invoke\' with coroutine");
                            throw v11_4;
                        } else {
                            kotlin.e.b(p12);
                        }
                    }
                }
            }
        } catch (Object[] v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        return kotlin.l.a;
    }
}
