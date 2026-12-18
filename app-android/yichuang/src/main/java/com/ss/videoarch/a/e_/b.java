package com.ss.videoarch.a.e_;

import android.content.Context;
import android.media.AudioManager;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PlayerSetting.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    private final Context a;
    private MediaPlayer b;
    private float c;

    /* renamed from: d, reason: collision with root package name */
    private float f1300d;

    public b(Context context, MediaPlayer mediaPlayer) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        MediaPlayer mediaPlayer2 = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
        this.f1300d = 1.0f;
        this.b = mediaPlayer2;
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public void a(MediaPlayer mediaPlayer) {
        this.b = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mediaPlayer, MediaPlayer.class, "com.byted.broadcast.lite");
    }

    public void a(float f2) {
        AudioManager audioManager;
        if (this.b == null || (audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(this.a.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        audioManager.setStreamVolume(3, (int) f2, 0);
    }

    public void b(float f2) {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.f1300d = f2;
        mediaPlayer.setVolume(f2, f2);
    }

    public float a() {
        Context context = this.a;
        if (context == null) {
            return 0.0f;
        }
        AudioManager audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(context.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite");
        return (audioManager != null ? audioManager.getStreamMaxVolume(3) : 0) >= 0 ? r0 : 0;
    }

    public float b() {
        Context context = this.a;
        if (context == null) {
            return 0.0f;
        }
        AudioManager audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(context.getSystemService(MediaFormat.KEY_AUDIO), AudioManager.class, "com.byted.broadcast.lite");
        return (audioManager != null ? audioManager.getStreamVolume(3) : 0) >= 0 ? r0 : 0;
    }

    public float c() {
        return this.f1300d;
    }

    public void a(boolean z) {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isOSPlayer()) {
            float a = a();
            if (a > 0.0f) {
                this.c = b() / a;
            }
            if (z) {
                this.b.setVolume(0.0f, 0.0f);
                return;
            }
            MediaPlayer mediaPlayer2 = this.b;
            float f2 = this.c;
            mediaPlayer2.setVolume(f2, f2);
            return;
        }
        this.b.setIsMute(z);
    }
}
