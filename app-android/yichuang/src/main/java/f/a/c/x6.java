package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class x6 implements MediaPlayer.OnCompletionListener {
    public /* synthetic */ v6 a;

    public x6(v6 v6Var) {
        this.a = v6Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        c1 c1Var;
        c1 c1Var2;
        m1 m1Var;
        c1Var = this.a.q;
        if (c1Var != null) {
            c1Var2 = this.a.q;
            m1Var = this.a.j;
            c1Var2.a(m1Var);
        }
        v6.l(this.a);
        s.c("green file player completed...");
    }
}
