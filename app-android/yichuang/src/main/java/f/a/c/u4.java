package f.a.c;

import android.media.MediaPlayer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class u4 implements MediaPlayer.OnErrorListener {
    public /* synthetic */ t4 a;

    public u4(t4 t4Var) {
        this.a = t4Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        String str;
        StringBuilder sb = new StringBuilder("MediaPlayer got error listener. error what:");
        sb.append(i);
        sb.append(" extra:");
        sb.append(i2);
        sb.append(" path");
        str = this.a.j;
        sb.append(str);
        s.d(sb.toString());
        t4.j(this.a);
        return true;
    }
}
