package org.webrtc;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.volcengine.zeus.service.PluginService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RXScreenCaptureService extends PluginService {
    int a = -1;
    int b = -1;
    String c;

    /* renamed from: d, reason: collision with root package name */
    private HandlerThread f1810d;

    /* renamed from: e, reason: collision with root package name */
    private Handler f1811e;

    public IBinder onBind(Intent intent) {
        return null;
    }

    private static int a(Intent intent) {
        if (intent == null) {
            return -1;
        }
        return intent.getIntExtra("ACTION", -1);
    }

    private static Intent b(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Intent) ZeusTransformUtils.preCheckCast(intent.getParcelableExtra("DATA"), Intent.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        HandlerThread handlerThread = new HandlerThread("RXScreenCaptureService");
        this.f1810d = handlerThread;
        handlerThread.start();
        this.f1811e = new Handler(this.f1810d.getLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int onStartCommand(Intent intent, int i, int i2) {
        int a = a(intent);
        if (a == 0) {
            c(intent);
        } else if (a == 1) {
            d(intent);
        } else if (a == 2) {
            e(intent);
        } else if (a == 3) {
            f(intent);
        } else if (a == 4) {
            g(intent);
        } else if (a == 5) {
            h(intent);
        }
        return super/*android.app.Service*/.onStartCommand(intent, i, i2);
    }

    private void c(Intent intent) {
        Intent b = b(intent);
        if (b == null) {
            return;
        }
        this.a = b.getIntExtra("largei", -1);
        this.b = b.getIntExtra("largei", -1);
        String stringExtra = b.getStringExtra("activity");
        this.c = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        int i = this.a;
        if (i == -1 && this.b == -1) {
            return;
        }
        if (this.b == -1) {
            this.b = i;
        }
        if (i == -1) {
            this.a = this.b;
        }
        a();
    }

    private void d(Intent intent) {
        Intent b = b(intent);
        if (b == null) {
            return;
        }
        final int intExtra = b.getIntExtra(DownloadFileUtils.MODE_WRITE, 0);
        final int intExtra2 = b.getIntExtra("h", 0);
        final int intExtra3 = b.getIntExtra("if", 0);
        final int intExtra4 = b.getIntExtra("minfr", 0);
        this.f1811e.post(new Runnable() { // from class: org.webrtc.-$$Lambda$RXScreenCaptureService$OoHrzTJIO3MMHCGPN733tPE1f5A
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.a(intExtra, intExtra2, intExtra3, intExtra4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(int i, int i2, int i3, int i4) {
        k.a().a(i, i2, i3, i4);
    }

    private void e(Intent intent) {
        Intent b = b(intent);
        if (b == null) {
            return;
        }
        final int intExtra = b.getIntExtra("hc", 0);
        this.f1811e.post(new Runnable() { // from class: org.webrtc.-$$Lambda$RXScreenCaptureService$gXq8aM0mVewLdkL1mcU0wZ3PA3M
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.this.a(intExtra);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        k.a().a(i);
        stopForeground(true);
    }

    private void f(Intent intent) {
        Intent b = b(intent);
        if (b == null) {
            return;
        }
        final int intExtra = b.getIntExtra(DownloadFileUtils.MODE_WRITE, 0);
        final int intExtra2 = b.getIntExtra("h", 0);
        final int intExtra3 = b.getIntExtra("if", 0);
        this.f1811e.post(new Runnable() { // from class: org.webrtc.-$$Lambda$RXScreenCaptureService$Rc5IlznOKuq86tWj4Z4N6CFGqpQ
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.a(intExtra, intExtra2, intExtra3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(int i, int i2, int i3) {
        k.a().a(i, i2, i3);
    }

    private void g(Intent intent) {
        int intExtra;
        final VideoFrame b;
        Intent b2 = b(intent);
        if (b2 == null || (intExtra = b2.getIntExtra("i", -1)) == -1 || (b = k.a().b(intExtra)) == null) {
            return;
        }
        this.f1811e.post(new Runnable() { // from class: org.webrtc.-$$Lambda$RXScreenCaptureService$sb9ar-bkHwOekl0E92CfPp7Babg
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.a(VideoFrame.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(VideoFrame videoFrame) {
        k.a().a(videoFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b() {
        k.a().b();
    }

    private void h(Intent intent) {
        this.f1811e.post(new Runnable() { // from class: org.webrtc.-$$Lambda$RXScreenCaptureService$GD-V3WH9rbIT-bMXKzVgX70mp1k
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.b();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a() {
        Class cls;
        try {
            cls = ZeusTransformUtils.forName(this.c, "com.byted.broadcast.lite");
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            cls = null;
        }
        if (cls == null) {
            return;
        }
        Notification.Builder builder = new Notification.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent((Context) this, (Class<?>) cls), 0)).setLargeIcon(BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), this.a)).setSmallIcon(this.b).setContentText("screen capture is running...").setWhen(System.currentTimeMillis());
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setChannelId("notification_id");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) ZeusTransformUtils.preCheckCast(getSystemService("notification"), NotificationManager.class, "com.byted.broadcast.lite")).createNotificationChannel(new NotificationChannel("notification_id", "notification_name", 2));
        }
        Notification build = builder.build();
        build.defaults = 1;
        startForeground(110, build);
    }
}
