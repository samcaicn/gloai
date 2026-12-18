package com.bytedance.android.livesdk.chatroom.viewmodule;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.CommonShortTouchEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.DynamicCommonIconModel;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.eh;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.ShortTouchResponseData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: CommonShortTouchWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\b\u0010$\u001a\u00020\u0015H\u0016J\b\u0010%\u001a\u00020\u0015H\u0016J\u0010\u0010&\u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010'J\u0012\u0010(\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u0015H\u0016J\b\u0010,\u001a\u00020\u0015H\u0016J$\u0010-\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J\b\u00101\u001a\u00020\"H\u0002J\u0010\u00102\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J\u0010\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\"H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/CommonShortTouchWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "closeRoomInterceptors", "", "Lcom/bytedance/android/livesdk/callback/CloseRoomInterceptor;", "(Ljava/util/List;)V", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mIconModelMap", "Ljava/util/HashMap;", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;", "Lkotlin/collections/HashMap;", "roomId", "", "stiFramework", "Lcom/bytedance/android/livesdkapi/sti/framework/IShortTermIconFramework;", "stiManager", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "addOrUpdateIconModel", "", "info", "Lcom/bytedance/android/live/base/model/ShortTouchArea;", "checkAndUpdateConfig", "shortTouchArea", "checkShortTouchAreaInfo", "", "shortAreaInfo", "createCommonIconModel", "deleteIconModel", "type", "log", "event", "", "moveIconModel", "onCreate", "onDestroy", "onEvent", "Lcom/bytedance/android/livesdk/chatroom/event/CommonShortTouchEvent;", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onPause", "onResume", "processInfo", "time", "existInfo", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModelExistInfo;", "recordEnterRoomAndCombineParams", "shakeIconModel", "withTrackParamsSuffix", IHostAction.BUNDLE_URL, "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonShortTouchWidget extends RoomWidget implements com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private IShortTermIconFramework b;
    private IShortTermIndicatorManager c;
    private final HashMap<Integer, CommonIconModel> d;
    private Disposable e;
    private long f;
    private final List<com.bytedance.android.livesdk.l.a> g;

    /* compiled from: CommonShortTouchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/CommonShortTouchEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<CommonShortTouchEvent> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((CommonShortTouchEvent) ZeusTransformUtils.preCheckCast(obj, CommonShortTouchEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(CommonShortTouchEvent commonShortTouchEvent) {
            CommonShortTouchWidget.this.a(commonShortTouchEvent);
        }
    }

    /* compiled from: CommonShortTouchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/ShortTouchResponseData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<ShortTouchResponseData>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<ShortTouchResponseData> dVar) {
            com.bytedance.android.livesdk.provider.a.b a;
            if (dVar == null || dVar.data == null) {
                CommonShortTouchWidget.this.a("query short touch error", "invalid response");
                return;
            }
            if (CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(((ShortTouchResponseData) ZeusTransformUtils.preCheckCast(dVar.data, ShortTouchResponseData.class, "com.byted.broadcast.lite")).shortTouchAreas, Collection.class, "com.byted.broadcast.lite"))) {
                return;
            }
            Iterator it = ((ShortTouchResponseData) ZeusTransformUtils.preCheckCast(dVar.data, ShortTouchResponseData.class, "com.byted.broadcast.lite")).shortTouchAreas.iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.base.model.f fVar = (com.bytedance.android.live.base.model.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.f_.class, "com.byted.broadcast.lite");
                IAppLog appLog = BDLiveSdk.appLog();
                if (appLog != null && appLog.isTob()) {
                    SettingKey<List<Integer>> settingKey = LiveConfigSettingKeys.LIVE_TOB_DISABLE_SHORT_TOUCH_TYPE_LIST;
                    kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…BLE_SHORT_TOUCH_TYPE_LIST");
                    if (((List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite")).contains(Integer.valueOf(fVar.a)) && (a = com.bytedance.android.livesdk.provider.a.b.a.a()) != null && a.b(10001)) {
                    }
                }
                CommonShortTouchWidget.this.a(fVar, ((Extra) dVar.extra).now, (com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.f) ZeusTransformUtils.preCheckCast(CommonShortTouchWidget.this.dataCenter.b("data_common_short_touch_exist_info", (Object) null), com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.f.class, "com.byted.broadcast.lite"));
                if (CommonShortTouchWidget.this.a(fVar)) {
                    CommonShortTouchWidget.this.b(fVar);
                    CommonShortTouchWidget.this.c(fVar);
                }
            }
        }
    }

    /* compiled from: CommonShortTouchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Throwable> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CommonShortTouchWidget commonShortTouchWidget = CommonShortTouchWidget.this;
            StringBuilder sb = new StringBuilder();
            sb.append("exception: ");
            sb.append(th == null ? "null" : th.getMessage());
            commonShortTouchWidget.a("query short touch error", sb.toString());
        }
    }

    public CommonShortTouchWidget(List<com.bytedance.android.livesdk.l.a> list) {
        List<com.bytedance.android.livesdk.l.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "closeRoomInterceptors");
        this.g = list2;
        this.d = new HashMap<>();
    }

    /* compiled from: CommonShortTouchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/CommonShortTouchWidget$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void onCreate() {
        Map a2;
        Map a3;
        r<IShortTermIndicatorManager> k;
        r<IShortTermIconFramework> l;
        super.onCreate();
        RoomContext roomContext = this.dataContext;
        String str = null;
        this.b = (roomContext == null || (l = roomContext.l()) == null) ? null : (IShortTermIconFramework) ZeusTransformUtils.preCheckCast(l.c(), IShortTermIconFramework.class, "com.byted.broadcast.lite");
        RoomContext roomContext2 = this.dataContext;
        this.c = (roomContext2 == null || (k = roomContext2.k()) == null) ? null : (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(k.c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(CommonShortTouchEvent.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(MessageType.SHORT_TOUCH_AREA_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        Object b2 = this.dataCenter.b("data_room_id", 0L);
        kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetConstant.DATA_ROOM_ID, 0L)");
        this.f = ((Number) ZeusTransformUtils.preCheckCast(b2, Number.class, "com.byted.broadcast.lite")).longValue();
        com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (!ZeusTransformUtils.instanceOf(a4, t.class)) {
            a4 = null;
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(a4, t.class, "com.byted.broadcast.lite");
        String str2 = (tVar == null || (a3 = tVar.a()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(a3.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
        if (tVar != null && (a2 = tVar.a()) != null) {
            str = (String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite");
        }
        this.e = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).queryShortTouchInfo(this.f, str2 + '-' + str, a()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onDestroy() {
        CrossRoomCountdownProvider.a.a().b(String.valueOf(this.f));
        Object b2 = this.dataCenter.b("data_is_portrait", true);
        kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…t.DATA_IS_PORTRAIT, true)");
        if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.dataCenter.a("data_common_short_touch_exist_info", (Object) null);
        } else {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.f fVar = new com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.f();
            fVar.a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            List<Integer> list = fVar.a;
            Set<Integer> keySet = this.d.keySet();
            kotlin.jvm.internal.l.b(keySet, "mIconModelMap.keys");
            list.addAll((Collection) ZeusTransformUtils.preCheckCast(keySet, Collection.class, "com.byted.broadcast.lite"));
            aVar.a("data_common_short_touch_exist_info", fVar);
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        Iterator<CommonIconModel> it = this.d.values().iterator();
        while (it.hasNext()) {
            ((CommonIconModel) ZeusTransformUtils.preCheckCast(it.next(), CommonIconModel.class, "com.byted.broadcast.lite")).requestDispose();
        }
        this.d.clear();
        this.b = (IShortTermIconFramework) ZeusTransformUtils.preCheckCast((Object) null, IShortTermIconFramework.class, "com.byted.broadcast.lite");
        this.c = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast((Object) null, IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        super.onDestroy();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.bytedance.android.livesdk.provider.a.b a2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        eh ehVar = (eh) ZeusTransformUtils.preCheckCast(bVar2, eh.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.f fVar = ((eh) ZeusTransformUtils.preCheckCast(bVar2, eh.class, "com.byted.broadcast.lite")).b;
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null && appLog.isTob()) {
            SettingKey<List<Integer>> settingKey = LiveConfigSettingKeys.LIVE_TOB_DISABLE_SHORT_TOUCH_TYPE_LIST;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…BLE_SHORT_TOUCH_TYPE_LIST");
            if (((List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite")).contains(Integer.valueOf(fVar.a)) && (a2 = com.bytedance.android.livesdk.provider.a.b.a.a()) != null && a2.b(10001)) {
                return;
            }
        }
        a(fVar, ehVar.timestamp, (com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.f) null);
        if (a(fVar)) {
            if (ehVar.a == 2) {
                a(fVar.a);
                return;
            }
            kotlin.jvm.internal.l.b(fVar, "shortAreaInfo");
            b(fVar);
            c(fVar);
        }
    }

    public final void a(CommonShortTouchEvent commonShortTouchEvent) {
        String a2 = ac.a(commonShortTouchEvent);
        kotlin.jvm.internal.l.b(a2, "JsonUtil.toJSONString(event)");
        a("receive short touch event", a2);
        Integer valueOf = commonShortTouchEvent != null ? Integer.valueOf(commonShortTouchEvent.getB()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            a(commonShortTouchEvent.getC());
            return;
        }
        if (valueOf != null && valueOf.intValue() == 2) {
            b(commonShortTouchEvent.getC());
        } else if (valueOf != null && valueOf.intValue() == 1) {
            c(commonShortTouchEvent.getC());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(com.bytedance.android.live.base.model.f fVar) {
        if (fVar == null) {
            a("check ShortTouchAreaInfo error", "info is null");
            return false;
        }
        if (ShortTermIndicatorConfig.ElementType.getByTypeId(fVar.a) != null) {
            a("check ShortTouchAreaInfo error", "unsupported type: " + fVar.a);
            return false;
        }
        if (fVar.d == 1 || fVar.d == 0) {
            a("check ShortTouchAreaInfo error", "unsupported showType: " + fVar.d);
            return false;
        }
        if (fVar.c == 0 || fVar.c <= 2114) {
            return true;
        }
        a("check ShortTouchAreaInfo error", "unsupported minSdkVersion: " + fVar.c);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(com.bytedance.android.live.base.model.f fVar) {
        int i = fVar.b;
        int i2 = fVar.a;
        IShortTermIndicatorManager iShortTermIndicatorManager = this.c;
        if (iShortTermIndicatorManager != null) {
            ShortTermIndicatorConfig shortTermIndicatorConfig = new ShortTermIndicatorConfig();
            shortTermIndicatorConfig.elements = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            Map map = shortTermIndicatorConfig.elements;
            kotlin.jvm.internal.l.b(map, "elements");
            Integer valueOf = Integer.valueOf(i2);
            ShortTermIndicatorConfig.Element element = new ShortTermIndicatorConfig.Element();
            element.type = i2;
            element.priority = i;
            map.put(valueOf, element);
            iShortTermIndicatorManager.config(shortTermIndicatorConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(com.bytedance.android.live.base.model.f fVar) {
        if (this.d.get(Integer.valueOf(fVar.a)) == null) {
            CommonIconModel d2 = d(fVar);
            d2.a((CommonIconModel.c) ZeusTransformUtils.preCheckCast(new b(), CommonIconModel.c.class, "com.byted.broadcast.lite"));
            IShortTermIconFramework iShortTermIconFramework = this.b;
            if (iShortTermIconFramework != null) {
                iShortTermIconFramework.load((IIconModel) ZeusTransformUtils.preCheckCast(d2, IIconModel.class, "com.byted.broadcast.lite"), Integer.valueOf(fVar.a));
                return;
            }
            return;
        }
        CommonIconModel commonIconModel = (CommonIconModel) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(fVar.a)), CommonIconModel.class, "com.byted.broadcast.lite");
        if (commonIconModel != null) {
            commonIconModel.b(fVar);
        }
    }

    /* compiled from: CommonShortTouchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/CommonShortTouchWidget$addOrUpdateIconModel$1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel$Listener;", "onCreate", "", "iconModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements CommonIconModel.c {
        b() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel.c
        public void a(CommonIconModel commonIconModel) {
            kotlin.jvm.internal.l.d(commonIconModel, "iconModel");
            ((Map) ZeusTransformUtils.preCheckCast(CommonShortTouchWidget.this.d, Map.class, "com.byted.broadcast.lite")).put(Integer.valueOf(commonIconModel.getI().a), commonIconModel);
            commonIconModel.a((CommonIconModel.c) null);
        }
    }

    private final String a() {
        JSONObject jSONObject = new JSONObject();
        w.d dVar = new w.d();
        dVar.a = CrossRoomCountdownProvider.a.a().a(String.valueOf(this.f));
        if (((Long) ZeusTransformUtils.preCheckCast(dVar.a, Long.class, "com.byted.broadcast.lite")) != null) {
            jSONObject.put("csj_finish_time", ((Long) ZeusTransformUtils.preCheckCast(dVar.a, Long.class, "com.byted.broadcast.lite")).longValue());
        } else {
            com.bytedance.android.livesdk.provider.a.b a2 = com.bytedance.android.livesdk.provider.a.b.a.a();
            if (a2 != null && a2.b()) {
                dVar.a = Long.valueOf(System.currentTimeMillis());
            }
        }
        Long l = (Long) ZeusTransformUtils.preCheckCast(dVar.a, Long.class, "com.byted.broadcast.lite");
        if (l != null) {
            ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue();
            this.g.add(0, new f(dVar));
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.b(jSONObject2, "params.toString()");
        return jSONObject2;
    }

    /* compiled from: CommonShortTouchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/CommonShortTouchWidget$recordEnterRoomAndCombineParams$1$1", "Lcom/bytedance/android/livesdk/callback/CloseRoomInterceptor;", "intercept", "", "r", "Ljava/lang/Runnable;", "skippingToOtherRoom", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements com.bytedance.android.livesdk.l.a {
        final /* synthetic */ w.d b;

        f(w.d dVar) {
            this.b = dVar;
        }

        @Override // com.bytedance.android.livesdk.l.a
        public boolean intercept(Runnable r, boolean skippingToOtherRoom) {
            com.bytedance.android.livesdk.provider.a.b a;
            com.bytedance.android.livesdk.provider.a.b a2 = com.bytedance.android.livesdk.provider.a.b.a.a();
            Integer valueOf = a2 != null ? Integer.valueOf(a2.f()) : null;
            if (skippingToOtherRoom || (System.currentTimeMillis() > ((Long) ZeusTransformUtils.preCheckCast(this.b.a, Long.class, "com.byted.broadcast.lite")).longValue() && valueOf != null && valueOf.intValue() == -1)) {
                return false;
            }
            if (valueOf != null && valueOf.intValue() == -1 && (a = com.bytedance.android.livesdk.provider.a.b.a.a()) != null && a.b()) {
                return false;
            }
            ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(CommonShortTouchWidget.this.context, CrossRoomCountdownProvider.a.a(CommonShortTouchWidget.this.a(CrossRoomCountdownProvider.a.d()), skippingToOtherRoom) + "&task_type=" + valueOf + "&endTime=" + ((Long) ZeusTransformUtils.preCheckCast(this.b.a, Long.class, "com.byted.broadcast.lite")));
            return true;
        }
    }

    private final CommonIconModel d(com.bytedance.android.live.base.model.f fVar) {
        if (fVar.i == 1) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            return (CommonIconModel) ZeusTransformUtils.preCheckCast(new DynamicCommonIconModel(fVar, aVar, 0, 4, null), CommonIconModel.class, "com.byted.broadcast.lite");
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar2, "dataCenter");
        return new CommonIconModel(fVar, aVar2, 0, 4, null);
    }

    public void onResume() {
        super.onResume();
        IShortTermIconFramework iShortTermIconFramework = this.b;
        if (iShortTermIconFramework != null) {
            iShortTermIconFramework.onResume();
        }
    }

    public void onPause() {
        super.onPause();
        IShortTermIconFramework iShortTermIconFramework = this.b;
        if (iShortTermIconFramework != null) {
            iShortTermIconFramework.onPause();
        }
    }

    private final void a(int i) {
        CommonIconModel commonIconModel = (CommonIconModel) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), CommonIconModel.class, "com.byted.broadcast.lite");
        if (commonIconModel != null) {
            commonIconModel.f();
        }
        this.d.remove(Integer.valueOf(i));
    }

    private final void b(int i) {
        CommonIconModel commonIconModel = (CommonIconModel) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), CommonIconModel.class, "com.byted.broadcast.lite");
        if (commonIconModel != null) {
            commonIconModel.g();
        }
    }

    private final void c(int i) {
        CommonIconModel commonIconModel = (CommonIconModel) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), CommonIconModel.class, "com.byted.broadcast.lite");
        if (commonIconModel != null) {
            commonIconModel.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", str);
        map.put("event_info", str2);
        com.bytedance.android.livesdk.log.j.b().a("ttlive_short_touch", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.base.model.f fVar, long j, com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.f fVar2) {
        com.bytedance.android.live.base.model.h hVar;
        String str;
        com.bytedance.android.live.base.model.h hVar2;
        if (fVar != null) {
            fVar.e = j;
        }
        if ((fVar2 != null ? fVar2.a : null) != null) {
            if (fVar2.a.contains(fVar != null ? Integer.valueOf(fVar.a) : null) && fVar != null && (hVar2 = fVar.f) != null) {
                hVar2.m = false;
            }
        }
        if (fVar == null || (hVar = fVar.f) == null || (str = hVar.a) == null || !CrossRoomCountdownProvider.a.a().c(String.valueOf(this.f))) {
            return;
        }
        fVar.f.a = a(str);
        String str2 = fVar.f.b_;
        com.bytedance.android.live.base.model.h hVar3 = fVar.f;
        kotlin.jvm.internal.l.b(str2, "fallback");
        hVar3.b = a(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        String str2;
        com.bytedance.live.datacontext.IMutableNonNull<Room> a2;
        Room room;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        String c2 = com.bytedance.android.livesdk.chatroom.utils.n.c();
        kotlin.jvm.internal.l.b(c2, "adTrackKey");
        map.put("ad_track_extra", c2);
        String f2 = com.bytedance.android.livesdk.chatroom.utils.n.f();
        if (f2 == null) {
            f2 = "";
        }
        map.put("video_id", f2);
        RoomContext roomContext = getDataContext();
        if (roomContext == null || (a2 = roomContext.a()) == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) == null || (str2 = room.getLog_pb()) == null) {
            str2 = "";
        }
        map.put(DefaultLivePlayerActivity.LOG_PB, str2);
        boolean b2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(kotlin.e.n.d(str, '/', (String) null, 2, (Object) null), CharSequence.class, "com.byted.broadcast.lite"), '?', false, 2, (Object) null);
        StringBuilder sb = new StringBuilder();
        sb.append(b2 ? "" : "?");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            String str4 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
            sb.append('&');
            sb.append(str3);
            sb.append('=');
            sb.append(URLEncoder.encode(str4, "UTF8"));
        }
        return str + sb.toString();
    }
}
