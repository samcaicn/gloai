package com.bytedance.android.livesdk.microom;

import android.os.Bundle;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cy;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.ugc.live.b.a.c.d;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MicRoomEnterOfficialWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\u001f\u0010\f\u001a\u00020\u000b2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000b2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000f\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomEnterOfficialWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "mRoomId", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "enterMicRoomFromAnchorRoom", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MicRoomEnterOfficialWidget extends LiveRecyclableWidget implements g {
    public static final a a = new a(null);
    private final CompositeDisposable b = new CompositeDisposable();
    private d c;
    private long d;

    public void a(Object[] objArr) {
    }

    /* compiled from: MicRoomEnterOfficialWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            MicRoomEnterOfficialWidget.this.b();
        }
    }

    /* compiled from: MicRoomEnterOfficialWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    /* compiled from: MicRoomEnterOfficialWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/microom/MicRoomEnterOfficialWidget$Companion;", "", "()V", "DELAY", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void b(Object[] objArr) {
        this.c = (d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), d.class, "com.byted.broadcast.lite");
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.d = room != null ? room.getId() : 0L;
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        this.b.clear();
        d dVar = this.c;
        if (dVar != null) {
            dVar.b(MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && bVar2.getIntType() == MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE.getIntType() && ZeusTransformUtils.instanceOf(bVar2, cy.class)) {
            this.b.clear();
            com.bytedance.android.live.core.b.a.e("mic room", "mic room: receive User message.  delay = " + ((int) ((cy) ZeusTransformUtils.preCheckCast(bVar2, cy.class, "com.byted.broadcast.lite")).c));
            long j = (long) 1000;
            long a2 = (long) kotlin.random.d.a.a(2, (int) ((cy) ZeusTransformUtils.preCheckCast(bVar2, cy.class, "com.byted.broadcast.lite")).c);
            long a3 = (((cy) ZeusTransformUtils.preCheckCast(bVar2, cy.class, "com.byted.broadcast.lite")).a - (com.bytedance.android.livesdk.utils.ntp.a.a() / j)) + a2;
            if ((((cy) ZeusTransformUtils.preCheckCast(bVar2, cy.class, "com.byted.broadcast.lite")).b - (com.bytedance.android.livesdk.utils.ntp.a.a() / j)) - a2 < 0) {
                return;
            }
            if (a3 <= 0) {
                b();
            } else {
                this.b.add(Observable.timer(a3, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite")));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.d == 0) {
            return;
        }
        i a2 = h.a().a(s.class);
        l.b(a2, FileUtils.FILTER);
        String str = a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
        String str2 = a2.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        bundle.putBoolean("is_mic_room_refresh", true);
        bundle.putBoolean("mic_room_block", true);
        bundle.putBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", true);
        JumpToOtherRoomEvent jumpToOtherRoomEvent = new JumpToOtherRoomEvent(this.d, "live_detail", bundle);
        jumpToOtherRoomEvent.jumpSource = "jump_source_mic_room";
        jumpToOtherRoomEvent.sameRoomRefresh = true;
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            iMicRoomService.setMicRoomJumpType(IMicRoomService.NON_CAROUSEL_TO_CAROUSEL_AUTO);
        }
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.preCheckCast(e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        bundle.putString("mic_room_jump_type", iMicRoomService2 != null ? iMicRoomService2.getMicRoomJumpType() : null);
        this.dataCenter.a("cmd_mic_room_jump", true);
        com.bytedance.android.livesdk.ak.a.a().a(jumpToOtherRoomEvent);
    }
}
