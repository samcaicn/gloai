package glide.v_.a.g.b;

import android.app.Activity;
import android.util.Log;
import android.widget.Toast;
import com.sgl.library.R;
import glide.v_.a.h.c;
import glide.v_.a.h.d;
import glide.v_.a.h.e;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Presenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static String j = "a6983c234b7e4b2892a0dca1e70ffd93";
    public glide.v_.a.g.b.b b;
    public List<glide.v_.a.g.a> c;
    public Activity d;
    public JSONObject e;

    /* renamed from: f, reason: collision with root package name */
    public int f414f;
    public String g;
    public String i;
    public String a = "paysdk_Presenter";
    public String h = j;

    /* compiled from: Presenter.java */
    /* renamed from: glide.v_.a.g.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0231a implements glide.v_.a.f.c_.a {

        /* compiled from: Presenter.java */
        /* renamed from: glide.v_.a.g.b.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0232a implements Runnable {
            public final /* synthetic */ String a;

            public RunnableC0232a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Log.e(a.this.a, "resultData: " + this.a);
                    if (e.a(this.a)) {
                        a.this.b.g(a.this.c, a.this.f414f);
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(this.a);
                    if (jSONObject.getInt("code") == 0) {
                        JSONArray jSONArray = jSONObject.getJSONArray("data");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            glide.v_.a.g.a aVar = new glide.v_.a.g.a();
                            int i2 = jSONObject2.getInt("pay_type");
                            aVar.d(i2);
                            aVar.e(jSONObject2.getString("trade_type"));
                            aVar.f(jSONObject2.getString("trade_type_name"));
                            aVar.g(jSONObject2.getString("weixinMoneyfloat"));
                            if (i2 == 0) {
                                a.this.f414f = i;
                            }
                            a.this.c.add(aVar);
                        }
                        if (a.this.b != null) {
                            a.this.b.g(a.this.c, a.this.f414f);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public C0231a() {
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
            a.this.d.runOnUiThread(new RunnableC0232a(str));
        }
    }

    /* compiled from: Presenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.v_.a.f.c_.a {

        /* compiled from: Presenter.java */
        /* renamed from: glide.v_.a.g.b.a$b$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0233a implements Runnable {
            public final /* synthetic */ String a;

            public RunnableC0233a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (e.a(this.a)) {
                        if (a.this.b != null) {
                            a.this.b.h("");
                        }
                        Toast.makeText(a.this.d, a.this.d.getResources().getString(R.string.show_toast_fail), 0).show();
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(this.a);
                    String string = jSONObject.getString("msg");
                    Log.d(a.this.a, "guapi" + string);
                    if (!"ADD_ORDER_SUCCESS".equals(string)) {
                        Toast.makeText(a.this.d, jSONObject.getString("data"), 0).show();
                        return;
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (glide.v_.a.e.a.n.equals(a.this.g) && jSONObject2 != null) {
                        if (a.this.b != null) {
                            a.this.b.h(jSONObject2.getString("data"));
                        }
                    } else {
                        if (!glide.v_.a.e.a.o.equals(a.this.g) || jSONObject2 == null) {
                            glide.v_.a.e.a.p.equals(a.this.g);
                            return;
                        }
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                        if (jSONObject3 == null || a.this.b == null) {
                            return;
                        }
                        a.this.b.h(jSONObject3.getString("mweb_url"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public b() {
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
            a.this.d.runOnUiThread(new RunnableC0233a(str));
        }
    }

    public a(Activity activity, glide.v_.a.g.b.b bVar) {
        this.b = bVar;
        this.d = activity;
    }

    public void h() {
        this.c = new ArrayList();
        glide.v_.a.f.b_.c(this.h, new C0231a());
    }

    public JSONObject i() {
        return this.e;
    }

    public JSONObject j(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.e = jSONObject;
            this.h = jSONObject.getString("appid");
            this.i = this.e.getString("privatekey");
            this.e.getString("publickey");
            String string = this.e.has("package_name") ? this.e.getString("package_name") : "";
            this.e.put("create_time", System.currentTimeMillis() + "");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "Android");
            jSONObject2.put("app_name", "");
            jSONObject2.put("package_name", string);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("h5_info", jSONObject2);
            this.e.put("scene_info", jSONObject3.toString());
            this.e.put("nonce_str", d.d(32));
            this.e.put("sign_type", glide.v_.a.e.a.m);
            Log.e(this.a, "afferent object: " + this.e.toString());
            return this.e;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void k() {
        try {
            if (this.e == null) {
                return;
            }
            if (c.a(this.d)) {
                glide.v_.a.f.b_.a(this.e.toString(), new b());
            } else {
                Activity activity = this.d;
                Toast.makeText(activity, activity.getResources().getString(R.string.show_toast_net), 0).show();
                Toast.makeText(this.d, "", 0).show();
                glide.v_.a.g.b.b bVar = this.b;
                if (bVar != null) {
                    bVar.h("");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void l() {
        this.d = null;
        this.b = null;
        this.e = null;
    }

    public void m(String str, String str2) {
        try {
            this.g = str2;
            JSONObject jSONObject = this.e;
            if (jSONObject == null) {
                return;
            }
            jSONObject.put("total_fee", str + "");
            this.e.put("trade_type", str2 + "");
            String e = d.e(d.a(this.e), this.i);
            glide.v_.a.h.b.a(this.a, "sign>>>" + e);
            this.e.put("sign", e + "");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
