package glide.d_.b.t;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m extends b {

    /* renamed from: f, reason: collision with root package name */
    public final ByteArrayOutputStream f961f;
    public final String g;
    public final Map<String, String> h;

    public m(String str, String str2, Map<String, String> map, boolean z) {
        super(str, str2, map, z);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        this.f961f = byteArrayOutputStream;
        HashMap hashMap = new HashMap();
        this.h = hashMap;
        this.g = str;
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        hashMap.put("Content-Type", "multipart/form-data; boundary=" + this.a);
        if (!z) {
            this.f940d = new f(byteArrayOutputStream);
        } else {
            this.f941e = new p(byteArrayOutputStream);
            hashMap.put("Content-Encoding", "gzip");
        }
    }

    @Override // glide.d_.b.t.b, glide.d_.b.t.i
    public String a() {
        super.a();
        try {
            String str = new String(glide.d_.b.n.I().a(this.g, this.f961f.toByteArray(), this.h).a());
            glide.d_.b.u.k.a(this.f961f);
            return str;
        } catch (Throwable unused) {
            glide.d_.b.u.k.a(this.f961f);
            return "error";
        }
    }
}
