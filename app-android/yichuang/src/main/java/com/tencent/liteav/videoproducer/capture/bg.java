package com.tencent.liteav.videoproducer.capture;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.WindowManager;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.s;
import com.tencent.rtmp.video.TXScreenCapture;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@TargetApi(21)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class bg {
    private static volatile bg a;
    private final Context b;
    private MediaProjection g;
    private com.tencent.liteav.base.util.s h;
    private boolean i;
    private final Map<Surface, a> e = new HashMap();
    private boolean f = false;
    private final Runnable j = bh.a(this);
    private final MediaProjection.Callback k = new AnonymousClass1();
    private final s.a l = new s.a() { // from class: com.tencent.liteav.videoproducer.capture.bg.2
        @Override // com.tencent.liteav.base.util.s.a
        public final void onTimeout() {
            bg.this.d.a(bm.a(bg.this));
        }
    };
    private final Handler c = new CustomHandler(Looper.getMainLooper());
    private final com.tencent.liteav.base.util.j d = new com.tencent.liteav.base.util.j();

    /* renamed from: com.tencent.liteav.videoproducer.capture.bg$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class AnonymousClass1 extends MediaProjection.Callback {
        public AnonymousClass1() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public final void onStop() {
            LiteavLog.e("VirtualDisplayManager", "MediaProjection session is no longer valid");
            bg.this.d.a(bl.a(bg.this));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public Surface a;
        public int b;
        public int c;
        public b d;
        public VirtualDisplay e;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface b {
        void a(boolean z, boolean z2);

        void b(boolean z);

        void e();
    }

    private bg(Context context) {
        this.b = context.getApplicationContext();
        this.i = b(context);
    }

    public static bg a(Context context) {
        if (a == null) {
            synchronized (bg.class) {
                if (a == null) {
                    a = new bg(context);
                }
            }
        }
        return a;
    }

    public static /* synthetic */ void c(bg bgVar) {
        HashMap hashMap = new HashMap(bgVar.e);
        bgVar.e.clear();
        for (a aVar : hashMap.values()) {
            b bVar = aVar.d;
            if (bVar != null) {
                if (aVar.e != null) {
                    bVar.e();
                } else {
                    bVar.a(false, false);
                }
            }
        }
        bgVar.a(false);
    }

    public static /* synthetic */ void d(bg bgVar) {
        boolean b2 = b(bgVar.b);
        if (bgVar.i != b2) {
            bgVar.i = b2;
            Iterator<a> it = bgVar.e.values().iterator();
            while (it.hasNext()) {
                b bVar = it.next().d;
                if (bVar != null) {
                    bVar.b(b2);
                }
            }
        }
    }

    private static void b(MediaProjection mediaProjection) {
        try {
            Class.forName("com.tencent.liteav.audio.SystemLoopbackRecorder").getMethod("notifyMediaProjectionState", MediaProjection.class).invoke(null, mediaProjection);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            LiteavLog.e("VirtualDisplayManager", "fail to send media projection session " + e.getMessage());
        }
    }

    private static boolean b(Context context) {
        int rotation;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return windowManager == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == 0 || rotation == 2;
    }

    public final void a(Surface surface, int i, int i2, MediaProjection mediaProjection, b bVar) {
        this.d.b(bi.a(this, surface, i, i2, mediaProjection, bVar));
    }

    public final void a(Surface surface) {
        this.d.b(bj.a(this, surface));
    }

    private void a() {
        for (a aVar : this.e.values()) {
            if (aVar.e == null) {
                aVar.e = this.g.createVirtualDisplay("TXCScreenCapture", aVar.b, aVar.c, 1, 1, aVar.a, null, null);
                LiteavLog.i("VirtualDisplayManager", "create VirtualDisplay " + aVar.e);
                b bVar = aVar.d;
                if (bVar != null) {
                    bVar.a(true, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (this.e.isEmpty()) {
            if (z) {
                this.d.a(this.j, TimeUnit.SECONDS.toMillis(1L));
                return;
            }
            LiteavLog.i("VirtualDisplayManager", "Stop media projection session " + this.g);
            if (this.g != null) {
                b((MediaProjection) null);
                try {
                    this.g.unregisterCallback(this.k);
                    this.g.stop();
                } catch (Throwable th) {
                    LiteavLog.w("VirtualDisplayManager", "stop media projection session with exception ", th);
                }
                this.g = null;
            }
            com.tencent.liteav.base.util.s sVar = this.h;
            if (sVar != null) {
                sVar.a();
                this.h = null;
            }
        }
    }

    public final void a(MediaProjection mediaProjection) {
        this.d.a(bk.a(this, mediaProjection));
    }

    public static /* synthetic */ void a(bg bgVar, MediaProjection mediaProjection) {
        bgVar.f = false;
        if (mediaProjection == null) {
            HashMap hashMap = new HashMap(bgVar.e);
            bgVar.e.clear();
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                b bVar = ((a) it.next()).d;
                if (bVar != null) {
                    bVar.a(false, true);
                }
            }
            return;
        }
        LiteavLog.i("VirtualDisplayManager", "Got session ".concat(String.valueOf(mediaProjection)));
        bgVar.g = mediaProjection;
        mediaProjection.registerCallback(bgVar.k, bgVar.c);
        bgVar.a();
        com.tencent.liteav.base.util.s sVar = new com.tencent.liteav.base.util.s(Looper.getMainLooper(), bgVar.l);
        bgVar.h = sVar;
        sVar.a(50, 50);
        b(bgVar.g);
        bgVar.a(true);
    }

    public static /* synthetic */ void a(bg bgVar, Surface surface) {
        VirtualDisplay virtualDisplay;
        if (surface != null) {
            a remove = bgVar.e.remove(surface);
            if (remove != null && (virtualDisplay = remove.e) != null) {
                virtualDisplay.release();
                LiteavLog.i("VirtualDisplayManager", "VirtualDisplay released, " + remove.e);
            }
            bgVar.a(true);
        }
    }

    public static /* synthetic */ void a(bg bgVar, Surface surface, int i, int i2, MediaProjection mediaProjection, b bVar) {
        byte b2 = 0;
        if (surface == null) {
            LiteavLog.e("VirtualDisplayManager", "surface is null!");
            bVar.a(false, false);
            return;
        }
        a aVar = new a(b2);
        aVar.a = surface;
        aVar.b = i;
        aVar.c = i2;
        aVar.d = bVar;
        aVar.e = null;
        bgVar.e.put(surface, aVar);
        bgVar.d.c(bgVar.j);
        MediaProjection mediaProjection2 = bgVar.g;
        if (mediaProjection2 == null && mediaProjection == null) {
            if (bgVar.f) {
                return;
            }
            bgVar.f = true;
            Intent intent = new Intent(bgVar.b, (Class<?>) TXScreenCapture.TXScreenCaptureAssistantActivity.class);
            intent.addFlags(DownloadExpSwitchCode.BUGFIX_GETPACKAGEINFO_BY_UNZIP);
            bgVar.b.startActivity(intent);
            return;
        }
        if (mediaProjection != null && mediaProjection2 != mediaProjection) {
            LiteavLog.i("VirtualDisplayManager", "startVirtualDisplay with media projection:".concat(String.valueOf(mediaProjection)));
            bgVar.a(mediaProjection);
        } else {
            bgVar.a();
        }
    }
}
