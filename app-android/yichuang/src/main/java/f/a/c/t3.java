package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class t3 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ s3 a;

    public t3(s3 s3Var) {
        this.a = s3Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        c6 c6Var;
        c6Var = this.a.f567e.Y;
        if (c6Var != null) {
            this.a.f567e.h(new u3(this));
        }
        y0 y0Var = this.a.f565c;
        if (y0Var == null) {
            return false;
        }
        y0Var.onError("not support current video.input is:" + this.a.a);
        return false;
    }
}
