package com.luxin.yichuang.service;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.luxin.yichuang.R;
import com.luxin.yichuang.service.ScreenCaptureService;
import java.nio.ByteBuffer;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScreenCaptureService extends Service {
    public MediaProjection a;
    public int b;
    public int c;
    public int d;
    public ImageReader e;

    /* renamed from: f, reason: collision with root package name */
    public VirtualDisplay f98f;
    public int g = 0;
    public Timer h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            f.w.a.m.a.b("aatt", "processImage();");
            ScreenCaptureService.this.h();
        }
    }

    public final void b(Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                int intExtra = intent.getIntExtra("EXTRA_RESULT_CODE", 0);
                Intent intent2 = (Intent) intent.getParcelableExtra("EXTRA_DATA");
                if (intent2 != null) {
                    this.a = ((MediaProjectionManager) getSystemService("media_projection")).getMediaProjection(intExtra, intent2);
                    h();
                } else {
                    stopSelf();
                }
            }
        } catch (Exception e) {
            Log.e("ScreenCaptureService", "从 Intent 获取 MediaProjection 失败", e);
            stopSelf();
        }
    }

    public final Notification c() {
        return new NotificationCompat.Builder(this, "screen_capture_channel").setContentTitle("屏幕截图").setContentText("正在捕获屏幕内容...").setSmallIcon(R.drawable.icon_app_log).setPriority(-1).setOngoing(true).build();
    }

    public final void d() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("screen_capture_channel", "屏幕截图服务", 2);
            notificationChannel.setDescription("用于捕获屏幕内容");
            notificationChannel.setShowBadge(false);
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
    }

    public final void e() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            this.b = displayMetrics.widthPixels;
            this.c = displayMetrics.heightPixels;
            this.d = displayMetrics.densityDpi;
        }
    }

    public final Bitmap f(Image image) {
        Bitmap createBitmap;
        Image.Plane[] planes = image.getPlanes();
        ByteBuffer buffer = planes[0].getBuffer();
        int pixelStride = planes[0].getPixelStride();
        int rowStride = planes[0].getRowStride();
        int i = this.b;
        int i2 = rowStride - (pixelStride * i);
        if (pixelStride == 2) {
            createBitmap = Bitmap.createBitmap(i + (i2 / 2), this.c, Bitmap.Config.RGB_565);
        } else {
            createBitmap = Bitmap.createBitmap(i + (i2 / pixelStride), this.c, Bitmap.Config.ARGB_8888);
        }
        createBitmap.copyPixelsFromBuffer(buffer);
        return createBitmap;
    }

    @SuppressLint({"WrongConstant"})
    public final void h() {
        if (this.a == null) {
            stopSelf();
            return;
        }
        try {
            ImageReader newInstance = ImageReader.newInstance(this.b, this.c, 1, 1);
            this.e = newInstance;
            this.f98f = this.a.createVirtualDisplay("screen-capture", this.b, this.c, this.d, 16, newInstance.getSurface(), null, null);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: f.r.a.m.c
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenCaptureService.this.i();
                }
            }, 1200L);
        } catch (Exception e) {
            Log.e("ScreenCaptureService", "创建 VirtualDisplay 失败", e);
            stopSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.service.ScreenCaptureService.i():void");
    }

    public final void j() {
        f.w.a.m.a.b("aatt", "releaseResources();");
        Timer timer = this.h;
        if (timer != null) {
            timer.cancel();
            this.h = null;
        }
        VirtualDisplay virtualDisplay = this.f98f;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.f98f = null;
        }
        ImageReader imageReader = this.e;
        if (imageReader != null) {
            imageReader.close();
            this.e = null;
        }
        MediaProjection mediaProjection = this.a;
        if (mediaProjection != null) {
            mediaProjection.stop();
            this.a = null;
        }
    }

    public final void k() {
        startForeground(1001, c());
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        d();
        k();
    }

    @Override // android.app.Service
    public void onDestroy() {
        f.w.a.m.a.b("aatt", "onDestroy();");
        super.onDestroy();
        j();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null || !"ACTION_CAPTURE_SCREEN".equals(intent.getAction())) {
            return 2;
        }
        b(intent);
        return 2;
    }
}
