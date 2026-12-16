package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v4 implements MediaPlayer.OnPreparedListener {
    public /* synthetic */ t4 a;

    public v4(t4 t4Var) {
        this.a = t4Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        MediaPlayer mediaPlayer3;
        boolean z;
        MediaPlayer mediaPlayer4;
        float f2;
        float f3;
        MediaPlayer mediaPlayer5;
        t4 t4Var = this.a;
        mediaPlayer2 = t4Var.a;
        t4Var.k = mediaPlayer2.getDuration() * 1000;
        mediaPlayer3 = this.a.a;
        z = this.a.l;
        mediaPlayer3.setLooping(z);
        mediaPlayer4 = this.a.a;
        f2 = this.a.r;
        f3 = this.a.r;
        mediaPlayer4.setVolume(f2, f3);
        this.a.p = false;
        mediaPlayer5 = this.a.a;
        mediaPlayer5.start();
    }
}
