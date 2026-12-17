package com.bytedance.android.livesdk.chatroom.textmessage;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AutoStatisticsMessageTypeHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J&\u0010\u001a\u001a\u00020\u001b2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0014\u0010\u001f\u001a\u00020\b2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002J\u0014\u0010 \u001a\u00020\b2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002J\u0014\u0010!\u001a\u00020\b2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002J\u001c\u0010\"\u001a\u00020\u00162\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0$H\u0002J\u0006\u0010%\u001a\u00020\u0016J\u0006\u0010&\u001a\u00020\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/textmessage/AutoStatisticsMessageTypeHelper;", "", "handler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "present", "Lcom/bytedance/android/live/textmessage/presenter/ITextMessageInnerPresenter;", "(Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;Lcom/bytedance/android/live/textmessage/presenter/ITextMessageInnerPresenter;)V", "commentSectionTrackUploadSwitchValue", "", "getHandler", "()Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "mAdminScreenMsgCountPerMin", "", "mFoldMsgCountPerMin", "mMyActionMsgCountPerMin", "mOthersChatMsgCountPerMin", "mScreenMsgTrackRunnable", "Ljava/lang/Runnable;", "mTotalMsgCountPerMin", "getPresent", "()Lcom/bytedance/android/live/textmessage/presenter/ITextMessageInnerPresenter;", "divideMessagesByType", "", "absTextMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "getStringByKey", "", "map", "", "key", "isAdminBarrageMsg", "isOthersChatMsg", "isSelfMsg", "putEnterInfoFromPageSourceFilter", "extraPara", "Ljava/util/HashMap;", "start", "stop", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.l.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AutoStatisticsMessageTypeHelper {
    public static final a a = new a(null);
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private final boolean g;
    private final Runnable h;
    private final WeakHandler i;
    private final com.bytedance.android.live.textmessage.i.b<?> j;

    public AutoStatisticsMessageTypeHelper(WeakHandler weakHandler, com.bytedance.android.live.textmessage.i.b<?> bVar) {
        l.d(weakHandler, "handler");
        l.d(bVar, "present");
        this.i = weakHandler;
        this.j = bVar;
        this.g = true;
        this.h = (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite");
    }

    /* renamed from: c, reason: from getter */
    public final WeakHandler getI() {
        return this.i;
    }

    public final com.bytedance.android.live.textmessage.i.b<?> d() {
        return this.j;
    }

    /* compiled from: AutoStatisticsMessageTypeHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/textmessage/AutoStatisticsMessageTypeHelper$Companion;", "", "()V", "ONE_MINUTE", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.l.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: AutoStatisticsMessageTypeHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/textmessage/AutoStatisticsMessageTypeHelper$mScreenMsgTrackRunnable$1", "Ljava/lang/Runnable;", "run", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.l.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AutoStatisticsMessageTypeHelper.this.d().getViewInterface() != null && AutoStatisticsMessageTypeHelper.this.g) {
                int i = (((AutoStatisticsMessageTypeHelper.this.b - AutoStatisticsMessageTypeHelper.this.d) - AutoStatisticsMessageTypeHelper.this.f) - AutoStatisticsMessageTypeHelper.this.e) - AutoStatisticsMessageTypeHelper.this.c;
                HashMap hashMap = new HashMap();
                Room z_ = AutoStatisticsMessageTypeHelper.this.d().z_();
                l.b(z_, "present.room");
                if (!z_.isLiteTobBroadcast()) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("comment_cnt", String.valueOf(AutoStatisticsMessageTypeHelper.this.c));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("self_action_cnt", String.valueOf(AutoStatisticsMessageTypeHelper.this.d));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("sys_action_cnt", String.valueOf(AutoStatisticsMessageTypeHelper.this.e));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("danmu_cnt", String.valueOf(AutoStatisticsMessageTypeHelper.this.f));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("other_message_cnt", String.valueOf(i));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_anchor", AutoStatisticsMessageTypeHelper.this.d().c() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                    AutoStatisticsMessageTypeHelper.this.a((HashMap<String, String>) hashMap);
                    h.a().a("livesdk_comment_screen_message_monitor", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
                } else {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("shoot_way", "direct_shoot");
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                    Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                    Room z_2 = AutoStatisticsMessageTypeHelper.this.d().z_();
                    l.b(z_2, "present.room");
                    map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(z_2.getId()));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("danmu_cnt", String.valueOf(AutoStatisticsMessageTypeHelper.this.f));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("comment_cnt", String.valueOf(AutoStatisticsMessageTypeHelper.this.b));
                    h.a().a("tobsdk_livesdk_comment_screen_message_monitor", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
                }
                AutoStatisticsMessageTypeHelper.this.b = 0;
                AutoStatisticsMessageTypeHelper.this.d = 0;
                AutoStatisticsMessageTypeHelper.this.f = 0;
                AutoStatisticsMessageTypeHelper.this.e = 0;
                AutoStatisticsMessageTypeHelper.this.c = 0;
                AutoStatisticsMessageTypeHelper.this.getI().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, "com.byted.broadcast.lite"), 60000L);
            }
        }
    }

    public final void a() {
        this.i.postDelayed(this.h, 60000L);
    }

    public final void b() {
        this.i.removeCallbacks(this.h);
    }

    public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        l.d(bVar, "absTextMessage");
        this.b++;
        if (b((com.bytedance.android.livesdk.chatroom.textmessage.b<?>) bVar)) {
            this.d++;
            return;
        }
        if (d((com.bytedance.android.livesdk.chatroom.textmessage.b<?>) bVar)) {
            this.f++;
        } else if (this.j.a(bVar)) {
            this.e++;
        } else if (c((com.bytedance.android.livesdk.chatroom.textmessage.b<?>) bVar)) {
            this.c++;
        }
    }

    private final boolean b(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
        return l.a(bVar.w(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.android.livesdk.message.model.i, java.lang.Object] */
    private final boolean c(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
        if (l.a(bVar.w(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            MessageType messageType = MessageType.CHAT;
            var t = bVar.t();
            l.b((Object) t, "absTextMessage.message");
            if (messageType == t.getMessageType()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.bytedance.android.livesdk.message.model.i, java.lang.Object] */
    private final boolean d(com.bytedance.android.livesdk.chatroom.textmessage.b<?> bVar) {
        MessageType messageType = MessageType.SCREEN;
        var t = bVar.t();
        l.b((Object) t, "absTextMessage.message");
        return messageType == t.getMessageType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(HashMap<String, String> hashMap) {
        com.bytedance.android.livesdk.log.filter.i a2 = h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a2, t.class)) {
            Map<String, String> a3 = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", a(a3, "enter_from_merge"));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", a(a3, "enter_method"));
        }
    }

    private final String a(Map<String, String> map, String str) {
        String str2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return (map2 == null || (str2 = (String) ZeusTransformUtils.preCheckCast(map2.get(str), String.class, "com.byted.broadcast.lite")) == null) ? "" : str2;
    }
}
