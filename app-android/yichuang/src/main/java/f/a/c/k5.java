package f.a.c;

import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k5 implements Runnable {
    public /* synthetic */ LSODataFormatType a;
    public /* synthetic */ LSODataSizeType b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ s0 f477c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ n1 f478d;

    public k5(n1 n1Var, LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        this.f478d = n1Var;
        this.a = lSODataFormatType;
        this.b = lSODataSizeType;
        this.f477c = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f478d.A0 = this.a;
        this.f478d.B0 = this.b;
        this.f478d.D0 = this.f477c;
    }
}
