package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class w4 implements MediaPlayer.OnCompletionListener {
    public /* synthetic */ t4 a;

    public w4(t4 t4Var) {
        this.a = t4Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        o0 o0Var;
        o0 o0Var2;
        o oVar;
        this.a.p = true;
        s.f("back ground file player completed...");
        o0Var = this.a.q;
        if (o0Var != null) {
            o0Var2 = this.a.q;
            oVar = this.a.m;
            o0Var2.b(oVar);
        }
    }
}
