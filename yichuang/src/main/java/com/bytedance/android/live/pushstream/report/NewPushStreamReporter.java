package com.bytedance.android.live.pushstream.report;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: NewPushStreamReporter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020)2\u0006\u0010*\u001a\u00020\fH\u0002J\"\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\b\u00103\u001a\u00020)H\u0016J\u0012\u00104\u001a\u00020)2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00107\u001a\u00020)2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u00108\u001a\u00020)H\u0016J\u0010\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020\fH\u0016J\"\u0010;\u001a\u00020)2\u0006\u0010*\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001a\u0010<\u001a\u00020)2\u0006\u0010:\u001a\u00020\f2\b\b\u0002\u00105\u001a\u000206H\u0002J\"\u0010=\u001a\u00020)2\u0006\u0010*\u001a\u00020\f2\u0006\u0010>\u001a\u00020\f2\b\b\u0002\u00105\u001a\u000206H\u0002J\b\u0010?\u001a\u00020)H\u0016R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006@"}, d2 = {"Lcom/bytedance/android/live/pushstream/report/NewPushStreamReporter;", "Lcom/bytedance/android/live/pushstream/report/IPushStreamReport;", "Landroid/os/Handler$Callback;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "statusResultListener", "Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;", "interval", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;J)V", "DEFAULT_INTERVAL", "MSG_STATUS_SCHEDULE", "", "ROOM_FINISH", "ROOM_HIDE", "ROOM_PAUSE", "ROOM_PLAYING", "ROOM_PREPARE", "mDebug", "", "mHandler", "Landroid/os/Handler;", "mInteralStatus", "mPauseLiveDisposable", "Lio/reactivex/disposables/Disposable;", "mReportInterval", "mResumeLiveDisposable", "mStartLiveDisposable", "mStarted", "mStatus", "mStopLiveDisposable", "mSubscribe", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "getStatusResultListener", "()Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;", "setStatusResultListener", "(Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;)V", "handleError", "", "status", "throwable", "", "handleMessage", "msg", "Landroid/os/Message;", "handleResult", "monitorRoomFinishStatus", "isFinish", "onHide", "onPause", "source", "", "onResume", "onStart", "onStop", "reason", "reportStatus", "sendStatus", "setStatus", "code", "stopReport", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.report.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewPushStreamReporter implements Handler.Callback, IPushStreamReport {
    private final boolean a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final long h;
    private Handler i;
    private boolean j;
    private long k;
    private int l;
    private int m;
    private Disposable n;
    private Room o;
    private com.bytedance.android.live.pushstream.report.b p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewPushStreamReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.report.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final a a = new a();

        a() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewPushStreamReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.pushstream.report.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    public NewPushStreamReporter(Room room, com.bytedance.android.live.pushstream.report.b bVar, long j) {
        com.bytedance.android.live.pushstream.report.b bVar2 = (com.bytedance.android.live.pushstream.report.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.report.b.class, "com.byted.broadcast.lite");
        l.d(room, "room");
        this.o = room;
        this.p = bVar2;
        IService a2 = e.a(IHostContext.class);
        l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
        this.a = ((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isLocalTest();
        this.b = 1;
        this.c = 2;
        this.d = 3;
        this.e = 4;
        this.f = 5;
        this.g = 102;
        this.h = 5000L;
        this.l = 1;
        this.m = 2;
        this.i = new Handler((Handler.Callback) ZeusTransformUtils.preCheckCast(this, Handler.Callback.class, "com.byted.broadcast.lite"));
        this.k = j <= 0 ? 5000L : j;
    }

    public /* synthetic */ NewPushStreamReporter(Room room, com.bytedance.android.live.pushstream.report.b bVar, long j, int i, g gVar) {
        this(room, (com.bytedance.android.live.pushstream.report.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.report.b.class, "com.byted.broadcast.lite"), (i & 4) != 0 ? 0L : j);
    }

    @Override // com.bytedance.android.live.pushstream.report.IPushStreamReport
    public void a() {
        if (this.j) {
            return;
        }
        this.l = this.c;
        a(this, 0, null, 2, null);
        this.j = true;
    }

    @Override // com.bytedance.android.live.pushstream.report.IPushStreamReport
    public void a(String str) {
        if (this.j) {
            int i = this.c;
            if (str == null) {
                str = "";
            }
            a(i, 0, str);
        }
    }

    @Override // com.bytedance.android.live.pushstream.report.IPushStreamReport
    public void b(String str) {
        if (this.j) {
            int i = this.d;
            if (str == null) {
                str = "";
            }
            a(i, 0, str);
        }
    }

    @Override // com.bytedance.android.live.pushstream.report.IPushStreamReport
    public void a(int i) {
        if (this.j) {
            Handler handler = this.i;
            if (handler != null) {
                handler.removeMessages(this.g);
            }
            this.j = false;
            a(this, this.e, i, null, 4, null);
        }
    }

    @Override // com.bytedance.android.live.pushstream.report.IPushStreamReport
    public void b() {
        Disposable disposable = this.n;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        disposable.dispose();
    }

    static /* synthetic */ void a(NewPushStreamReporter newPushStreamReporter, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = "";
        }
        newPushStreamReporter.a(i, i2, str);
    }

    private final void a(int i, int i2, String str) {
        this.l = i;
        a(i2, str);
    }

    static /* synthetic */ void a(NewPushStreamReporter newPushStreamReporter, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        newPushStreamReporter.a(i, str);
    }

    private final void a(int i, String str) {
        Handler handler;
        Handler handler2 = this.i;
        if (handler2 != null) {
            handler2.removeMessages(this.g);
        }
        this.n = ((StatusApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(StatusApi.class), StatusApi.class, "com.byted.broadcast.lite")).sendStatus(this.o.getId(), this.l, this.o.getStreamId(), i, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
        if (this.a) {
            c.a("send status:" + this.l + " reason:" + i);
        }
        if (this.e == this.l || this.m == this.f || (handler = this.i) == null) {
            return;
        }
        handler.sendEmptyMessageDelayed(this.g, this.k);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        l.d(msg, "msg");
        if (this.g != msg.what) {
            return true;
        }
        a(this, 0, null, 2, null);
        return true;
    }

    @Override // com.bytedance.android.live.pushstream.report.IPushStreamReport
    public void c() {
        if (this.j) {
            Handler handler = this.i;
            if (handler != null) {
                handler.removeMessages(this.g);
            }
            this.j = false;
            this.m = this.f;
            a(this, 0, null, 2, null);
        }
    }
}
