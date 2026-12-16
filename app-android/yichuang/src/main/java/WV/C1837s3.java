package WV;

import android.content.ContentProviderClient;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.s3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1837s3 {
    public final /* synthetic */ C2029v3 a;
    public final /* synthetic */ D3 b;
    public final /* synthetic */ C0662Zn c;

    public /* synthetic */ C1837s3(C2029v3 c2029v3, D3 d3, C0662Zn c0662Zn) {
        this.a = c2029v3;
        this.b = d3;
        this.c = c0662Zn;
    }

    public final void a(C0558Vn c0558Vn) {
        C0610Xn c0610Xn;
        C2029v3 c2029v3 = this.a;
        c2029v3.getClass();
        try {
            C0662Zn c0662Zn = c0558Vn.b;
            if (c0662Zn != null && (c0610Xn = c0558Vn.a) != null) {
                EnumC0454Rn enumC0454Rn = c0610Xn.b;
                String str = c0610Xn.a;
                int i = c0662Zn.a(enumC0454Rn).b;
                D3 d3 = this.b;
                ContentProviderClient contentProviderClient = d3.b;
                if (i == 4) {
                    Bundle a = d3.a();
                    a.putString("com.google.android.gms.common.appdoctor.uuid", str);
                    contentProviderClient.call("mark_fix_completed", null, a);
                    return;
                } else if (c0558Vn.b.a(enumC0454Rn).b == 6) {
                    Bundle a2 = d3.a();
                    a2.putString("com.google.android.gms.common.appdoctor.uuid", str);
                    contentProviderClient.call("log_fix_in_progress", null, a2);
                    return;
                } else {
                    Bundle a3 = d3.a();
                    a3.putString("com.google.android.gms.common.appdoctor.uuid", str);
                    contentProviderClient.call("mark_fix_attempted", null, a3);
                    return;
                }
            }
            Log.e("AppDoctor", "Null CompletionResult from Fixer.");
        } catch (RemoteException unused) {
            C0662Zn c0662Zn2 = this.c;
            C1376kr c1376kr = new C1376kr(C0708aU.i);
            EnumC0454Rn enumC0454Rn2 = c0558Vn.a.b;
            if (!c1376kr.b.k()) {
                c1376kr.f();
            }
            C0708aU c0708aU = (C0708aU) c1376kr.b;
            c0708aU.getClass();
            c0708aU.f = enumC0454Rn2.a();
            String str2 = c0558Vn.a.a;
            if (!c1376kr.b.k()) {
                c1376kr.f();
            }
            C0708aU c0708aU2 = (C0708aU) c1376kr.b;
            c0708aU2.getClass();
            str2.getClass();
            c0708aU2.h = str2;
            c2029v3.e(c0662Zn2.b, (C0708aU) c1376kr.c(), c0662Zn2.a);
        }
    }
}
