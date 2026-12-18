package com.luxin.yichuang.service;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.AudioRecord;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.iflytek.sparkchain.core.asr.ASR;
import com.k2fsa.sherpa.onnx.OnlineRecognizer;
import com.k2fsa.sherpa.onnx.OnlineStream;
import com.luxin.yichuang.service.MicRecordForegroundService;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import java.util.Arrays;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MicRecordForegroundService extends Service {
    public VerticalScrollTextView c;
    public OnlineRecognizer d;
    public OnlineStream e;
    public AtomicBoolean g;
    public ASR h;
    public final Object i;
    public volatile boolean a = false;
    public volatile boolean b = false;

    /* renamed from: f, reason: collision with root package name */
    public final BlockingQueue<float[]> f96f = new ArrayBlockingQueue(100);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Binder {
        public a() {
        }

        public MicRecordForegroundService a() {
            return MicRecordForegroundService.this;
        }
    }

    public MicRecordForegroundService() {
        new ArrayBlockingQueue(100);
        this.g = new AtomicBoolean(false);
        this.i = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void d() {
        int minBufferSize;
        AudioRecord audioRecord;
        AudioRecord audioRecord2 = null;
        AudioRecord audioRecord3 = null;
        try {
            try {
                try {
                    minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                    audioRecord = new AudioRecord(6, 16000, 16, 2, minBufferSize * 4);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                audioRecord.startRecording();
                short[] sArr = new short[minBufferSize];
                float[] fArr = new float[minBufferSize];
                while (this.a && audioRecord.getRecordingState() == 3) {
                    if (this.b) {
                        int read = audioRecord.read(sArr, 0, minBufferSize);
                        if (read > 0) {
                            for (int i = 0; i < read; i++) {
                                fArr[i] = sArr[i] / 32768.0f;
                            }
                            if (!this.f96f.offer(Arrays.copyOf(fArr, read))) {
                                this.f96f.poll();
                                this.f96f.offer(Arrays.copyOf(fArr, read));
                            }
                        }
                    } else {
                        synchronized (this.i) {
                            try {
                                this.i.wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
                if (audioRecord.getRecordingState() == 3) {
                    audioRecord.stop();
                }
                audioRecord.release();
                audioRecord2 = fArr;
            } catch (Exception e2) {
                e = e2;
                audioRecord3 = audioRecord;
                glide.w_.a.m.a.d("aatt", "AudioThread error: " + e);
                audioRecord2 = audioRecord3;
                if (audioRecord3 != null) {
                    if (audioRecord3.getRecordingState() == 3) {
                        audioRecord3.stop();
                    }
                    audioRecord3.release();
                    audioRecord2 = audioRecord3;
                }
            } catch (Throwable th2) {
                th = th2;
                audioRecord2 = audioRecord;
                if (audioRecord2 != null) {
                    try {
                        if (audioRecord2.getRecordingState() == 3) {
                            audioRecord2.stop();
                        }
                        audioRecord2.release();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void f() {
        long currentTimeMillis = System.currentTimeMillis();
        while (this.a) {
            try {
                float[] poll = this.f96f.poll(100L, TimeUnit.MILLISECONDS);
                if (poll != null && this.e != null && this.b) {
                    this.e.acceptWaveform(poll, 16000);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (currentTimeMillis2 - currentTimeMillis >= 80) {
                        while (this.d.isReady(this.e)) {
                            this.d.decode(this.e);
                        }
                        String text = this.d.getResult(this.e).getText();
                        if (!TextUtils.isEmpty(text) && this.c != null) {
                            glide.w_.a.m.a.b("aatt", "text:" + text);
                            this.c.b0(text, false);
                        }
                        currentTimeMillis = currentTimeMillis2;
                    }
                    if (this.d.isEndpoint(this.e)) {
                        this.e.acceptWaveform(new float[12800], 16000);
                        while (this.d.isReady(this.e)) {
                            this.d.decode(this.e);
                        }
                        String text2 = this.d.getResult(this.e).getText();
                        if (!TextUtils.isEmpty(text2) && this.c != null) {
                            glide.w_.a.m.a.b("aatt", "终点_finalText:" + text2);
                            this.c.b0(text2, true);
                        }
                        this.d.reset(this.e);
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    public final Notification a(String str) {
        return new NotificationCompat.Builder(this, "mic_record_channel").setContentTitle("后台语音采集").setContentText(str).setSmallIcon(R.drawable.ic_btn_speak_now).setPriority(-1).build();
    }

    public final void b() {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("mic_record_channel", "麦克风录音服务", 2));
        }
    }

    public void g(OnlineRecognizer onlineRecognizer, OnlineStream onlineStream) {
        this.d = onlineRecognizer;
        this.e = onlineStream;
        glide.w_.a.m.a.b("aatt", "setRecognizer");
    }

    public void h(boolean z) {
        synchronized (this.i) {
            this.b = z;
            if (z) {
                glide.w_.a.m.a.b("aatt", "voiceLock.notifyAll():");
                this.i.notifyAll();
            }
        }
    }

    public void i(VerticalScrollTextView verticalScrollTextView) {
        this.c = verticalScrollTextView;
    }

    public final void j() {
        if (this.a) {
            return;
        }
        this.a = true;
        Thread thread = new Thread(new Runnable() { // from class: glide.r_.a.m.a
            @Override // java.lang.Runnable
            public final void run() {
                MicRecordForegroundService.this.d();
            }
        }, "AudioRecordThread");
        thread.setPriority(5);
        thread.start();
        Thread thread2 = new Thread(new Runnable() { // from class: glide.r_.a.m.b
            @Override // java.lang.Runnable
            public final void run() {
                MicRecordForegroundService.this.f();
            }
        }, "SherpaRecognizeThread");
        thread2.setPriority(5);
        thread2.start();
    }

    public final void k() {
        if (this.h != null) {
            this.g.set(false);
            this.h.stop(false);
        }
    }

    public final void l() {
        k();
        this.a = false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        glide.w_.a.m.a.b("ddd", "onBind");
        return new a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        b();
        startForeground(2001, a("语音采集中"));
        j();
        glide.w_.a.m.a.b("aatt", "onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        l();
        super.onDestroy();
        glide.w_.a.m.a.b("aatt", "录音服务销毁");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }
}
