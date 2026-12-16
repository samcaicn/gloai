package org.chromium.content.browser;

import J.N;
import WV.AbstractC0721ah;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.util.Log;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AudioFocusDelegate implements AudioManager.OnAudioFocusChangeListener {
    public int a;
    public boolean b;
    public AudioFocusRequest c;
    public long d;
    public final Handler e = new Handler(ThreadUtils.c());

    public AudioFocusDelegate(long j) {
        this.d = j;
    }

    public static AudioFocusDelegate create(long j) {
        return new AudioFocusDelegate(j);
    }

    public final void abandonAudioFocus() {
        AudioManager audioManager = (AudioManager) AbstractC0721ah.a.getSystemService("audio");
        AudioFocusRequest audioFocusRequest = this.c;
        if (audioFocusRequest != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
            this.c = null;
        }
    }

    public final boolean isFocusTransient() {
        if (this.a == 3) {
            return true;
        }
        return false;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        long j = this.d;
        if (j == 0) {
            return;
        }
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    if (i != 1) {
                        Log.w("cr_MediaSession", "onAudioFocusChange called with unexpected value " + i);
                        return;
                    } else if (this.b) {
                        N.VJO(75, j, this);
                        this.b = false;
                        return;
                    } else {
                        N.VJO(73, j, this);
                        return;
                    }
                }
                abandonAudioFocus();
                N.VJO(76, this.d, this);
                return;
            }
            N.VJO(76, j, this);
            return;
        }
        this.b = true;
        N.VJO(74, j, this);
    }

    public final boolean requestAudioFocus(boolean z) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 1;
        }
        this.a = i;
        AudioManager audioManager = (AudioManager) AbstractC0721ah.a.getSystemService("audio");
        AudioFocusRequest build = new AudioFocusRequest.Builder(this.a).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(0).build()).setAcceptsDelayedFocusGain(false).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(this, this.e).build();
        this.c = build;
        try {
        } catch (SecurityException e) {
            Log.w("cr_MediaSession", "audio focus coordination is broken", e);
        }
        if (audioManager.requestAudioFocus(build) == 1) {
            return true;
        }
        return false;
    }

    public final void tearDown() {
        abandonAudioFocus();
        this.d = 0L;
    }
}
