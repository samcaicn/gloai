package glide.a_.c_;

import com.LanSongSDK.box.R;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ R f75230a;

    public f1(R r2) {
        this.f75230a = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R r2 = this.f75230a;
        LSONativeGifDecoder.releaseFrame(r2.f8936f, r2.f8932b);
    }
}
