package com.yunke.helper.utils;
final class AddMaterialNewsUtil$choosePhoto$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    boolean c;
    int d;
    final synthetic android.app.Activity e;
    final synthetic int f;
    final synthetic boolean g;

    AddMaterialNewsUtil$choosePhoto$2(android.app.Activity p1, int p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2(this.e, this.f, this.g, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_0 = this.d;
        int v2_0 = 1;
        if (v1_0 == null) {
            Object v1_1;
            kotlin.ResultKt.throwOnFailure(p7);
            Object v7_14 = this.e;
            Object v1_8 = this.f;
            boolean v3 = this.g;
            this.a = v7_14;
            this.b = v1_8;
            this.c = v3;
            this.d = 1;
            kotlinx.coroutines.CancellableContinuationImpl v4_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v4_1.initCancellability();
            Object v7_1 = com.luck.picture.lib.PictureSelector.create(v7_14);
            if (v1_8 != 1) {
                v1_1 = com.luck.picture.lib.config.PictureMimeType.ofVideo();
            } else {
                v1_1 = com.luck.picture.lib.config.PictureMimeType.ofImage();
            }
            com.luck.picture.lib.PictureSelectionModel vtmp11 = v7_1.openGallery(v1_1).imageEngine(com.yunke.common.g.a()).maxSelectNum(v2_0).maxVideoSelectNum(v2_0).imageSpanCount(4);
            if (!v3) {
                v2_0 = 2;
            }
            vtmp11.selectionMode(v2_0).isCamera(0).glideOverride(160, 160).isGif(0).compress(0).forResult(new com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2$1$1(v4_1));
            v4_1.invokeOnCancellation(com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2$a.a);
            Object v7_13 = v4_1.getResult();
            if (v7_13 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v7_13 != v0_0) {
                return v7_13;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
                return p7;
            }
        }
    }
}
