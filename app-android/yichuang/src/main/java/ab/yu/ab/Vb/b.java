package ab.yu.ab.Vb;

import android.text.TextUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class b implements ab.yu.ab.Hx.a {
    private final File a;
    private JSONObject b = new JSONObject();

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str) {
        File file = new File(str);
        this.a = new File(file.getParentFile(), "." + file.getName());
    }

    private void b(String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.a, "rws");
            randomAccessFile.setLength(0L);
            randomAccessFile.write(str.getBytes("UTF-8"));
            randomAccessFile.close();
        } catch (Exception e) {
            ab.yu.ab.yu.b.e(e.toString());
        }
    }

    @Override // ab.yu.ab.Hx.a
    public void a(String str) {
        try {
            this.b.put("fs", str);
        } catch (JSONException e) {
            ab.yu.ab.yu.b.d(e.toString());
        }
    }

    @Override // ab.yu.ab.Hx.a
    public void a(ab.yu.ab.Hx.f fVar, Queue<ab.yu.ab.Hx.f> queue) {
        synchronized (this) {
            try {
                if (fVar == null) {
                    Iterator<ab.yu.ab.Hx.f> it = queue.iterator();
                    while (it.hasNext()) {
                        it.next().a(this.b);
                    }
                } else {
                    fVar.a(this.b);
                }
                b(this.b.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ab.yu.ab.Hx.a
    public JSONObject a(int i) {
        synchronized (this) {
            try {
                this.b.put("l", i);
            } catch (JSONException e) {
                ab.yu.ab.yu.b.d(e.toString());
            }
            if (!this.a.exists()) {
                return null;
            }
            JSONObject a = a(this.a);
            if (a == null) {
                return null;
            }
            if (a.optInt("l") != i) {
                a();
                a(a.optJSONArray("ls"));
                return null;
            }
            this.b = a;
            return this.b;
        }
    }

    private void a() {
        if (this.a.exists()) {
            ab.yu.ab.yu.b.a("del log=%s,del=%b", this.a.getName(), Boolean.valueOf(this.a.delete()));
        }
    }

    private void a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("sf");
                if (!TextUtils.isEmpty(optString)) {
                    File file = new File(optString);
                    if (file.exists()) {
                        ab.yu.ab.yu.b.a("del oldFile=%s,del=%b", file.getName(), Boolean.valueOf(file.delete()));
                    }
                }
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0072: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:41:0x0072 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject a(java.io.File r7) {
        /*
            r6 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 0
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
        Lf:
            int r7 = r3.read(r2)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            r4 = 0
            if (r7 <= 0) goto L1a
            r0.write(r2, r4, r7)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            goto Lf
        L1a:
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            java.lang.String r2 = "load cache:%s"
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            r5[r4] = r7     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            ab.yu.ab.yu.b.a(r2, r5)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            r2.<init>(r7)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L71
            r3.close()     // Catch: java.io.IOException -> L31
            goto L39
        L31:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            ab.yu.ab.yu.b.d(r7)
        L39:
            r0.close()     // Catch: java.io.IOException -> L3d
            goto L45
        L3d:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            ab.yu.ab.yu.b.d(r7)
        L45:
            return r2
        L46:
            r7 = move-exception
            goto L4c
        L48:
            r7 = move-exception
            goto L73
        L4a:
            r7 = move-exception
            r3 = r1
        L4c:
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L71
            ab.yu.ab.yu.b.d(r7)     // Catch: java.lang.Throwable -> L71
            r6.a()     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L64
            r3.close()     // Catch: java.io.IOException -> L5c
            goto L64
        L5c:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            ab.yu.ab.yu.b.d(r7)
        L64:
            r0.close()     // Catch: java.io.IOException -> L68
            goto L70
        L68:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            ab.yu.ab.yu.b.d(r7)
        L70:
            return r1
        L71:
            r7 = move-exception
            r1 = r3
        L73:
            if (r1 == 0) goto L81
            r1.close()     // Catch: java.io.IOException -> L79
            goto L81
        L79:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            ab.yu.ab.yu.b.d(r1)
        L81:
            r0.close()     // Catch: java.io.IOException -> L85
            goto L8d
        L85:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            ab.yu.ab.yu.b.d(r0)
        L8d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.ab.Vb.b.a(java.io.File):org.json.JSONObject");
    }
}
