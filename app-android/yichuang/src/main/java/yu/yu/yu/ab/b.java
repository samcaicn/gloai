package yu.yu.yu.ab;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b extends yu.yu.yu.yu.b {
    public final List<String> d;
    public final Queue<String> e;
    public final Queue<String> f;
    public int g;
    public boolean h;

    public b(yu.yu.yu.Vb.b bVar, File file, String str) {
        super(bVar, file, str);
        this.d = new ArrayList();
        this.e = new LinkedBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = 0;
        this.h = false;
    }

    @Override // yu.yu.yu.yu.b
    public void a(boolean z) {
        int a = z ? a.a(30) : 0;
        int i = a * 1000;
        try {
            d.a("load cache-delay[%d]sec", Integer.valueOf(a));
            Thread.sleep(i);
            d.a(3, "load cache-begin");
            synchronized (this) {
                super.a(z);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String b() {
        String poll;
        if (this.e.size() > 1) {
            try {
                JSONArray jSONArray = new JSONArray(this.e.poll());
                int length = jSONArray.length();
                while (true) {
                    if (jSONArray.length() >= 40 || (poll = this.e.poll()) == null) {
                        break;
                    }
                    JSONArray jSONArray2 = new JSONArray(poll);
                    for (int i = 0; i < jSONArray2.length(); i++) {
                        jSONArray.put(jSONArray2.getJSONObject(i));
                    }
                }
                d.a("merge form %d to %d", Integer.valueOf(length), Integer.valueOf(jSONArray.length()));
                return jSONArray.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String poll2 = this.e.poll();
        return TextUtils.isEmpty(poll2) ? this.f.poll() : poll2;
    }

    public final void c() {
        boolean z;
        if (this.d.size() == 1) {
            c(this.d.get(0));
        } else if (this.d.size() > 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (String str : this.d) {
                    try {
                        JSONArray jSONArray2 = new JSONArray(str);
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            jSONArray.put(jSONArray2.getJSONObject(i));
                        }
                        z = true;
                    } catch (Exception e) {
                        d.a(5, e.toString());
                        z = false;
                    }
                    if (!z) {
                        try {
                            jSONArray.put(new JSONObject(str));
                        } catch (Exception e2) {
                            d.a(5, e2.toString());
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    c(jSONArray.toString());
                }
            } catch (Exception e3) {
                d.a(5, e3.toString());
            }
        }
        this.d.clear();
        this.g = 0;
    }

    @Override // yu.yu.yu.yu.b
    public void a() {
        synchronized (this) {
            this.a.delete();
            c();
        }
    }

    public final void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            String b = a.b(str, yu.yu.yu.ZP.a.j);
            if (TextUtils.isEmpty(b)) {
                d.a(5, "report encrypt error");
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append("|");
            String sb2 = sb.toString();
            int length = sb2.length();
            long j = length;
            if (j >= 4194304) {
                d.e("large size data=%d", Integer.valueOf(length));
                return;
            }
            a(sb2, j + this.a.length() >= 4194304);
            boolean z = this.a.length() >= 102400;
            if (z && !this.h) {
                this.h = true;
                d.a(5, "reach specific size to report");
                super.a(false);
            } else if (z) {
                d.a(5, "reach specific size many times,ignore report");
            }
        }
    }

    public final void c(String str) {
        try {
            this.f.offer(str);
            if (this.f.size() >= 10239) {
                this.f.poll();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        yu.yu.yu.z.b bVar = (yu.yu.yu.z.b) this.b;
        if (bVar != null) {
            d.a(3, "submit_string");
            bVar.a("", true, (ab.yu.z.yu.a) null);
            return;
        }
        throw null;
    }
}
