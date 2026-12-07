package com.yunke.live.business.director.studio.engine.script;
public final class InteractiveSpeechManager {
    public static final com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager$Companion Companion;
    public volatile com.yunke.tts.LiveBroadcastTTSManager a;
    public volatile long b;

    static InteractiveSpeechManager()
    {
        com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager.Companion = new com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager$Companion(0);
        return;
    }

    public InteractiveSpeechManager()
    {
        return;
    }

    public final void a(com.yunke.tts.LiveBroadcastTTSManager p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "manager");
        this.a = p2;
        Object[] v2_3 = new Object[0];
        timber.log.Timber.a.v("InteractiveSpeech").a("TTS 管理器已绑定", v2_3);
        return;
    }

    public final String b(String p1, String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            String v0_4 = com.yunke.live.interaction.e.a.b(p2);
            if (v0_4.length() > 0) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append(v0_4);
                v2_2.append("，");
                v2_2.append(p1);
                return v2_2.toString();
            }
        }
        return p1;
    }

    public final long c()
    {
        return this.b;
    }

    public final boolean d()
    {
        if (this.a == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean e(String p4, String p5)
    {
        if (com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a.c()) {
            int v3_4 = timber.log.Timber.a.v("InteractiveSpeech");
            StringBuilder v1_0 = new StringBuilder();
            v1_0.append("剧本暂停中，丢弃");
            v1_0.append(p4);
            v1_0.append(": ");
            v1_0.append(p5);
            Object[] v5_1 = new Object[0];
            v3_4.a(v1_0.toString(), v5_1);
            return 1;
        } else {
            return 0;
        }
    }

    public final void f(String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        String v1_0 = this.a;
        if (v1_0 != null) {
            if (!this.e("关键词回复", p10)) {
                long v10_1 = this.b(p10, p11);
                timber.log.Timber$b v11_2 = timber.log.Timber.a.v("InteractiveSpeech");
                String v2_1 = new StringBuilder();
                v2_1.append("关键词回复口播: ");
                v2_1.append(v10_1);
                Object[] v0_1 = new Object[0];
                v11_2.a(v2_1.toString(), v0_1);
                com.yunke.tts.LiveBroadcastTTSManager.j(v1_0, v10_1, com.yunke.tts.InterruptPriority.AFTER_SENTENCE, 0, 0, 0, 28, 0);
                this.b = System.currentTimeMillis();
                return;
            } else {
                return;
            }
        } else {
            timber.log.Timber$b v9_2 = timber.log.Timber.a.v("InteractiveSpeech");
            timber.log.Timber$b v11_4 = new StringBuilder();
            v11_4.append("TTS 管理器未绑定，丢弃关键词回复: ");
            v11_4.append(p10);
            timber.log.Timber$b v11_5 = new Object[0];
            v9_2.r(v11_4.toString(), v11_5);
            return;
        }
    }

    public final void g(String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "text");
        StringBuilder v1_0 = this.a;
        if (v1_0 != null) {
            if (!this.e("大模型回复", p11)) {
                if ((p12 != null) && (p12.length() != 0)) {
                    com.yunke.tts.LiveBroadcastTTSManager.h(v1_0, com.yunke.live.interaction.e.a.b(p12), p11, 1, 1, 0, 16, 0);
                    String v2_3 = p11;
                } else {
                    v2_3 = p11;
                    com.yunke.tts.LiveBroadcastTTSManager.j(v1_0, p11, com.yunke.tts.InterruptPriority.AFTER_SENTENCE, 0, 0, 0, 28, 0);
                }
                long v11_2 = timber.log.Timber.a.v("InteractiveSpeech");
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("大模型回复口播: nickname=");
                v1_2.append(p12);
                v1_2.append(", text=");
                v1_2.append(v2_3);
                Object[] v0_2 = new Object[0];
                v11_2.a(v1_2.toString(), v0_2);
                this.b = System.currentTimeMillis();
                return;
            } else {
                return;
            }
        } else {
            timber.log.Timber$b v10_2 = timber.log.Timber.a.v("InteractiveSpeech");
            String v12_4 = new StringBuilder();
            v12_4.append("TTS 管理器未绑定，丢弃大模型回复: ");
            v12_4.append(p11);
            String v12_5 = new Object[0];
            v10_2.r(v12_4.toString(), v12_5);
            return;
        }
    }

    public final void h(String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        String v1_0 = this.a;
        if (v1_0 != null) {
            if (!this.e("用户动作回复", p10)) {
                long v10_1 = this.b(p10, p11);
                timber.log.Timber$b v11_2 = timber.log.Timber.a.v("InteractiveSpeech");
                String v2_1 = new StringBuilder();
                v2_1.append("用户动作回复口播: ");
                v2_1.append(v10_1);
                Object[] v0_1 = new Object[0];
                v11_2.a(v2_1.toString(), v0_1);
                com.yunke.tts.LiveBroadcastTTSManager.j(v1_0, v10_1, com.yunke.tts.InterruptPriority.AFTER_SENTENCE, 0, 0, 0, 28, 0);
                this.b = System.currentTimeMillis();
                return;
            } else {
                return;
            }
        } else {
            timber.log.Timber$b v9_2 = timber.log.Timber.a.v("InteractiveSpeech");
            timber.log.Timber$b v11_4 = new StringBuilder();
            v11_4.append("TTS 管理器未绑定，丢弃用户动作回复: ");
            v11_4.append(p10);
            timber.log.Timber$b v11_5 = new Object[0];
            v9_2.r(v11_4.toString(), v11_5);
            return;
        }
    }

    public final void i()
    {
        this.a = 0;
        this.b = 0;
        Object[] v0_4 = new Object[0];
        timber.log.Timber.a.v("InteractiveSpeech").a("TTS 管理器已解绑", v0_4);
        return;
    }
}
