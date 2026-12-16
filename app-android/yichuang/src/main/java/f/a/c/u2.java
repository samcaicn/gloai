package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class u2 implements MediaPlayer.OnErrorListener {
    public /* synthetic */ e0 a;
    public /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ r f575c;

    public u2(r rVar, e0 e0Var, String str) {
        this.f575c = rVar;
        this.a = e0Var;
        this.b = str;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        e0 e0Var = this.a;
        if (e0Var == null) {
            return true;
        }
        e0Var.onError("Video Error. path is:" + this.b);
        return true;
    }
}
