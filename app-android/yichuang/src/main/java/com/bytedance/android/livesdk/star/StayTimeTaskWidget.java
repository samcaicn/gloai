package com.bytedance.android.livesdk.star;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.livesdk.event.BannerH5RoomStatusChangeEvent;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdk.message.model.n;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: StayTimeTaskWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\rJ\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/star/StayTimeTaskWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "mMessageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "sendLogAndMonitor", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StayTimeTaskWidget extends LiveRecyclableWidget implements g {
    public static final a a = new a(null);
    private Room b;
    private d c;

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
    }

    /* compiled from: StayTimeTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/star/StayTimeTaskWidget$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        if (this.dataCenter != null) {
            this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (String) null), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = dVar;
            if (dVar != null) {
                dVar.a(MessageType.CNY_REWARD_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        this.b = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d dVar = this.c;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        Room room;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(bVar2, "message");
        if (ZeusTransformUtils.instanceOf(bVar2, n.class) && (room = this.b) != null) {
            eb a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(room.getId(), (ImageModel) null, "", 10, ((n) ZeusTransformUtils.preCheckCast(bVar2, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a, "#FF004F", "1001", "");
            d dVar = this.c;
            if (dVar != null) {
                dVar.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(a2, com.ss.ugc.live.b.a.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
            }
            try {
                o.a aVar = o.a;
                JSONObject put = new JSONObject().put("banner_content", ((n) ZeusTransformUtils.preCheckCast(bVar2, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b);
                com.bytedance.android.livesdk.ak.a a3 = com.bytedance.android.livesdk.ak.a.a();
                l.b(put, "content");
                a3.a(new BannerH5RoomStatusChangeEvent(1, "cny_task_reward", put));
                o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
            }
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.p(1, 1));
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.p(2, 1));
            a(bVar2);
        }
    }

    private final void a(com.ss.ugc.live.b.a.a_.b bVar) {
        Map<String, String> a2;
        String str;
        Map<String, String> a3;
        String str2;
        Map<String, String> a4;
        String str3;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(bVar2, n.class)) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("lucky_num", ((n) ZeusTransformUtils.preCheckCast(bVar2, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b);
            i a5 = h.a().a(s.class);
            if (a5 != null && (a4 = a5.a()) != null && (str3 = (String) ZeusTransformUtils.preCheckCast(a4.get("enter_from_merge"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("enter_from_merge", str3);
            }
            if (a5 != null && (a3 = a5.a()) != null && (str2 = (String) ZeusTransformUtils.preCheckCast(a3.get("enter_method"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("enter_method", str2);
            }
            if (a5 != null && (a2 = a5.a()) != null && (str = (String) ZeusTransformUtils.preCheckCast(a2.get("action_type"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("action_type", str);
            }
            h.a().a("livesdk_dur_task_finish_show", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Room.class);
            glide.a("ttlive_cny_stay_time_task_message", 1, new JSONObject());
            Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new b(bVar2), ObservableOnSubscribe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).observeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StayTimeTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00010\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements ObservableOnSubscribe<T> {
        final /* synthetic */ com.ss.ugc.live.b.a.a_.b a;

        b(com.ss.ugc.live.b.a.a_.b bVar) {
            this.a = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final void subscribe(ObservableEmitter<ab> observableEmitter) {
            l.d((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "it");
            com.bytedance.android.live.core.b_.a.b("ttlive_cny_stay_time_task_message", GsonHelper.get().toJson(this.a));
        }
    }
}
