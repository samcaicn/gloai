package e.b.a.i;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: AppKeyLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a extends c {

    /* renamed from: e, reason: collision with root package name */
    public Context f287e;

    public a(Context context) {
        super(true, false);
        this.f287e = context;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        try {
            Bundle bundle = this.f287e.getPackageManager().getApplicationInfo(this.f287e.getPackageName(), 128).metaData;
            if (bundle == null || TextUtils.isEmpty("UMENG_APPKEY")) {
                return true;
            }
            jSONObject.put("appkey", bundle.getString("UMENG_APPKEY"));
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
