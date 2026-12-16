package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class y6 implements MediaPlayer.OnErrorListener {
    public /* synthetic */ v6 a;

    public y6(v6 v6Var) {
        this.a = v6Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        MediaPlayer.OnErrorListener onErrorListener;
        MediaPlayer.OnErrorListener onErrorListener2;
        v6.m(this.a);
        onErrorListener = this.a.n;
        if (onErrorListener != null) {
            onErrorListener2 = this.a.n;
            onErrorListener2.onError(mediaPlayer, i, i2);
        }
        s.d("setOnErrorListener onError.what:" + i + "extra:" + i2);
        return false;
    }
}
