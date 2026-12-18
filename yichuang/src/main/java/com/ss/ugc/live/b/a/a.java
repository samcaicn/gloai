package com.ss.ugc.live.b.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.b.a.c_.b;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.e;
import com.ss.ugc.live.b.a.c_.f;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MessageManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends HandlerThread implements d, f {
    private volatile long A;
    private volatile long B;
    private int C;
    private AtomicInteger D;
    private String E;
    private long F;
    private ArrayList<String> G;
    private f H;
    private b.a I;
    private volatile Handler a;
    private volatile Handler b;
    private com.ss.ugc.live.b.a.c_.b c;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f1217d;

    /* renamed from: e, reason: collision with root package name */
    private final List<com.ss.ugc.live.b.a.a_.b> f1218e;

    /* renamed from: f, reason: collision with root package name */
    private final List<com.ss.ugc.live.b.a.c_.a> f1219f;

    /* renamed from: g, reason: collision with root package name */
    private final List<e> f1220g;
    private final List<Long> h;
    private final SparseArray<Set<g>> i;
    private final com.ss.ugc.live.b.a.b_.a j;
    private final long[] k;
    private int l;
    private com.ss.ugc.live.b.a.c_.c m;
    private volatile boolean n;
    private volatile boolean o;
    private int p;
    private volatile boolean q;
    private volatile long r;
    private volatile int s;
    private volatile long t;
    private volatile String u;
    private long v;
    private volatile boolean w;
    private volatile boolean x;
    private volatile long y;
    private volatile c z;

    static /* synthetic */ int j(a aVar) {
        int i = aVar.p;
        aVar.p = i + 1;
        return i;
    }

    static /* synthetic */ int m(a aVar) {
        int i = aVar.C;
        aVar.C = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.ugc.live.b.a.a_.d dVar) {
        try {
            String str = new String(dVar.b());
            long j = this.F;
            long e2 = dVar.e();
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = currentTimeMillis - j;
            Log.d("LiveMessageManager", "sendPacketTime = " + j + ", serverTime = " + e2 + ", receivePacketTime = " + currentTimeMillis + ", serverTimeGap = " + (((j2 / 2) + e2) - currentTimeMillis));
            if (TextUtils.equals(str, this.E) && currentTimeMillis > j && j > 0 && e2 > 0 && e2 >= currentTimeMillis && j2 <= 1000) {
                long j3 = (e2 + (j2 / 2)) - currentTimeMillis;
                com.ss.ugc.live.b.a.c_.b bVar = this.c;
                if (bVar != null) {
                    bVar.a(j3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(com.ss.ugc.live.b.a.a_.a aVar) {
        super("LiveMessageManager");
        this.f1217d = 0;
        this.f1218e = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f1219f = copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.f1220g = copyOnWriteArrayList2;
        this.h = new ArrayList();
        this.i = new SparseArray<>();
        com.ss.ugc.live.b.a.b_.a aVar2 = new com.ss.ugc.live.b.a.b_.a(this);
        this.j = aVar2;
        this.k = new long[5];
        this.l = 0;
        this.s = 1;
        this.t = 0L;
        this.u = "0";
        this.y = 3000L;
        this.z = c.HTTP;
        this.B = 10L;
        this.C = 0;
        this.D = new AtomicInteger(0);
        this.F = 0L;
        this.G = new ArrayList<>();
        this.I = new b.a() { // from class: com.ss.ugc.live.b.a.a_.1
            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void a(com.ss.ugc.live.b.a.a_.e eVar) {
                a.this.x = false;
                a.this.p = 0;
                if (a.this.f1217d != 2 || a.this.a == null) {
                    return;
                }
                a.this.u = eVar.a;
                a.this.r = eVar.b;
                a.this.t = eVar.c;
                a.this.B = Math.max(10L, eVar.h);
                Log.d("LiveMessageManager", "onDetermineMessageStrategy, cursor: " + a.this.u + ", fetch_interval: " + a.this.r + ", timestamp: " + a.this.t + ", size: " + (eVar.f1227d == null ? 0L : eVar.f1227d.size()) + ", heartbeat duration is " + a.this.B);
                if (eVar.f1229f == 1) {
                    if (a.this.b != null) {
                        Log.d("LiveMessageManager", "onDetermineMessageStrategy, use ws, start connect to ws, server route params is " + eVar.a());
                        a.this.z = c.WS;
                        b(eVar.f1227d, eVar.f1228e);
                        a.this.b.obtainMessage(105, eVar.f1230g).sendToTarget();
                        return;
                    }
                    return;
                }
                Log.d("LiveMessageManager", "onDetermineMessageStrategy, use http");
                a.this.z = c.HTTP;
                a(eVar.f1227d, eVar.f1228e);
            }

            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void b(com.ss.ugc.live.b.a.a_.e eVar) {
                a.this.x = false;
                a.this.p = 0;
                if (a.this.f1217d != 2 || a.this.a == null) {
                    return;
                }
                a.this.u = eVar.a;
                a.this.r = eVar.b;
                a.this.t = eVar.c;
                Log.d("LiveMessageManager", "onApiSuccess, cursor: " + a.this.u + ", fetch_interval: " + a.this.r + ", timestamp: " + a.this.t + ", size: " + (eVar.f1227d == null ? 0L : eVar.f1227d.size()));
                a(eVar.f1227d, eVar.f1228e);
            }

            private void a(List<com.ss.ugc.live.b.a.a_.b> list, long j) {
                b((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), j);
                c();
            }

            private void b(List<com.ss.ugc.live.b.a.a_.b> list, long j) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                if (a.this.q) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        com.ss.ugc.live.b.a.a_.b bVar = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
                        if (bVar.needMonitor()) {
                            a.this.h.add(Long.valueOf(bVar.getMessageId()));
                        }
                    }
                    a.this.a.obtainMessage(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHECK_INFO, arrayList).sendToTarget();
                }
                a.this.a.sendMessageDelayed(a.this.a.obtainMessage(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_SHORT_SEEK, list2), j);
            }

            private void c() {
                if (a.this.b != null) {
                    long j = a.this.r > 0 ? a.this.r : 1000L;
                    Log.d("LiveMessageManager", "call api after " + j);
                    a.this.b.sendEmptyMessageDelayed(103, j);
                }
            }

            private void c(List<com.ss.ugc.live.b.a.a_.b> list, long j) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                a.this.a.sendMessageDelayed(a.this.a.obtainMessage(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_SHORT_SEEK, list2), j);
            }

            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void a(Exception exc) {
                a.this.x = false;
                if (a.this.f1217d != 2 || a.this.b == null) {
                    return;
                }
                a.j(a.this);
                long j = a.this.p > 3 ? 5000L : a.this.p * 1000;
                Log.e("LiveMessageManager", "onApiError: " + exc.toString() + ". failed count: " + a.this.p + ", retry after " + j);
                a.this.b.sendEmptyMessageDelayed(103, j);
            }

            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void a() {
                Log.d("LiveMessageManager", "onWebSocketConnected");
                a.this.h.clear();
                a.this.c();
                a.this.i();
            }

            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void b() {
                a.m(a.this);
                Log.d("LiveMessageManager", "onWebSocketDisconnected， ws connect failed count is " + a.this.C);
                a.this.d();
                if (a.this.C >= 3) {
                    a.this.a("retry_count_over");
                } else {
                    d();
                }
            }

            private void d() {
                if (a.this.b != null) {
                    if (a.this.c != null) {
                        a.this.c.c("ws_disconnect_re_determine");
                    }
                    if (a.this.b.hasMessages(109)) {
                        return;
                    }
                    long j = a.this.r > 0 ? a.this.r : 1000L;
                    Log.d("LiveMessageManager", "re determine message strategy " + j);
                    a.this.b.sendEmptyMessageDelayed(109, j);
                }
            }

            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void a(com.ss.ugc.live.b.a.a_.d dVar) {
                if (a.this.f1217d != 2 || a.this.b == null || dVar == null) {
                    return;
                }
                Log.d("LiveMessageManager", "onWebSocketMessage: payload type is " + dVar.a());
                if (TextUtils.equals(dVar.a(), "msg")) {
                    a.this.v = System.currentTimeMillis();
                    a.this.b.obtainMessage(AVMDLDataLoader.KeyIsSetLiveListener, dVar).sendToTarget();
                } else if (TextUtils.equals(dVar.a(), "close")) {
                    Log.d("LiveMessageManager", "onWebSocketMessage: payload type is close, fallback to http");
                    a.this.a("service_close_cmd");
                } else if (TextUtils.equals(dVar.a(), "hb")) {
                    a.this.a(dVar);
                }
            }

            @Override // com.ss.ugc.live.b.a.c_.b.a
            public void c(com.ss.ugc.live.b.a.a_.e eVar) {
                if (a.this.f1217d != 2 || a.this.b == null || eVar == null) {
                    return;
                }
                Log.d("LiveMessageManager", "onWebSocketPayloadDecoded");
                a.this.u = eVar.a;
                a.this.r = eVar.b;
                a.this.t = eVar.c;
                a.this.B = Math.max(10L, eVar.h);
                Log.d("LiveMessageManager", "onWebSocketPayloadDecoded, cursor: " + a.this.u + ", fetch_interval: " + a.this.r + ", timestamp: " + a.this.t + ", size: " + eVar.f1227d.size() + ", heartbeat duration is " + a.this.B);
                c(eVar.f1227d, eVar.f1228e);
                if (TextUtils.equals(eVar.k, "msg") && eVar.i) {
                    Log.d("LiveMessageManager", "onWebSocketPayloadDecoded, need send ack: " + eVar.b());
                    a.this.b.obtainMessage(108, eVar).sendToTarget();
                }
            }
        };
        this.a = new Handler(Looper.getMainLooper()) { // from class: com.ss.ugc.live.b.a.a_.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                a.this.a(message);
            }
        };
        this.m = aVar.b();
        copyOnWriteArrayList.add(aVar2);
        copyOnWriteArrayList.addAll(aVar.c());
        copyOnWriteArrayList2.addAll(aVar.d());
        this.H = aVar.i();
        com.ss.ugc.live.b.a.c_.b a = aVar.a();
        this.c = a;
        if (a != null) {
            a.a(this.I);
        }
        this.n = aVar.f();
        this.o = aVar.e();
        this.q = aVar.g();
        this.A = aVar.h();
        Log.d("LiveMessageManager", "mEnableSmoothlyDispatch: " + this.n);
        Log.d("LiveMessageManager", "mEnablePriority: " + this.o);
        Log.d("LiveMessageManager", "mFallbackWaitDuration: " + this.A);
        this.w = this.n || this.o;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        this.b = new Handler(getLooper()) { // from class: com.ss.ugc.live.b.a.a_.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                a.this.b(message);
            }
        };
        this.b.sendEmptyMessage(101);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        switch (message.what) {
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_SHORT_SEEK /* 201 */:
                if (this.f1217d != 2) {
                    return;
                }
                List list = (List) ZeusTransformUtils.preCheckCast(message.obj, List.class, "com.byted.broadcast.lite");
                Log.d("LiveMessageManager", "main thread receive message list, size is " + list.size());
                if (!this.w) {
                    Log.d("LiveMessageManager", "don't need enqueue message, directly dispatch messages");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        c((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
                    }
                    return;
                }
                Log.d("LiveMessageManager", "add message list to message queue, size is " + list.size());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    b((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
                }
                long currentTimeMillis = System.currentTimeMillis() - this.v;
                if (currentTimeMillis > 0) {
                    long[] jArr = this.k;
                    int i = this.l;
                    jArr[i] = currentTimeMillis;
                    int i2 = i + 1;
                    this.l = i2;
                    if (i2 > 4) {
                        this.l = 0;
                    }
                }
                e();
                b(false);
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CHECK_INFO /* 202 */:
                if (this.f1217d != 2) {
                    return;
                }
                com.ss.ugc.live.b.a.a_.b bVar = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(message.obj, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
                Log.d("LiveMessageManager", "main thread receive single message");
                if (!this.w) {
                    Log.d("LiveMessageManager", "don't need enqueue message, directly dispatch message");
                    c(bVar);
                    return;
                } else {
                    Log.d("LiveMessageManager", "add single message to message queue");
                    b(bVar);
                    b(false);
                    return;
                }
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHECK_INFO /* 203 */:
                this.h.addAll((List) ZeusTransformUtils.preCheckCast(message.obj, List.class, "com.byted.broadcast.lite"));
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_CODE /* 204 */:
                this.h.add((Long) ZeusTransformUtils.preCheckCast(message.obj, Long.class, "com.byted.broadcast.lite"));
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_ID /* 205 */:
                if (this.f1217d != 2) {
                    return;
                }
                int size = this.f1218e.size();
                Log.d("LiveMessageManager", "before dispatch, message queue size is " + this.f1218e.size());
                if (this.n && size > this.s) {
                    size = this.s;
                }
                List<com.ss.ugc.live.b.a.a_.b> subList = this.f1218e.subList(0, size);
                Iterator<com.ss.ugc.live.b.a.a_.b> it3 = subList.iterator();
                while (it3.hasNext()) {
                    com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(it3.next(), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
                    if (bVar2 != null) {
                        c(bVar2);
                    }
                }
                subList.clear();
                Log.d("LiveMessageManager", "after dispatch, message queue size is " + this.f1218e.size());
                if (this.f1218e.size() > 0) {
                    b(true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private void e() {
        if (this.n) {
            int size = this.f1218e.size();
            Log.d("LiveMessageManager", "message queue size is: " + this.f1218e.size());
            long f2 = this.r + f();
            if (f2 < 200) {
                f2 = 200;
            }
            int i = (int) ((f2 + 100) / 200);
            Log.d("LiveMessageManager", "expect dispatch count: " + i);
            if (size / i >= 1) {
                this.s = (size + (i / 2)) / i;
            } else {
                this.s = 1;
            }
            Log.d("LiveMessageManager", "next time dispatch size: " + this.s);
            return;
        }
        this.s = 1;
    }

    private long f() {
        long j = 0;
        for (long j2 : this.k) {
            if (j2 > j) {
                j = j2;
            }
        }
        Log.d("LiveMessageManager", "maxTime: " + j);
        if (j > 0) {
            return j;
        }
        return 200L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        com.ss.ugc.live.b.a.c_.b bVar;
        switch (message.what) {
            case 101:
                if (this.f1217d == 2) {
                    return;
                }
                Log.d("LiveMessageManager", "start message manager");
                this.f1217d = 2;
                com.ss.ugc.live.b.a.c_.b bVar2 = this.c;
                if (bVar2 != null) {
                    bVar2.a();
                }
                g();
                return;
            case 102:
            case 104:
                Log.d("LiveMessageManager", "stop message manager");
                if (message.what == 104) {
                    this.u = "0";
                }
                this.b.removeCallbacksAndMessages(null);
                this.a.removeCallbacksAndMessages(null);
                if (this.f1217d == 2 && (bVar = this.c) != null) {
                    bVar.b();
                    this.c.c("stop_message");
                }
                this.f1217d = 3;
                return;
            case 103:
                if (this.f1217d == 2) {
                    h();
                    return;
                }
                return;
            case 105:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                this.c.a((Map) ZeusTransformUtils.preCheckCast(message.obj, Map.class, "com.byted.broadcast.lite"), this.u);
                a(this.y, "ws_connect_timeout");
                return;
            case AVMDLDataLoader.KeyIsQuickGetCacheSize /* 106 */:
                if (this.f1217d == 2) {
                    a((String) ZeusTransformUtils.preCheckCast(message.obj, String.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case AVMDLDataLoader.KeyIsSetLiveListener /* 107 */:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                this.c.a((com.ss.ugc.live.b.a.a_.d) ZeusTransformUtils.preCheckCast(message.obj, com.ss.ugc.live.b.a.a_.d.class, "com.byted.broadcast.lite"));
                return;
            case 108:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                com.ss.ugc.live.b.a.a_.e eVar = (com.ss.ugc.live.b.a.a_.e) ZeusTransformUtils.preCheckCast(message.obj, com.ss.ugc.live.b.a.a_.e.class, "com.byted.broadcast.lite");
                this.c.a(SchedulerSupport.NONE, "ack", eVar.j.getBytes(), eVar.l, eVar.l);
                return;
            case 109:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                g();
                return;
            case 110:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                int incrementAndGet = this.D.incrementAndGet();
                String valueOf = String.valueOf(incrementAndGet);
                this.E = valueOf;
                this.F = System.currentTimeMillis();
                Log.d("LiveMessageManager", "send heartbeat packet: seqId is " + valueOf);
                long j = (long) incrementAndGet;
                this.c.a(SchedulerSupport.NONE, "hb", valueOf.getBytes(), j, j);
                i();
                return;
            case 111:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                this.c.b((com.ss.ugc.live.b.a.a_.d) ZeusTransformUtils.preCheckCast(message.obj, com.ss.ugc.live.b.a.a_.d.class, "com.byted.broadcast.lite"));
                return;
            case 112:
                if (this.f1217d != 2 || this.c == null) {
                    return;
                }
                com.ss.ugc.live.b.a.a_.e eVar2 = (com.ss.ugc.live.b.a.a_.e) ZeusTransformUtils.preCheckCast(message.obj, com.ss.ugc.live.b.a.a_.e.class, "com.byted.broadcast.lite");
                this.c.a(SchedulerSupport.NONE, "frontier_ack", eVar2.j.getBytes(), eVar2.l, eVar2.l);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.c != null) {
            Log.d("LiveMessageManager", "switchToHttp");
            c();
            this.z = c.HTTP;
            this.c.c(str);
            this.b.sendEmptyMessage(103);
        }
    }

    private void b(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (this.o) {
            int size = this.f1218e.size();
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (bVar2.getPriority() >= ((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(this.f1218e.get(i), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite")).getPriority()) {
                    this.f1218e.add(i, bVar2);
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return;
            }
            this.f1218e.add(bVar2);
            return;
        }
        this.f1218e.add(bVar2);
    }

    private void b(boolean z) {
        if (this.f1217d != 2 || this.a == null || this.a.hasMessages(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_ID)) {
            return;
        }
        if (!this.n || !z) {
            this.a.sendEmptyMessage(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_ID);
        } else {
            this.a.sendEmptyMessageDelayed(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_ID, 200L);
        }
    }

    private void g() {
        if (this.c == null || this.x) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cursor", this.u);
        hashMap.put("user_id", String.valueOf(this.c.e()));
        if (!this.G.isEmpty()) {
            hashMap.put("frontier_ack", TextUtils.join(",", this.G));
            this.G.clear();
        }
        Log.d("LiveMessageManager", "first call api, to determine message strategy");
        this.v = System.currentTimeMillis();
        this.x = true;
        this.c.a(hashMap);
    }

    private void h() {
        if (this.c == null || this.x) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cursor", this.u);
        hashMap.put("user_id", String.valueOf(this.c.e()));
        if (this.q) {
            if (this.t > 0) {
                hashMap.put("fetch_time", String.valueOf(this.t));
            }
            if (this.h.size() > 0) {
                int size = this.h.size();
                StringBuilder sb = new StringBuilder(size * 20);
                sb.append(this.h.get(0));
                for (int i = 1; i < size; i++) {
                    sb.append(",");
                    sb.append(this.h.get(i));
                }
                hashMap.put("ack_ids", sb.toString());
                this.h.clear();
            }
        }
        if (!this.G.isEmpty()) {
            hashMap.put("frontier_ext", TextUtils.join(",", this.G));
            this.G.clear();
        }
        Log.d("LiveMessageManager", "call api");
        this.v = System.currentTimeMillis();
        this.x = true;
        this.c.b(hashMap);
    }

    private void c(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        Iterator<com.ss.ugc.live.b.a.c_.a> it = this.f1219f.iterator();
        while (it.hasNext()) {
            if (((com.ss.ugc.live.b.a.c_.a) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.live.b.a.c_.a.class, "com.byted.broadcast.lite")).a(bVar2)) {
                Iterator<e> it2 = this.f1220g.iterator();
                while (it2.hasNext()) {
                    ((e) ZeusTransformUtils.preCheckCast(it2.next(), e.class, "com.byted.broadcast.lite")).a(bVar2);
                }
                return;
            }
        }
        d(bVar2);
    }

    private void d(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.i.get(bVar2.getIntType()), Set.class, "com.byted.broadcast.lite");
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((g) ZeusTransformUtils.preCheckCast(it.next(), g.class, "com.byted.broadcast.lite")).onMessage(bVar2);
        }
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a(int i, g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        if (gVar2 == null) {
            return;
        }
        Set<g> set = (Set) ZeusTransformUtils.preCheckCast(this.i.get(i), Set.class, "com.byted.broadcast.lite");
        if (set == null) {
            set = new CopyOnWriteArraySet<>();
            this.i.put(i, set);
        }
        set.add(gVar2);
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void b(int i, g gVar) {
        Set set;
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        if (gVar2 == null || (set = (Set) ZeusTransformUtils.preCheckCast(this.i.get(i), Set.class, "com.byted.broadcast.lite")) == null || set.isEmpty()) {
            return;
        }
        set.remove(gVar2);
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a(g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        if (gVar2 == null) {
            return;
        }
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            Set set = (Set) ZeusTransformUtils.preCheckCast(this.i.valueAt(i), Set.class, "com.byted.broadcast.lite");
            if (set != null) {
                set.remove(gVar2);
            }
        }
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a() {
        if (this.f1217d == 2 || this.f1217d == 1) {
            return;
        }
        if (getLooper() == null) {
            this.f1217d = 1;
            start();
        } else if (this.b != null) {
            this.b.sendEmptyMessage(101);
        }
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a(boolean z) {
        if (z) {
            this.j.a();
        }
        if (getLooper() == null || this.b == null) {
            return;
        }
        this.b.sendEmptyMessage(z ? 104 : 102);
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void b() {
        this.f1217d = 4;
        if (getLooper() != null) {
            if (this.b != null) {
                this.b.removeCallbacksAndMessages(null);
            }
            if (this.a != null) {
                this.a.removeCallbacksAndMessages(null);
            }
            quit();
        }
        com.ss.ugc.live.b.a.c_.b bVar = this.c;
        if (bVar != null) {
            bVar.c("release");
            this.c.c();
            this.c.a((b.a) null);
        }
        this.h.clear();
        this.f1218e.clear();
        this.f1220g.clear();
        this.f1219f.clear();
        this.i.clear();
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a(com.ss.ugc.live.b.a.a_.b bVar) {
        a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), false);
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a(com.ss.ugc.live.b.a.a_.b bVar, boolean z) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        if (z) {
            d(bVar2);
        } else {
            c(bVar2);
        }
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void a(e eVar) {
        this.f1220g.add((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.ugc.live.b.a.c_.d
    public void b(e eVar) {
        this.f1220g.remove((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
    }

    public void a(long j, String str) {
        if (this.f1217d != 2) {
            return;
        }
        com.ss.ugc.live.b.a.c_.b bVar = this.c;
        if ((bVar == null || !bVar.d()) && this.b != null) {
            Log.d("LiveMessageManager", "trigger fallback timer");
            c();
            this.b.sendMessageDelayed(this.b.obtainMessage(AVMDLDataLoader.KeyIsQuickGetCacheSize, str), j);
        }
    }

    public void c() {
        if (this.b == null || !this.b.hasMessages(AVMDLDataLoader.KeyIsQuickGetCacheSize)) {
            return;
        }
        this.b.removeMessages(AVMDLDataLoader.KeyIsQuickGetCacheSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f1217d != 2) {
            return;
        }
        com.ss.ugc.live.b.a.c_.b bVar = this.c;
        if ((bVar == null || bVar.d()) && this.b != null) {
            Log.d("LiveMessageManager", "trigger heartbeat timer");
            d();
            this.b.sendMessageDelayed(this.b.obtainMessage(110), this.B * 1000);
        }
    }

    public void d() {
        if (this.b == null || !this.b.hasMessages(110)) {
            return;
        }
        this.b.removeMessages(110);
    }

    @Override // com.ss.ugc.live.b.a.c_.f
    public void a(long j, int i, int i2, long j2) {
        f fVar = this.H;
        if (fVar != null) {
            fVar.a(j, i, i2, j2);
        }
    }
}
