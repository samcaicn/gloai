package f.a.c;

import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class i3 implements Runnable {
    public /* synthetic */ LSODataFormatType a;
    public /* synthetic */ LSODataSizeType b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ s0 f468c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ r f469d;

    public i3(r rVar, LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        this.f469d = rVar;
        this.a = lSODataFormatType;
        this.b = lSODataSizeType;
        this.f468c = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f469d.Q = this.a;
        this.f469d.R = this.b;
        this.f469d.P = this.f468c;
    }
}
