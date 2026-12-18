package glide.r_.a.m;

import android.widget.Toast;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.six.common.app.CommonApp;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.a0;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.NoRouteToHostException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveControl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    public static Timer o = new Timer();
    public String b;
    public ThreadPoolExecutor c;
    public ScheduledExecutorService d;
    public ScheduledFuture e;

    /* renamed from: f, reason: collision with root package name */
    public Socket f372f;
    public PrintWriter g;
    public glide.r_.a.f.f i;
    public ExecutorService j;
    public String a = "";
    public int h = 0;
    public boolean k = false;
    public int l = 0;
    public boolean m = false;
    public List<TimerTask> n = new ArrayList();

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ThreadFactory {
        public a(e eVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "client_connection_thread_pool");
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RejectedExecutionHandler {
        public b() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            glide.w_.a.m.a.c(e.this.a + " 已启动连接，请免重复操作");
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements ThreadFactory {
        public c(e eVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "client_send_thread_pool");
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.o();
            e.this.q();
        }
    }

    /* compiled from: LiveControl.java */
    /* renamed from: glide.r_.a.m.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class RunnableC0194e implements Runnable {
        public final /* synthetic */ String a;

        public RunnableC0194e(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.g == null || e.this.f372f == null || !e.this.f372f.isConnected() || e.this.f372f.isClosed()) {
                glide.w_.a.m.a.c("连接异常");
                return;
            }
            glide.w_.a.m.a.c("--------------------------------------");
            glide.w_.a.m.a.c(e.this.a + " 发送数据： " + this.a);
            e.this.g.println(this.a);
            if (this.a.equals("1_666")) {
                e.this.y();
            }
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.g == null || e.this.f372f == null || !e.this.f372f.isConnected() || e.this.f372f.isClosed()) {
                glide.w_.a.m.a.c("连接异常");
                return;
            }
            glide.w_.a.m.a.c("--------------------------------------");
            glide.w_.a.m.a.c(e.this.a + " 发送数据： " + this.a);
            e.this.g.println(this.a);
            if (this.a.equals("1_666")) {
                e.this.y();
            }
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g(e eVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(glide.w_.a.b.c.i().j(), "其他控制器已连接", 0).show();
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public h(e eVar) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveUseVipBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            glide.w_.a.m.a.b("aatt", "是否是普通vip：" + baseObjectResponse.getData().getVipType2());
            baseObjectResponse.getData().getVipType2();
            boolean z = baseObjectResponse.getData().getVip() == 1;
            boolean z2 = baseObjectResponse.getData().getVipType2() == 1;
            boolean z3 = baseObjectResponse.getData().getVipType2() == 3;
            boolean z4 = baseObjectResponse.getData().getVipType2() == 5;
            boolean z5 = baseObjectResponse.getData().getVipType2() == 6;
            boolean z6 = baseObjectResponse.getData().getIsTimeOut() == 0;
            boolean z7 = baseObjectResponse.getData().getTiYanOut() == 0;
            glide.w_.a.b.b.a = z;
            glide.w_.a.b.b.b = z2;
            glide.w_.a.b.b.c = z4;
            glide.w_.a.b.b.d = z5;
            glide.w_.a.b.b.e = z3;
            glide.w_.a.b.b.f416f = z6;
            glide.w_.a.b.b.g = z7;
            glide.w_.a.b.b.h = baseObjectResponse.getData().getDaoruTimeOutTy();
            glide.w_.a.b.b.i = baseObjectResponse.getData().getDaoruTimeOutPt();
            glide.w_.a.m.a.b("aaat", "遥控端请求，是否超级会员：" + z + "，是否特供会员：" + z4 + "，是否特惠会员：" + z2 + "，是否特邀会员：" + z3 + "，是否在体验期：" + z6);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* compiled from: LiveControl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TimerTask {
        public i() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (e.this.m) {
                glide.w_.a.m.a.c("计时断开重连了");
                MyApp.q().s().z();
            } else {
                e.this.k = false;
                e.this.k();
            }
        }
    }

    public e(String str) {
        this.b = "";
        this.b = str;
        n();
    }

    public final void h() {
        o.cancel();
        i();
        glide.w_.a.m.a.c(this.a + " 取消消息超时倒计时");
    }

    public void i() {
        try {
            for (TimerTask timerTask : this.n) {
                if (timerTask != null) {
                    timerTask.cancel();
                }
            }
            this.n.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void j(String str) {
        if (!"0_666_Server".equalsIgnoreCase(str)) {
            glide.w_.a.m.a.c(this.a + " 验证签名不通过，准备断开连接");
            k();
            return;
        }
        this.m = true;
        h();
        glide.w_.a.m.a.c(this.a + " 验证签名通过，准备计划首次心跳");
        v();
        this.i.b();
        this.l = 3;
    }

    public void k() {
        Socket socket = this.f372f;
        if (socket == null || socket.isClosed()) {
            return;
        }
        try {
            glide.w_.a.m.a.c(this.a + " 主动断开跟服务端连接");
            this.f372f.close();
            this.f372f = null;
            glide.w_.a.m.a.c("disconnectTcp调用mSoketConnectListener.contrulClose()");
            this.i.d();
            this.l = 0;
            h();
            ScheduledExecutorService scheduledExecutorService = this.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
                this.d = null;
            }
            ExecutorService executorService = this.j;
            if (executorService != null) {
                executorService.shutdownNow();
                this.j = null;
            }
            ThreadPoolExecutor threadPoolExecutor = this.c;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdownNow();
                this.c = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int l() {
        return this.l;
    }

    public boolean m() {
        return this.k;
    }

    public final void n() {
        this.c = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a(this), new b());
        this.d = new ScheduledThreadPoolExecutor(1, new c(this));
        this.j = Executors.newCachedThreadPool();
        new ScheduledThreadPoolExecutor(1);
    }

    public void o() {
        try {
            glide.w_.a.m.a.c(this.a + " 请求跟" + this.b + "建立连接");
            Socket socket = new Socket();
            this.f372f = socket;
            socket.connect(new InetSocketAddress(this.b, 9666), 5000);
            if (this.f372f == null) {
                MyApp.q().s().H(false);
                MyApp.q().s().I(System.currentTimeMillis());
            } else {
                this.g = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(this.f372f.getOutputStream())), true);
                t();
                MyApp.q().s().H(false);
                MyApp.q().s().I(System.currentTimeMillis());
            }
        } catch (IOException e) {
            e.printStackTrace();
            MyApp.q().s().H(false);
            MyApp.q().s().I(System.currentTimeMillis());
            if (e instanceof SocketTimeoutException) {
                glide.w_.a.m.a.c("连接超时，正在重连");
                r();
                return;
            }
            if (e instanceof NoRouteToHostException) {
                glide.w_.a.m.a.c("该地址不存在，请检查");
                this.k = false;
                k();
            } else if (e instanceof ConnectException) {
                glide.w_.a.m.a.c("连接异常，请检查");
                glide.w_.a.m.a.c(e.getMessage());
                glide.w_.a.m.b.f("连接异常,请检查网络状态或ip地址是否正确！");
                this.k = false;
                k();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a9, code lost:
    
        if (r0.equals("Z00") == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 1958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.m.e.p(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.m.e.q():void");
    }

    public void r() {
        Socket socket = this.f372f;
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
            this.f372f = null;
            ScheduledFuture scheduledFuture = this.e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
        }
        if (!a0.a(CommonApp.e().getApplicationContext())) {
            glide.w_.a.m.b.f("连接失败！请在网络连接的情况下重试。");
            glide.w_.a.m.a.c("网络异常");
            this.k = false;
            return;
        }
        int i2 = this.h;
        if (i2 >= 3) {
            glide.w_.a.m.b.f("重连失败！请检测手机！");
            glide.w_.a.m.a.c("重连失败！请检测手机！");
            this.k = false;
            k();
            this.i.d();
            return;
        }
        if (!this.k) {
            ThreadPoolExecutor threadPoolExecutor = this.c;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            glide.w_.a.m.a.c("releaseSocket()调用mSoketConnectListener.contrulClose()");
            this.i.d();
            this.l = 0;
            return;
        }
        this.h = i2 + 1;
        this.i.e();
        if (this.j == null || this.c == null || this.d == null) {
            n();
        }
        o();
    }

    public void s() {
        this.c.execute(new d());
    }

    public final void t() {
        glide.w_.a.m.a.c(this.a + " 发出身份验证包");
        u("0_666", 0L);
        y();
    }

    public void u(String str, long j) {
        if (j > 0) {
            ScheduledExecutorService scheduledExecutorService = this.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.schedule(new RunnableC0194e(str), j, TimeUnit.MILLISECONDS);
                return;
            }
            return;
        }
        ExecutorService executorService = this.j;
        if (executorService != null) {
            executorService.submit(new f(str));
        }
    }

    public void v() {
        glide.w_.a.m.a.c(this.a + " 5000毫秒后发出心跳包");
        u("1_666", 5000L);
    }

    public void w(boolean z) {
        this.k = z;
    }

    public void x(glide.r_.a.f.f fVar) {
        this.i = fVar;
    }

    public final void y() {
        System.currentTimeMillis();
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
        o.cancel();
        i();
        glide.w_.a.m.a.c(this.a + " 开始消息超时倒计时:" + format);
        o = new Timer();
        i iVar = new i();
        o.schedule(iVar, 7000L);
        this.n.add(iVar);
    }
}
