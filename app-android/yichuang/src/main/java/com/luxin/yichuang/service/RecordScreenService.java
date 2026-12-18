package com.luxin.yichuang.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import com.luxin.yichuang.R;
import com.meicam.sdk.NvsARFaceContext;
import glide.r_.a.k.k;
import glide.r_.a.k.l;
import glide.w_.a.m.e;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordScreenService extends Service {
    public MediaProjection a;
    public VirtualDisplay b;
    public k c;
    public ArrayList<String> d = new ArrayList<>();
    public String e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f97f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ ImageReader a;
        public final /* synthetic */ Timer b;
        public final /* synthetic */ b c;
        public final /* synthetic */ int[] d;

        public a(ImageReader imageReader, Timer timer, b bVar, int[] iArr) {
            this.a = imageReader;
            this.b = timer;
            this.c = bVar;
            this.d = iArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Image acquireLatestImage = this.a.acquireLatestImage();
            if (acquireLatestImage != null) {
                this.b.cancel();
                if (RecordScreenService.this.d(this.a, acquireLatestImage, this.c)) {
                    this.b.cancel();
                } else {
                    RecordScreenService.c(RecordScreenService.this);
                    glide.w_.a.m.a.a("ddd:截图失败重试次数：" + RecordScreenService.this.f97f);
                    if (RecordScreenService.this.f97f <= 10) {
                        RecordScreenService.this.h(true, this.c);
                    } else {
                        this.c.a("");
                    }
                }
            } else {
                int[] iArr = this.d;
                iArr[0] = iArr[0] + 1;
            }
            glide.w_.a.m.a.b("ddd", "count[0]" + this.d[0]);
            if (this.d[0] > 10) {
                this.b.cancel();
                this.c.a("");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends Binder {
        public c() {
        }

        public RecordScreenService a() {
            return RecordScreenService.this;
        }
    }

    public static /* synthetic */ int c(RecordScreenService recordScreenService) {
        int i = recordScreenService.f97f;
        recordScreenService.f97f = i + 1;
        return i;
    }

    public final boolean d(ImageReader imageReader, Image image, b bVar) {
        try {
            try {
                Image.Plane[] planes = image.getPlanes();
                ByteBuffer buffer = planes[0].getBuffer();
                int width = image.getWidth();
                int height = image.getHeight();
                glide.w_.a.m.a.b("ddd", "image width=" + width + ", height=" + height);
                int pixelStride = planes[0].getPixelStride();
                Bitmap createBitmap = Bitmap.createBitmap(width + ((planes[0].getRowStride() - (pixelStride * width)) / pixelStride), height, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(buffer);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, createBitmap.getWidth(), createBitmap.getHeight(), false);
                if (createScaledBitmap == null) {
                    if (image != null) {
                        image.close();
                    }
                    if (imageReader != null) {
                        imageReader.close();
                    }
                    k();
                    return false;
                }
                String str = e.p() + File.separator + "lz_no_save" + System.currentTimeMillis() + ".jpg";
                glide.w_.a.m.c.M(createScaledBitmap, str);
                createScaledBitmap.recycle();
                File file = new File(str);
                int length = (int) (file.length() / NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_SCISSOR);
                glide.w_.a.m.a.b("ddd", "图片数据大小：" + length);
                if (length < 200) {
                    file.delete();
                    if (image != null) {
                        image.close();
                    }
                    if (imageReader != null) {
                        imageReader.close();
                    }
                    k();
                    return false;
                }
                glide.w_.a.m.a.b("ddd", "屏幕截图成功!");
                bVar.a(str);
                if (image != null) {
                    image.close();
                }
                if (imageReader != null) {
                    imageReader.close();
                }
                k();
                return true;
            } catch (Exception e) {
                glide.w_.a.m.a.b("ddd", "截图出现异常：" + e.toString());
                if (image != null) {
                    image.close();
                }
                if (imageReader != null) {
                    imageReader.close();
                }
                k();
                return false;
            }
        } catch (Throwable th) {
            if (image != null) {
                image.close();
            }
            if (imageReader != null) {
                imageReader.close();
            }
            k();
            throw th;
        }
    }

    public final VirtualDisplay e(MediaProjection mediaProjection, l lVar) {
        k();
        if (this.b == null) {
            this.b = mediaProjection.createVirtualDisplay("screen-mirror", lVar.a, lVar.b, 1, 16, null, null, null);
        }
        return this.b;
    }

    public String f() {
        return this.e;
    }

    public void g() {
        if (this.c == null) {
            k kVar = new k();
            this.c = kVar;
            e(this.a, kVar.s());
            this.c.G(this.b);
        }
        this.c.J();
    }

    public void h(boolean z, b bVar) {
        if (!z) {
            this.f97f = 0;
        }
        int y = glide.w_.a.m.c.y();
        int x = glide.w_.a.m.c.x();
        ImageReader newInstance = ImageReader.newInstance(y, x, 1, 1);
        k();
        StringBuilder sb = new StringBuilder();
        sb.append("mVirtualDisplay是否为空：");
        sb.append(this.b == null);
        glide.w_.a.m.a.b("ddd", sb.toString());
        if (this.b == null) {
            this.b = this.a.createVirtualDisplay("screen-mirror", y, x, 1, 16, newInstance.getSurface(), null, null);
        }
        Timer timer = new Timer();
        timer.schedule(new a(newInstance, timer, bVar, new int[]{0}), 50L, 50L);
    }

    public final void i() {
        k();
        k kVar = this.c;
        if (kVar != null) {
            kVar.y();
            this.c = null;
        }
    }

    public void j() {
        if (this.c != null) {
            File file = new File(this.c.p());
            this.e = file.getAbsolutePath();
            this.d.add(file.getAbsolutePath());
        }
        i();
    }

    public final void k() {
        VirtualDisplay virtualDisplay = this.b;
        if (virtualDisplay != null) {
            virtualDisplay.setSurface(null);
            this.b.release();
            this.b = null;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        glide.w_.a.m.a.b("ddd", "onBind");
        try {
            this.a = ((MediaProjectionManager) getSystemService("media_projection")).getMediaProjection(intent.getIntExtra("code", -1), (Intent) intent.getParcelableExtra("data"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new c();
    }

    @Override // android.app.Service
    public void onCreate() {
        Notification build;
        super.onCreate();
        glide.w_.a.m.a.b("ddd", "onCreate");
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("RecordScreenService", "RecordScreenService", 4));
            build = new Notification.Builder(this, "RecordScreenService").setContentTitle("录制服务已开启，请勿关闭应用").setSmallIcon(R.drawable.icon_app_log).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_app_log)).build();
        } else {
            Notification.Builder builder = new Notification.Builder(getApplicationContext());
            builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_app_log)).setContentTitle("录制服务已开启，请勿关闭应用").setSmallIcon(R.drawable.icon_app_log);
            build = builder.build();
        }
        startForeground(3, build);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        i();
        MediaProjection mediaProjection = this.a;
        if (mediaProjection != null) {
            mediaProjection.stop();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }
}
