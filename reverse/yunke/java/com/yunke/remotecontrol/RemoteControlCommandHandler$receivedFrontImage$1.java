package com.yunke.remotecontrol;
final class RemoteControlCommandHandler$receivedFrontImage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $imageData;
    int label;

    public RemoteControlCommandHandler$receivedFrontImage$1(kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.coroutines.c p2)
    {
        this.$imageData = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.remotecontrol.RemoteControlCommandHandler$receivedFrontImage$1(this.$imageData, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.remotecontrol.RemoteControlCommandHandler$receivedFrontImage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_5 = new IllegalStateException;
            v1_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_5;
        } else {
            kotlin.e.b(p2);
            IllegalStateException v1_2 = android.util.Base64.decode(((String) this.$imageData.element), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "decode(...)");
            com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().t(android.graphics.BitmapFactory.decodeByteArray(v1_2, 0, v1_2.length));
            return kotlin.l.a;
        }
    }
}
