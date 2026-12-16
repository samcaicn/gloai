package com.mob.commons.cc;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class x {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        public ArrayList<Object> a;
        public DataInputStream b;
        public int c;

        public void a() {
            this.b.readShort();
        }

        public <T> T b() {
            return (T) this.a.get(this.b.readShort());
        }

        public int c() {
            return this.c;
        }

        private a(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i) {
            this.a = arrayList;
            this.b = dataInputStream;
            this.c = i;
        }

        public void a(y yVar) {
            yVar.b = (String) this.a.get(this.b.readShort());
            yVar.c = this.b.readShort();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b extends a {
        @Override // com.mob.commons.cc.x.a
        public void a() {
            this.b.readInt();
        }

        @Override // com.mob.commons.cc.x.a
        public <T> T b() {
            return (T) this.a.get(this.b.readInt());
        }

        private b(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i) {
            super(arrayList, dataInputStream, i);
        }

        @Override // com.mob.commons.cc.x.a
        public void a(y yVar) {
            yVar.b = (String) this.a.get(this.b.readInt());
            yVar.c = this.b.readInt();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c {
        private d a;

        public c a(Object obj) {
            this.a.a(obj);
            return this;
        }

        private c(Object obj) {
            this.a = new d(obj);
        }

        public d a(String str, Object obj) {
            return this.a.a(str, obj);
        }

        public d a(String str, Class<?> cls) {
            return this.a.a(str, cls);
        }

        public void a() {
            this.a.a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class d {
        private ArrayList<Object> a;
        private ArrayList<Object> b;
        private HashMap<String, Object> c;
        private HashMap<String, Object> d;
        private String e;

        /* renamed from: f, reason: collision with root package name */
        private HashMap<Class<?>, Class<? extends t<?>>> f258f;

        private d(Object obj) {
            ArrayList<Object> arrayList = new ArrayList<>();
            this.a = arrayList;
            arrayList.add(obj);
            this.b = new ArrayList<>();
            this.c = new HashMap<>();
            this.d = new HashMap<>();
            this.f258f = new HashMap<>();
            this.c.put("t_map", this.d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Object obj) {
            this.a.add(obj);
        }

        public d a(String str, Object obj) {
            this.c.put(str, obj);
            return this;
        }

        public d a(String str, Class<?> cls) {
            w.a.put(str, cls);
            return this;
        }

        public d a(String str) {
            this.e = str;
            return this;
        }

        public <T> d a(Class<T> cls, Class<? extends t<T>> cls2) {
            this.f258f.put(cls, cls2);
            return this;
        }

        public void a() {
            byte[] bArr;
            InputStream byteArrayInputStream;
            ArrayList<y> arrayList = new ArrayList<>();
            String str = this.e;
            if (str != null) {
                bArr = str.getBytes("UTF-8");
                System.arraycopy(bArr, 0, new byte[16], 0, Math.min(bArr.length, 16));
            } else {
                bArr = null;
            }
            try {
                u uVar = new u();
                Iterator<Object> it = this.a.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof String) {
                        byteArrayInputStream = new FileInputStream((String) next);
                    } else if (next instanceof byte[]) {
                        byteArrayInputStream = new ByteArrayInputStream((byte[]) next);
                    } else {
                        throw new ClassCastException("program is not string or byte array");
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    a(byteArrayInputStream, arrayList, uVar);
                    this.d.put("l_t", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                for (Map.Entry<Class<?>, Class<? extends t<?>>> entry : this.f258f.entrySet()) {
                    uVar.a(entry.getKey(), entry.getValue());
                }
                new w(arrayList, this.b).a(this.c, uVar);
            } catch (Throwable th) {
                th = th;
                if (bArr != null) {
                    String cls = th.getMessage() == null ? th.getClass().toString() : th.getMessage();
                    if (th instanceof v) {
                        th = th.getCause();
                    }
                    throw new v(a(bArr, cls + " " + a(th)), th);
                }
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:15:0x0032, B:17:0x0036, B:24:0x0042), top: B:14:0x0032 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0042 A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:15:0x0032, B:17:0x0036, B:24:0x0042), top: B:14:0x0032 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.String a(java.lang.Throwable r5) {
            /*
                r4 = this;
                java.lang.String r0 = ""
                if (r5 != 0) goto L5
                return r0
            L5:
                r1 = 0
                r2 = r5
            L7:
                if (r2 == 0) goto L13
                boolean r3 = r2 instanceof java.net.UnknownHostException     // Catch: java.lang.Throwable -> L31
                if (r3 == 0) goto Le
                return r0
            Le:
                java.lang.Throwable r2 = r2.getCause()     // Catch: java.lang.Throwable -> L31
                goto L7
            L13:
                java.io.StringWriter r0 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L31
                r0.<init>()     // Catch: java.lang.Throwable -> L31
                java.io.PrintWriter r1 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L2e
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L2e
                r5.printStackTrace(r1)     // Catch: java.lang.Throwable -> L2e
                r1.flush()     // Catch: java.lang.Throwable -> L2e
                r1.close()     // Catch: java.lang.Throwable -> L2e
                java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L2e
                r0.close()     // Catch: java.lang.Throwable -> L2d
            L2d:
                return r5
            L2e:
                r5 = move-exception
                r1 = r0
                goto L32
            L31:
                r5 = move-exception
            L32:
                boolean r0 = r5 instanceof java.lang.OutOfMemoryError     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L42
                java.lang.String r5 = "023(glMhk'gn<kfe2gjhefl^fehWgn7k+flfk_gTglkhfmfmfh"
                java.lang.String r5 = com.mob.commons.l.a(r5)     // Catch: java.lang.Throwable -> L4c
                if (r1 == 0) goto L41
                r1.close()     // Catch: java.lang.Throwable -> L41
            L41:
                return r5
            L42:
                java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L4c
                if (r1 == 0) goto L4b
                r1.close()     // Catch: java.lang.Throwable -> L4b
            L4b:
                return r5
            L4c:
                r5 = move-exception
                if (r1 == 0) goto L52
                r1.close()     // Catch: java.lang.Throwable -> L52
            L52:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.x.d.a(java.lang.Throwable):java.lang.String");
        }

        private String a(byte[] bArr, String str) {
            Cipher cipher;
            if (bArr == null) {
                return str;
            }
            try {
                byte[] bytes = str.getBytes("UTF-8");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, com.mob.commons.l.a("003+hfikgn"));
                StringBuilder sb = new StringBuilder();
                sb.append(com.mob.commons.l.a("003Uhfikgn"));
                sb.append(com.mob.commons.l.a("003n@ikgf"));
                sb.append(com.mob.commons.l.a("008EhlVnHinkegfgnkmin"));
                sb.append(com.mob.commons.l.a("006f)fefefk0g6gl"));
                Provider provider = Security.getProvider(com.mob.commons.l.a("002+hlgf"));
                if (provider != null) {
                    cipher = Cipher.getInstance(sb.toString(), provider);
                } else {
                    cipher = Cipher.getInstance(sb.toString(), com.mob.commons.l.a("002Qhlgf"));
                }
                cipher.init(1, secretKeySpec);
                byte[] bArr2 = new byte[cipher.getOutputSize(bytes.length)];
                cipher.doFinal(bArr2, cipher.update(bytes, 0, bytes.length, bArr2, 0));
                return new BigInteger(1, bArr2).toString(16);
            } catch (Throwable unused) {
                return "";
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:6|(2:7|8)|(21:(24:12|13|14|15|26|27|(1:29)|30|31|(1:33)|34|35|(1:37)|38|39|(1:41)|42|43|(1:45)|46|47|(9:49|50|51|53|54|55|(3:57|58|59)|68|69)(3:132|(1:134)|135)|70|(4:72|(1:74)(1:124)|75|(4:(3:78|(2:80|81)(1:83)|82)|84|85|(8:87|88|89|(7:98|99|101|102|103|104|105)|91|92|93|94)(2:120|121))(2:122|123))(2:125|126))|26|27|(0)|30|31|(0)|34|35|(0)|38|39|(0)|42|43|(0)|46|47|(0)(0)|70|(0)(0))|141|142|143|144|13|14|15) */
        /* JADX WARN: Code restructure failed: missing block: B:139:0x01e2, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x01e3, code lost:
        
            r7 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x01e5, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x01ec, code lost:
        
            r2.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x01f0, code lost:
        
            r7.close();
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01d7 A[Catch: all -> 0x01df, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:132:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x01ec A[Catch: all -> 0x01f3, TRY_ENTER, TryCatch #7 {all -> 0x01f3, blocks: (B:20:0x01ec, B:24:0x01f0), top: B:18:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x01f0 A[Catch: all -> 0x01f3, TRY_LEAVE, TryCatch #7 {all -> 0x01f3, blocks: (B:20:0x01ec, B:24:0x01f0), top: B:18:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0043 A[Catch: all -> 0x01df, LOOP:0: B:28:0x0041->B:29:0x0043, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0058 A[Catch: all -> 0x01df, LOOP:1: B:32:0x0056->B:33:0x0058, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x006d A[Catch: all -> 0x01df, LOOP:2: B:36:0x006b->B:37:0x006d, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0082 A[Catch: all -> 0x01df, LOOP:3: B:40:0x0080->B:41:0x0082, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0097 A[Catch: all -> 0x01df, LOOP:4: B:44:0x0095->B:45:0x0097, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00ab A[Catch: all -> 0x01df, TRY_LEAVE, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0103 A[Catch: all -> 0x01df, TryCatch #12 {all -> 0x01df, blocks: (B:27:0x0033, B:29:0x0043, B:31:0x0051, B:33:0x0058, B:35:0x0066, B:37:0x006d, B:39:0x007b, B:41:0x0082, B:43:0x0090, B:45:0x0097, B:47:0x00a5, B:49:0x00ab, B:69:0x00da, B:70:0x00fb, B:72:0x0103, B:74:0x011a, B:75:0x012d, B:78:0x013f, B:80:0x014c, B:82:0x014f, B:85:0x015a, B:87:0x0162, B:120:0x01c7, B:121:0x01ce, B:122:0x01cf, B:123:0x01d6, B:124:0x0124, B:125:0x01d7, B:126:0x01de, B:65:0x00e6, B:66:0x00ed, B:67:0x00ea, B:134:0x00f1), top: B:26:0x0033 }] */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.mob.commons.cc.x$1] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(java.io.InputStream r16, java.util.ArrayList<com.mob.commons.cc.y> r17, com.mob.commons.cc.u r18) {
            /*
                Method dump skipped, instructions count: 500
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.x.d.a(java.io.InputStream, java.util.ArrayList, com.mob.commons.cc.u):void");
        }
    }

    private x() {
    }

    public static int a() {
        return 70;
    }

    public static c a(String... strArr) {
        return a((Object[]) strArr);
    }

    public static c a(byte[]... bArr) {
        return a((Object[]) bArr);
    }

    private static c a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        c cVar = new c(objArr[0]);
        for (int i = 1; i < objArr.length; i++) {
            cVar.a(objArr[i]);
        }
        return cVar;
    }
}
