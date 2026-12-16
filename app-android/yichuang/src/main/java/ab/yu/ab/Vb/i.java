package ab.yu.ab.Vb;

import android.text.TextUtils;
import com.baidu.otapackage.model.DigestFD;
import com.baidu.toolkit.FileDigits;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class i implements ab.yu.ab.Hx.f {
    private int a;
    private int b;
    private int c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private long l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(int i, File file, int i2, int i3, int i4, int i5, boolean z, DigestFD digestFD) {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0L;
        this.l = 0L;
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        if (digestFD != null) {
            this.q = digestFD.sha;
            this.p = digestFD.method;
            this.l = digestFD.offset;
        } else {
            this.l = i3;
        }
        this.m = file.getAbsolutePath();
        this.f = z;
        this.g = i5;
        this.d = i4;
        this.h = (i4 + i3) - 1;
        this.b = 0;
        this.j = i3;
        this.i = i3;
        this.k = this.l;
        this.a = i;
        this.c = i2;
    }

    @Override // ab.yu.ab.Hx.f
    public void a(JSONObject jSONObject) {
        synchronized (this) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("ls");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                    jSONObject.put("ls", optJSONArray);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("i", this.a);
                jSONObject2.put("f", this.j);
                jSONObject2.put("t", this.h);
                jSONObject2.put("rp", this.i);
                jSONObject2.put("wp", this.k);
                jSONObject2.put("w", this.l);
                jSONObject2.put("l", this.c);
                jSONObject2.put("bl", this.d);
                jSONObject2.put("obl", this.g);
                jSONObject2.put("e", this.f ? 1 : 0);
                jSONObject2.put("sf", this.m);
                if (!TextUtils.isEmpty(this.p)) {
                    jSONObject2.put("sn", this.p);
                }
                if (!TextUtils.isEmpty(this.q)) {
                    jSONObject2.put("sv", this.q);
                }
                if (!TextUtils.isEmpty(this.n)) {
                    jSONObject2.put("iv", this.n);
                }
                if (!TextUtils.isEmpty(this.o)) {
                    jSONObject2.put("pd", this.o);
                }
                optJSONArray.put(this.a, jSONObject2);
            } catch (Exception e) {
                ab.yu.ab.yu.b.e(e.toString());
            }
        }
    }

    @Override // ab.yu.ab.Hx.f
    public int b() {
        return this.j;
    }

    @Override // ab.yu.ab.Hx.f
    public int c() {
        return this.h;
    }

    @Override // ab.yu.ab.Hx.f
    public int d() {
        return this.b;
    }

    @Override // ab.yu.ab.Hx.f
    public long e() {
        return this.k;
    }

    @Override // ab.yu.ab.Hx.f
    public boolean f() {
        return this.e;
    }

    @Override // ab.yu.ab.Hx.f
    public boolean g() {
        return this.f;
    }

    @Override // ab.yu.ab.Hx.f
    public int h() {
        return (this.d - this.g) - 16;
    }

    @Override // ab.yu.ab.Hx.f
    public void i() {
        this.b = 0;
        this.i = this.j;
        this.k = this.l;
        ab.yu.ab.yu.b.d("block [%d] reset", Integer.valueOf(this.a));
    }

    @Override // ab.yu.ab.Hx.f
    public long j() {
        return this.l;
    }

    @Override // ab.yu.ab.Hx.f
    public String k() {
        return this.m;
    }

    @Override // ab.yu.ab.Hx.f
    public String l() {
        return this.p;
    }

    @Override // ab.yu.ab.Hx.f
    public int m() {
        return this.d;
    }

    @Override // ab.yu.ab.Hx.f
    public String n() {
        return this.q;
    }

    @Override // ab.yu.ab.Hx.f
    public int o() {
        return this.a;
    }

    @Override // ab.yu.ab.Hx.f
    public byte[] p() {
        return FileDigits.toByteArray(this.n);
    }

    @Override // ab.yu.ab.Hx.f
    public boolean q() {
        boolean z = this.i - this.h == 1;
        if (!z) {
            return z;
        }
        File file = new File(this.m);
        return file.exists() && file.length() == ((long) this.c);
    }

    @Override // ab.yu.ab.Hx.f
    public byte[] r() {
        return FileDigits.toByteArray(this.o);
    }

    @Override // ab.yu.ab.Hx.f
    public void b(byte[] bArr) {
        if (bArr.length > 0) {
            this.o = FileDigits.toHexString(bArr);
        }
    }

    @Override // ab.yu.ab.Hx.f
    public int a() {
        return this.i;
    }

    @Override // ab.yu.ab.Hx.f
    public void a(int i, int i2) {
        synchronized (this) {
            this.i += i;
            this.k += i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(JSONObject jSONObject) {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0L;
        this.l = 0L;
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        synchronized (this) {
            try {
                this.a = jSONObject.optInt("i");
                this.j = jSONObject.optInt("f");
                this.h = jSONObject.optInt("t");
                this.i = jSONObject.optInt("rp");
                this.k = jSONObject.optInt("wp");
                this.l = jSONObject.optLong("w");
                this.c = jSONObject.optInt("l");
                this.d = jSONObject.optInt("bl");
                this.g = jSONObject.optInt("obl");
                this.m = jSONObject.optString("sf");
                this.p = jSONObject.optString("sn");
                this.q = jSONObject.optString("sv");
                this.n = jSONObject.optString("iv");
                this.o = jSONObject.optString("pd");
                this.f = jSONObject.optInt("e") == 1;
                if (!new File(this.m).exists()) {
                    this.e = true;
                    this.i = this.j;
                    this.k = this.l;
                    ab.yu.ab.yu.b.e("block[%d] file isn't exist, reset", Integer.valueOf(this.a));
                }
                this.b = this.i - this.j;
            } catch (Exception e) {
                ab.yu.ab.yu.b.e(e.toString());
            }
        }
    }

    @Override // ab.yu.ab.Hx.f
    public void a(byte[] bArr) {
        this.n = FileDigits.toHexString(bArr);
    }
}
