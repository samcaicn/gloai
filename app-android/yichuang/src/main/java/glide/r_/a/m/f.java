package glide.r_.a.m;

import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.Socket;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: LiveService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public boolean b;
    public Socket c;
    public PrintWriter d;
    public glide.r_.a.f.f e;
    public String a = "";

    /* renamed from: f, reason: collision with root package name */
    public int f373f = 0;

    /* compiled from: LiveService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ Socket a;

        public a(Socket socket) {
            this.a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.this.m(1);
            glide.w_.a.m.a.c("acceptConnectTcp");
            glide.this.h(this.a);
            glide.this.j();
        }
    }

    public f() {
        g();
    }

    public void a(Socket socket, ThreadPoolExecutor threadPoolExecutor) {
        threadPoolExecutor.execute(new a(socket));
    }

    public final void d(String str) {
        boolean equalsIgnoreCase = "0_666".equalsIgnoreCase(str);
        this.b = equalsIgnoreCase;
        if (!equalsIgnoreCase) {
            glide.w_.a.m.a.c(this.a + " 验证签名不通过，准备断开连接");
            e();
            return;
        }
        String str2 = str + "_Server";
        glide.w_.a.m.a.c(this.a + " 验证签名通过，准备回复客户端:" + str2);
        l(str2);
    }

    public void e() {
        Socket socket = this.c;
        if (socket == null || socket.isClosed()) {
            return;
        }
        try {
            glide.w_.a.m.a.c(this.a + " 主动断开跟客户端连接");
            this.c.shutdownOutput();
            this.c.shutdownInput();
            this.c.close();
            this.c = null;
            this.e.a();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int f() {
        return this.f373f;
    }

    public final void g() {
        this.b = false;
        new ScheduledThreadPoolExecutor(1);
    }

    public final void h(Socket socket) {
        try {
            this.c = socket;
            this.d = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(this.c.getOutputStream())), true);
            glide.w_.a.m.a.c(this.a + " 同意跟客户端连接");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b0, code lost:
    
        if (r0.equals("Z00") == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 1472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.m.f.i(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r0 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            r6 = this;
            java.net.Socket r0 = r6.c
            if (r0 == 0) goto Lbd
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto Lbd
            java.net.Socket r0 = r6.c
            boolean r0 = r0.isClosed()
            if (r0 == 0) goto L14
            goto Lbd
        L14:
            glide.r_.a.f.f r0 = r6.e
            r0.c()
            r0 = 0
            r1 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L81
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L81
            java.net.Socket r4 = r6.c     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L81
            java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L81
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L81
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L7c java.io.IOException -> L81
        L2b:
            java.net.Socket r0 = r6.c     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            if (r0 == 0) goto L6d
            boolean r0 = r0.isConnected()     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            if (r0 == 0) goto L6d
            java.net.Socket r0 = r6.c     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            boolean r0 = r0.isClosed()     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            if (r0 != 0) goto L6d
            java.lang.String r0 = r2.readLine()     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            java.lang.String r3 = "1_666"
            boolean r3 = android.text.TextUtils.equals(r3, r0)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            if (r3 != 0) goto L62
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            r3.<init>()     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            java.lang.String r4 = r6.a     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            r3.append(r4)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            java.lang.String r4 = " 收到客户端数据： "
            r3.append(r4)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            r3.append(r0)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            java.lang.String r3 = r3.toString()     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            glide.w_.a.m.a.c(r3)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
        L62:
            if (r0 != 0) goto L65
            goto L6d
        L65:
            r3 = 3
            r6.m(r3)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            r6.i(r0)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> La2
            goto L2b
        L6d:
            r2.close()     // Catch: java.io.IOException -> L71
            goto L75
        L71:
            r0 = move-exception
            r0.printStackTrace()
        L75:
            java.io.PrintWriter r0 = r6.d
            if (r0 == 0) goto L99
            goto L96
        L7a:
            r0 = move-exception
            goto L85
        L7c:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
            goto La3
        L81:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
        L85:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L92
            r2.close()     // Catch: java.io.IOException -> L8e
            goto L92
        L8e:
            r0 = move-exception
            r0.printStackTrace()
        L92:
            java.io.PrintWriter r0 = r6.d
            if (r0 == 0) goto L99
        L96:
            r0.close()
        L99:
            r6.m(r1)
            glide.r_.a.f.f r0 = r6.e
            r0.a()
            return
        La2:
            r0 = move-exception
        La3:
            if (r2 == 0) goto Lad
            r2.close()     // Catch: java.io.IOException -> La9
            goto Lad
        La9:
            r2 = move-exception
            r2.printStackTrace()
        Lad:
            java.io.PrintWriter r2 = r6.d
            if (r2 == 0) goto Lb4
            r2.close()
        Lb4:
            r6.m(r1)
            glide.r_.a.f.f r1 = r6.e
            r1.a()
            throw r0
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.m.f.j():void");
    }

    public final void k(String str) {
        if (!this.b) {
            e();
            return;
        }
        l(str + "_Server");
    }

    public synchronized void l(String str) {
        Socket socket;
        if (this.d != null && (socket = this.c) != null && socket.isConnected() && !this.c.isClosed()) {
            if (!TextUtils.equals("1_666_Server", str)) {
                glide.w_.a.m.a.c(this.a + " 发送数据： " + str);
            }
            this.d.println(str);
        }
    }

    public void m(int i) {
        this.f373f = i;
    }

    public void n(glide.r_.a.f.f fVar) {
        this.e = fVar;
    }
}
