package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.floating.PanelWindowHandle b;
    final synthetic android.util.DisplayMetrics c;
    final synthetic androidx.compose.runtime.State d;
    final synthetic androidx.compose.runtime.State e;

    AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$1(com.yunke.helper.floating.PanelWindowHandle p1, android.util.DisplayMetrics p2, androidx.compose.runtime.State p3, androidx.compose.runtime.State p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$1(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            int v1_0;
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_3 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$1$WhenMappings.a[com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$0(this.d).ordinal()];
            Integer v0_2 = 1;
            if (v5_3 == 1) {
                v1_0 = 1111228416;
            } else {
                int v1_2;
                kotlin.Unit v5_5;
                if (v5_3 == 2) {
                    kotlin.Unit v5_4 = com.yunke.helper.compose.theme.AppDimensions.a;
                    v1_2 = v5_4.nd();
                    v5_5 = v5_4.Uc();
                } else {
                    kotlin.Unit v5_6 = com.yunke.helper.compose.theme.AppDimensions.a;
                    v1_2 = v5_6.Lb();
                    v5_5 = v5_6.Ib();
                }
                v1_0 = (v1_2 + v5_5);
            }
            kotlin.Unit v5_8 = this.b;
            if (v5_8 != null) {
                v5_8.y(kotlin.coroutines.jvm.internal.Boxing.boxFloat((v1_0 * this.c.density)));
            }
            kotlin.Unit v5_9 = this.b;
            if (v5_9 != null) {
                if (com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$0(this.d) != com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.c) {
                    v0_2 = 0;
                }
                v5_9.z(v0_2);
            }
            if (com.yunke.helper.assistreply.AssistReplyManager.a.i0()) {
                kotlin.Unit v5_14 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$0(this.d);
                Integer v0_6 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$1(this.e).i();
                int v1_8 = this.c.widthPixels;
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("AssistReply [PANEL] windowGeometry overlay=");
                v2_4.append(v5_14);
                v2_4.append(" form=");
                v2_4.append(v0_6);
                v2_4.append(" px=");
                v2_4.append(v1_8);
                com.yunke.util.j.d(v2_4.toString());
            }
            kotlin.Unit v5_18 = this.b;
            if (v5_18 != null) {
                v5_18.B(kotlin.coroutines.jvm.internal.Boxing.boxInt(this.c.widthPixels));
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
