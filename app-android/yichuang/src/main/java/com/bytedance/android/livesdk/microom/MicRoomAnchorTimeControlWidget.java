package com.bytedance.android.livesdk.microom;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cw;
import com.bytedance.android.livesdk.message.model.cx;
import com.bytedance.android.livesdk.message.model.dz;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;

/* compiled from: MicRoomAnchorTimeControlWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001f\u0010\u001a\u001a\u00020\u00102\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00102\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\u0012\u0010 \u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J\u0010\u0010%\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0012H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomAnchorTimeControlWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "mEndTimeDisposable", "Lio/reactivex/disposables/Disposable;", "mLessThenFiveMinuteFlag", "", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mStartTimeDisposable", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "disableAtEnd", "", "it", "", "disableInteraction", "handleOfficialChannelAnchorMessage", "message", "Lcom/bytedance/android/livesdk/message/model/OfficialChannelForAnchorMessage;", "handleOfficialChannelModifyMessage", "Lcom/bytedance/android/livesdk/message/model/OChannelModifyMessage;", "mockOneMinuteMessage", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "resumeAtEnd", "resumeInteraction", "startMicRoom", "startTimeTick", "endTimeStamp", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MicRoomAnchorTimeControlWidget extends LiveRecyclableWidget implements g {
    public static final a a = new a(null);
    private static final String h = MicRoomAnchorTimeControlWidget.class.getSimpleName();
    private final CompositeDisposable b = new CompositeDisposable();
    private com.ss.ugc.live.b.a.c.d c;
    private boolean d;
    private Room e;
    private Disposable f;
    private Disposable g;

    public void a(Object[] objArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAnchorTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ cx b;

        b(cx cxVar) {
            this.b = cxVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MicRoomAnchorTimeControlWidget.this.b(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAnchorTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.d(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAnchorTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "apply", "(Ljava/lang/Long;)J"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T, R> implements Function<T, R> {
        final /* synthetic */ long a;

        d(long j) {
            this.a = j;
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final long a(Long l) {
            l.d(l, "it");
            return this.a - l.longValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAnchorTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Long> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.live.core.b.a.e(x.b(MicRoomAnchorTimeControlWidget.class).b(), "mic room anchor time: " + l);
            MicRoomAnchorTimeControlWidget micRoomAnchorTimeControlWidget = MicRoomAnchorTimeControlWidget.this;
            l.b(l, "it");
            micRoomAnchorTimeControlWidget.c(l.longValue());
            MicRoomAnchorTimeControlWidget.this.b(l.longValue());
            MicRoomAnchorTimeControlWidget.this.d(l.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAnchorTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: MicRoomAnchorTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomAnchorTimeControlWidget$Companion;", "", "()V", "FIVE_MINUTES", "", "HOUR", "MINUTE_SECOND", "ONE_MINUTE", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void b(Object[] objArr) {
        OfficialChannelInfo officialChannelInfo;
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(false);
        }
        this.c = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        this.e = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.b.a.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a(MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c.d dVar2 = this.c;
        if (dVar2 != null) {
            dVar2.a(MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.d = false;
        Room room = this.e;
        if (room == null || (officialChannelInfo = room.officialChannelInfo) == null) {
            return;
        }
        a(officialChannelInfo.endTimeStamp);
    }

    public void a_() {
        this.b.clear();
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(false);
        }
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService2 != null) {
            iMicRoomService2.setAnchorMicRoomStatus(0);
        }
        com.ss.ugc.live.b.a.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        User user;
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        r0 = null;
        String str = null;
        Integer valueOf = bVar2 != null ? Integer.valueOf(bVar2.getIntType()) : null;
        int intType = MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE.getIntType();
        if (valueOf != null && valueOf.intValue() == intType) {
            if (((cx) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(bVar2, cx.class) ? null : bVar2, cx.class, "com.byted.broadcast.lite")) != null) {
                String str2 = h;
                StringBuilder sb = new StringBuilder();
                sb.append("mic room: on anchor message. ");
                sb.append("start time = ");
                sb.append(((cx) ZeusTransformUtils.preCheckCast(bVar2, cx.class, "com.byted.broadcast.lite")).a);
                sb.append(", officialid = ");
                cx cxVar = (cx) ZeusTransformUtils.preCheckCast(bVar2, cx.class, "com.byted.broadcast.lite");
                if (cxVar != null && (user = cxVar.e) != null) {
                    str = user.getId();
                }
                sb.append(str);
                com.bytedance.android.live.core.b.a.e(str2, sb.toString());
                a((cx) ZeusTransformUtils.preCheckCast(bVar2, cx.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        int intType2 = MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType();
        if (valueOf != null && valueOf.intValue() == intType2) {
            if (((cw) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(bVar2, cw.class) ? null : bVar2, cw.class, "com.byted.broadcast.lite")) != null) {
                String str3 = h;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("mic room: on modify message. ");
                sb2.append("start time = ");
                sb2.append(((cw) ZeusTransformUtils.preCheckCast(bVar2, cw.class, "com.byted.broadcast.lite")).a);
                sb2.append(", end time = ");
                cw cwVar = (cw) ZeusTransformUtils.preCheckCast(bVar2, cw.class, "com.byted.broadcast.lite");
                sb2.append((cwVar != null ? Long.valueOf(cwVar.b) : null).longValue());
                com.bytedance.android.live.core.b.a.e(str3, sb2.toString());
                a((cw) ZeusTransformUtils.preCheckCast(bVar2, cw.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void a(cw cwVar) {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.dataCenter.a("cmd_mic_room_channel_user_id", cwVar.c);
        if (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000 >= cwVar.b) {
            d(0L);
        } else {
            a(cwVar.b);
        }
    }

    private final void a(cx cxVar) {
        String str;
        this.b.clear();
        this.dataCenter.a("cmd_mic_room_anchor_status", 1);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        User user = cxVar.e;
        if (user == null || (str = user.getId()) == null) {
            str = "";
        }
        aVar.a("cmd_mic_room_channel_user_id", str);
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorMicRoomStatus(1);
        }
        b();
        long a2 = cxVar.a - (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000);
        if (a2 <= 0) {
            b(cxVar);
            return;
        }
        Disposable subscribe = Observable.timer(a2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(cxVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
        this.b.add(subscribe);
        this.f = subscribe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(cx cxVar) {
        this.dataCenter.a("cmd_mic_room_anchor_status", 2);
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorMicRoomStatus(2);
        }
        a(cxVar.b);
        c();
    }

    private final void a(long j) {
        long a2 = j - (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000);
        if (a2 <= 0) {
            return;
        }
        this.dataCenter.a("mic_room_widget_show", false);
        this.dataCenter.a("mic_room_widget_entry_show", true);
        Disposable a3 = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.g.a.a(1L, TimeUnit.SECONDS).take(1 + a2).map((Function) ZeusTransformUtils.preCheckCast(new d(a2), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(f.a, Consumer.class, "com.byted.broadcast.lite"));
        this.b.add(a3);
        this.g = a3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(long j) {
        if (j != 60) {
            return;
        }
        dz a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_official_one_min, "string", "ttlive_mic_room_official_one_min")), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mic_room_notify, "drawable", "ttlive_bg_mic_room_notify"));
        com.ss.ugc.live.b.a.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.preCheckCast(a2, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(long j) {
        OfficialChannelInfo officialChannelInfo;
        Room room = this.e;
        long j2 = (room == null || (officialChannelInfo = room.officialChannelInfo) == null) ? 300L : officialChannelInfo.forbiddenBeforeEnd;
        if (j >= j2 || this.d) {
            return;
        }
        this.d = true;
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_end_status, "string", "ttlive_mic_room_end_status"), new Object[]{Long.valueOf(j2 / 60)});
        al.b().a(ToolbarButton.VOTE, a2);
        al.b().a(ToolbarButton.LOTTERY, a2);
        al.b().a(ToolbarButton.DRAW_AND_GUESS, a2);
        al.a().a(ToolbarButton.PK, a2);
        al.a().a(ToolbarButton.INTERACTION, a2);
        al.a().a(ToolbarButton.INTERACTION_AUDIENCE, a2);
        al.a().a(ToolbarButton.INTERACTION_ROOM, a2);
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(long j) {
        if (j > 1) {
            return;
        }
        this.d = false;
        al.b().b(ToolbarButton.VOTE);
        al.b().b(ToolbarButton.LOTTERY);
        al.b().b(ToolbarButton.DRAW_AND_GUESS);
        al.a().b(ToolbarButton.PK);
        al.a().b(ToolbarButton.INTERACTION);
        al.a().b(ToolbarButton.INTERACTION_AUDIENCE);
        al.a().b(ToolbarButton.INTERACTION_ROOM);
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(false);
        }
        this.dataCenter.a("cmd_mic_room_anchor_status", 3);
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService2 != null) {
            iMicRoomService2.setAnchorMicRoomStatus(3);
        }
    }

    private final void b() {
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_prepare_status, "string", "ttlive_mic_room_prepare_status"));
        al.a().a(ToolbarButton.PK, a2);
        al.a().a(ToolbarButton.INTERACTION, a2);
        al.a().a(ToolbarButton.INTERACTION_AUDIENCE, a2);
        al.a().a(ToolbarButton.INTERACTION_ROOM, a2);
        al.b().a(ToolbarButton.KTV, a2);
        al.b().a(ToolbarButton.VOTE, a2);
        al.b().a(ToolbarButton.DRAW_AND_GUESS, a2);
        dz a3 = com.bytedance.android.livesdk.chatroom.bl.b.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_official_room_prepare, "string", "ttlive_mic_room_official_room_prepare")), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mic_room_notify, "drawable", "ttlive_bg_mic_room_notify"));
        com.ss.ugc.live.b.a.c.d dVar = this.c;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.preCheckCast(a3, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"), true);
        }
    }

    private final void c() {
        al.a().b(ToolbarButton.PK);
        al.a().b(ToolbarButton.INTERACTION);
        al.a().b(ToolbarButton.INTERACTION_AUDIENCE);
        al.a().b(ToolbarButton.INTERACTION_ROOM);
        al.b().b(ToolbarButton.KTV);
        al.b().b(ToolbarButton.VOTE);
        al.b().b(ToolbarButton.DRAW_AND_GUESS);
    }
}
