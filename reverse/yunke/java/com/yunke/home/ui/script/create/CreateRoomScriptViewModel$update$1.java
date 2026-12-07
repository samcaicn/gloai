package com.yunke.home.ui.script.create;
final class CreateRoomScriptViewModel$update$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.a $onUpdated;
    final synthetic long $scriptId;
    final synthetic com.yunke.api.home.model.SpeakInfo $speakInfo;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptViewModel this$0;

    public CreateRoomScriptViewModel$update$1(com.yunke.home.ui.script.create.CreateRoomScriptViewModel p1, j4.a p2, long p3, String p5, com.yunke.api.home.model.SpeakInfo p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$onUpdated = p2;
        this.$scriptId = p3;
        this.$title = p5;
        this.$speakInfo = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1(this.this$0, this.$onUpdated, this.$scriptId, this.$title, this.$speakInfo, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p12);
                long v8 = System.currentTimeMillis();
                String v12_8 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1$1 v3_1 = new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1$1(this.$scriptId, this.$title, this.$speakInfo, v8, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v12_8, v3_1, this) != v0_0) {
                    this.this$0.b().postValue(0);
                    this.$onUpdated.invoke();
                } else {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    kotlin.l v11_1 = new IllegalStateException;
                    v11_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_1;
                } else {
                    kotlin.e.b(p12);
                }
            }
        } catch (int v0_1) {
            String v12_3 = v0_1;
            kotlin.l v11_3 = this.this$0.b();
            String v12_4 = v12_3.getMessage();
            if (v12_4 == null) {
                v12_4 = "更新失败";
            }
            v11_3.postValue(v12_4);
        }
        return kotlin.l.a;
    }
}
