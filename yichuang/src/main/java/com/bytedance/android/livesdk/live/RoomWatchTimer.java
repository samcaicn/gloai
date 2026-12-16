package com.bytedance.android.livesdk.live;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoomWatchTimer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0007J\b\u0010\u0013\u001a\u00020\u000eH\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/live/RoomWatchTimer;", "Landroidx/lifecycle/LifecycleObserver;", "interval", "", "times", "token", "", "(IILjava/lang/String;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "hasReportFinished", "", "hasReportTimes", "logTaskFinished", "", "logTime", "aLong", "", "onTimingStart", "onTimingStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomWatchTimer implements LifecycleObserver {
    private int a;
    private Disposable b;
    private boolean c;
    private final int d;
    private final int e;
    private final String f;

    /* compiled from: RoomWatchTimer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "aLong", "", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            RoomWatchTimer roomWatchTimer = RoomWatchTimer.this;
            if (l == null) {
                l.a();
            }
            roomWatchTimer.a(l.longValue());
        }
    }

    public RoomWatchTimer(int i, int i2, String str) {
        l.d(str, "token");
        this.d = i;
        this.e = i2;
        this.f = str;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onTimingStart() {
        this.b = com.bytedance.android.livesdk.utils.c.b.a(this.a, (this.e * this.d) - r0, 0L, 1L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).doOnComplete((Action) ZeusTransformUtils.preCheckCast(new a(), Action.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: RoomWatchTimer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements Action {
        a() {
        }

        public final void run() {
            if (RoomWatchTimer.this.c) {
                return;
            }
            RoomWatchTimer.this.a();
            RoomWatchTimer.this.c = true;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onTimingStop() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        IHostAction iHostAction = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite");
        int i = this.d;
        int i2 = this.e;
        iHostAction.reportTask(i, i2, this.f, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        this.a = (int) j;
        if (j != 0) {
            int i = this.d;
            if (j % i == 0) {
                ((IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).reportTask(this.d, this.e, this.f, (int) (j / i));
            }
        }
    }
}
