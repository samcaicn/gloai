package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class s2 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ MediaPlayer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f563c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f564d;

    public s2(r rVar, String str, MediaPlayer mediaPlayer, e0 e0Var) {
        this.f564d = rVar;
        this.a = str;
        this.b = mediaPlayer;
        this.f563c = e0Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.f564d.n(new t2(this));
    }
}
