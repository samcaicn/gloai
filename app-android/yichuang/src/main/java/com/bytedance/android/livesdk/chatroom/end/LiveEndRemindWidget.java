package com.bytedance.android.livesdk.chatroom.end;

import android.content.DialogInterface;
import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.c.a.w;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveEndRemindWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001#B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010\u000e\u001a\u00020\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0012J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u001c\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\f\u0010!\u001a\u00020\u001a*\u00020\"H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/end/LiveEndRemindWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "mBlockDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/RoomCenterDialog;", "dismiss", "", "onChanged", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "sendLiveLog", "logTag", "", "actionType", "showBlockDialog", "Lcom/bytedance/android/livesdk/message/model/RemindMessage;", "type", "", "stopLive", "toFormatString", "Lcom/bytedance/android/livesdkapi/message/Text;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveEndRemindWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c.g {
    public static final a a = new a(null);
    private Disposable b;
    private al c;

    public void a(Object[] objArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndRemindWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        final /* synthetic */ int b;

        d(int i) {
            this.b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            al alVar = LiveEndRemindWidget.this.c;
            if (alVar != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("立即关播(");
                long j = this.b;
                l.b(l, "it");
                sb.append((j - l.longValue()) - 1);
                sb.append(')');
                alVar.a(sb.toString());
            }
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveEndRemindWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/end/LiveEndRemindWidget$Companion;", "", "()V", "MILLIS_1000", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void b(Object[] objArr) {
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(MessageType.REMIND.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        this.dataCenter.a("cmd_dismiss_dialog_end", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.b(MessageType.REMIND.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        b();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null) {
            return;
        }
        String a2 = dVar.a();
        if (a2.hashCode() == -774172322 && a2.equals("cmd_dismiss_dialog_end")) {
            b();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, dp.class) && ((dp) ZeusTransformUtils.preCheckCast(bVar2, dp.class, "com.byted.broadcast.lite")).b == 14) {
            a((dp) ZeusTransformUtils.preCheckCast(bVar2, dp.class, "com.byted.broadcast.lite"), ((dp) ZeusTransformUtils.preCheckCast(bVar2, dp.class, "com.byted.broadcast.lite")).b);
        }
    }

    private final String a(Text text) {
        return com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, "").toString();
    }

    private final void a(dp dpVar, int i) {
        b();
        int i2 = dpVar.k;
        al.a b2 = new al.a(this.context, 1).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_center_notice_layout, "layout", "ttlive_dialog_room_center_notice_layout")).a(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_notice, "drawable", "ttlive_ic_notice")), (View.OnClickListener) null).a(false).b(false);
        Text text = dpVar.i;
        l.b(text, "message.noticeTitle");
        al.a a2 = b2.a((CharSequence) ZeusTransformUtils.preCheckCast(a(text), CharSequence.class, "com.byted.broadcast.lite"));
        Text text2 = dpVar.j;
        l.b(text2, "message.noticeContent");
        al a3 = a2.b((CharSequence) ZeusTransformUtils.preCheckCast(a(text2), CharSequence.class, "com.byted.broadcast.lite")).f(17).a((CharSequence) ZeusTransformUtils.preCheckCast("立即关播(" + i2 + ')', CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a();
        this.c = a3;
        if (a3 != null) {
            a3.show();
        }
        String str = dpVar.m;
        if (str != null) {
            l.b(str, "it");
            a(this, str, null, 2, null);
        }
        this.b = com.bytedance.android.livesdk.utils.c.b.a(0L, i2, 1000L, 1000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).doOnComplete((Action) ZeusTransformUtils.preCheckCast(new c(), Action.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(i2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndRemindWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            LiveEndRemindWidget.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndRemindWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Action {
        c() {
        }

        public final void run() {
            al alVar = LiveEndRemindWidget.this.c;
            if (alVar != null) {
                alVar.dismiss();
            }
            LiveEndRemindWidget.this.c();
        }
    }

    static /* synthetic */ void a(LiveEndRemindWidget liveEndRemindWidget, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        liveEndRemindWidget.a(str, str2);
    }

    private final void a(String str, String str2) {
        w<Room> a2;
        Room room;
        RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        if (a3 == null || (a2 = a3.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("anchor_id", room.getOwnerUserId().toString());
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getRoomId()));
        map.put("live_type", ar.a.a(room.getStreamType()));
        if (str2 != null) {
            map.put("action_type", str2);
        }
        h.a().a(str, map, new Object[0]);
    }

    private final void b() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        al alVar = this.c;
        if (alVar != null) {
            alVar.dismiss();
        }
        this.c = (al) ZeusTransformUtils.preCheckCast((Object) null, al.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        w<Room> a2;
        Room room;
        HashMap<String, String> hashMap = new HashMap<>();
        RoomContext a3 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        if (a3 != null && (a2 = a3.a()) != null && (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", room.getOwnerUserId().toString());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", ar.a.a(room.getStreamType()));
        }
        com.bytedance.android.livesdk.ak.a a4 = com.bytedance.android.livesdk.ak.a.a();
        y yVar = new y(49);
        yVar.a(hashMap);
        a4.a(yVar);
    }
}
