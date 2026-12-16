package ab.yu.ab.Vb;

import com.baidu.otapackage.model.DigestFD;
import com.baidu.otapackage.model.OFHeader;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class j implements ab.yu.ab.Hx.g {
    private final ab.yu.ab.ZP.b a;
    private final ab.yu.ab.Hx.a b;
    private ab.yu.ab.Hx.e d;
    private ab.yu.ab.Hx.h e;
    private String c = "";
    private int f = 1;
    private final Queue<ab.yu.ab.Hx.f> g = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ab.yu.ab.ZP.b bVar) {
        this.a = bVar;
        this.b = new b(bVar.i());
    }

    @Override // ab.yu.ab.Hx.g
    public int a() {
        return this.a.d();
    }

    @Override // ab.yu.ab.Hx.g
    public int b() {
        return this.a.f();
    }

    @Override // ab.yu.ab.Hx.g
    public int c() {
        return this.a.b();
    }

    @Override // ab.yu.ab.Hx.g
    public int d() {
        return this.a.a();
    }

    @Override // ab.yu.ab.Hx.g
    public int e() {
        return Math.min(this.f, 6);
    }

    @Override // ab.yu.ab.Hx.g
    public int f() {
        return this.a.h();
    }

    @Override // ab.yu.ab.Hx.g
    public String g() {
        return this.a.i();
    }

    @Override // ab.yu.ab.Hx.g
    public String h() {
        return this.a.getUrl();
    }

    @Override // ab.yu.ab.Hx.g
    public String i() {
        return this.c;
    }

    @Override // ab.yu.ab.Hx.g
    public int j() {
        return this.a.j();
    }

    @Override // ab.yu.ab.Hx.g
    public String k() {
        return this.a.getVersion();
    }

    @Override // ab.yu.ab.Hx.g
    public ab.yu.ab.Hx.f l() {
        ab.yu.ab.Hx.f poll;
        synchronized (this) {
            poll = this.g.poll();
        }
        return poll;
    }

    @Override // ab.yu.ab.Hx.g
    public int m() {
        int i;
        synchronized (this) {
            Iterator<ab.yu.ab.Hx.f> it = this.g.iterator();
            i = 0;
            while (it.hasNext()) {
                i += it.next().d();
            }
        }
        return i;
    }

    @Override // ab.yu.ab.Hx.g
    public ab.yu.ab.ZP.c n() {
        return this.a.e();
    }

    @Override // ab.yu.ab.Hx.g
    public long o() {
        ab.yu.ab.Hx.e eVar = this.d;
        if (eVar == null) {
            return 0L;
        }
        return eVar.a();
    }

    @Override // ab.yu.ab.Hx.g
    public ab.yu.ab.Hx.h p() {
        return this.e;
    }

    @Override // ab.yu.ab.Hx.g
    public int q() {
        int size;
        synchronized (this) {
            size = this.g.size();
        }
        return size;
    }

    @Override // ab.yu.ab.Hx.g
    public void a(int i) {
        this.a.d(i);
    }

    @Override // ab.yu.ab.Hx.g
    public void b(ab.yu.ab.Hx.f fVar) {
        synchronized (this) {
            this.g.offer(fVar);
        }
    }

    @Override // ab.yu.ab.Hx.g
    public void a(String str) {
        this.c = str;
        this.b.a(str);
    }

    @Override // ab.yu.ab.Hx.g
    public void a(ab.yu.ab.Hx.f fVar) {
        synchronized (this) {
            if (this.b != null) {
                this.b.a(fVar, this.g);
            }
        }
    }

    @Override // ab.yu.ab.Hx.g
    public boolean a(Boolean[] boolArr) {
        synchronized (this) {
            this.g.clear();
            JSONObject a = this.b.a(f());
            if (a == null) {
                return false;
            }
            JSONArray optJSONArray = a.optJSONArray("ls");
            if (optJSONArray == null || optJSONArray.length() == 0) {
                return false;
            }
            this.c = a.optString("fs");
            boolean z = true;
            boolean z2 = false;
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    i iVar = new i(optJSONObject);
                    z2 |= iVar.f();
                    z &= iVar.q();
                    this.g.offer(iVar);
                }
            }
            this.f = this.g.size();
            boolArr[0] = Boolean.valueOf(z);
            boolArr[1] = Boolean.valueOf(z2);
            return true;
        }
    }

    @Override // ab.yu.ab.Hx.g
    public void a(File file, int i) {
        this.g.clear();
        if (i <= 0) {
            this.g.offer(new i(0, file, 0, 0, 0, 0, false, null));
            return;
        }
        int i2 = i / 20971520;
        if (i2 < 1) {
            this.f = 1;
        } else if (i2 <= 10) {
            this.f = i2;
        } else {
            this.f = 10;
        }
        int i3 = this.f;
        int i4 = i / i3;
        ab.yu.ab.yu.b.b("init:block_size=%d,block_len=%d,total_len=%d,thread=%d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i), Integer.valueOf(e()));
        int i5 = 0;
        while (true) {
            int i6 = this.f;
            if (i5 < i6) {
                int i7 = i4 * i5;
                int i8 = i5 + 1;
                int i9 = (i8 * i4) - 1;
                if (i5 == i6 - 1) {
                    i9 = i - 1;
                }
                int i10 = (i9 - i7) + 1;
                this.g.offer(new i(i5, file, i, i7, i10, i10, false, null));
                i5 = i8;
            } else {
                return;
            }
        }
    }

    @Override // ab.yu.ab.Hx.g
    public void a(int i, File file, int i2, OFHeader oFHeader, DigestFD digestFD) {
        if (i == 0) {
            this.g.clear();
        }
        this.g.offer(new i(i, file, oFHeader.getTotalSize(), i2, oFHeader.getCompressedSize(), oFHeader.getFileSize(), oFHeader.isEncrypted(), digestFD));
        this.f = this.g.size();
    }

    @Override // ab.yu.ab.Hx.g
    public void a(ab.yu.ab.Hx.h hVar) {
        this.e = hVar;
    }

    @Override // ab.yu.ab.Hx.g
    public void a(ab.yu.ab.Hx.e eVar) {
        this.d = eVar;
    }
}
