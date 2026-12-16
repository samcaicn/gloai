package WV;

import android.database.ContentObserver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.As, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0018As extends ContentObserver {
    public final /* synthetic */ C0070Cs a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0018As(C0070Cs c0070Cs) {
        super(null);
        this.a = c0070Cs;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.a.set(true);
    }
}
