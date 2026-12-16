package org.chromium.media;

import J.N;
import WV.F4;
import WV.G4;
import android.media.AudioTrack;
import android.util.Log;
import java.nio.ByteBuffer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AudioTrackOutputStream {
    public long a;
    public F4 b;
    public AudioTrack c;
    public int d;
    public G4 e;
    public int f;
    public long g;
    public long h;
    public ByteBuffer i;
    public ByteBuffer j;
    public int k;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class AudioBufferInfo {
        public final int a;
        public final int b;

        public AudioBufferInfo(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.media.AudioTrackOutputStream, java.lang.Object] */
    public static AudioTrackOutputStream create() {
        ?? obj = new Object();
        obj.b = new F4(obj);
        return obj;
    }

    public final void close() {
        AudioTrack audioTrack = this.c;
        if (audioTrack != null) {
            audioTrack.release();
            this.c = null;
        }
    }

    public final AudioBufferInfo createAudioBufferInfo(int i, int i2) {
        return new AudioBufferInfo(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean open(int r11, int r12, int r13) {
        /*
            r10 = this;
            java.lang.String r1 = "cr_AudioTrackOutput"
            r0 = 1
            r2 = 4
            if (r11 == r0) goto L16
            r3 = 2
            if (r11 == r3) goto L1e
            if (r11 == r2) goto L1b
            r2 = 6
            if (r11 == r2) goto L18
            r2 = 8
            if (r11 == r2) goto L14
            r6 = r0
            goto L21
        L14:
            r2 = 6396(0x18fc, float:8.963E-42)
        L16:
            r6 = r2
            goto L21
        L18:
            r2 = 252(0xfc, float:3.53E-43)
            goto L16
        L1b:
            r2 = 204(0xcc, float:2.86E-43)
            goto L16
        L1e:
            r2 = 12
            goto L16
        L21:
            WV.F4 r11 = r10.b
            r11.getClass()
            int r2 = android.media.AudioTrack.getMinBufferSize(r12, r6, r13)
            int r2 = r2 * 3
            r10.d = r2
            r2 = 0
            int r8 = r10.d     // Catch: java.lang.IllegalArgumentException -> L55
            r11.getClass()     // Catch: java.lang.IllegalArgumentException -> L55
            android.media.AudioTrack r3 = new android.media.AudioTrack     // Catch: java.lang.IllegalArgumentException -> L55
            r4 = 3
            r9 = 1
            r5 = r12
            r7 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.IllegalArgumentException -> L55
            r10.c = r3     // Catch: java.lang.IllegalArgumentException -> L55
            int r11 = r3.getState()
            if (r11 != 0) goto L4e
            java.lang.String r11 = "Cannot create AudioTrack"
            android.util.Log.e(r1, r11)
            r11 = 0
            r10.c = r11
            return r2
        L4e:
            r10.f = r2
            r11 = 0
            r10.g = r11
            return r0
        L55:
            r0 = move-exception
            r10 = r0
            java.lang.String r11 = "Exception creating AudioTrack for playback: "
            android.util.Log.e(r1, r11, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.media.AudioTrackOutputStream.open(int, int, int):boolean");
    }

    public final void setVolume(double d) {
        float maxVolume = (float) (d * AudioTrack.getMaxVolume());
        this.c.setStereoVolume(maxVolume, maxVolume);
    }

    public final void start(long j) {
        if (this.e != null) {
            return;
        }
        this.a = j;
        this.h = 0L;
        int i = this.d;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i + 15);
        AudioTrackOutputStream audioTrackOutputStream = this.b.a;
        int JJOO = (16 - ((int) (N.JJOO(1, audioTrackOutputStream.a, audioTrackOutputStream, allocateDirect) & 15))) & 15;
        allocateDirect.position(JJOO);
        allocateDirect.limit(JJOO + i);
        this.i = allocateDirect.slice();
        this.c.play();
        G4 g4 = new G4(this);
        this.e = g4;
        g4.start();
    }

    public final void stop() {
        G4 g4 = this.e;
        if (g4 != null) {
            g4.a = true;
            try {
                this.e.interrupt();
                this.e.join();
            } catch (InterruptedException e) {
                Log.e("cr_AudioTrackOutput", "Exception while waiting for AudioTrack worker thread finished: ", e);
            } catch (SecurityException e2) {
                Log.e("cr_AudioTrackOutput", "Exception while waiting for AudioTrack worker thread finished: ", e2);
            }
            this.e = null;
        }
        AudioTrack audioTrack = this.c;
        audioTrack.pause();
        audioTrack.flush();
        this.f = 0;
        this.g = 0L;
        this.a = 0L;
    }
}
