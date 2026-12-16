package f.d.b.g;

import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.IUploadCallback;
import f.d.b.n;
import f.d.b.t.e;
import f.d.b.w.a.f;
import f.d.b.w.r;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {

    /* renamed from: f.d.b.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class RunnableC0031a implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ String b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f901c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map f902d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Map f903e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ IUploadCallback f904f;

        public RunnableC0031a(long j, String str, Map map, Map map2, Map map3, IUploadCallback iUploadCallback) {
            this.a = j;
            this.b = str;
            this.f901c = map;
            this.f902d = map2;
            this.f903e = map3;
            this.f904f = iUploadCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                f.d.b.k.a a = f.e().a(CrashType.DART, f.d.b.k.a.c(this.a, n.x(), this.b));
                if (this.f901c != null) {
                    JSONObject optJSONObject = a.I().optJSONObject("custom");
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                    }
                    f.d.b.k.a.o(optJSONObject, this.f901c);
                    a.l("custom", optJSONObject);
                }
                if (this.f902d != null) {
                    JSONObject optJSONObject2 = a.I().optJSONObject("custom_long");
                    if (optJSONObject2 == null) {
                        optJSONObject2 = new JSONObject();
                    }
                    f.d.b.k.a.o(optJSONObject2, this.f902d);
                    a.l("custom_long", optJSONObject2);
                }
                if (this.f903e != null) {
                    JSONObject optJSONObject3 = a.I().optJSONObject("filters");
                    if (optJSONObject3 == null) {
                        optJSONObject3 = new JSONObject();
                        a.l("filters", optJSONObject3);
                    }
                    f.d.b.k.a.o(optJSONObject3, this.f903e);
                }
                z = e.a().d(this.a, a.I());
            } catch (Throwable unused) {
                z = false;
            }
            IUploadCallback iUploadCallback = this.f904f;
            if (iUploadCallback != null) {
                try {
                    iUploadCallback.afterUpload(z);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public static void a(String str) {
        b(str, null, null, null);
    }

    public static void b(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable IUploadCallback iUploadCallback) {
        c(str, map, map2, null, iUploadCallback);
    }

    public static void c(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable IUploadCallback iUploadCallback) {
        try {
            r.b().e(new RunnableC0031a(System.currentTimeMillis(), str, map, map2, map3, iUploadCallback));
        } catch (Throwable unused) {
        }
    }
}
