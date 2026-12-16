package com.ss.avframework.livestreamv2.d;

import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.engine.MediaEncodeStream;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: VideoCatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h implements d.a, MediaEncodeStream.b {
    private com.ss.avframework.capture.a.a a;
    private VideoTrack b;
    private MediaEncodeStream c;

    /* renamed from: d, reason: collision with root package name */
    private VideoEncoderFactory f733d;

    /* renamed from: e, reason: collision with root package name */
    private AudioEncoderFactory f734e;

    /* renamed from: f, reason: collision with root package name */
    private TEBundle f735f;

    /* renamed from: g, reason: collision with root package name */
    private a f736g;
    private b h;
    private Handler i;
    private c j;
    private AtomicBoolean k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
        void a(int i, String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.c;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.e();
        }
        MediaEncodeStream mediaEncodeStream2 = this.c;
        if (mediaEncodeStream2 != null && (videoTrack = this.b) != null) {
            mediaEncodeStream2.b(videoTrack);
        }
        a aVar = this.f736g;
        if (aVar != null) {
            aVar.b(i);
            this.f736g = null;
        }
        TEBundle tEBundle = this.f735f;
        if (tEBundle != null) {
            tEBundle.a();
            this.f735f = null;
        }
        MediaEncodeStream mediaEncodeStream3 = this.c;
        if (mediaEncodeStream3 != null) {
            mediaEncodeStream3.a((MediaEncodeStream.b) null);
            this.c.a();
            this.c = null;
        }
        VideoEncoderFactory videoEncoderFactory = this.f733d;
        if (videoEncoderFactory != null) {
            videoEncoderFactory.a();
            this.f733d = null;
        }
        AudioEncoderFactory audioEncoderFactory = this.f734e;
        if (audioEncoderFactory != null) {
            audioEncoderFactory.a();
            this.f734e = null;
        }
        com.ss.avframework.capture.a.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.c();
            this.a.a();
            this.a = null;
        }
        VideoTrack videoTrack2 = this.b;
        if (videoTrack2 != null) {
            videoTrack2.a();
            this.b = null;
        }
        b bVar = this.h;
        if (bVar != null) {
            bVar.a(i);
            this.h = null;
        }
        this.k.set(false);
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void V_() {
        AVLog.f("VideoCatcher", "onVideoCapturerStarted");
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void d() {
        AVLog.f("VideoCatcher", "onVideoCapturerStoped");
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void a(int i, Exception exc) {
        c cVar = this.j;
        if (cVar != null) {
            cVar.a(-3, "onVideoCapturerError: " + i + ", " + exc.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoCatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends Transport {
        final /* synthetic */ h a;
        private Thread b;
        private ConcurrentLinkedQueue<Transport.b> c;

        /* renamed from: d, reason: collision with root package name */
        private Object f737d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f738e;

        /* renamed from: f, reason: collision with root package name */
        private int f739f;

        @Override // com.ss.avframework.engine.Transport
        public boolean a(final String str) {
            Thread thread = new Thread(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.h.a.1
                private String c;

                /* renamed from: d, reason: collision with root package name */
                private FileOutputStream f740d;

                @Override // java.lang.Runnable
                public void run() {
                    FileOutputStream fileOutputStream;
                    this.c = str;
                    a.this.f738e = a();
                    while (a.this.f738e) {
                        if (a.this.c.isEmpty()) {
                            try {
                                synchronized (a.this.f737d) {
                                    a.this.f737d.wait();
                                }
                            } catch (Exception e2) {
                                if (a.this.a.j != null) {
                                    a.this.a.j.a(-5, e2.toString());
                                }
                            }
                        }
                        Transport.b bVar = (Transport.b) ZeusTransformUtils.preCheckCast(a.this.c.poll(), Transport.b.class, "com.byted.broadcast.lite");
                        if (bVar != null && (fileOutputStream = this.f740d) != null) {
                            try {
                                fileOutputStream.getChannel().write(bVar.a);
                            } catch (Exception e3) {
                                if (a.this.a.j != null) {
                                    a.this.a.j.a(-5, e3.toString());
                                }
                            }
                        }
                    }
                    b();
                }

                private boolean a() {
                    try {
                        File file = new File(this.c);
                        String parent = file.getParent();
                        File file2 = new File(parent);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        if (!file2.exists()) {
                            throw new Exception(parent + " doesn't exist.");
                        }
                        if (!file2.canWrite()) {
                            throw new Exception(parent + " is forbidden to write.");
                        }
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        this.f740d = new FileOutputStream(file, false);
                        return true;
                    } catch (Exception e2) {
                        FileOutputStream fileOutputStream = this.f740d;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                            this.f740d = null;
                        }
                        if (a.this.a.j != null) {
                            a.this.a.j.a(-5, e2.toString());
                        }
                        return false;
                    }
                }

                private void b() {
                    if (this.f740d != null) {
                        while (!a.this.c.isEmpty()) {
                            Transport.b bVar = (Transport.b) ZeusTransformUtils.preCheckCast(a.this.c.poll(), Transport.b.class, "com.byted.broadcast.lite");
                            if (bVar != null) {
                                try {
                                    this.f740d.getChannel().write(bVar.a);
                                } catch (Exception e2) {
                                    if (a.this.a.j != null) {
                                        a.this.a.j.a(-5, e2.toString());
                                    }
                                }
                            }
                        }
                        try {
                            this.f740d.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        this.f740d = null;
                    }
                    if (a.this.f739f != 0) {
                        try {
                            File file = new File(this.c);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                }
            });
            this.b = thread;
            thread.setName("DumpH264Thread_" + this.b);
            this.b.start();
            return true;
        }

        public void b(int i) {
            this.f738e = false;
            this.f739f = i;
            synchronized (this.f737d) {
                this.f737d.notifyAll();
            }
            try {
                this.b.join(5000L);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.b = null;
        }
    }

    /* compiled from: VideoCatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class b {
        final /* synthetic */ h a;
        private com.ss.avframework.utils.f b;
        private String c;

        /* renamed from: d, reason: collision with root package name */
        private int f741d;

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f742e;

        /* renamed from: f, reason: collision with root package name */
        private ByteBuffer f743f;

        public void a(final int i) {
            Handler handler = this.a.i;
            if (handler == null) {
                return;
            }
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.h.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (i == 0 || TextUtils.isEmpty(b.this.c)) {
                        return;
                    }
                    File file = new File(b.this.c);
                    if (file.exists() && file.isDirectory()) {
                        for (int i2 = 1; i2 <= b.this.f741d; i2++) {
                            try {
                                File file2 = new File(b.this.c + "/" + i2 + ".png");
                                if (file2.exists() && file2.isFile()) {
                                    file2.delete();
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            });
            com.ss.avframework.utils.f fVar = this.b;
            if (fVar != null) {
                com.ss.avframework.utils.g.a(fVar);
                this.b = null;
            }
            Bitmap bitmap = this.f742e;
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    this.f742e.recycle();
                    System.gc();
                }
                this.f742e = null;
            }
            if (this.f743f != null) {
                this.f743f = null;
            }
        }
    }
}
