package com.yunke.home.ui.script.create;
final class CreateRoomScriptViewModel$update$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $now;
    final synthetic long $scriptId;
    final synthetic com.yunke.api.home.model.SpeakInfo $speakInfo;
    final synthetic String $title;
    int label;

    public CreateRoomScriptViewModel$update$1$1(long p1, String p3, com.yunke.api.home.model.SpeakInfo p4, long p5, kotlin.coroutines.c p7)
    {
        this.$scriptId = p1;
        this.$title = p3;
        this.$speakInfo = p4;
        this.$now = p5;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1$1(this.$scriptId, this.$title, this.$speakInfo, this.$now, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateRoomScriptViewModel$update$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p15);
            com.yunke.api.home.model.LiveScriptDao v3 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().liveScriptDao();
            long v4 = this.$scriptId;
            String v6 = this.$title;
            String v7 = this.$speakInfo.getSpeakId();
            String v8 = this.$speakInfo.getName();
            String v9 = this.$speakInfo.getVersion();
            String v10 = this.$speakInfo.getResourceId();
            long v11 = this.$now;
            this.label = 1;
            if (v3.updateScript(v4, v6, v7, v8, v9, v10, v11, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v14_2 = new IllegalStateException;
                v14_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v14_2;
            } else {
                kotlin.e.b(p15);
            }
        }
        return kotlin.l.a;
    }
}
