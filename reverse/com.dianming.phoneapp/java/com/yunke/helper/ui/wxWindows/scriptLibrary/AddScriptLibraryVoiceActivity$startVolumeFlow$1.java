package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class AddScriptLibraryVoiceActivity$startVolumeFlow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity c;

    AddScriptLibraryVoiceActivity$startVolumeFlow$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$startVolumeFlow$1 v0_1 = new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$startVolumeFlow$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$startVolumeFlow$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                kotlin.ResultKt.throwOnFailure(p13);
            }
        }
        while (kotlinx.coroutines.CoroutineScopeKt.isActive(v1_1)) {
            Object v13_6 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.M(this.c);
            long v3_0 = 0;
            if (v13_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
                v13_6 = 0;
            }
            Object v13_8 = v13_6.d();
            String v4_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.c);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            v4_1.audioWaveView.setVolumeLevel((v13_8 * 1073741824));
            long v6_3 = ((System.currentTimeMillis() - com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.K(this.c)) / ((long) 1000));
            long v10 = (v6_3 % ((long) 60));
            long v6_4 = (v6_3 / ((long) 60));
            Object v13_14 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.c);
            if (v13_14 != null) {
                v3_0 = v13_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            Object v13_16 = v3_0.tvTime;
            long v3_4 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {kotlin.coroutines.jvm.internal.Boxing.boxLong(v6_4), kotlin.coroutines.jvm.internal.Boxing.boxLong(v10)}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "format(format, *args)");
            v13_16.setText(v3_4);
            this.b = v1_1;
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(100, this) == v0_0) {
                return v0_0;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
