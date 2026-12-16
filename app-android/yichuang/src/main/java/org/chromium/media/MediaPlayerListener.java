package org.chromium.media;

import J.N;
import android.media.MediaPlayer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MediaPlayerListener implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnErrorListener {
    public long a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.media.MediaPlayerListener, android.media.MediaPlayer$OnErrorListener, java.lang.Object, android.media.MediaPlayer$OnPreparedListener, android.media.MediaPlayer$OnVideoSizeChangedListener, android.media.MediaPlayer$OnCompletionListener] */
    public static MediaPlayerListener create(long j, MediaPlayerBridge mediaPlayerBridge) {
        ?? obj = new Object();
        obj.a = j;
        if (mediaPlayerBridge != null) {
            mediaPlayerBridge.a().setOnCompletionListener(obj);
            mediaPlayerBridge.a().setOnErrorListener(obj);
            mediaPlayerBridge.a().setOnPreparedListener(obj);
            mediaPlayerBridge.a().setOnVideoSizeChangedListener(obj);
        }
        return obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        N.VJO(123, this.a, this);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = 3;
        if (i != 1) {
            if (i != 100) {
                if (i == 200) {
                    i3 = 2;
                }
            } else {
                i3 = 4;
            }
        } else if (i2 != -1007) {
            if (i2 != -110) {
                i3 = 0;
            }
        } else {
            i3 = 1;
        }
        N.VIJO(24, i3, this.a, this);
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        N.VJO(122, this.a, this);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        N.VIIJO(7, i, i2, this.a, this);
    }
}
