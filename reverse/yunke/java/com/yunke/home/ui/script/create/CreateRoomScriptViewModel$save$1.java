package com.yunke.home.ui.script.create;
final class CreateRoomScriptViewModel$save$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.l $onSaved;
    final synthetic com.yunke.api.home.model.SpeakInfo $speakInfo;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptViewModel this$0;

    public CreateRoomScriptViewModel$save$1(String p1, com.yunke.api.home.model.SpeakInfo p2, com.yunke.home.ui.script.create.CreateRoomScriptViewModel p3, j4.l p4, kotlin.coroutines.c p5)
    {
        this.$title = p1;
        this.$speakInfo = p2;
        this.this$0 = p3;
        this.$onSaved = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$save$1(this.$title, this.$speakInfo, this.this$0, this.$onSaved, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateRoomScriptViewModel$save$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        Long v2_6;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Long v2_4 = this.label;
        try {
            if (v2_4 == null) {
                kotlin.e.b(p20);
                long v13 = System.currentTimeMillis();
                com.yunke.api.home.model.LiveScriptEntity v5_1 = new com.yunke.api.home.model.LiveScriptEntity(0, this.$title, this.$speakInfo.getSpeakId(), this.$speakInfo.getName(), this.$speakInfo.getVersion(), this.$speakInfo.getResourceId(), v13, v13, 1, 0);
                Long v2_5 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.script.create.CreateRoomScriptViewModel$save$1$id$1 v6_2 = new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$save$1$id$1(v5_1, 0);
                this.label = 1;
                v2_6 = kotlinx.coroutines.g.e(v2_5, v6_2, this);
                if (v2_6 != v0_0) {
                    long v4_1 = ((Number) v2_6).longValue();
                    this.this$0.b().postValue(0);
                    this.$onSaved.invoke(d4.a.d(v4_1));
                } else {
                    return v0_0;
                }
            } else {
                if (v2_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p20);
                    v2_6 = p20;
                }
            }
        } catch (String v0_3) {
            androidx.lifecycle.MutableLiveData v1_3 = this.this$0.b();
            String v0_4 = v0_3.getMessage();
            if (v0_4 == null) {
                v0_4 = "保存失败";
            }
            v1_3.postValue(v0_4);
        }
        return kotlin.l.a;
    }
}
