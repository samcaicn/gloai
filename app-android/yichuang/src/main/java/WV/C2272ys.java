package WV;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Binder;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ys, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2272ys implements InterfaceC1820ro {
    public static C2272ys c;
    public final Context a;
    public final C2208xs b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [WV.xs, android.database.ContentObserver] */
    public C2272ys(Context context) {
        this.a = context;
        ?? contentObserver = new ContentObserver(null);
        this.b = contentObserver;
        context.getContentResolver().registerContentObserver(AbstractC2080vs.a, true, contentObserver);
    }

    @Override // WV.InterfaceC1820ro
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(String str) {
        Context context = this.a;
        if (context != null && AbstractC0269Kj.a(context)) {
            try {
                return d(str);
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
            }
        }
        return null;
    }

    public final String d(String str) {
        Context context = this.a;
        try {
            return AbstractC2016us.a.c(context.getContentResolver(), str);
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return AbstractC2016us.a.c(context.getContentResolver(), str);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    public C2272ys() {
        this.a = null;
        this.b = null;
    }
}
