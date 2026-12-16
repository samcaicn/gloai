package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g2 implements MediaPlayer.OnCompletionListener {
    public /* synthetic */ f2 a;

    public g2(f2 f2Var) {
        this.a = f2Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        o0 o0Var;
        o0 o0Var2;
        o0Var = this.a.t0;
        if (o0Var != null) {
            try {
                o0Var2 = this.a.t0;
                o0Var2.b(this.a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
