package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class ScriptEngine {
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public boolean b;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog c;
    public com.yunke.api.studio.model.ScriptComponent d;
    public com.yunke.tts.LiveBroadcastTTSManager e;
    public kotlinx.coroutines.u1 f;
    public kotlinx.coroutines.u1 g;
    public boolean h;
    public final kotlin.c i;

    public ScriptEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        this.a = p2;
        this.i = kotlin.d.a(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$ttsApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.u1 b(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        return p0.f;
    }

    public static final synthetic kotlinx.coroutines.u1 c(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog d(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.data.n e(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        return p0.r();
    }

    public static final synthetic void f(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0, com.yunke.tts.LiveBroadcastTTSManager p1)
    {
        p0.u(p1);
        return;
    }

    public static final synthetic void g(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0, com.yunke.home.model.response.LiveScriptResponse p1)
    {
        p0.v(p1);
        return;
    }

    public static final synthetic void h(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        p0.y();
        return;
    }

    public static final synthetic void i(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0, kotlinx.coroutines.u1 p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void j(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void k(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0, com.yunke.tts.LiveBroadcastTTSManager p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void l(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0, kotlinx.coroutines.u1 p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void m(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p0)
    {
        p0.D();
        return;
    }

    public final void A(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scriptId");
        Object[] v0_4 = this.d;
        if (v0_4 != null) {
            v0_4.setScriptId(p3);
            timber.log.Timber$a v2_1 = this.c;
            if (v2_1 != null) {
                v2_1.p0();
            }
            Object[] v0_1 = new StringBuilder();
            v0_1.append("Script set: scriptId=");
            v0_1.append(p3);
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.a(v0_1.toString(), v0_3);
        }
        return;
    }

    public final void B(String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "voiceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "voiceName");
        StringBuilder v0_4 = this.d;
        if (v0_4 != null) {
            v0_4.setScriptVoiceId(p3);
            v0_4.setScriptVoiceName(p4);
            v0_4.setVoiceVersion(p5);
            v0_4.setVoiceResourceId(p6);
            timber.log.Timber$a v2_1 = this.c;
            if (v2_1 != null) {
                v2_1.p0();
            }
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("Voice set: voiceId=");
            v0_2.append(p3);
            v0_2.append(", voiceName=");
            v0_2.append(p4);
            v0_2.append(", voiceVersion=");
            v0_2.append(p5);
            v0_2.append(", voiceResourceId=");
            v0_2.append(p6);
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v4_2);
        }
        return;
    }

    public final void C()
    {
        if (this.d != null) {
            String v3 = this.a.Z1();
            if (v3 != null) {
                com.lxj.xpopup.core.BasePopupView v4;
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v0_9 = this.c;
                if (v0_9 == null) {
                    android.content.Context v2 = this.a.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
                    v4 = this;
                    this.c = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog(v2, v3, this, com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$1.INSTANCE, new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$2(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$3(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$4(this.a), new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$5(this), new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$6(this, v3), new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$showScriptDialog$7(this));
                } else {
                    if (v0_9 != null) {
                        v0_9.q0();
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v0_4 = this.c;
                    if (v0_4 != null) {
                        v0_4.p0();
                    }
                    v4 = this;
                }
                com.lxj.xpopup.core.BasePopupView v12_1 = new y1.a$a;
                v12_1(v4.a.requireContext());
                v12_1.n(0).j(Boolean.TRUE).k(0).d(v4.c).J();
                return;
            }
        }
        return;
    }

    public final void D()
    {
        int v0_0 = this.f;
        if (v0_0 != 0) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.f = 0;
        int v0_2 = this.g;
        if (v0_2 != 0) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        this.g = 0;
        this.h = 0;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v1_1 = this.c;
        if (v1_1 != null) {
            v1_1.u0(0, 0);
        }
        this.y();
        return;
    }

    public final void E(int p3)
    {
        Object[] v0_0 = this.d;
        if (v0_0 != null) {
            v0_0.setScriptCount(p3);
        }
        timber.log.Timber$a v2_1 = this.c;
        if (v2_1 != null) {
            v2_1.p0();
        }
        Object[] v0_4 = new StringBuilder();
        v0_4.append("Script count updated: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a(v0_4.toString(), v0_2);
        return;
    }

    public final void n()
    {
        com.yunke.api.studio.model.ScriptComponent v0_2 = this.a.a2().r(com.yunke.api.studio.model.ComponentType.SCRIPT);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type com.yunke.api.studio.model.ScriptComponent");
        this.d = ((com.yunke.api.studio.model.ScriptComponent) v0_2);
        return;
    }

    public final void o()
    {
        String v0_0 = this.d;
        if (v0_0 != null) {
            try {
                this.p();
                this.x();
                timber.log.Timber$a v2_2 = v0_0.getId();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("Component deleted: ");
                v3_4.append(v2_2);
                StringBuilder v3_0 = new Object[0];
                timber.log.Timber.a.a(v3_4.toString(), v3_0);
                return;
            } catch (Exception v5_1) {
                String v0_1 = v0_0.getId();
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("Failed to delete component: ");
                v3_2.append(v0_1);
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.f(v5_1, v3_2.toString(), v1_1);
                return;
            }
        } else {
            return;
        }
    }

    public final void p()
    {
        this.D();
        int v0_0 = this.c;
        if (v0_0 != 0) {
            v0_0.p();
        }
        this.c = 0;
        return;
    }

    public final com.yunke.api.studio.model.ScriptComponent q()
    {
        return this.d;
    }

    public final com.yunke.home.data.n r()
    {
        return ((com.yunke.home.data.n) this.i.getValue());
    }

    public final boolean s()
    {
        boolean v2_1 = this.d;
        if ((!v2_1) || (v2_1.hasScript() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void t()
    {
        if (!this.b) {
            this.b = 1;
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.a("ScriptEngine initialized", v1_2);
            return;
        } else {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.r("ScriptEngine already initialized", v1_1);
            return;
        }
    }

    public final void u(com.yunke.tts.LiveBroadcastTTSManager p9)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v0_0 = this.f;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.f = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1(p9, this, 0), 3, 0);
        return;
    }

    public final void v(com.yunke.home.model.response.LiveScriptResponse p2)
    {
        if (this.d != null) {
            String v2_1 = p2.getContentOmit();
            if (v2_1 != null) {
                this.w(v2_1);
            }
        }
        return;
    }

    public final void w(String p11)
    {
        com.yunke.api.studio.model.ScriptComponent v2 = this.d;
        if (v2 != null) {
            String v3 = v2.getScriptVoiceId();
            if ((v3 != null) && (!kotlin.text.StringsKt__StringsKt.W(v3))) {
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1 v0_6 = this.g;
                if (v0_6 != null) {
                    kotlinx.coroutines.u1$a.b(v0_6, 0, 1, 0);
                }
                this.g = kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1(this, v2, v3, p11, 0), 3, 0);
                return;
            } else {
                android.content.Context v11_2 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v11_2, "请先选择音色");
                return;
            }
        } else {
            return;
        }
    }

    public final void x()
    {
        this.p();
        this.b = 0;
        this.d = 0;
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("ScriptEngine released", v0_1);
        return;
    }

    public final void y()
    {
        com.yunke.tts.LiveBroadcastTTSManager v1_0 = this.f;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        this.f = 0;
        com.yunke.tts.LiveBroadcastTTSManager v1_2 = this.e;
        if (v1_2 != null) {
            v1_2.z();
        }
        com.yunke.tts.LiveBroadcastTTSManager v1_3 = this.e;
        if (v1_3 == null) {
            this.e = 0;
            return;
        } else {
            v1_3.q();
            this.e = 0;
            return;
        }
    }

    public final void z(com.yunke.api.studio.model.ScriptComponent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        this.d = p3;
        String v3_2 = p3.getScriptId();
        Object[] v0_4 = new StringBuilder();
        v0_4.append("ScriptComponent restored, scriptId: ");
        v0_4.append(v3_2);
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.a(v0_4.toString(), v0_2);
        return;
    }
}
