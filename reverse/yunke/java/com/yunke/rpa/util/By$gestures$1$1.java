package com.yunke.rpa.util;
final class By$gestures$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.accessibilityservice.GestureDescription$Builder $builder;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $result;
    final synthetic android.accessibilityservice.AccessibilityService $service;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    public By$gestures$1$1(kotlin.jvm.internal.Ref$BooleanRef p1, android.accessibilityservice.AccessibilityService p2, android.accessibilityservice.GestureDescription$Builder p3, kotlin.coroutines.c p4)
    {
        this.$result = p1;
        this.$service = p2;
        this.$builder = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.util.By$gestures$1$1(this.$result, this.$service, this.$builder, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.util.By$gestures$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Boolean v0_1;
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.accessibilityservice.GestureDescription$Builder v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p8);
            android.accessibilityservice.GestureDescription$Builder v8_3 = this.$result;
            android.accessibilityservice.GestureDescription$Builder v1_3 = this.$service;
            com.yunke.rpa.util.By$gestures$1$1$1$1 v3_2 = this.$builder;
            this.L$0 = v1_3;
            this.L$1 = v3_2;
            this.L$2 = v8_3;
            this.label = 1;
            kotlinx.coroutines.n v4_1 = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            v4_1.initCancellability();
            v1_3.dispatchGesture(v3_2.build(), new com.yunke.rpa.util.By$gestures$1$1$1$1(v4_1), new android.os.Handler(android.os.Looper.getMainLooper()));
            android.accessibilityservice.GestureDescription$Builder v1_1 = v4_1.getResult();
            if (v1_1 == kotlin.coroutines.intrinsics.a.e()) {
                d4.f.c(this);
            }
            if (v1_1 != v0_0) {
                v0_1 = v8_3;
                p8 = v1_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                v0_1 = ((kotlin.jvm.internal.Ref$BooleanRef) this.L$2);
                this = ((android.accessibilityservice.AccessibilityService) this.L$0);
                kotlin.e.b(p8);
            }
        }
        v0_1.element = ((Boolean) p8).booleanValue();
        return kotlin.l.a;
    }
}
