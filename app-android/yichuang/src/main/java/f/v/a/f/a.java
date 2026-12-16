package f.v.a.f;

import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HttpRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static String a = "paysdk_HttpRequest";

    /* compiled from: HttpRequest.java */
    /* renamed from: f.v.a.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class RunnableC0230a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ f.v.a.f.c.a b;

        public RunnableC0230a(String str, f.v.a.f.c.a aVar) {
            this.a = str;
            this.b = aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r7 = this;
                r0 = 0
                boolean r1 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                if (r1 != 0) goto L6f
                java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                java.lang.String r2 = r7.a     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                java.net.URLConnection r1 = r1.openConnection()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                r0 = 10000(0x2710, float:1.4013E-41)
                r1.setReadTimeout(r0)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r0 = 15000(0x3a98, float:2.102E-41)
                r1.setConnectTimeout(r0)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.String r0 = "GET"
                r1.setRequestMethod(r0)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r0 = 1
                r1.setDoInput(r0)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r1.connect()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                if (r0 != 0) goto L67
                java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.io.InputStream r3 = r1.getInputStream()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.String r4 = "UTF-8"
                r2.<init>(r3, r4)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r0.<init>(r2)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.String r2 = r0.readLine()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.String r3 = f.v.a.f.a.a()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r4.<init>()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.String r5 = "get 返回:: "
                r4.append(r5)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r4.append(r2)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                android.util.Log.d(r3, r4)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                f.v.a.f.c.a r3 = r7.b     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r3.onSuccess(r2)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r0.close()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                if (r1 == 0) goto L8f
                goto L8c
            L67:
                java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                r0.<init>()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
                throw r0     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> L90
            L6d:
                r0 = move-exception
                goto L7e
            L6f:
                java.lang.InterruptedException r1 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                r1.<init>()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
                throw r1     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L7a
            L75:
                r1 = move-exception
                r6 = r1
                r1 = r0
                r0 = r6
                goto L91
            L7a:
                r1 = move-exception
                r6 = r1
                r1 = r0
                r0 = r6
            L7e:
                f.v.a.f.c.a r2 = r7.b     // Catch: java.lang.Throwable -> L90
                java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L90
                r2.a(r3)     // Catch: java.lang.Throwable -> L90
                r0.printStackTrace()     // Catch: java.lang.Throwable -> L90
                if (r1 == 0) goto L8f
            L8c:
                r1.disconnect()
            L8f:
                return
            L90:
                r0 = move-exception
            L91:
                if (r1 == 0) goto L96
                r1.disconnect()
            L96:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: f.v.a.f.a.RunnableC0230a.run():void");
        }
    }

    /* compiled from: HttpRequest.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ HashMap b;
        public final /* synthetic */ f.v.a.f.c.a c;

        public b(String str, HashMap hashMap, f.v.a.f.c.a aVar) {
            this.a = str;
            this.b = hashMap;
            this.c = aVar;
        }

        /* JADX WARN: Not initialized variable reg: 2, insn: 0x00ba: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:30:0x00ba */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r9 = this;
                java.lang.String r0 = ""
                r1 = 0
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> La5 java.lang.Exception -> La7
                java.lang.String r3 = r9.a     // Catch: java.lang.Throwable -> La5 java.lang.Exception -> La7
                r2.<init>(r3)     // Catch: java.lang.Throwable -> La5 java.lang.Exception -> La7
                java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> La5 java.lang.Exception -> La7
                java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> La5 java.lang.Exception -> La7
                java.lang.String r1 = "POST"
                r2.setRequestMethod(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r1 = 10000(0x2710, float:1.4013E-41)
                r2.setConnectTimeout(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.util.HashMap r1 = r9.b     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r1 = f.v.a.f.a.b(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r3 = "Content-Length"
                int r4 = r1.length()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r2.setRequestProperty(r3, r4)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r3 = "Cache-Control"
                java.lang.String r4 = "max-age=0"
                r2.setRequestProperty(r3, r4)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r3 = "Origin"
                java.lang.String r4 = "http://paysdk.paiming666.com"
                r2.setRequestProperty(r3, r4)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r3 = 1
                r2.setDoOutput(r3)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.io.OutputStream r4 = r2.getOutputStream()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                byte[] r1 = r1.getBytes()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r4.write(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                int r1 = r2.getResponseCode()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r4 = 200(0xc8, float:2.8E-43)
                if (r1 != r4) goto La0
                java.io.InputStream r1 = r2.getInputStream()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r4 = "line.separator"
                java.lang.String r4 = java.lang.System.getProperty(r4)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r6.<init>(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r5.<init>(r6)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r1.<init>()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r6 = 0
            L6c:
                java.lang.String r7 = r5.readLine()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                if (r7 == 0) goto L7f
                if (r6 == 0) goto L76
                r6 = r4
                goto L77
            L76:
                r6 = r0
            L77:
                r1.append(r6)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r1.append(r7)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r6 = 1
                goto L6c
            L7f:
                java.lang.String r3 = f.v.a.f.a.a()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r4.<init>()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r5 = "post ：："
                r4.append(r5)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r4.append(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                f.v.a.h.b.a(r3, r4)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                f.v.a.f.c.a r3 = r9.c     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
                r3.onSuccess(r1)     // Catch: java.lang.Exception -> La3 java.lang.Throwable -> Lb9
            La0:
                if (r2 == 0) goto Lb8
                goto Lb5
            La3:
                r1 = move-exception
                goto Lab
            La5:
                r0 = move-exception
                goto Lbb
            La7:
                r2 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
            Lab:
                f.v.a.f.c.a r3 = r9.c     // Catch: java.lang.Throwable -> Lb9
                r3.onSuccess(r0)     // Catch: java.lang.Throwable -> Lb9
                r1.printStackTrace()     // Catch: java.lang.Throwable -> Lb9
                if (r2 == 0) goto Lb8
            Lb5:
                r2.disconnect()
            Lb8:
                return
            Lb9:
                r0 = move-exception
                r1 = r2
            Lbb:
                if (r1 == 0) goto Lc0
                r1.disconnect()
            Lc0:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: f.v.a.f.a.b.run():void");
        }
    }

    public static void c(String str, f.v.a.f.c.a aVar) {
        new Thread(new RunnableC0230a(str, aVar)).start();
    }

    public static String d(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        if (map == null) {
            return "";
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            stringBuffer.append(entry.getKey() + "=" + URLEncoder.encode(entry.getValue()) + "&");
        }
        return stringBuffer.toString().substring(0, r4.length() - 1);
    }

    public static void e(String str, HashMap<String, String> hashMap, f.v.a.f.c.a aVar) {
        new Thread(new b(str, hashMap, aVar)).start();
    }
}
