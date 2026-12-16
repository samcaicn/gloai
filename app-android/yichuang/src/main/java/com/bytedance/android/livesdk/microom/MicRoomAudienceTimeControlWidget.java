package com.bytedance.android.livesdk.microom;

import android.os.Bundle;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cw;
import com.bytedance.android.livesdk.message.model.dz;
import com.bytedance.android.livesdk.microom.api.MicRoomApi;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: MicRoomAudienceTimeControlWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001f\u0010\u0015\u001a\u00020\u000f2\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000f2\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0016J\u0012\u0010\u001f\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0012H\u0002J\"\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomAudienceTimeControlWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "nextRoomId", "", "realNextRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "room", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "computeDelay", "info", "Lcom/bytedance/android/livesdkapi/depend/model/live/OfficialChannelInfo;", "controlToNextRoom", "", "jumpToNextRoomDelay", "isLoyal", "", "logJumpLiveShow", "mockOneMinuteMessage", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "prePullStream", "realJumpToNextRoom", "requestNextRoom", "extraDelay", "scheduleJumpToNextRoom", "duration", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MicRoomAudienceTimeControlWidget extends LiveRecyclableWidget implements com.ss.ugc.live.b.a.c.g {
    public static final a a = new a(null);
    private static final String f = MicRoomAudienceTimeControlWidget.class.getSimpleName();
    private Room b;
    private long c;
    private Room d;
    private final CompositeDisposable e = new CompositeDisposable();

    public void a(Object[] objArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ OfficialChannelInfo b;

        b(OfficialChannelInfo officialChannelInfo) {
            this.b = officialChannelInfo;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MicRoomAudienceTimeControlWidget.this.b(this.b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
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
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        final /* synthetic */ boolean b;

        d(boolean z) {
            this.b = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MicRoomAudienceTimeControlWidget.this.a(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Long> {
        final /* synthetic */ com.ss.ugc.live.b.a.c.d a;

        f(com.ss.ugc.live.b.a.c.d dVar) {
            this.a = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), "mic room: send audience mock message");
            dz a = com.bytedance.android.livesdk.chatroom.bl.b.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_official_one_min_audience, "string", "ttlive_mic_room_official_one_min_audience")), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_mic_room_notify, "drawable", "ttlive_bg_mic_room_notify"));
            com.ss.ugc.live.b.a.c.d dVar = this.a;
            if (dVar != null) {
                dVar.a((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.preCheckCast(a, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/microom/api/model/NextRoomData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.microom.api.a.a>> {
        final /* synthetic */ OfficialChannelInfo b;

        h(OfficialChannelInfo officialChannelInfo) {
            this.b = officialChannelInfo;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.microom.api.a.a> dVar) {
            long j;
            OfficialChannelInfo officialChannelInfo;
            long j2;
            StreamUrl streamUrl;
            com.bytedance.android.livesdk.microom.api.a.a aVar;
            com.bytedance.android.livesdk.microom.api.a.a aVar2;
            com.bytedance.android.livesdk.microom.api.a.a aVar3;
            MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget = MicRoomAudienceTimeControlWidget.this;
            if (dVar == null || (aVar3 = (com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")) == null) {
                Room room = MicRoomAudienceTimeControlWidget.this.b;
                j = (room == null || (officialChannelInfo = room.officialChannelInfo) == null) ? 0L : officialChannelInfo.backupRoomId;
            } else {
                j = aVar3.a;
            }
            micRoomAudienceTimeControlWidget.c = j;
            MicRoomAudienceTimeControlWidget.this.d = ((com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")).b;
            Long l = null;
            if (((dVar == null || (aVar2 = (com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")) == null) ? null : Long.valueOf(aVar2.c)) != null && ((aVar = (com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")) == null || aVar.c != 0)) {
                j2 = ((com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")).c;
            } else {
                j2 = this.b.endTimeStamp;
            }
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), "mic room: requestNextRoom: data start: " + ((com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")).c + ", info end: " + this.b.endTimeStamp);
            String a = MicRoomAudienceTimeControlWidget.a.a();
            StringBuilder sb = new StringBuilder();
            sb.append("mic room: requestNextRoom: next room: ");
            sb.append(((com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")).a);
            sb.append(", current room: ");
            Room room2 = MicRoomAudienceTimeControlWidget.this.b;
            sb.append(room2 != null ? Long.valueOf(room2.getId()) : null);
            sb.append('}');
            com.bytedance.android.live.core.b.a.e(a, sb.toString());
            String a2 = MicRoomAudienceTimeControlWidget.a.a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("mic room: requestNextRoom: pull stream optimize: false, ");
            sb2.append("real room id: ");
            Room room3 = ((com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")).b;
            sb2.append(room3 != null ? room3.getIdStr() : null);
            com.bytedance.android.live.core.b.a.e(a2, sb2.toString());
            String a3 = MicRoomAudienceTimeControlWidget.a.a();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("mic room: requestNextRoom: real room stream url id: ");
            Room room4 = ((com.bytedance.android.livesdk.microom.api.a.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.microom.api.a.a.class, "com.byted.broadcast.lite")).b;
            if (room4 != null && (streamUrl = room4.getStreamUrl()) != null) {
                l = Long.valueOf(streamUrl.getId());
            }
            sb3.append(l);
            com.bytedance.android.live.core.b.a.e(a3, sb3.toString());
            MicRoomAudienceTimeControlWidget.this.a(j2 - (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000), this.b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Throwable> {
        final /* synthetic */ OfficialChannelInfo b;

        i(OfficialChannelInfo officialChannelInfo) {
            this.b = officialChannelInfo;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            OfficialChannelInfo officialChannelInfo;
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), "mic room: request next room failed. use backup id. msg = " + th.getMessage());
            MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget = MicRoomAudienceTimeControlWidget.this;
            Room room = micRoomAudienceTimeControlWidget.b;
            micRoomAudienceTimeControlWidget.c = (room == null || (officialChannelInfo = room.officialChannelInfo) == null) ? 0L : officialChannelInfo.backupRoomId;
            long j = this.b.endTimeStamp;
            String a = MicRoomAudienceTimeControlWidget.a.a();
            StringBuilder sb = new StringBuilder();
            sb.append("mic room: requestNextRoom: next room: ");
            sb.append(MicRoomAudienceTimeControlWidget.this.c);
            sb.append(", current room: ");
            Room room2 = MicRoomAudienceTimeControlWidget.this.b;
            sb.append(room2 != null ? Long.valueOf(room2.getId()) : null);
            sb.append('}');
            com.bytedance.android.live.core.b.a.e(a, sb.toString());
            MicRoomAudienceTimeControlWidget.this.a(j - (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000), this.b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Long> {
        final /* synthetic */ OfficialChannelInfo b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Boolean d;

        j(OfficialChannelInfo officialChannelInfo, boolean z, Boolean bool) {
            this.b = officialChannelInfo;
            this.c = z;
            this.d = bool;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MicRoomAudienceTimeControlWidget.this.a(this.b, this.c);
            if (this.d.booleanValue()) {
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_mic_room_official_jump, "string", "ttlive_mic_room_official_jump"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<Throwable> {
        public static final k a = new k();

        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.e(MicRoomAudienceTimeControlWidget.a.a(), th.getMessage());
        }
    }

    /* compiled from: MicRoomAudienceTimeControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomAudienceTimeControlWidget$Companion;", "", "()V", "MILLISECOND_TO_SECOND", "", "MIN_DELAY", "TAG", "", "getTAG", "()Ljava/lang/String;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return MicRoomAudienceTimeControlWidget.f;
        }
    }

    public void b(Object[] objArr) {
        OfficialChannelInfo officialChannelInfo;
        OfficialChannelInfo officialChannelInfo2;
        User user;
        Long l = null;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.b = room;
        OfficialChannelInfo officialChannelInfo3 = room != null ? room.officialChannelInfo : null;
        this.c = 0L;
        this.d = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        String str = f;
        StringBuilder sb = new StringBuilder();
        sb.append("mic room: load audience widget. isLoyalAudience = ");
        sb.append(iMicRoomService != null ? Boolean.valueOf(iMicRoomService.isLoyalAudience()) : null);
        com.bytedance.android.live.core.b.a.e(str, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("mic room: currentRoomId = ");
        Room room2 = this.b;
        sb2.append(room2 != null ? Long.valueOf(room2.getId()) : null);
        sb2.append(", anchorid: ");
        Room room3 = this.b;
        sb2.append(room3 != null ? room3.getOwnerUserId() : null);
        sb2.append(", ");
        sb2.append("officialUid:");
        Room room4 = this.b;
        sb2.append((room4 == null || (officialChannelInfo2 = room4.officialChannelInfo) == null || (user = officialChannelInfo2.channelUser) == null) ? null : user.getId());
        sb2.append(", ");
        sb2.append("backupRoomId: ");
        Room room5 = this.b;
        if (room5 != null && (officialChannelInfo = room5.officialChannelInfo) != null) {
            l = Long.valueOf(officialChannelInfo.backupRoomId);
        }
        sb2.append(l);
        com.bytedance.android.live.core.b.a.e(str, sb2.toString());
        b(officialChannelInfo3);
        a(officialChannelInfo3);
    }

    private final void a(OfficialChannelInfo officialChannelInfo) {
        if (officialChannelInfo == null) {
            return;
        }
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        long a2 = (officialChannelInfo.endTimeStamp - (com.bytedance.android.livesdk.utils.ntp.a.a() / 1000)) - 60;
        com.bytedance.android.live.core.b.a.e(f, "mic room: send message duration = " + a2);
        if (a2 <= 0) {
            return;
        }
        this.e.add(Observable.timer(a2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(dVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    private final void b(OfficialChannelInfo officialChannelInfo) {
        if (officialChannelInfo == null) {
            return;
        }
        long a2 = com.bytedance.android.livesdk.utils.ntp.a.a();
        long j2 = officialChannelInfo.endTimeStamp - (a2 / 1000);
        int a3 = kotlin.random.d.a.a(30, (int) (30 + Math.max(1L, officialChannelInfo.maxNextTime)));
        String str = f;
        com.bytedance.android.live.core.b.a.e(str, "mic room: control to next: current: " + a2 + ", duration: " + j2 + ", threshold: " + a3);
        long j3 = (long) a3;
        if (j2 <= j3) {
            com.bytedance.android.live.core.b.a.e(str, "mic room: control to next: duration < threshold");
            b(officialChannelInfo, true);
        } else {
            com.bytedance.android.live.core.b.a.e(str, "mic room: control to next: duration > threshold");
            this.e.add(Observable.timer(j2 - j3, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(officialChannelInfo), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2, OfficialChannelInfo officialChannelInfo, boolean z) {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b.a.e(f, "mic room: scheduleJumpToNextRoom: duration = " + j2);
        if (j2 <= 0) {
            a(officialChannelInfo, z);
        } else {
            this.e.add(Observable.timer(j2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(officialChannelInfo, z, bool), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(k.a, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(OfficialChannelInfo officialChannelInfo, boolean z) {
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        Boolean bool = null;
        com.bytedance.android.live.base.model.user.h a2 = user != null ? user.a() : null;
        l.b(a2, "ServiceManager.getServic…java).user()?.currentUser");
        IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
        if (iInteractService != null) {
            bool = Boolean.valueOf(iInteractService.isMicRoomHost(a2 != null ? a2.getId() : null));
        }
        long a3 = l.a(bool, true) ? 1L : kotlin.random.d.a.a(1L, Math.max(2L, c(officialChannelInfo)));
        com.bytedance.android.live.core.b.a.e(f, "mic room: scheduleJumpToNextRoom: jump delay = " + a3);
        this.e.add(Observable.timer(a3, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    private final long c(OfficialChannelInfo officialChannelInfo) {
        Object obj = null;
        if ((officialChannelInfo != null ? officialChannelInfo.delayEnterTime : null) == null || officialChannelInfo.delayEnterTime.isEmpty()) {
            return 30;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        Object e2 = aVar.e("data_member_count");
        if (e2 == null) {
            e2 = 0;
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(e2, Number.class, "com.byted.broadcast.lite")).intValue();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.j((Iterable) ZeusTransformUtils.preCheckCast(s.l((Iterable) ZeusTransformUtils.preCheckCast(officialChannelInfo.delayEnterTime.keySet(), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Long l = (Long) ZeusTransformUtils.preCheckCast(next, Long.class, "com.byted.broadcast.lite");
            long j2 = intValue;
            l.b(l, "it");
            if (j2 <= l.longValue()) {
                obj = next;
                break;
            }
        }
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite");
        if (l2 == null) {
            return 30;
        }
        Long l3 = (Long) ZeusTransformUtils.preCheckCast(officialChannelInfo.delayEnterTime.get(Long.valueOf(l2.longValue())), Long.class, "com.byted.broadcast.lite");
        return l3 != null ? l3.longValue() : 30;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        com.bytedance.android.live.liveinteract.api.e interactAudienceService;
        String str = f;
        com.bytedance.android.live.core.b.a.e(str, "mic room: realJumpToNextRoom nextRoomId = " + this.c);
        if (this.c == 0) {
            com.bytedance.android.livesdk.ak.a.a().a(new y(49));
            return;
        }
        Bundle bundle = new Bundle();
        if (z) {
            com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(com.bytedance.android.livesdk.u.c.s.class);
            l.b(a2, FileUtils.FILTER);
            String str2 = a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
            String str3 = a2.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
            bundle.putString("enter_from_merge", str2);
            bundle.putString("enter_method", str3);
            bundle.putBoolean("mic_room_block", true);
            IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
            if (iMicRoomService != null) {
                iMicRoomService.setMicRoomJumpType(IMicRoomService.CAROUSEL_TO_NON_CAROUSEL_AUTO);
            }
            bundle.putBoolean("is_mic_room_refresh", true);
        } else {
            bundle.putString("enter_from_merge", "live_detail");
            bundle.putString("enter_method", "carousel");
            bundle.putString("enter_from", "carousel");
            bundle.putString("source", "carousel");
            IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
            com.bytedance.android.live.base.model.user.h a3 = user != null ? user.a() : null;
            l.b(a3, "ServiceManager.getServic…java).user()?.currentUser");
            IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
            if (iMicRoomService2 != null) {
                iMicRoomService2.setMicRoomJumpType(IMicRoomService.CAROUSEL_ANCHOR_CHANGE_AUTO);
            }
            if (iInteractService != null && (interactAudienceService = iInteractService.getInteractAudienceService()) != null) {
                if (!ZeusTransformUtils.instanceOf(a3, User.class)) {
                    a3 = null;
                }
                User user2 = (User) ZeusTransformUtils.preCheckCast(a3, User.class, "com.byted.broadcast.lite");
                if (user2 != null && iInteractService.isMicRoomHost(user2.getId()) && interactAudienceService.a(false, user2)) {
                    IInteractService.micRoomHostStateMap.put("is_host_auto_apply", Integer.valueOf(com.bytedance.android.live.liveinteract.api.a.a.a.a().g));
                }
            }
            bundle.putBoolean("is_mic_room_refresh", false);
        }
        IMicRoomService iMicRoomService3 = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        bundle.putString("mic_room_jump_type", iMicRoomService3 != null ? iMicRoomService3.getMicRoomJumpType() : null);
        bundle.putString("action_type", "draw");
        com.bytedance.android.live.core.b.a.e(str, "mic room: realJumpToNextRoom post event, next room = " + this.c);
        JumpToOtherRoomEvent jumpToOtherRoomEvent = new JumpToOtherRoomEvent(this.c, bundle);
        jumpToOtherRoomEvent.sameRoomRefresh = true;
        jumpToOtherRoomEvent.jumpSource = "jump_source_mic_room";
        jumpToOtherRoomEvent.isMicRoomJump = true;
        if (!z) {
            c();
        }
        this.dataCenter.a("cmd_mic_room_jump", true);
        com.bytedance.android.livesdk.ak.a.a().a(jumpToOtherRoomEvent);
    }

    private final void c() {
        String str;
        Room room;
        ExtraInfo extraInfo;
        ExtraInfo extraInfo2;
        String ownerUserId;
        OfficialChannelInfo officialChannelInfo;
        User user;
        OfficialChannelInfo officialChannelInfo2;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.c));
        map.put("enter_from_merge", "live_detail");
        map.put("enter_method", "carousel");
        map.put("action_type", "draw");
        map.put("room_type", "carousel");
        map.put("user_type", "carousel_audience");
        Room room2 = this.b;
        map.put("carousel_room_id", String.valueOf((room2 == null || (officialChannelInfo2 = room2.officialChannelInfo) == null) ? null : Long.valueOf(officialChannelInfo2.backupRoomId)));
        Room room3 = this.b;
        String str2 = "";
        if (room3 == null || (officialChannelInfo = room3.officialChannelInfo) == null || (user = officialChannelInfo.channelUser) == null || (str = user.getId()) == null) {
            str = "";
        }
        map.put("channel_uid", str);
        Room room4 = this.d;
        if (room4 != null && (ownerUserId = room4.getOwnerUserId()) != null) {
            str2 = ownerUserId;
        }
        map.put("anchor_id", str2);
        Room room5 = this.b;
        if ((room5 != null ? room5.extra : null) != null && ((room = this.b) == null || (extraInfo2 = room.extra) == null || extraInfo2.xiguaUid != 0)) {
            Room room6 = this.b;
            map.put("xg_uid", String.valueOf((room6 == null || (extraInfo = room6.extra) == null) ? null : Long.valueOf(extraInfo.xiguaUid)));
        }
        Room room7 = this.b;
        if (room7 == null || room7.appId != 0) {
            Room room8 = this.b;
            map.put("anchor_aid", String.valueOf(room8 != null ? Long.valueOf(room8.appId) : null));
        }
        com.bytedance.android.livesdk.u.h.a().a("livesdk_live_show", map, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(OfficialChannelInfo officialChannelInfo, boolean z) {
        String str;
        OfficialChannelInfo officialChannelInfo2;
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        boolean isMicRoomHost = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isMicRoomHost(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        Room room = this.b;
        Long valueOf = (room == null || (officialChannelInfo2 = room.officialChannelInfo) == null) ? null : Long.valueOf(officialChannelInfo2.backupRoomId);
        Room room2 = this.b;
        boolean a2 = l.a(valueOf, room2 != null ? Long.valueOf(room2.getId()) : null);
        String str2 = f;
        StringBuilder sb = new StringBuilder();
        sb.append("mic room: requestNextRoom: ");
        sb.append("isLoyalAudience = ");
        sb.append(iMicRoomService != null ? Boolean.valueOf(iMicRoomService.isLoyalAudience()) : null);
        sb.append(", isHost = ");
        sb.append(isMicRoomHost);
        com.bytedance.android.live.core.b.a.e(str2, sb.toString());
        if (iMicRoomService != null && iMicRoomService.isLoyalAudience() && !isMicRoomHost && !a2) {
            Room room3 = this.b;
            this.c = room3 != null ? room3.getId() : 0L;
            long j2 = officialChannelInfo.endTimeStamp;
            long a3 = com.bytedance.android.livesdk.utils.ntp.a.a();
            long j3 = j2 - (a3 / 1000);
            com.bytedance.android.live.core.b.a.e(str2, "mic rowom: requestNextRoom: current = " + a3 + ", duration = " + j3 + ", nextStartTime = " + j2);
            a(j3, officialChannelInfo, true);
            return;
        }
        MicRoomApi micRoomApi = (MicRoomApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(MicRoomApi.class), MicRoomApi.class, "com.byted.broadcast.lite");
        User user = officialChannelInfo.channelUser;
        l.b(user, "info.channelUser");
        String id = user.getId();
        Room room4 = this.b;
        if (room4 == null || (str = room4.getOwnerUserId()) == null) {
            str = "";
        }
        Observable observeOn = micRoomApi.getNextRoomData(id, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        if (z) {
            observeOn = observeOn.delay(kotlin.random.d.a.a(0L, Math.max(1L, c(officialChannelInfo))), TimeUnit.SECONDS);
        }
        this.e.add(observeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(officialChannelInfo), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new i(officialChannelInfo), Consumer.class, "com.byted.broadcast.lite")));
    }

    public void a_() {
        this.e.clear();
        this.c = 0L;
        this.d = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        OfficialChannelInfo officialChannelInfo;
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (((cw) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(bVar2, cw.class) ? null : bVar2, cw.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.android.live.core.b.a.e(f, "mic room: receive OChannelModifyMessage");
            Room room = this.b;
            if (room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
                officialChannelInfo.endTimeStamp = ((cw) ZeusTransformUtils.preCheckCast(bVar2, cw.class, "com.byted.broadcast.lite")).b;
            }
            this.e.clear();
            Room room2 = this.b;
            b(room2 != null ? room2.officialChannelInfo : null);
        }
    }
}
