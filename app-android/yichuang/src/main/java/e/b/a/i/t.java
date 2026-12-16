package e.b.a.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import org.json.JSONObject;

/* compiled from: SigHashLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class t extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f314e;

    public t(Context context) {
        super(true, false);
        this.f314e = context;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        String str = null;
        try {
            packageInfo = this.f314e.getPackageManager().getPackageInfo(this.f314e.getPackageName(), 64);
        } catch (Throwable th) {
            e.b.a.m.r.d(th);
            packageInfo = null;
        }
        if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
            str = e.b.a.m.g.a(signature.toByteArray());
        }
        if (str == null) {
            return true;
        }
        jSONObject.put("sig_hash", str);
        return true;
    }
}
