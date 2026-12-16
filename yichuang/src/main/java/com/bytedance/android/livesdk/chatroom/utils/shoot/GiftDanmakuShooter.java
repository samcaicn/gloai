package com.bytedance.android.livesdk.chatroom.utils.shoot;

import android.util.Log;
import com.bytedance.android.livesdk.chatroom.event.GiftDanmakuEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: GiftDanmakuShooter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\u000e\u001a&\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010 \u0011*\u0012\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/shoot/GiftDanmakuShooter;", "Lcom/bytedance/android/livesdk/chatroom/utils/shoot/DanmakuShooter;", "Lcom/bytedance/android/livesdk/chatroom/event/GiftDanmakuEvent;", "danmakuReceiver", "Lcom/bytedance/android/livesdk/chatroom/utils/shoot/IDanmakuReceiver;", "(Lcom/bytedance/android/livesdk/chatroom/utils/shoot/IDanmakuReceiver;)V", "selfGiftDanmakuEvents", "Ljava/util/LinkedHashMap;", "", "sendOtherGiftDanmakuDisposables", "Ljava/util/HashMap;", "Lio/reactivex/disposables/Disposable;", "Lkotlin/collections/HashMap;", "sendSelfGiftDanmakuDisposable", "sendSelfGiftDanmakuObservable", "Lio/reactivex/Observable;", "", "kotlin.jvm.PlatformType", "waitGiftBarrageList", "Ljava/util/Deque;", "enqueueAndTakeOneGiftBarrage", "", "giftDanmakuEvent", "filling", "danmaku", "sendOtherGiftDanmaku", "sendSelfGiftDanmaku", "take", "unload", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDanmakuShooter extends DanmakuShooter<GiftDanmakuEvent> {
    public static final a a = new a(null);
    private final Deque<GiftDanmakuEvent> b;
    private final LinkedHashMap<String, GiftDanmakuEvent> c;
    private final Observable<Long> d;
    private Disposable e;
    private final HashMap<String, Disposable> f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDanmakuShooter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.n.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ GiftDanmakuEvent b;

        b(GiftDanmakuEvent giftDanmakuEvent) {
            this.b = giftDanmakuEvent;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            GiftDanmakuShooter.this.d(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDanmakuShooter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "aLong", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.n.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            Iterator it = GiftDanmakuShooter.this.c.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                sb.append("self take 2: ");
                GiftDanmakuEvent giftDanmakuEvent = (GiftDanmakuEvent) ZeusTransformUtils.preCheckCast(GiftDanmakuShooter.this.c.get(str), GiftDanmakuEvent.class, "com.byted.broadcast.lite");
                sb.append(giftDanmakuEvent != null ? giftDanmakuEvent.getA() : null);
                Log.d("GiftDanmakuShooter", sb.toString());
                GiftDanmakuShooter giftDanmakuShooter = GiftDanmakuShooter.this;
                giftDanmakuShooter.d((GiftDanmakuEvent) ZeusTransformUtils.preCheckCast(giftDanmakuShooter.c.get(str), GiftDanmakuEvent.class, "com.byted.broadcast.lite"));
            }
            GiftDanmakuShooter.this.c.clear();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftDanmakuShooter(com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver<com.bytedance.android.livesdk.chatroom.event.GiftDanmakuEvent> r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.n.a.d> r0 = com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.chatroom.n.a.d r3 = (com.bytedance.android.livesdk.chatroom.utils.shoot.IDanmakuReceiver) r3
            java.lang.String r0 = "danmakuReceiver"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            java.lang.Class<java.util.Deque> r0 = java.util.Deque.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            java.util.Deque r3 = (java.util.Deque) r3
            r2.b = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.c = r3
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0 = 3000(0xbb8, double:1.482E-320)
            io.reactivex.Observable r3 = io.reactivex.Observable.timer(r0, r3)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r3.observeOn(r0)
            r2.d = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.shoot.GiftDanmakuShooter.<init>(com.bytedance.android.livesdk.chatroom.n.a.d):void");
    }

    /* compiled from: GiftDanmakuShooter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/shoot/GiftDanmakuShooter$Companion;", "", "()V", "MESSAGE_MAX_SIZE", "", "OTHER_BUFFER_TIME", "", "SELF_BUFFER_TIME", "TAG", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.n.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public void a(GiftDanmakuEvent giftDanmakuEvent) {
        l.d(giftDanmakuEvent, "danmaku");
        Log.d("GiftDanmakuShooter", "Filling: " + giftDanmakuEvent.getA());
        if (giftDanmakuEvent.getC()) {
            b(giftDanmakuEvent);
        } else if (giftDanmakuEvent.getI()) {
            d(giftDanmakuEvent);
        } else {
            c(giftDanmakuEvent);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.DanmakuShooter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GiftDanmakuEvent b() {
        return (GiftDanmakuEvent) ZeusTransformUtils.preCheckCast(this.b.pollFirst(), GiftDanmakuEvent.class, "com.byted.broadcast.lite");
    }

    private final void b(GiftDanmakuEvent giftDanmakuEvent) {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        if ((!((Map) ZeusTransformUtils.preCheckCast(this.c, Map.class, "com.byted.broadcast.lite")).isEmpty()) && !this.c.containsKey(giftDanmakuEvent.getB())) {
            Iterator<String> it = this.c.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                sb.append("self take 1: ");
                GiftDanmakuEvent giftDanmakuEvent2 = (GiftDanmakuEvent) ZeusTransformUtils.preCheckCast(this.c.get(str), GiftDanmakuEvent.class, "com.byted.broadcast.lite");
                sb.append(giftDanmakuEvent2 != null ? giftDanmakuEvent2.getA() : null);
                Log.d("GiftDanmakuShooter", sb.toString());
                d((GiftDanmakuEvent) ZeusTransformUtils.preCheckCast(this.c.get(str), GiftDanmakuEvent.class, "com.byted.broadcast.lite"));
            }
            this.c.clear();
        }
        if (giftDanmakuEvent.getI()) {
            d(giftDanmakuEvent);
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(this.c, Map.class, "com.byted.broadcast.lite")).put(giftDanmakuEvent.getB(), giftDanmakuEvent);
            this.e = this.d.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c(GiftDanmakuEvent giftDanmakuEvent) {
        Disposable disposable;
        if (((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).containsKey(giftDanmakuEvent.getB()) && (disposable = (Disposable) ZeusTransformUtils.preCheckCast(this.f.remove(giftDanmakuEvent.getB()), Disposable.class, "com.byted.broadcast.lite")) != null) {
            disposable.dispose();
        }
        Disposable subscribe = Observable.timer(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(giftDanmakuEvent), Consumer.class, "com.byted.broadcast.lite"));
        Map map = (Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite");
        String b2 = giftDanmakuEvent.getB();
        l.b(subscribe, "disposable");
        map.put(b2, subscribe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(GiftDanmakuEvent giftDanmakuEvent) {
        if (this.b.size() >= 100) {
            this.b.removeFirst();
        }
        this.b.add(giftDanmakuEvent);
        d();
    }

    @Override // com.bytedance.android.livesdk.chatroom.utils.shoot.DanmakuShooter
    public void f() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            ((Disposable) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), Disposable.class, "com.byted.broadcast.lite")).dispose();
        }
    }
}
