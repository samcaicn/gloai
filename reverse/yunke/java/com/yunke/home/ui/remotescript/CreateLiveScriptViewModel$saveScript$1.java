package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$saveScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic Long $goodsId;
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$saveScript$1(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p1, String p2, String p3, Long p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        this.$content = p3;
        this.$goodsId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$saveScript$1(this.this$0, this.$roomId, this.$content, this.$goodsId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$saveScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        androidx.lifecycle.MutableLiveData v8_1;
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                Long v5_1;
                androidx.lifecycle.MutableLiveData v8_13 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.c(this.this$0);
                String v1_0 = this.$roomId;
                String v4_0 = this.$content;
                Long v5_0 = this.$goodsId;
                if (v5_0 == null) {
                    v5_1 = 0;
                } else {
                    v5_1 = v5_0.longValue();
                }
                Long v5_2 = d4.a.d(v5_1);
                this.label = 1;
                v8_1 = v8_13.q(v1_0, v4_0, v5_2, this);
                if (v8_1 != v0_0) {
                    kotlin.e.b(v8_1);
                    androidx.lifecycle.MutableLiveData v8_6 = new kotlin.text.Regex("[。！？\\n]").split(this.$content, 0).iterator();
                    do {
                        com.android.lib.base.data.Resource v0_4;
                        String v1_3 = 0;
                        if (!v8_6.hasNext()) {
                            v0_4 = 0;
                        } else {
                            v0_4 = v8_6.next();
                        }
                        com.android.lib.base.data.Resource v0_5 = ((String) v0_4);
                        if (v0_5 != null) {
                            v1_3 = kotlin.text.StringsKt__StringsKt.T0(v0_5).toString();
                        }
                        if (v1_3 == null) {
                            v1_3 = "";
                        }
                        this.this$0.v().setValue(com.android.lib.base.data.Resource.Companion.success(new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$a(this.$roomId, v1_3)));
                    } while(kotlin.text.StringsKt__StringsKt.W(((String) v0_4)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                    v8_1 = ((kotlin.Result) p8).unbox-impl();
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v8_8) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.t(v8_8, "save script failed", v2_1);
            this.this$0.v().setValue(com.android.lib.base.data.Resource.Companion.error(v8_8));
        }
        return kotlin.l.a;
    }
}
