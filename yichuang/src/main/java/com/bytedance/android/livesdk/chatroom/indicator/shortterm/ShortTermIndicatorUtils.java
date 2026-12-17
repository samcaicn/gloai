package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.graphics.Rect;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: ShortTermIndicatorUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J6\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\bH\u0007J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0006H\u0007J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J \u0010\u001c\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0006H\u0007J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001fR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorUtils;", "", "()V", "DEFAULT_RECT", "Landroid/graphics/Rect;", "PARTICIPATE_TYPE_RED_PACKET_RUSH", "", "appendLogCommonParams", "", "map", "", "icon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "getEntryAnimationTrigger", "Lio/reactivex/Single;", "manager", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "defaultPosition", "timeoutMs", "", "logIconClick", "order", "", "logIconDraw", "logIconParticipate", "shortTermTypeId", "participateType", "logIconShow", "logIconShowLimited", "forbiddenReason", "shouldSuppressEntryAnimation", "", "time", "typeId", "isPortrait", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShortTermIndicatorUtils {
    public static final ShortTermIndicatorUtils b = new ShortTermIndicatorUtils();
    public static final Rect a = new Rect(0, 0, 0, 0);

    @JvmStatic
    public static final Single<Rect> a(IShortTermIndicatorManager iShortTermIndicatorManager, ShortTermIcon shortTermIcon) {
        return a((IShortTermIndicatorManager) ZeusTransformUtils.wrapperContextForParams(iShortTermIndicatorManager, IShortTermIndicatorManager.class, "com.byted.broadcast.lite"), shortTermIcon, null, 0L, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIndicatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "Landroid/graphics/Rect;", "it", "", "apply", "(Ljava/lang/Long;)Landroid/graphics/Rect;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ Rect a;

        a(Rect rect) {
            this.a = rect;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final Rect a(Long l) {
            l.d(l, "it");
            return this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIndicatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Predicate<ShortTermIndicatorEvent> {
        final /* synthetic */ ShortTermIcon a;

        b(ShortTermIcon shortTermIcon) {
            this.a = shortTermIcon;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(obj, ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(ShortTermIndicatorEvent shortTermIndicatorEvent) {
            l.d(shortTermIndicatorEvent, "it");
            return l.a(shortTermIndicatorEvent.getIcon(), this.a) && ZeusTransformUtils.instanceOf(shortTermIndicatorEvent, ShortTermIndicatorEvent.InsertionStarted.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIndicatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroid/graphics/Rect;", "it", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T, R> implements Function<T, R> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(obj, ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
        }

        public final Rect a(ShortTermIndicatorEvent shortTermIndicatorEvent) {
            l.d(shortTermIndicatorEvent, "it");
            return ((ShortTermIndicatorEvent.InsertionStarted) ZeusTransformUtils.preCheckCast(shortTermIndicatorEvent, ShortTermIndicatorEvent.InsertionStarted.class, "com.byted.broadcast.lite")).getFinalPositionOnScreen();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIndicatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.h$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Predicate<ShortTermIndicatorEvent> {
        final /* synthetic */ ShortTermIcon a;

        d(ShortTermIcon shortTermIcon) {
            this.a = shortTermIcon;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(obj, ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(ShortTermIndicatorEvent shortTermIndicatorEvent) {
            l.d(shortTermIndicatorEvent, "it");
            return l.a(shortTermIndicatorEvent.getIcon(), this.a) && ZeusTransformUtils.instanceOf(shortTermIndicatorEvent, ShortTermIndicatorEvent.Added.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShortTermIndicatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroid/graphics/Rect;", "it", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.h$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T, R> implements Function<T, R> {
        final /* synthetic */ Rect a;

        e(Rect rect) {
            this.a = rect;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(obj, ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
        }

        public final Rect a(ShortTermIndicatorEvent shortTermIndicatorEvent) {
            l.d(shortTermIndicatorEvent, "it");
            return this.a;
        }
    }

    private ShortTermIndicatorUtils() {
    }

    public static /* synthetic */ Single a(IShortTermIndicatorManager iShortTermIndicatorManager, ShortTermIcon shortTermIcon, Rect rect, long j, int i, Object obj) {
        IShortTermIndicatorManager iShortTermIndicatorManager2 = (IShortTermIndicatorManager) ZeusTransformUtils.wrapperContextForParams(iShortTermIndicatorManager, IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            rect = a;
        }
        if ((i & 8) != 0) {
            j = 10000;
        }
        return a(iShortTermIndicatorManager2, shortTermIcon, rect, j);
    }

    @JvmStatic
    public static final Single<Rect> a(IShortTermIndicatorManager iShortTermIndicatorManager, ShortTermIcon shortTermIcon, Rect rect, long j) {
        IShortTermIndicatorManager iShortTermIndicatorManager2 = (IShortTermIndicatorManager) ZeusTransformUtils.wrapperContextForParams(iShortTermIndicatorManager, IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        l.d(rect, "defaultPosition");
        if (iShortTermIndicatorManager2 == null || shortTermIcon == null) {
            Single<Rect> just = Single.just(rect);
            l.b(just, "Single.just(defaultPosition)");
            return just;
        }
        Single<Rect> first = Observable.merge((ObservableSource) ZeusTransformUtils.preCheckCast(Observable.timer(j, TimeUnit.MILLISECONDS).map((Function) ZeusTransformUtils.preCheckCast(new a(rect), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()), ObservableSource.class, "com.byted.broadcast.lite"), (ObservableSource) ZeusTransformUtils.preCheckCast(iShortTermIndicatorManager2.getNotification().filter((Predicate) ZeusTransformUtils.preCheckCast(new b(shortTermIcon), Predicate.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(c.a, Function.class, "com.byted.broadcast.lite")), ObservableSource.class, "com.byted.broadcast.lite"), (ObservableSource) ZeusTransformUtils.preCheckCast(iShortTermIndicatorManager2.getNotification().filter((Predicate) ZeusTransformUtils.preCheckCast(new d(shortTermIcon), Predicate.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(new e(rect), Function.class, "com.byted.broadcast.lite")), ObservableSource.class, "com.byted.broadcast.lite")).first(rect);
        l.b(first, "Observable.merge(\n      … ).first(defaultPosition)");
        return first;
    }

    private final void a(Map<String, String> map, ShortTermIcon shortTermIcon) {
        String str;
        Map a2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        if (a3 == null || (a2 = a3.a()) == null || (str = (String) ZeusTransformUtils.preCheckCast(a2.get("anchor_id"), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        map2.put("is_anchor", l.a(str, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString()) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
    }

    @JvmStatic
    public static final void a(ShortTermIcon shortTermIcon, int i) {
        l.d(shortTermIcon, "icon");
        Map<String, String> b2 = ak.b(new n[]{t.a("icon_name", String.valueOf(shortTermIcon.getTypeId())), t.a("icon_order", String.valueOf(i)), t.a("icon_description", shortTermIcon.getIconDesc())});
        b.a(b2, shortTermIcon);
        com.bytedance.android.livesdk.log.h.a().a("icon_show", b2, new Object[]{Room.class, s.class});
    }

    @JvmStatic
    public static final void b(ShortTermIcon shortTermIcon, int i) {
        l.d(shortTermIcon, "icon");
        if (i < 0) {
            return;
        }
        Map<String, String> b2 = ak.b(new n[]{t.a("icon_name", String.valueOf(shortTermIcon.getTypeId())), t.a("icon_order", String.valueOf(i)), t.a("icon_description", shortTermIcon.getIconDesc())});
        b.a(b2, shortTermIcon);
        com.bytedance.android.livesdk.log.h.a().a("icon_click", b2, new Object[]{Room.class, s.class});
    }

    @JvmStatic
    public static final void a() {
        com.bytedance.android.livesdk.log.h.a().a("icon_draw", (Map) null, new Object[]{Room.class, s.class});
    }

    public final boolean a(long j, String str, boolean z) {
        l.d(str, "typeId");
        if (z) {
            return false;
        }
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE;
        l.b(settingKey, "LiveConfigSettingKeys.LI…AND_BOTTOM_DANMAKU_ENABLE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…TTOM_DANMAKU_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
