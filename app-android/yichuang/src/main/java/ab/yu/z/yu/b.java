package ab.yu.z.yu;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import yu.yu.yu.Vb.c;
import yu.yu.yu.ab.d;
import yu.yu.yu.ab.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class b {
    public static final c a = new e();
    public static volatile boolean b = false;

    public static void a(Context context, String str, String str2, String str3, String str4, boolean z) {
        String str5;
        if (b) {
            return;
        }
        c cVar = a;
        boolean z2 = yu.yu.yu.ZP.a.c || yu.yu.yu.ZP.a.d || z;
        e eVar = (e) cVar;
        eVar.g = str;
        eVar.h = str3;
        eVar.f = context;
        if (TextUtils.isEmpty(str)) {
            eVar.g = "";
            d.a(5, "invalid device_id");
        }
        if (yu.yu.yu.ZP.a.d) {
            str5 = "aHR0cDovLzEwLjE1MS4xOTkuMjc6ODA4OC9hcGkvcmVwb3J0";
        } else {
            str5 = TextUtils.isEmpty(eVar.d) ? "aHR0cHM6Ly9vdGEuYmFpZHUuY29tL2FwaS9yZXBvcnQ=" : eVar.d;
        }
        String str6 = new String(Base64.decode(str5, 2));
        String a2 = yu.yu.yu.ab.a.a(str2, str3, str4, -1);
        byte[] bArr = e.e;
        yu.yu.yu.ZP.a.b = z2;
        yu.yu.yu.ZP.a.a = 3;
        yu.yu.yu.ZP.a.h = str6;
        yu.yu.yu.ZP.a.j = bArr;
        yu.yu.yu.ZP.a.i = a2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("product", str2);
            jSONObject.put("version", str3);
            jSONObject.put("supply", str4);
            StringBuilder sb = new StringBuilder();
            sb.append(Build.BRAND);
            sb.append(" ");
            sb.append(Build.MODEL);
            jSONObject.put("m", sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        eVar.i = jSONObject.toString();
        d.a = yu.yu.yu.ZP.a.b;
        yu.yu.yu.nz.a.a(context, true);
        eVar.a = new yu.yu.yu.z.b(context, TextUtils.isEmpty(eVar.c) ? context.getCacheDir().getAbsoluteFile() : new File(eVar.c));
        yu.yu.yu.z.e eVar2 = new yu.yu.yu.z.e(null);
        eVar.b = eVar2;
        if (yu.yu.yu.ZP.a.e) {
            eVar2.a();
            int i = yu.yu.yu.nz.a.a ? yu.yu.yu.nz.a.b.getInt("forbid_times", 0) : 0;
            d.a("get FORBID_TIMES[%d]", Integer.valueOf(i));
            if (i >= 2) {
                yu.yu.yu.ZP.a.g = true;
                d.a("has forbidden!", new Object[0]);
            } else {
                int i2 = yu.yu.yu.nz.a.a ? yu.yu.yu.nz.a.b.getInt("launch_times", 0) : 0;
                d.a("get LAUNCH_TIMES[%d]", Integer.valueOf(i2));
                int i3 = i2 + 1;
                yu.yu.yu.nz.a.a("launch_times", i3);
                if (i3 == 1) {
                    yu.yu.yu.nz.a.b("first_launch_time", System.currentTimeMillis());
                    d.a("set FIRST_LAUNCH_TIME[%d]", Long.valueOf(System.currentTimeMillis()));
                } else {
                    long j = yu.yu.yu.nz.a.a ? yu.yu.yu.nz.a.b.getLong("first_launch_time", 0L) : 0L;
                    d.a("get FIRST_LAUNCH_TIME[%d]", Long.valueOf(j));
                    long currentTimeMillis = System.currentTimeMillis() - j;
                    d.a("get diff[%d]", Long.valueOf(currentTimeMillis));
                    if (i3 >= 5 && currentTimeMillis <= 60000) {
                        yu.yu.yu.nz.a.a("launch_times", 0);
                        d.a("set LAUNCH_TIMES[0]", new Object[0]);
                        int i4 = i + 1;
                        yu.yu.yu.nz.a.a("forbid_times", i4);
                        d.a("set FORBID_TIMES[%d]", Integer.valueOf(i4));
                        if (i4 >= 2) {
                            long parseLong = Long.parseLong(new SimpleDateFormat("yyyyMMdd", Locale.ROOT).format(Long.valueOf(System.currentTimeMillis())));
                            yu.yu.yu.nz.a.b("last_forbid_day", parseLong);
                            yu.yu.yu.ZP.a.g = true;
                            d.a("report forbiden!", new Object[0]);
                            d.a("set LAST_FORBID_DAY[%d]", Long.valueOf(parseLong));
                            yu.yu.yu.Vb.d dVar = eVar2.b;
                            if (dVar != null) {
                                dVar.b();
                            }
                        }
                    } else if (currentTimeMillis > 60000 && i > 0) {
                        d.a("discontinuous,reset", new Object[0]);
                        eVar2.b();
                    } else if (i3 > 1) {
                        int i5 = i3 - 1;
                        if (currentTimeMillis > i5 * 15000) {
                            d.a("period over %d*15 s，reset", Integer.valueOf(i5));
                            eVar2.b();
                        }
                    }
                }
            }
        }
        yu.yu.yu.ab.b bVar = (yu.yu.yu.ab.b) ((yu.yu.yu.z.b) eVar.a).a;
        bVar.h = false;
        new Thread(new yu.yu.yu.yu.a(bVar, true)).start();
        b = true;
    }

    public static void b(String str, String str2) {
        e eVar = (e) a;
        if (eVar != null) {
            yu.yu.yu.ZP.a.f = false;
            Intent intent = new Intent();
            intent.putExtra("pid", str);
            intent.putExtra("ps", str2);
            intent.putExtra("did", eVar.g);
            intent.putExtra("appver", eVar.h);
            yu.yu.yu.ab.ab.c.a(eVar.f, intent);
            return;
        }
        throw null;
    }

    public static void a(int i, Map<String, String> map) {
        if (b) {
            e eVar = (e) a;
            if (eVar.a()) {
                return;
            }
            try {
                ((yu.yu.yu.z.b) eVar.a).a(i, new JSONObject(eVar.i), map, false, null);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        throw new RuntimeException("call init first");
    }

    public static void a() {
        if (b) {
            yu.yu.yu.yu.c cVar = (yu.yu.yu.yu.c) a;
            if (cVar.a()) {
                return;
            }
            yu.yu.yu.z.b bVar = (yu.yu.yu.z.b) cVar.a;
            if (bVar != null) {
                d.a(3, "submit_string");
                bVar.a("", true, (a) null);
                return;
            }
            throw null;
        }
        throw new RuntimeException("call init first");
    }

    public static void a(int i, Map<String, String> map, a aVar) {
        if (b) {
            e eVar = (e) a;
            if (eVar.a()) {
                return;
            }
            try {
                ((yu.yu.yu.z.b) eVar.a).a(i, new JSONObject(eVar.i), map, true, aVar);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        throw new RuntimeException("call init first");
    }

    public static void a(String str, String str2) {
        yu.yu.yu.yu.c cVar = (yu.yu.yu.yu.c) a;
        cVar.d = str;
        cVar.c = str2;
    }
}
