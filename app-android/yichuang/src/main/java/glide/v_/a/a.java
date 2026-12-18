package glide.v_.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.sgl.library.activity.LibPayActivity;
import glide.v_.a.f.c_.b;
import glide.v_.a.h.e;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PayUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static String e = "PAYSDK_PayUtils";

    /* renamed from: f, reason: collision with root package name */
    public static a f412f;
    public Context a;
    public Activity b;
    public Fragment c;
    public int d;

    /* compiled from: PayUtils.java */
    /* renamed from: glide.v_.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0226a implements glide.v_.a.f.c_.a {
        public final /* synthetic */ b a;
        public final /* synthetic */ String b;

        /* compiled from: PayUtils.java */
        /* renamed from: glide.v_.a.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0227a extends TimerTask {
            public C0227a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C0226a c0226a = C0226a.this;
                a.this.d(c0226a.b, c0226a.a);
            }
        }

        public C0226a(b bVar, String str) {
            this.a = bVar;
            this.b = str;
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
            glide.v_.a.h.b.b(a.e, "getPayResult onFailure:  " + str);
            this.a.a(0, "支付状态获取失败");
            a.this.d = 0;
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
            try {
                if (e.a(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                int i = jSONObject.getInt("data");
                String string = jSONObject.getString("msg");
                if (i == 1) {
                    this.a.a(i, string);
                } else if (i == 2) {
                    this.a.a(i, string);
                } else if (i == 3) {
                    this.a.a(i, string);
                } else if (i == 4) {
                    this.a.a(i, string);
                } else if (i == 5 || i == 6) {
                    a.b(a.this);
                    new Timer().schedule(new C0227a(), 300L);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public a() {
        f412f = this;
    }

    public static /* synthetic */ int b(a aVar) {
        int i = aVar.d;
        aVar.d = i + 1;
        return i;
    }

    public static a f() {
        if (f412f == null) {
            f412f = new a();
        }
        return f412f;
    }

    public void d(String str, b bVar) {
        if (this.d < 10) {
            glide.v_.a.f.b_.d(str, new C0226a(bVar, str));
        } else {
            this.d = 0;
            bVar.a(0, "取消支付");
        }
    }

    public void e(Context context, boolean z) {
        this.a = context;
        glide.v_.a.h.b.a = z;
    }

    public final void g(String str) {
        try {
            if (this.a != null) {
                this.d = 0;
                Intent intent = new Intent(this.a, (Class<?>) LibPayActivity.class);
                intent.putExtra(glide.v_.a.e.a.b, str);
                Activity activity = this.b;
                if (activity != null) {
                    activity.startActivityForResult(intent, glide.v_.a.e.a.q);
                } else {
                    Fragment fragment = this.c;
                    if (fragment != null) {
                        fragment.startActivityForResult(intent, glide.v_.a.e.a.q);
                    } else {
                        this.a.startActivity(intent);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            glide.v_.a.h.b.b(e, "Exception:  " + e2.toString());
        }
    }

    public void h(Activity activity, String str) {
        this.b = activity;
        this.c = null;
        g(str);
    }
}
