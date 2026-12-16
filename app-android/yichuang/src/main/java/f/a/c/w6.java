package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class w6 implements MediaPlayer.OnPreparedListener {
    public /* synthetic */ v6 a;

    public w6(v6 v6Var) {
        this.a = v6Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        MediaPlayer mediaPlayer3;
        MediaPlayer mediaPlayer4;
        MediaPlayer mediaPlayer5;
        boolean z;
        MediaPlayer mediaPlayer6;
        float f2;
        float f3;
        MediaPlayer mediaPlayer7;
        v6 v6Var = this.a;
        mediaPlayer2 = v6Var.a;
        v6Var.f590f = mediaPlayer2.getDuration() * 1000;
        v6 v6Var2 = this.a;
        mediaPlayer3 = v6Var2.a;
        v6Var2.l = mediaPlayer3.getVideoWidth();
        v6 v6Var3 = this.a;
        mediaPlayer4 = v6Var3.a;
        v6Var3.m = mediaPlayer4.getVideoHeight();
        mediaPlayer5 = this.a.a;
        z = this.a.g;
        mediaPlayer5.setLooping(z);
        mediaPlayer6 = this.a.a;
        f2 = this.a.p;
        f3 = this.a.p;
        mediaPlayer6.setVolume(f2, f3);
        mediaPlayer7 = this.a.a;
        mediaPlayer7.start();
    }
}
