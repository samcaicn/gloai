package com.ss.android.videoshop.d.a;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: VideoAudioFocusController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b implements AudioManager.OnAudioFocusChangeListener {
    private final Handler a;
    private final Context b;
    private final AudioManager c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakReference<a> f388d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f389e;

    /* renamed from: f, reason: collision with root package name */
    private int f390f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f391g;
    private final Runnable h;

    /* compiled from: VideoAudioFocusController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(boolean z);

        void b(boolean z);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(final int i) {
        VideoLogger.d("VideoAudioFocusController", "change audio:" + i);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.a.post(new Runnable() { // from class: com.ss.android.videoshop.d.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.b(i);
                }
            });
        } else {
            b(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.f388d.get(), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            b();
            return;
        }
        if (i == -2) {
            this.f391g = false;
            aVar.a(true);
        } else if (i == 1) {
            this.f391g = true;
            aVar.b(true);
        } else if (i == -1) {
            this.f391g = false;
            aVar.a(true);
        }
    }

    public b(Context context, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.a = new Handler(Looper.getMainLooper());
        this.f389e = true;
        this.f390f = 1;
        this.f391g = false;
        this.h = new Runnable() { // from class: com.ss.android.videoshop.d.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.a();
            }
        };
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = wrapperContext;
        this.c = (AudioManager) ZeusTransformUtils.preCheckCast(wrapperContext.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite");
        this.f388d = new WeakReference<>(aVar2);
    }

    public void a() {
        a(this.f390f);
    }

    public void a(int i) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.f388d.get(), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return;
        }
        this.f390f = i;
        if (a(this.c, this, i) != 1) {
            if (this.f389e) {
                this.f389e = false;
                this.a.removeCallbacksAndMessages(this.h);
                this.a.postDelayed(this.h, 1000L);
                return;
            } else {
                this.f391g = false;
                aVar.a(false);
                return;
            }
        }
        this.f389e = true;
        this.a.removeCallbacksAndMessages(this.h);
        this.f391g = true;
        aVar.b(false);
    }

    public void a(boolean z) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.f388d.get(), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return;
        }
        a(this.c, this);
        if (z) {
            this.f391g = false;
            aVar.a(false);
        }
        this.f389e = true;
        this.a.removeCallbacksAndMessages(null);
    }

    public void b() {
        a(this.c, this);
        this.a.removeCallbacksAndMessages(null);
    }

    private static int a(AudioManager audioManager, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i) {
        try {
            return audioManager.requestAudioFocus((AudioManager.OnAudioFocusChangeListener) ZeusTransformUtils.wrapperContextForParams(onAudioFocusChangeListener, AudioManager.OnAudioFocusChangeListener.class, "com.byted.broadcast.lite"), 3, i);
        } catch (Exception e2) {
            VideoLogger.d("VideoAudioFocusController", "gainFocus error");
            e2.printStackTrace();
            return 0;
        }
    }

    private static int a(AudioManager audioManager, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            return audioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) ZeusTransformUtils.wrapperContextForParams(onAudioFocusChangeListener, AudioManager.OnAudioFocusChangeListener.class, "com.byted.broadcast.lite"));
        } catch (Exception e2) {
            VideoLogger.d("VideoAudioFocusController", "returnFocus error");
            e2.printStackTrace();
            return 0;
        }
    }
}
