package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$previewVoice$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.ScriptComponent $component;
    final synthetic String $speakerId;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine this$0;

    public ScriptEngine$previewVoice$1$1(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p1, String p2, com.yunke.api.studio.model.ScriptComponent p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$speakerId = p2;
        this.$component = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$1(this.this$0, this.$speakerId, this.$component, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                String v6_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$1$speakDetail$1(this.this$0, this.$speakerId, 0);
                this.label = 1;
                p6 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_1, this, 1, 0);
                if (p6 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_2) {
            timber.log.Timber.a.s(v5_2);
            return kotlin.l.a;
        }
        if (((com.yunke.api.home.model.SpeakInfo) p6) == null) {
            return 0;
        } else {
            kotlin.l v5_4 = this.$component;
            v5_4.setVoiceVersion(((com.yunke.api.home.model.SpeakInfo) p6).getVersion());
            v5_4.setVoiceResourceId(((com.yunke.api.home.model.SpeakInfo) p6).getResourceId());
            return kotlin.l.a;
        }
    }
}
