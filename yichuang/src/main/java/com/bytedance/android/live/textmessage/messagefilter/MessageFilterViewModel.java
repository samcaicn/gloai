package com.bytedance.android.live.textmessage.messagefilter;

import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.textmessage.intercept.BaseMessageShowInterceptor;
import com.bytedance.android.live.textmessage.intercept.IMessageShowInterceptor;
import com.bytedance.android.live.textmessage.model.z;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bg;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: MessageFilterViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\f*\u0001\u001a\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u00108\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0016\u0010;\u001a\u0002092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0016\u0010=\u001a\u0002092\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0012\u0010?\u001a\u0002092\b\u0010@\u001a\u0004\u0018\u00010\u0013H\u0002J\u0012\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0015J\u0012\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0015J\u0012\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0017J\u001a\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010@\u001a\u0004\u0018\u00010EH\u0002J\b\u0010F\u001a\u000209H\u0002J\u0012\u0010G\u001a\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010EH\u0002J\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\"0\u0017J\u0012\u0010I\u001a\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010EH\u0002J\u0012\u0010J\u001a\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010EH\u0002J\u0018\u0010K\u001a\u0002092\u000e\u0010L\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010MH\u0002J\u0006\u0010O\u001a\u000209J\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0012\u0010Q\u001a\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010EH\u0002J\u0006\u0010R\u001a\u000209J\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0012\u0010T\u001a\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010EH\u0002J\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\"0\u0017J\u0012\u0010V\u001a\u0002092\b\u0010@\u001a\u0004\u0018\u00010EH\u0016J\u0018\u0010W\u001a\u00020\"2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002J\b\u0010Y\u001a\u000209H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n \r*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0018\u0010\u000f\u001a\n \r*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b+\u0010$R\u000e\u0010-\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00107\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "messaegSceneType", "Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;)V", "MESSAGE_BUFFER_MAX_SIZE", "", "MESSAGE_CUT_OFF_SIZE", "MESSAGE_GUIDE_SHOW_THRESHOLD", "MESSAGE_MAX_SIZE", "SHOW_MESSAGE_PRE_MILLIS", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "SHOW_MESSAGE_PRE_SIZE", "chatMessageBufferQueue", "Ljava/util/Queue;", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "chatMessageCache", "", "chatMessageDataChange", "Landroidx/lifecycle/MutableLiveData;", "Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeEvent;", "consumeMsgRunnable", "com/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel$consumeMsgRunnable$1", "Lcom/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel$consumeMsgRunnable$1;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "giftMessageBufferQueue", "giftMessageCache", "giftMessageDataChange", "guideShow", "", "getGuideShow", "()Landroid/arch/lifecycle/MutableLiveData;", "guideShow$delegate", "Lkotlin/Lazy;", "handler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "iGiftUIStrategy", "Lcom/bytedance/android/live/gift/IOuterGiftUIStrategy;", "isEmptyList", "isEmptyList$delegate", "isEnableScrollOptimize", "getMessaegSceneType", "()Lcom/bytedance/android/livesdkapi/depend/live/MessageSceneType;", "messageInterceptors", "Lcom/bytedance/android/live/textmessage/intercept/IMessageShowInterceptor;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "newUserActionMessage", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "userActionMessage", "configGiftTextBackgroundIfNeed", "", "textMessage", "consumeChatMessage", "chatMessage", "consumeGiftMessage", "giftMessage", "consumeMessage", "message", "getChatMessageCache", "getGiftMessageCache", "getNewUserActionMessage", "getTextMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "initMessageInterceptors", "isChatMessage", "isEmpty", "isGiftMessage", "isUserActionMessage", "mediaImDelete", "msgIds", "", "", "onAttach", "onChatMessageChanged", "onChatMessageFilter", "onDetach", "onGiftMessageChanged", "onGiftMessageFilter", "onGuideShow", "onMessage", "shouldInterceptMessage", "absTextMessage", "showGuideIfNeed", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.messagefilter.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageFilterViewModel implements g {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final Integer e;
    private final Integer f;
    private final List<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> g;
    private final List<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> h;
    private final MutableLiveData<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> i;
    private final MutableLiveData<DataChangeEvent> j;
    private final MutableLiveData<DataChangeEvent> k;
    private final kotlin.g l;
    private final kotlin.g m;
    private com.bytedance.android.livesdk.chatroom.textmessage.b<i> n;
    private com.ss.ugc.live.b.a.c_.d o;
    private List<IMessageShowInterceptor> p;
    private Room q;
    private com.bytedance.android.live.gift.d r;
    private final boolean s;
    private final Queue<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> t;
    private final Queue<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> u;
    private final WeakHandler v;
    private final a w;
    private final com.bytedance.ies.sdk.widgets.a x;
    private final MessageSceneType y;

    /* compiled from: MessageFilterViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/os/Message;", "kotlin.jvm.PlatformType", "handleMsg"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.messagefilter.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements WeakHandler.IHandler {
        public static final c a = new c();

        c() {
        }

        public final void handleMsg(Message message) {
        }
    }

    private final MutableLiveData<Boolean> h() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.l.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    private final MutableLiveData<Boolean> i() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(this.m.a(), MutableLiveData.class, "com.byted.broadcast.lite");
    }

    public MessageFilterViewModel(com.bytedance.ies.sdk.widgets.a aVar, MessageSceneType messageSceneType) {
        l.d(messageSceneType, "messaegSceneType");
        this.x = aVar;
        this.y = messageSceneType;
        this.a = 200;
        this.b = 70;
        this.c = 100;
        this.d = 5;
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_SIZE;
        l.b(settingKey, "LiveConfigSettingKeys.LI…_WIDGET_SHOW_MSG_PER_SIZE");
        this.e = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        SettingKey<Integer> settingKey2 = LiveConfigSettingKeys.LIVE_TEXT_WIDGET_SHOW_MSG_PER_MILLIS;
        l.b(settingKey2, "LiveConfigSettingKeys.LI…IDGET_SHOW_MSG_PER_MILLIS");
        this.f = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        this.g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.h = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
        this.m = h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
        this.p = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.s = true;
        this.t = (Queue) ZeusTransformUtils.preCheckCast(new ArrayDeque(100), Queue.class, "com.byted.broadcast.lite");
        this.u = (Queue) ZeusTransformUtils.preCheckCast(new ArrayDeque(100), Queue.class, "com.byted.broadcast.lite");
        this.v = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(c.a, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
        this.w = new a();
    }

    /* compiled from: MessageFilterViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.messagefilter.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<MutableLiveData<Boolean>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(false);
            return mutableLiveData;
        }
    }

    /* compiled from: MessageFilterViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MutableLiveData;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.messagefilter.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<MutableLiveData<Boolean>> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(true);
            return mutableLiveData;
        }
    }

    /* compiled from: MessageFilterViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/textmessage/messagefilter/MessageFilterViewModel$consumeMsgRunnable$1", "Ljava/lang/Runnable;", "run", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.messagefilter.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            while (true) {
                int size = list.size();
                Integer num = MessageFilterViewModel.this.e;
                l.b(num, "SHOW_MESSAGE_PRE_SIZE");
                if (l.a(size, num.intValue()) >= 0 || MessageFilterViewModel.this.t.size() == 0) {
                    break;
                }
                Object poll = MessageFilterViewModel.this.t.poll();
                l.b(poll, "giftMessageBufferQueue.poll()");
                list.add(poll);
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            while (true) {
                int size2 = list2.size();
                Integer num2 = MessageFilterViewModel.this.e;
                l.b(num2, "SHOW_MESSAGE_PRE_SIZE");
                if (l.a(size2, num2.intValue()) >= 0 || MessageFilterViewModel.this.u.size() == 0) {
                    break;
                }
                Object poll2 = MessageFilterViewModel.this.u.poll();
                l.b(poll2, "chatMessageBufferQueue.poll()");
                list2.add(poll2);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MessageFilterViewModel.this.b((com.bytedance.android.livesdk.chatroom.textmessage.b<i>) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                MessageFilterViewModel.this.a((com.bytedance.android.livesdk.chatroom.textmessage.b<i>) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite"));
            }
            MessageFilterViewModel.this.v.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, "com.byted.broadcast.lite"), MessageFilterViewModel.this.f.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        if (this.h.size() >= this.a) {
            this.h.subList(0, this.b).clear();
        }
        this.h.add(bVar);
        this.k.postValue(new DataChangeEvent(DataChangeState.NEW_INSERT, 0L, bVar));
        j();
        if (l.a((Boolean) ZeusTransformUtils.preCheckCast(i().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            i().postValue(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        if (this.g.size() >= this.a) {
            this.g.subList(0, this.b).clear();
        }
        this.g.add(bVar);
        this.j.postValue(new DataChangeEvent(DataChangeState.NEW_INSERT, 0L, bVar));
        j();
        if (l.a((Boolean) ZeusTransformUtils.preCheckCast(i().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            i().postValue(false);
        }
    }

    private final void j() {
        if (l.a((Boolean) ZeusTransformUtils.preCheckCast(h().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            return;
        }
        int size = this.g.size() + this.h.size();
        if (this.n != null) {
            size++;
        }
        if (size >= this.d) {
            h().postValue(true);
        }
    }

    public final void a() {
        k a2;
        if (this.o == null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.x;
            this.o = aVar != null ? (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite") : null;
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.x;
        this.q = (aVar2 == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar2)) == null) ? null : a2.a();
        IGiftService iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite");
        this.r = iGiftService != null ? iGiftService.getGiftUIStrategy() : null;
        com.ss.ugc.live.b.a.c_.d dVar = this.o;
        if (dVar != null) {
            dVar.a(MessageType.GIFT.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.FREE_CELL_GIFT_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.DOODLE_GIFT.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.GIFT_GROUP.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.GAME_GIFT_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.CHAT.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.SCREEN.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.LIKE_MESSAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.MEMBER.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.SOCIAL.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.FANS_CLUB.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.IM_DELETE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.PRIVILEGE_BARRAGE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        k();
        if (this.s) {
            this.v.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this.w, Runnable.class, "com.byted.broadcast.lite"), this.f.intValue());
        }
    }

    private final void k() {
        Room room = this.q;
        if (room != null) {
            this.p.add(new BaseMessageShowInterceptor(room));
        }
    }

    public final void b() {
        com.ss.ugc.live.b.a.c_.d dVar = this.o;
        if (dVar != null) {
            dVar.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        }
        this.g.clear();
        this.h.clear();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bg.class)) {
            a(((bg) ZeusTransformUtils.preCheckCast(bVar2, bg.class, "com.byted.broadcast.lite")).a());
            return;
        }
        if ((ZeusTransformUtils.instanceOf(bVar2, az.class) && ((az) ZeusTransformUtils.preCheckCast(bVar2, az.class, "com.byted.broadcast.lite")).g()) || d(a(bVar2))) {
            return;
        }
        if (bVar2 == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.BaseLiveMessage");
        }
        a((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite"));
    }

    private final void a(i iVar) {
        if (d((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite")) && !b((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.chatroom.textmessage.b<i> a2 = a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            if (a2 != null) {
                c(a2);
                if (this.s && this.t.size() < this.c) {
                    this.t.add(a2);
                    return;
                } else {
                    b(a2);
                    return;
                }
            }
            return;
        }
        if (e((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite")) && !c((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.chatroom.textmessage.b<i> a3 = a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            if (a3 != null) {
                if (this.s && this.u.size() < this.c) {
                    this.u.add(a3);
                    return;
                } else {
                    a(a3);
                    return;
                }
            }
            return;
        }
        if (f((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.chatroom.textmessage.b<i> a4 = a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(iVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            this.n = a4;
            this.i.postValue(a4);
            if (l.a((Boolean) ZeusTransformUtils.preCheckCast(i().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                i().postValue(false);
            }
        }
    }

    private final void a(List<Long> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            if (this.g.size() == 0 && this.h.size() == 0) {
                return;
            }
            Set set = (Set) ZeusTransformUtils.preCheckCast(new HashSet((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")), Set.class, "com.byted.broadcast.lite");
            int size = ((Collection) ZeusTransformUtils.preCheckCast(this.g, Collection.class, "com.byted.broadcast.lite")).size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                com.bytedance.android.livesdk.chatroom.textmessage.b bVar = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.g.get(size), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
                if ((bVar != null ? bVar.t() : null) != null) {
                    i t = bVar.t();
                    l.b(t, "tempMsg.message");
                    if (set.contains(Long.valueOf(t.getMessageId()))) {
                        this.g.remove(size);
                        MutableLiveData<DataChangeEvent> mutableLiveData = this.j;
                        DataChangeState dataChangeState = DataChangeState.OLD_REMOVE;
                        i t2 = bVar.t();
                        l.b(t2, "tempMsg.message");
                        mutableLiveData.postValue(new DataChangeEvent(dataChangeState, t2.getMessageId(), null));
                    }
                }
            }
            int size2 = ((Collection) ZeusTransformUtils.preCheckCast(this.h, Collection.class, "com.byted.broadcast.lite")).size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                }
                com.bytedance.android.livesdk.chatroom.textmessage.b bVar2 = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast(this.h.get(size2), com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
                if ((bVar2 != null ? bVar2.t() : null) != null) {
                    i t3 = bVar2.t();
                    l.b(t3, "tempMsg.message");
                    if (set.contains(Long.valueOf(t3.getMessageId()))) {
                        this.h.remove(size2);
                        MutableLiveData<DataChangeEvent> mutableLiveData2 = this.k;
                        DataChangeState dataChangeState2 = DataChangeState.OLD_REMOVE;
                        i t4 = bVar2.t();
                        l.b(t4, "tempMsg.message");
                        mutableLiveData2.postValue(new DataChangeEvent(dataChangeState2, t4.getMessageId(), null));
                    }
                }
            }
            com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar3 = this.n;
            if ((bVar3 != null ? bVar3.t() : null) != null) {
                com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar4 = this.n;
                if (bVar4 == null) {
                    l.a();
                }
                i t5 = bVar4.t();
                l.b(t5, "userActionMessage!!.message");
                if (set.contains(Long.valueOf(t5.getMessageId()))) {
                    this.n = (com.bytedance.android.livesdk.chatroom.textmessage.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.textmessage.b.class, "com.byted.broadcast.lite");
                    this.i.postValue((Object) null);
                }
            }
        }
    }

    private final void c(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        com.bytedance.android.live.gift.d dVar;
        if (e.a(IGiftCoreService.class) == null) {
            return;
        }
        i t = bVar.t();
        if (ZeusTransformUtils.instanceOf(t, az.class)) {
            int a2 = ((az) ZeusTransformUtils.preCheckCast(t, az.class, "com.byted.broadcast.lite")).a() * ((az) ZeusTransformUtils.preCheckCast(t, az.class, "com.byted.broadcast.lite")).b();
            com.bytedance.android.live.gift.d dVar2 = this.r;
            if (dVar2 != null) {
                ((az) ZeusTransformUtils.preCheckCast(t, az.class, "com.byted.broadcast.lite")).b = dVar2.getGiftViewBg(a2);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(t, bb.class)) {
            com.bytedance.android.livesdk.gift.model.c s = ((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).s();
            if (s == null) {
                IGiftCoreService iGiftCoreService = (IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite");
                s = iGiftCoreService != null ? iGiftCoreService.findGiftById(((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).g()) : null;
            }
            int e = (s != null ? s.e() : 0) * ((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).p();
            com.bytedance.android.live.gift.d dVar3 = this.r;
            if (dVar3 != null) {
                ((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).s = dVar3.getGiftViewBg(e);
                return;
            }
            return;
        }
        if (!ZeusTransformUtils.instanceOf(t, af.class) || (dVar = this.r) == null) {
            return;
        }
        ((af) ZeusTransformUtils.preCheckCast(t, af.class, "com.byted.broadcast.lite")).m = dVar.getGiftViewBg(com.bytedance.android.live.textmessage.messagefilter.widget.a.a((af) ZeusTransformUtils.preCheckCast(t, af.class, "com.byted.broadcast.lite")));
    }

    private final com.bytedance.android.livesdk.chatroom.textmessage.b<i> a(com.ss.ugc.live.b.a.a_.b bVar) {
        return z.a((i) ZeusTransformUtils.preCheckCast((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), i.class, "com.byted.broadcast.lite"), this.y);
    }

    private final boolean b(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IBroadcastService.class);
        l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
        return ((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).getMsgFilter().a(bVar2);
    }

    private final boolean c(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IBroadcastService.class);
        l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
        return ((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).getMsgFilter().b(bVar2);
    }

    private final boolean d(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        return (bVar2 != null && bVar2.getIntType() == MessageType.GIFT.getIntType()) || (bVar2 != null && bVar2.getIntType() == MessageType.FREE_CELL_GIFT_MESSAGE.getIntType()) || ((bVar2 != null && bVar2.getIntType() == MessageType.DOODLE_GIFT.getIntType()) || ((bVar2 != null && bVar2.getIntType() == MessageType.GIFT_GROUP.getIntType()) || (bVar2 != null && bVar2.getIntType() == MessageType.GAME_GIFT_MESSAGE.getIntType())));
    }

    private final boolean e(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        return (bVar2 != null && bVar2.getIntType() == MessageType.CHAT.getIntType()) || (bVar2 != null && bVar2.getIntType() == MessageType.SCREEN.getIntType()) || (bVar2 != null && bVar2.getIntType() == MessageType.PRIVILEGE_BARRAGE.getIntType());
    }

    private final boolean f(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        return (bVar2 != null && bVar2.getIntType() == MessageType.LIKE_MESSAGE.getIntType()) || (bVar2 != null && bVar2.getIntType() == MessageType.MEMBER.getIntType()) || ((bVar2 != null && bVar2.getIntType() == MessageType.SOCIAL.getIntType()) || (bVar2 != null && bVar2.getIntType() == MessageType.FANS_CLUB.getIntType()));
    }

    private final boolean d(com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        if (bVar == null) {
            return true;
        }
        Iterator<IMessageShowInterceptor> it = this.p.iterator();
        while (it.hasNext()) {
            if (((IMessageShowInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IMessageShowInterceptor.class, "com.byted.broadcast.lite")).a(bVar)) {
                return true;
            }
        }
        return false;
    }

    public final MutableLiveData<com.bytedance.android.livesdk.chatroom.textmessage.b<i>> c() {
        return this.i;
    }

    public final MutableLiveData<DataChangeEvent> d() {
        return this.j;
    }

    public final MutableLiveData<DataChangeEvent> e() {
        return this.k;
    }

    public final MutableLiveData<Boolean> f() {
        return h();
    }

    public final MutableLiveData<Boolean> g() {
        return i();
    }
}
