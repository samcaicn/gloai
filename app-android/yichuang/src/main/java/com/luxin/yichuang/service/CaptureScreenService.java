package com.luxin.yichuang.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import android.view.Surface;
import com.luxin.yichuang.R;
import java.nio.ByteBuffer;
import java.util.Vector;
import net.ossrs.yasea.IEncoderCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CaptureScreenService extends Service {
    public MediaProjection a;
    public IEncoderCallback b;
    public VirtualDisplay c;
    public MediaCodec d;
    public volatile boolean e;

    /* renamed from: f, reason: collision with root package name */
    public c f94f;
    public String g;
    public final MediaCodec.BufferInfo h = new MediaCodec.BufferInfo();
    public int i;
    public int j;
    public boolean k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Thread {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            CaptureScreenService.this.o();
            CaptureScreenService.this.e = true;
            glide.w_.a.m.a.b("ddd", "start");
            CaptureScreenService captureScreenService = CaptureScreenService.this;
            captureScreenService.d = captureScreenService.n(this.a);
            if (CaptureScreenService.this.d == null) {
                if (CaptureScreenService.this.f94f != null) {
                    CaptureScreenService.this.f94f.a(CaptureScreenService.this.g);
                    return;
                }
                return;
            }
            Surface createInputSurface = CaptureScreenService.this.d.createInputSurface();
            if (this.a) {
                CaptureScreenService captureScreenService2 = CaptureScreenService.this;
                captureScreenService2.c = captureScreenService2.a.createVirtualDisplay("display", CaptureScreenService.this.j, CaptureScreenService.this.i, 1, 1, createInputSurface, null, null);
            } else {
                CaptureScreenService captureScreenService3 = CaptureScreenService.this;
                captureScreenService3.c = captureScreenService3.a.createVirtualDisplay("display", CaptureScreenService.this.i, CaptureScreenService.this.j, 1, 1, createInputSurface, null, null);
            }
            CaptureScreenService.this.d.start();
            while (CaptureScreenService.this.e && CaptureScreenService.this.d != null) {
                try {
                    int dequeueOutputBuffer = CaptureScreenService.this.d.dequeueOutputBuffer(CaptureScreenService.this.h, 0L);
                    if (dequeueOutputBuffer >= 0) {
                        ByteBuffer outputBuffer = CaptureScreenService.this.d.getOutputBuffer(dequeueOutputBuffer);
                        byte[] bArr = new byte[CaptureScreenService.this.h.size];
                        outputBuffer.get(bArr);
                        if (!CaptureScreenService.this.k) {
                            try {
                                MediaFormat outputFormat = CaptureScreenService.this.d.getOutputFormat();
                                ByteBuffer byteBuffer = outputFormat.getByteBuffer("csd-0");
                                ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-1");
                                byte[] bArr2 = new byte[byteBuffer.remaining()];
                                byteBuffer.get(bArr2, 0, byteBuffer.remaining());
                                byte[] bArr3 = new byte[byteBuffer2.remaining()];
                                byteBuffer2.get(bArr3, 0, byteBuffer2.remaining());
                                Vector vector = new Vector();
                                vector.add(bArr2);
                                vector.add(bArr3);
                                IEncoderCallback iEncoderCallback = CaptureScreenService.this.b;
                                if (iEncoderCallback != null) {
                                    iEncoderCallback.onEncodeSpsAndPpsCallback(vector);
                                    CaptureScreenService.this.k = true;
                                    Log.d("aaav", "已发送SPS/PPS配置数据");
                                }
                            } catch (Exception e) {
                                Log.e("aaav", "获取SPS/PPS失败", e);
                            }
                        }
                        IEncoderCallback iEncoderCallback2 = CaptureScreenService.this.b;
                        if (iEncoderCallback2 != null) {
                            iEncoderCallback2.onEncodeCallback(bArr);
                        }
                        CaptureScreenService.this.d.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Binder {
        public b() {
        }

        public CaptureScreenService a() {
            return CaptureScreenService.this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(String str);
    }

    public MediaCodec n(boolean z) {
        MediaCodec mediaCodec;
        MediaFormat createVideoFormat = z ? MediaFormat.createVideoFormat("video/avc", this.j, this.i) : MediaFormat.createVideoFormat("video/avc", this.i, this.j);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", 3145728);
        createVideoFormat.setInteger("frame-rate", 20);
        createVideoFormat.setInteger("i-frame-interval", 1);
        createVideoFormat.setLong("repeat-previous-frame-after", 22222L);
        createVideoFormat.setInteger("bitrate-mode", 1);
        createVideoFormat.setInteger("complexity", 0);
        try {
            mediaCodec = MediaCodec.createEncoderByType("video/avc");
        } catch (Exception e) {
            e = e;
            mediaCodec = null;
        }
        try {
            mediaCodec.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            this.g = Log.getStackTraceString(e);
            if (mediaCodec != null) {
                mediaCodec.reset();
                mediaCodec.stop();
                mediaCodec.release();
                return null;
            }
            return mediaCodec;
        }
        return mediaCodec;
    }

    public void o() {
        this.e = false;
        try {
            VirtualDisplay virtualDisplay = this.c;
            if (virtualDisplay != null) {
                virtualDisplay.setSurface(null);
                this.c.release();
                this.c = null;
            }
            MediaCodec mediaCodec = this.d;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.d.release();
                this.d = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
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
        return new b();
    }

    @Override // android.app.Service
    public void onCreate() {
        Notification build;
        super.onCreate();
        glide.w_.a.m.a.b("ddd", "onCreate");
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("CaptureScreenService", "CaptureScreenService", 4));
            build = new Notification.Builder(this, "CaptureScreenService").setContentTitle("正在录屏，请勿关闭应用").setSmallIcon(R.drawable.icon_app_log).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_app_log)).build();
        } else {
            Notification.Builder builder = new Notification.Builder(getApplicationContext());
            builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.icon_app_log)).setContentTitle("正在录屏，请勿关闭应用").setSmallIcon(R.drawable.icon_app_log);
            build = builder.build();
        }
        startForeground(2, build);
        this.i = 720;
        int x = (int) ((glide.w_.a.m.c.x() / (glide.w_.a.m.c.y() * 1.0f)) * 720.0f);
        this.j = x;
        if (x % 2 != 0) {
            this.j = x + 1;
        }
        glide.w_.a.m.a.b("ddd", "recordHeight:" + this.j);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        o();
        MediaProjection mediaProjection = this.a;
        if (mediaProjection != null) {
            mediaProjection.stop();
        }
        Log.e("TAG", "onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    public void p(IEncoderCallback iEncoderCallback) {
        this.b = iEncoderCallback;
    }

    public void q(c cVar) {
        this.f94f = cVar;
    }

    public void r(boolean z) {
        this.k = z;
    }

    public void s(boolean z) {
        new a(z).start();
    }
}
