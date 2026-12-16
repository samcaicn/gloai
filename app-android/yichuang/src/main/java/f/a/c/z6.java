package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class z6 implements Runnable {
    public /* synthetic */ v6 a;

    public z6(v6 v6Var) {
        this.a = v6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        MediaPlayer mediaPlayer3;
        obj = this.a.r;
        synchronized (obj) {
            mediaPlayer = this.a.a;
            if (mediaPlayer != null) {
                mediaPlayer2 = this.a.a;
                mediaPlayer2.stop();
                mediaPlayer3 = this.a.a;
                mediaPlayer3.release();
                v6.p(this.a);
            }
        }
    }
}
