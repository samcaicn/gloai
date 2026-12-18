package com.luxin.yichuang.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import glide.r_.a.d.l;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerService extends Service implements glide.r_.a.f.f {
    public Notification a;
    public ThreadPoolExecutor d;
    public ServerSocket e;

    /* renamed from: f, reason: collision with root package name */
    public glide.r_.a.m.f f95f;
    public Socket g;
    public Thread h;
    public glide.r_.a.m.e i;
    public i k;
    public boolean n;
    public int b = 0;
    public volatile int c = 0;
    public g j = new g();
    public boolean l = false;
    public long m = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ThreadFactory {
        public a(ControllerService controllerService) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "server_thread_pool");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RejectedExecutionHandler {
        public b(ControllerService controllerService) {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Log.e("TAG", "服务端超出最大连接数");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ControllerService.this.e = new ServerSocket(9666);
                ControllerService.this.c = 1;
                l lVar = new l();
                lVar.b(1);
                q.a.a.c.c().l(lVar);
                glide.w_.a.m.a.c("服务端匹配中");
                while (true) {
                    if (ControllerService.this.e != null) {
                        new h(ControllerService.this.e.accept()).start();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (e instanceof SocketException) {
                    glide.w_.a.m.a.c("服务端异常");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ControllerService.this.f95f != null) {
                ControllerService.this.f95f.l("2" + this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ControllerService.this.f95f != null) {
                ControllerService.this.f95f.l(this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ControllerService.this.f95f != null) {
                ControllerService.this.f95f.l('b' + this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends Binder {
        public g() {
        }

        public ControllerService a() {
            return ControllerService.this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends Thread {
        public h(Socket socket) {
            ControllerService.this.g = socket;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                if (ControllerService.this.g != null) {
                    ControllerService.this.g.setKeepAlive(true);
                    if (ControllerService.this.f95f != null) {
                        ControllerService.this.f95f.l("2000");
                    }
                    glide.w_.a.m.a.c("发送2000了");
                    ControllerService.this.f95f = new glide.r_.a.m.f();
                    ControllerService.this.f95f.n(ControllerService.this);
                    ControllerService.this.f95f.a(ControllerService.this.g, ControllerService.this.d);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BroadcastReceiver {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerService.this.s();
                ControllerService.this.z();
            }
        }

        public i() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            glide.w_.a.m.a.c("onReceive:" + intent.getAction());
            if (ControllerService.this.b == 1) {
                return;
            }
            if (!"android.intent.action.SCREEN_ON".equals(intent.getAction()) && !"android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    glide.w_.a.m.a.c("休眠");
                    if (ControllerService.this.i == null || ControllerService.this.c != 3) {
                        return;
                    }
                    ControllerService.this.n = true;
                    ControllerService.this.F("9");
                    return;
                }
                return;
            }
            glide.w_.a.m.a.c("唤醒");
            if (ControllerService.this.i != null) {
                glide.w_.a.m.a.c("连接状态 control.getConnectState()：" + ControllerService.this.i.l());
                if (ControllerService.this.i.l() != 3) {
                    new Thread(new a()).start();
                } else if (ControllerService.this.n) {
                    ControllerService.this.n = false;
                    ControllerService.this.i.v();
                }
            }
        }
    }

    public ControllerService() {
        new ArrayList();
        this.n = false;
    }

    public void A() {
        this.b = 1;
        if (this.e == null && this.h == null) {
            Thread thread = new Thread(new c());
            this.h = thread;
            thread.start();
        }
    }

    public final void B() {
        if (this.k == null) {
            this.k = new i();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            registerReceiver(this.k, intentFilter);
        }
    }

    public void C(int i2) {
        glide.w_.a.m.d.a(new d(i2));
    }

    public void D(String str) {
        glide.w_.a.m.d.a(new e(str));
    }

    public void E(int i2) {
        glide.r_.a.m.e eVar = this.i;
        if (eVar != null) {
            eVar.u("2" + i2, 0L);
        }
    }

    public void F(String str) {
        glide.r_.a.m.e eVar = this.i;
        if (eVar != null) {
            eVar.u(str, 0L);
        }
    }

    public void G(String str) {
        glide.w_.a.m.d.a(new f(str));
    }

    public void H(boolean z) {
        this.l = z;
    }

    public void I(long j) {
        this.m = j;
    }

    public void J(boolean z) {
    }

    public final void K() {
        i iVar = this.k;
        if (iVar != null) {
            unregisterReceiver(iVar);
            this.k = null;
        }
    }

    @Override // glide.r_.a.f.f
    public void a() {
        glide.w_.a.m.a.c("服务端 断开连接");
        glide.r_.a.m.f fVar = this.f95f;
        if (fVar == null || fVar.f() != 0) {
            return;
        }
        this.c = 0;
        l lVar = new l();
        lVar.b(0);
        q.a.a.c.c().l(lVar);
    }

    @Override // glide.r_.a.f.f
    public void b() {
        glide.w_.a.m.a.c("遥控端连接");
        this.c = 3;
        l lVar = new l();
        lVar.b(3);
        q.a.a.c.c().l(lVar);
    }

    @Override // glide.r_.a.f.f
    public void c() {
        glide.w_.a.m.a.c("服务端已经连接");
        this.c = 3;
        if (this.b == 1) {
            D('a' + glide.w_.a.b.b.i() + "");
        }
        l lVar = new l();
        lVar.b(3);
        q.a.a.c.c().l(lVar);
    }

    @Override // glide.r_.a.f.f
    public void d() {
        glide.w_.a.m.a.c("遥控端断开连接");
        this.c = 0;
        l lVar = new l();
        lVar.b(0);
        q.a.a.c.c().l(lVar);
    }

    @Override // glide.r_.a.f.f
    public void e() {
        glide.w_.a.m.a.c("遥控端重连");
        this.c = 2;
        l lVar = new l();
        lVar.b(2);
        q.a.a.c.c().l(lVar);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        glide.w_.a.m.a.c("onBind");
        return this.j;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        glide.w_.a.m.a.c("onCreate");
        y();
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("channel_1", "ControllerService", 4));
            this.a = new Notification.Builder(this, "channel_1").setContentTitle("直播遥控器连接中，请勿关闭应用").setSmallIcon(R.drawable.icon_login_logo).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_login_logo)).build();
        } else {
            Notification.Builder builder = new Notification.Builder(getApplicationContext());
            builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_login_logo)).setContentTitle("直播遥控器连接中，请勿关闭应用").setSmallIcon(R.drawable.icon_login_logo);
            this.a = builder.build();
        }
        startForeground(1, this.a);
        B();
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        K();
        t();
        super.onDestroy();
    }

    public synchronized void s() {
        glide.w_.a.m.a.c("disconnectTcp");
        glide.r_.a.m.e eVar = this.i;
        if (eVar != null) {
            eVar.w(false);
            this.i.k();
            this.i = null;
        }
    }

    public void t() {
        try {
            ServerSocket serverSocket = this.e;
            if (serverSocket != null) {
                serverSocket.close();
                this.e = null;
            }
            Socket socket = this.g;
            if (socket != null) {
                socket.close();
                this.g = null;
            }
            if (this.f95f != null) {
                this.f95f = null;
            }
            this.b = 0;
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public glide.r_.a.m.e u() {
        return this.i;
    }

    public int v() {
        return this.b;
    }

    public boolean w() {
        return this.n;
    }

    public int x() {
        return this.c;
    }

    public final void y() {
        this.d = new ThreadPoolExecutor(1, 2, 0L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a(this), new b(this));
    }

    public boolean z() {
        if (this.l || System.currentTimeMillis() - this.m < 2000) {
            return false;
        }
        this.l = true;
        s();
        this.b = 2;
        glide.r_.a.m.e eVar = new glide.r_.a.m.e(glide.w_.a.m.i.h("live_ip"));
        this.i = eVar;
        eVar.w(true);
        this.i.x(this);
        this.i.s();
        return true;
    }
}
