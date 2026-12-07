package com.yunke.helper.service;
public final class PlayAudioService extends android.app.Service {
    public static final int h = 8;
    private final String a;
    private com.yunke.common.utils.u b;
    private android.media.AudioManager c;
    private com.yunke.helper.service.PlayAudioService$JoeOnAudioFocusChangeListener d;
    private boolean e;
    private String f;
    private boolean g;

    static PlayAudioService()
    {
        return;
    }

    public PlayAudioService()
    {
        this.a = "javaClass";
        this.b = com.yunke.common.utils.u.g();
        this.f = "";
        return;
    }

    public static synthetic void a(com.yunke.helper.service.PlayAudioService p0, android.media.MediaPlayer p1)
    {
        com.yunke.helper.service.PlayAudioService.d(p0, p1);
        return;
    }

    public static final synthetic String b(com.yunke.helper.service.PlayAudioService p0)
    {
        return p0.a;
    }

    public static final synthetic void c(com.yunke.helper.service.PlayAudioService p0)
    {
        p0.f();
        return;
    }

    private static final void d(com.yunke.helper.service.PlayAudioService p0, android.media.MediaPlayer p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.b.r();
        com.yunke.helper.service.PlayAudioService$JoeOnAudioFocusChangeListener v0_2 = p0.g();
        int v1_1 = v0_2.c;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            v1_1 = 0;
        }
        v1_1.abandonAudioFocus(v0_2.d);
        return;
    }

    private final void e()
    {
        if (!this.g) {
            int v0_2 = this.c;
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
                v0_2 = 0;
            }
            if (v0_2.requestAudioFocus(this.d, 3, -3) == 1) {
                this.g = 1;
            }
        }
        return;
    }

    private final void f()
    {
        if (!this.e) {
            this.b.j(this, this.f);
            this.e = 1;
        }
        return;
    }

    private final void g()
    {
        this.b.i();
        this.b.q();
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "intent");
        return 0;
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.b.r();
        int v0_1 = this.c;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            v0_1 = 0;
        }
        v0_1.abandonAudioFocus(this.d);
        return;
    }

    public int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        com.yunke.helper.service.c v0_1;
        com.yunke.common.utils.u v5_0 = 0;
        if (p4 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = p4.getStringExtra("path");
        }
        if ((v0_1 == null) || (android.text.TextUtils.isEmpty(v0_1))) {
            v0_1 = com.yunke.common.utils.b0.h("group_voice_file_path", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "{\n            SP.getStri…_FILE_PATH, \"\")\n        }");
        }
        this.f = v0_1;
        this.e = 0;
        if (!kotlin.text.StringsKt.isBlank(this.f)) {
            com.yunke.helper.service.c v0_6 = com.yunke.helper.UiApp.mContext.getSystemService("audio");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type android.media.AudioManager");
            this.c = ((android.media.AudioManager) v0_6);
            this.d = new com.yunke.helper.service.PlayAudioService$JoeOnAudioFocusChangeListener(this);
            com.yunke.helper.service.c v0_11 = this.c;
            if (v0_11 != null) {
                v5_0 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            }
            if (v5_0.requestAudioFocus(this.d, 3, 1) == 1) {
                this.b.j(this, this.f);
            }
            this.b.setPlayOnCompleteListener(new com.yunke.helper.service.c(this));
        }
        return super.onStartCommand(p4, 3, p6);
    }
}
