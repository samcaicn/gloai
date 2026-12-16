package ca.da.ca.ab;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import ca.da.ca.ja.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserProfileHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f292a = {"aid", "region", "os", "package", "app_version", "sdk_version", "os_version", "device_model", "resolution", "language", "timezone", "access", "display_name", "channel", "carrier", "app_language", "app_region", "tz_name", "tz_offset", "install_id", "openudid", "mcc_mnc", "rom", "manifest_version_code", "device_manufacturer", "clientudid", "sig_hash", "display_density", "os_api", "update_version_code", "density_dpi", "version_code", "sim_serial_number", "release_build", "udid", "cpu_abi", "google_aid"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f293b = {"setOnce", "synchronize"};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f294c = {-1, -1};
    public static final long[] d = {-1, -1};

    public static void a(ca.da.ca.da.c cVar, int i, JSONObject jSONObject, ca.da.ca.ab.a aVar, Handler handler, boolean z) {
        boolean z2;
        JSONObject jSONObject2;
        ca.da.ca.ab.a aVar2 = (ca.da.ca.ab.a) ZeusTransformUtils.wrapperContextForParams(aVar, ca.da.ca.ab.a.class, "com.byted.broadcast.lite");
        if (z) {
            z2 = true;
        } else {
            boolean z3 = System.currentTimeMillis() - d[i] > 60000;
            z2 = (jSONObject == null || f294c[i] == jSONObject.toString().hashCode()) ? false : true;
            r.a("exec " + i + ", " + z3 + ", " + z2, (Throwable) null);
            if (!z3) {
                if (aVar2 != null) {
                    ((a) ZeusTransformUtils.preCheckCast(aVar2, a.class, "com.byted.broadcast.lite")).a(4);
                    return;
                }
                return;
            }
        }
        if (!z2) {
            if (aVar2 != null) {
                ((a) ZeusTransformUtils.preCheckCast(aVar2, a.class, "com.byted.broadcast.lite")).a();
                return;
            }
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.applog.a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        String optString = cVar.f.d.optString("device_id", "");
        String a2 = cVar.f.a();
        String d2 = cVar.c().d();
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(a2) || TextUtils.isEmpty(d2)) {
            if (aVar2 != null) {
                ((a) ZeusTransformUtils.preCheckCast(aVar2, a.class, "com.byted.broadcast.lite")).a(3);
                return;
            }
            return;
        }
        String str = d2 + String.format("/service/api/v3/userprofile/%s/%s", a2, f293b[i]);
        JSONObject jSONObject3 = new JSONObject();
        try {
            JSONObject d3 = cVar.f.d();
            try {
                jSONObject2 = new JSONObject(d3, f292a);
                jSONObject2.put("sdk_version", d3.opt("sdk_version").toString());
                jSONObject2.put("tz_offset", d3.opt("tz_offset").toString());
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject2 = new JSONObject();
            }
            jSONObject3.put("header", jSONObject2);
            jSONObject3.put("profile", jSONObject);
            JSONObject d4 = cVar.f.d();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("device_id", d4.opt("device_id"));
            jSONObject4.put("user_id", d4.opt("user_id"));
            jSONObject4.put("ssid", d4.opt("ssid"));
            jSONObject3.put("user", jSONObject4);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        e eVar = new e(str, a2, jSONObject3.toString(), new a(i, jSONObject, aVar2), context);
        if (handler != null) {
            handler.post(eVar);
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            r.a((Throwable) null);
        }
        eVar.run();
    }

    /* compiled from: UserProfileHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements ca.da.ca.ab.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f295a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f296b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ca.da.ca.ab.a f297c;

        public a(int i, JSONObject jSONObject, ca.da.ca.ab.a aVar) {
            ca.da.ca.ab.a aVar2 = (ca.da.ca.ab.a) ZeusTransformUtils.wrapperContextForParams(aVar, ca.da.ca.ab.a.class, "com.byted.broadcast.lite");
            this.f295a = i;
            this.f296b = jSONObject;
            this.f297c = aVar2;
        }

        public void a() {
            b.f294c[this.f295a] = this.f296b.toString().hashCode();
            b.d[this.f295a] = System.currentTimeMillis();
            ((a) ZeusTransformUtils.preCheckCast(this.f297c, a.class, "com.byted.broadcast.lite")).a();
        }

        public void a(int i) {
            ((a) ZeusTransformUtils.preCheckCast(this.f297c, a.class, "com.byted.broadcast.lite")).a(i);
        }
    }
}
