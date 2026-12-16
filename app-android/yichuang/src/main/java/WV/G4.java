package WV;

import android.util.Log;
import java.nio.ByteBuffer;
import org.chromium.media.AudioTrackOutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class G4 extends Thread {
    public volatile boolean a;
    public final /* synthetic */ AudioTrackOutputStream b;

    public G4(AudioTrackOutputStream audioTrackOutputStream) {
        this.b = audioTrackOutputStream;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        int i;
        while (!this.a) {
            AudioTrackOutputStream audioTrackOutputStream = this.b;
            int i2 = audioTrackOutputStream.k;
            int i3 = 0;
            if (i2 != 0) {
                i3 = audioTrackOutputStream.c.write(audioTrackOutputStream.j, i2, 0);
                if (i3 < 0) {
                    Log.e("cr_AudioTrackOutput", "AudioTrack.write() failed. Error:" + i3);
                    AudioTrackOutputStream audioTrackOutputStream2 = audioTrackOutputStream.b.a;
                    J.N.VJO(119, audioTrackOutputStream2.a, audioTrackOutputStream2);
                } else {
                    i3 = audioTrackOutputStream.k - i3;
                    audioTrackOutputStream.k = i3;
                }
            }
            if (i3 >= 0) {
                if (i3 <= 0) {
                    AudioTrackOutputStream audioTrackOutputStream3 = this.b;
                    int playbackHeadPosition = audioTrackOutputStream3.c.getPlaybackHeadPosition();
                    long j2 = audioTrackOutputStream3.g + (playbackHeadPosition - audioTrackOutputStream3.f);
                    audioTrackOutputStream3.g = j2;
                    audioTrackOutputStream3.f = playbackHeadPosition;
                    long j3 = audioTrackOutputStream3.h - j2;
                    if (j3 < 0) {
                        j = 0;
                    } else {
                        j = j3;
                    }
                    ByteBuffer byteBuffer = audioTrackOutputStream3.i;
                    ByteBuffer duplicate = byteBuffer.duplicate();
                    AudioTrackOutputStream audioTrackOutputStream4 = audioTrackOutputStream3.b.a;
                    AudioTrackOutputStream.AudioBufferInfo audioBufferInfo = (AudioTrackOutputStream.AudioBufferInfo) J.N.OJJOO(0, audioTrackOutputStream4.a, j, audioTrackOutputStream4, duplicate);
                    if (audioBufferInfo != null && (i = audioBufferInfo.b) > 0) {
                        audioTrackOutputStream3.h += audioBufferInfo.a;
                        audioTrackOutputStream3.j = byteBuffer.asReadOnlyBuffer();
                        audioTrackOutputStream3.k = i;
                    }
                }
            } else {
                return;
            }
        }
    }
}
