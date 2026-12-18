package com.luxin.yichuang.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import com.luxin.yichuang.R;
import glide.r_.a.i.f.a_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NettyClientService extends Service {
    public glide.r_.a.i.f.a a;
    public String b;
    public glide.r_.a.i.e.a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Binder {
        public a() {
        }

        public NettyClientService a() {
            return NettyClientService.this;
        }
    }

    public glide.r_.a.i.f.a a() {
        return this.a;
    }

    public final void b() {
        if (this.a == null) {
            a.b bVar = new a.b();
            bVar.c(this.b);
            bVar.d(9555);
            bVar.b(this.c);
            this.a = bVar.a();
        }
    }

    public void c() {
        glide.r_.a.i.f.a aVar = this.a;
        if (aVar != null) {
            aVar.d();
            this.a = null;
        }
    }

    public void d(glide.r_.a.i.e.a aVar) {
        this.c = aVar;
        glide.w_.a.m.a.b("NETTY", "NettyService_setConnectCallback");
        b();
    }

    public final void e() {
        Notification build;
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("NettyServiceChannel", "NettyService", 2));
            build = new Notification.Builder(this, "NettyServiceChannel").setContentTitle("多机位 正在运行").setSmallIcon(R.drawable.icon_app_log).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_app_log)).build();
        } else {
            Notification.Builder builder = new Notification.Builder(getApplicationContext());
            builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_app_log)).setContentTitle("多机位 正在运行").setSmallIcon(R.drawable.icon_app_log);
            build = builder.build();
        }
        startForeground(1, build);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent != null) {
            this.b = intent.getStringExtra("serverIp");
            glide.w_.a.m.a.b("NETTY", "NettyService_onBind_serverIp:" + this.b);
        }
        glide.w_.a.m.a.b("NETTY", "NettyService_onBind");
        return new a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        glide.w_.a.m.a.b("NETTY", "NettyService_onCreate");
        e();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopForeground(true);
        c();
        glide.w_.a.m.a.b("aaav", "NettyClientService_onDestroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }
}
