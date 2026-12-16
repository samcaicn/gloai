package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ShortTouchLazyShowController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u0011J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\rH\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTouchLazyShowController;", "", "shortTermIndicatorManager", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorManager;", "(Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorManager;)V", "TAG", "", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "delayIcons", "Ljava/util/Vector;", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "highPriorityShortTerms", "", "getShortTermIndicatorManager", "()Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorManager;", "addHighPriorityShortTerm", "", "type", "canAdd", "", "icon", "clear", "hasHighPriorityShortTerm", "isInHighPriorityShortTerms", "loadShortTermIcon", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShortTouchLazyShowController {
    private final String a;
    private final Vector<Integer> b;
    private final Vector<ShortTermIcon> c;
    private final CompositeDisposable d;
    private final ShortTermIndicatorManager e;

    /* compiled from: ShortTouchLazyShowController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ShortTouchLazyShowController.this.c();
        }
    }

    public ShortTouchLazyShowController(ShortTermIndicatorManager shortTermIndicatorManager) {
        l.d(shortTermIndicatorManager, "shortTermIndicatorManager");
        this.e = shortTermIndicatorManager;
        this.a = "ShortTouchLazyShowController";
        this.b = new Vector<>();
        this.c = new Vector<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        compositeDisposable.add(Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public final void a(int i) {
        this.b.add(Integer.valueOf(i));
    }

    public final void a() {
        this.b.clear();
    }

    private final boolean b(int i) {
        return this.b.contains(Integer.valueOf(i));
    }

    private final boolean b() {
        return this.b.size() > 0;
    }

    public final boolean a(ShortTermIcon shortTermIcon) {
        l.d(shortTermIcon, "icon");
        if (!b()) {
            return true;
        }
        if (b(shortTermIcon.getTypeId())) {
            new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
            return true;
        }
        this.c.add(shortTermIcon);
        return false;
    }

    /* compiled from: ShortTouchLazyShowController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ShortTouchLazyShowController.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.b.clear();
        if (this.c.size() == 0) {
            return;
        }
        try {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ShortTermIcon shortTermIcon = (ShortTermIcon) ZeusTransformUtils.preCheckCast(it.next(), ShortTermIcon.class, "com.byted.broadcast.lite");
                ShortTermIndicatorManager shortTermIndicatorManager = this.e;
                l.b(shortTermIcon, "it");
                shortTermIndicatorManager.add(shortTermIcon);
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
