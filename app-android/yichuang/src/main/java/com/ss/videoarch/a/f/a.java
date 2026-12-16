package com.ss.videoarch.a.f;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.a.a.b;
import com.ss.videoarch.a.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RetryProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    private static final SparseIntArray a;
    private static final SparseArray<String> b;
    private static final SparseArray<String> c;

    /* renamed from: d, reason: collision with root package name */
    private static final SparseArray<String> f1301d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC0057a f1302e;

    /* renamed from: f, reason: collision with root package name */
    private final long f1303f;

    /* renamed from: g, reason: collision with root package name */
    private long f1304g;
    private long h;
    private int i;
    private int j;
    private AtomicInteger k;
    private int l;
    private String m;
    private boolean n;
    private long o;
    private boolean p;
    private boolean q;
    private b r;
    private final Handler s;

    /* compiled from: RetryProcessor.java */
    /* renamed from: com.ss.videoarch.a.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0057a {
        void a();

        void a(com.ss.videoarch.a.a.a aVar);

        void a(boolean z);

        void b();
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        a = sparseIntArray;
        SparseArray<String> sparseArray = new SparseArray<>();
        b = sparseArray;
        SparseArray<String> sparseArray2 = new SparseArray<>();
        c = sparseArray2;
        SparseArray<String> sparseArray3 = new SparseArray<>();
        f1301d = sparseArray3;
        sparseIntArray.put(-100002, 3);
        sparseIntArray.put(-100006, 3);
        sparseIntArray.put(-100007, 3);
        sparseIntArray.put(-100008, 3);
        sparseIntArray.put(-100009, 3);
        sparseIntArray.put(-100013, 3);
        sparseIntArray.put(-100014, 3);
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_SETTING_URI_IS_NULL_ERROR, "media player: setting uri is null error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_SETTING_URI_IS_ERROR, "media player: setting uri is error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_URL_IS_NOT_MP4_ERROR, "media player: url is not mp4 error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_INVALID_INPUT_DATA_ERROR, "media player: invalid data error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_BAD_REQUEST_ERROR, "media player: http bad request error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_UNAUTHORIZED_ERROR, "media player: http unauthorized error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_FORBIDEN_ERROR, "media player: http forbidden error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_NOT_FOUND_ERROR, "media player: http not found error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_OTHER_4xx_ERROR, "media player: http other 4xx error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_SERVER_ERROR_ERROR, "media player: http server error");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_HTTP_CONTENT_TYPE_IS_NOT_VALID_ERROR, "media player: http content type invalid");
        sparseArray.put(MediaPlayer.MEDIA_INFO_HTTP_REDIRECT, "media info http redirect");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_TCP_FAILED_TO_RESOLVE_HOSTNAME_ERROR, "media player: tcp failed to resolve hostname");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_TCP_SEND_DATA_FAILED_ERROR, "media player: tcp send data failed");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_TCP_RECEIVE_DATA_FAILED_ERROR, "media player: tcp receive data failed");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_TCP_READ_NETWORK_TIMEOUT_ERROR, "media player: tcp read network timeout");
        sparseArray.put(MediaPlayer.MEDIA_PLAYER_TCP_WRITE_NETWORK_TIMEOUT_ERROR, "media player: tcp write network timeout");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_SETTING_IS_NULL_ERROR, "media player setting is null");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_START_DECODER_ERROR, "media player start decoder error");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_OPEN_DECODER_ERROR, "media player open decoder error");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_OPEN_OUTLET_ERROR, "media player open outlet error");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_START_OUTPUTER_ERROR, "media player start outputer error");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_START_OUTLET_ERROR, "media player start outlet error");
        sparseArray2.put(MediaPlayer.MEDIA_PLAYER_OPEN_DEVICE_ERROR, "media player open device error");
        sparseArray2.put(1, "android media player unknown");
        sparseArray3.put(-1, "not retry, report to application");
        sparseArray3.put(1, "try next url from live info");
        sparseArray3.put(2, "reset player");
    }

    public a(InterfaceC0057a interfaceC0057a, int i, long j, b bVar) {
        InterfaceC0057a interfaceC0057a2 = (InterfaceC0057a) ZeusTransformUtils.wrapperContextForParams(interfaceC0057a, InterfaceC0057a.class, "com.byted.broadcast.lite");
        this.h = 10000L;
        this.i = 5000;
        this.j = 50;
        this.k = new AtomicInteger(0);
        this.l = 7;
        this.m = null;
        this.n = false;
        this.o = 0L;
        this.p = false;
        this.q = false;
        this.s = new Handler(Looper.myLooper()) { // from class: com.ss.videoarch.a.f.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 10001:
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - a.this.f1304g < a.this.f1303f) {
                            a.this.c(-100015);
                            a.this.f1302e.a(false);
                            a.this.s.sendEmptyMessageDelayed(10001, a.this.h);
                            return;
                        } else {
                            HashMap hashMap = new HashMap();
                            hashMap.put("stallTime", Long.valueOf(currentTimeMillis - a.this.f1304g));
                            a.this.a(-1, new com.ss.videoarch.a.a.a(-100007, "Stall retry timeout", hashMap));
                            return;
                        }
                    case 10002:
                    case 10003:
                        a.this.a(2, (com.ss.videoarch.a.a.a) null);
                        return;
                    case 10004:
                        a.this.a(1, (com.ss.videoarch.a.a.a) null);
                        return;
                    default:
                        return;
                }
            }
        };
        this.f1302e = interfaceC0057a2;
        this.f1303f = i * 1000;
        this.h = j;
        this.k.set(0);
        this.r = bVar;
    }

    public int a() {
        return this.k.get();
    }

    public void a(String str) {
        this.m = str;
    }

    public void b() {
        this.q = true;
    }

    public void c() {
        this.q = false;
    }

    public void a(long j) {
        this.h = j;
    }

    public void a(int i) {
        this.j = i;
    }

    public void b(int i) {
        this.i = i;
    }

    public void d() {
        this.k.set(0);
        this.f1304g = 0L;
        this.l = 7;
        this.n = false;
        this.o = 0L;
        this.p = false;
        this.s.removeCallbacksAndMessages(null);
    }

    public void a(boolean z, boolean z2) {
        d.b("RetryProcessor", "onStall " + z);
        if (z) {
            this.f1304g = System.currentTimeMillis();
            if (z2) {
                this.f1302e.a(true);
                c(-100018);
            }
            if (this.s.hasMessages(10001)) {
                return;
            }
            this.s.sendEmptyMessageDelayed(10001, this.h);
            return;
        }
        d();
    }

    public void a(com.ss.videoarch.a.a.a aVar, boolean z) {
        int i;
        d.b("RetryProcessor", "onError error=" + aVar);
        if (this.q) {
            if (this.p && aVar.a == -100016) {
                return;
            }
            this.k.incrementAndGet();
            d.b("RetryProcessor", "current retry count:" + this.k.get());
            if (aVar.a != -100016) {
                this.p = true;
            }
            Map map = aVar.b;
            if (this.k.get() > this.j) {
                i = -1;
            } else if (aVar.a == -100003) {
                int i2 = 0;
                try {
                    i2 = ((Integer) ZeusTransformUtils.preCheckCast(map.get("internalCode"), Integer.class, "com.byted.broadcast.lite")).intValue();
                    aVar.a = i2;
                } catch (NumberFormatException unused) {
                    map.put("retryError", "error while get player internal error code");
                }
                SparseArray<String> sparseArray = b;
                if (sparseArray.indexOfKey(i2) >= 0) {
                    map.put("playErrorReason", sparseArray.get(i2));
                    i = 6;
                } else {
                    i = 3;
                }
                if (e()) {
                    if (this.k.get() > this.r.br) {
                        d.d("RetryProcessor", "rtc play fallback !!!!!");
                        i = 4;
                    } else {
                        d.c("RetryProcessor", "rtc retry later !!!!!");
                        i = 5;
                    }
                }
            } else {
                i = 3;
            }
            if (this.k.get() > 3 && this.m != null) {
                com.ss.videoarch.a.d.b.a().c(this.m);
            }
            this.r.z();
            if (this.k.get() == 1) {
                this.r.a(aVar.a, z);
            }
            a(i, aVar);
            a(aVar);
            c(aVar.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, com.ss.videoarch.a.a.a aVar) {
        d.b("RetryProcessor", "handleRetryForError action=" + i);
        switch (i) {
            case -1:
                d.a("RetryProcessor", "ACTION_REPORT_OUTSIDE");
                this.f1302e.a(aVar);
                return;
            case 0:
            default:
                return;
            case 1:
                d.b("RetryProcessor", "ACTION_NEXT_URL");
                this.f1302e.a();
                return;
            case 2:
                d.b("RetryProcessor", "ACTION_RESET_PLAYER");
                this.f1302e.a(false);
                return;
            case 3:
                d.b("RetryProcessor", "ACTION_RESET_LATER");
                if (this.s.hasMessages(10002)) {
                    return;
                }
                d.b("RETRY", "start " + this.k);
                this.s.sendEmptyMessageDelayed(10002, this.k.get() > 3 ? this.i : 0L);
                return;
            case 4:
                d.b("RetryProcessor", "ACTION_RTC_FALLBACK");
                this.f1302e.b();
                return;
            case 5:
                d.b("RetryProcessor", "ACTION_RTC_RESET_LATER start " + this.k + ", max retry count " + this.r.br + ",fallback threshold:" + this.r.bs + ", retry interval:" + this.r.bt);
                this.s.sendEmptyMessageDelayed(10003, (long) this.r.bt);
                return;
            case 6:
                d.b("RetryProcessor", "ACTION_NEXT_URL later");
                if (this.s.hasMessages(10004)) {
                    return;
                }
                d.b("RETRY", "start " + this.k);
                this.s.sendEmptyMessageDelayed(10004, this.k.get() > 3 ? this.i : 0L);
                return;
        }
    }

    public boolean e() {
        b bVar = this.r;
        if (bVar != null) {
            return bVar.D();
        }
        return false;
    }

    private void a(com.ss.videoarch.a.a.a aVar) {
        int i = this.l - 1;
        this.l = i;
        if (i >= 0) {
            this.r.a(aVar.a, aVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        boolean z = this.n;
        if (!z || (z && System.currentTimeMillis() - this.o >= 1000)) {
            this.r.d(i);
            this.r.b(i);
            this.n = true;
            this.o = System.currentTimeMillis();
        }
    }
}
