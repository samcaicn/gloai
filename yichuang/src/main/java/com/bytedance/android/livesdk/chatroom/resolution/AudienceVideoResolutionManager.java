package com.bytedance.android.livesdk.chatroom.resolution;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.ac;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.PullStreamUpdateMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.prefs.Property;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: AudienceVideoResolutionManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u0006\u0010'\u001a\u00020\u001aJ\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020\u0004J\u0010\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020#H\u0002J\u0010\u0010,\u001a\u00020&2\u0006\u0010+\u001a\u00020#H\u0002J\u0018\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0007J\u0012\u00102\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010#H\u0002J\u001c\u00103\u001a\u00020&2\b\u00104\u001a\u0004\u0018\u00010\u00172\b\u00105\u001a\u0004\u0018\u000106H\u0007J\b\u00107\u001a\u00020&H\u0007J\b\u00108\u001a\u00020&H\u0002J\u0010\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020\u0006H\u0007J\u000e\u0010;\u001a\u00020&2\u0006\u0010<\u001a\u00020\u0006J\b\u0010=\u001a\u00020\u001aH\u0007J\u0010\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020\u0006H\u0002J\b\u0010@\u001a\u00020\u001aH\u0007J\u001e\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u00042\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040DH\u0002J\u0010\u0010E\u001a\u00020&2\u0006\u0010<\u001a\u00020\u0006H\u0002J\u0010\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\u0006H\u0007J\u0010\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020JH\u0007J\u0018\u0010K\u001a\u00020&2\u0006\u0010L\u001a\u00020M2\u0006\u0010?\u001a\u00020\u0006H\u0002J\u0010\u0010N\u001a\u00020&2\u0006\u0010O\u001a\u00020#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00110 j\b\u0012\u0004\u0012\u00020\u0011`!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/resolution/AudienceVideoResolutionManager;", "", "()V", "LD_LEVEL", "", "RESOLUTION_AUTO", "", "RESOLUTION_HD", "RESOLUTION_LD", "RESOLUTION_ORIGIN", "RESOLUTION_SD", "RESOLUTION_UHD", "ROOM_SCENE_KEY", "TAG", "TRACK_PERFORMANCE_AUDIENCE_CHANGE", "TRACK_PERFORMANCE_AUDIENCE_QUIT", "currentResolution", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveCoreSDKData$Quality;", "currentStreamLevel", "fetchRoomInfoDispose", "Lio/reactivex/disposables/Disposable;", "mDataCenter", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "redDotNeedShow", "Lcom/bytedance/android/livesdkapi/depend/prefs/Property;", "", "getRedDotNeedShow", "()Lcom/bytedance/android/livesdkapi/depend/prefs/Property;", "redDotNeedShow$delegate", "Lkotlin/Lazy;", "resolutionList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "roomInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "streamControlType", "clearLastRoomInfo", "", "enable", "exitLive", "getCurrentResolutionIconRes", "handleAnchorDegreeStreamLevel", "sceneRoom", "handleAnchorUpStreamLevel", "handlePullStreamUpdate", "message", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "lifeOwner", "Landroidx/lifecycle/LifecycleOwner;", "handleRoomResolutionUpdate", "initRoomResolutionSetting", "dataCenter", "foldedManager", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarManager;", "logResolutionIconClick", "logResolutionIconShow", "logResolutionPerformance", "reason", "logResolutionSelected", "resolution", "needShowRedDot", "resetStreamDataAndReplay", "newStreamData", "resolutionIconCanShow", "resolutionNeedDisable", "level", "newLevelList", "", "selectedResolutionCallback", "setCurrentResolutionByRoom", "selectQuality", "showResolutionPicker", "context", "Landroid/content/Context;", "switch2NewResolution", "sdkData", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveCoreSDKData;", "updateResolutionList", "room", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.j.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudienceVideoResolutionManager {
    private static LiveCoreSDKData.Quality d;
    private static WeakReference<Room> e;
    private static WeakReference<com.bytedance.ies.sdk.widgets.a> f;
    private static Disposable h;
    public static final AudienceVideoResolutionManager a = new AudienceVideoResolutionManager();
    private static int b = -1;
    private static final ArrayList<LiveCoreSDKData.Quality> c = new ArrayList<>();
    private static final g g = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    private static int i = 1;

    private final Property<Boolean> h() {
        return (Property) ZeusTransformUtils.preCheckCast(g.a(), Property.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AudienceVideoResolutionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.j.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<Long> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            Room room;
            AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.a;
            RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite");
            WeakReference a2 = AudienceVideoResolutionManager.a(AudienceVideoResolutionManager.a);
            AudienceVideoResolutionManager.a(audienceVideoResolutionManager, roomRetrofitApi.getRoomInfoByScene((a2 == null || (room = (Room) ZeusTransformUtils.preCheckCast(a2.get(), Room.class, "com.byted.broadcast.lite")) == null) ? -1L : room.getId(), "aweme_in_room_refresh").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.network.response.d<Room>>() { // from class: com.bytedance.android.livesdk.chatroom.j.a.a.1
                public /* synthetic */ void accept(Object obj) {
                    a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                }

                public final void a(com.bytedance.android.live.network.response.d<Room> dVar) {
                    AudienceVideoResolutionManager.a.a((Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, "com.byted.broadcast.lite"));
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.chatroom.j.a.a.2
                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Throwable th) {
                    th.printStackTrace();
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: AudienceVideoResolutionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.j.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceVideoResolutionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "selectedItem", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.j.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function1<String, ab> {
        public static final d a = new d();

        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            l.d(str, "selectedItem");
            AudienceVideoResolutionManager.a.d(str);
            AudienceVideoResolutionManager.a.b(str);
        }
    }

    private AudienceVideoResolutionManager() {
    }

    public static final /* synthetic */ WeakReference a(AudienceVideoResolutionManager audienceVideoResolutionManager) {
        return e;
    }

    public static final /* synthetic */ void a(AudienceVideoResolutionManager audienceVideoResolutionManager, Disposable disposable) {
        h = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AudienceVideoResolutionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/depend/prefs/Property;", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.j.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<Property<Boolean>> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Property<Boolean> invoke() {
            return new Property<>("audience_resolution_red_dot_need_show", true);
        }
    }

    @JvmStatic
    public static final void a(com.bytedance.ies.sdk.widgets.a aVar, ak akVar) {
        Object obj;
        LiveCoreSDKData.PushData pushData;
        Room room;
        AudienceVideoResolutionManager audienceVideoResolutionManager = a;
        audienceVideoResolutionManager.j();
        if (aVar == null) {
            return;
        }
        Room room2 = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", (Object) null), LiveMode.class, "com.byted.broadcast.lite");
        if (liveMode == null || liveMode == LiveMode.AUDIO || room2 == null || room2.getStreamUrl() == null || !room2.isMultiPullDataValid() || room2.getStreamUrl().multiDefaultQuality == null) {
            return;
        }
        audienceVideoResolutionManager.d(room2);
        long id = room2.getId();
        WeakReference<Room> weakReference = e;
        if (weakReference == null || (room = (Room) ZeusTransformUtils.preCheckCast(weakReference.get(), Room.class, "com.byted.broadcast.lite")) == null || id != room.getId()) {
            String str = room2.getStreamUrl().multiDefaultQuality.sdkKey;
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (l.a(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).sdkKey, str)) {
                        break;
                    }
                }
            }
            d = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite");
        }
        e = new WeakReference<>(room2);
        f = new WeakReference<>(aVar);
        if (room2.getStreamUrl().streamControlType <= 0 || !a.d()) {
            return;
        }
        i = room2.getStreamUrl().streamControlType;
        WeakReference<Room> weakReference2 = e;
        Room room3 = weakReference2 != null ? (Room) ZeusTransformUtils.preCheckCast(weakReference2.get(), Room.class, "com.byted.broadcast.lite") : null;
        if (room3 == null) {
            l.a();
        }
        l.b(room3, "roomInfo?.get()!!");
        StreamUrl streamUrl = room3.getStreamUrl();
        l.b(streamUrl, "roomInfo?.get()!!.streamUrl");
        LiveCoreSDKData liveCoreSDKData = streamUrl.getLiveCoreSDKData();
        b = (liveCoreSDKData == null || (pushData = liveCoreSDKData.pushData) == null) ? -1 : pushData.pushStreamLevel;
        if (akVar != null) {
            akVar.a(ToolbarButton.AUDIENCE_RESOLUTION, (n.b) ZeusTransformUtils.preCheckCast(new ToolbarAudienceVideoResolutionBehavior(room2), n.b.class, "com.byted.broadcast.lite"));
        }
    }

    @JvmStatic
    public static final boolean a() {
        AudienceVideoResolutionManager audienceVideoResolutionManager = a;
        if (!audienceVideoResolutionManager.d()) {
            return false;
        }
        ArrayList<LiveCoreSDKData.Quality> arrayList = c;
        if (arrayList.isEmpty()) {
            return false;
        }
        audienceVideoResolutionManager.i();
        return arrayList.size() > 1;
    }

    @JvmStatic
    public static final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(it.next(), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite");
            int i2 = quality.level;
            LiveCoreSDKData.Quality quality2 = d;
            if (quality2 != null && i2 == quality2.level) {
                z = true;
            }
            String str = quality.name;
            l.b(str, "originInfo.name");
            AudienceResolutionItemInfo audienceResolutionItemInfo = new AudienceResolutionItemInfo(str, quality.enable ? "unselected" : "disable");
            if (z) {
                audienceResolutionItemInfo.a("selected");
            }
            collection.add(audienceResolutionItemInfo);
        }
        new AudienceResolutionPickerDialog(context2, (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(d.a, Function1.class, "com.byted.broadcast.lite")).show();
        AudienceVideoResolutionManager audienceVideoResolutionManager = a;
        Object value = audienceVideoResolutionManager.h().getValue();
        l.b(value, "redDotNeedShow.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            audienceVideoResolutionManager.h().setValue(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        Room room;
        WeakReference<Room> weakReference = e;
        if (weakReference == null || (room = (Room) ZeusTransformUtils.preCheckCast(weakReference.get(), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        l.b(room, "roomInfo?.get() ?: return");
        LiveCoreSDKData.Quality quality = d;
        Object obj = null;
        if (l.a(str, quality != null ? quality.name : null)) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (l.a(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(next, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).name, str)) {
                obj = next;
                break;
            }
        }
        LiveCoreSDKData.Quality quality2 = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite");
        if (quality2 != null) {
            com.bytedance.android.livesdk.ak.a.a().a(new ac(str, room.buildPullUrl(str), room.getSdkParams(str), quality2));
            a(str);
        }
    }

    @JvmStatic
    public static final LiveCoreSDKData.Quality b() {
        return d;
    }

    @JvmStatic
    public static final void a(String str) {
        Object obj;
        l.d(str, "selectQuality");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (l.a(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).name, str)) {
                    break;
                }
            }
        }
        d = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(obj, LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite");
        c("audience_change");
    }

    @JvmStatic
    public static final void a(i iVar, LifecycleOwner lifecycleOwner) {
        int i2;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(iVar, "message");
        l.d(lifecycleOwner2, "lifeOwner");
        if (ZeusTransformUtils.instanceOf(iVar, PullStreamUpdateMessage.class)) {
            WeakReference<Room> weakReference = e;
            if ((weakReference != null ? (Room) ZeusTransformUtils.preCheckCast(weakReference.get(), Room.class, "com.byted.broadcast.lite") : null) == null || !a.d() || i <= 0 || (i2 = b) == -1 || i2 == ((PullStreamUpdateMessage) ZeusTransformUtils.preCheckCast(iVar, PullStreamUpdateMessage.class, "com.byted.broadcast.lite")).pushStreamLevel) {
                return;
            }
            Disposable disposable = h;
            if (disposable != null) {
                disposable.dispose();
            }
            h = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(new Random().nextInt(((PullStreamUpdateMessage) ZeusTransformUtils.preCheckCast(iVar, PullStreamUpdateMessage.class, "com.byted.broadcast.lite")).recommendSeconds), TimeUnit.SECONDS).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(lifecycleOwner2), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Room room) {
        LiveCoreSDKData.PushData pushData;
        if (room == null) {
            return;
        }
        StreamUrl streamUrl = room.getStreamUrl();
        l.b(streamUrl, "sceneRoom.streamUrl");
        LiveCoreSDKData liveCoreSDKData = streamUrl.getLiveCoreSDKData();
        int i2 = (liveCoreSDKData == null || (pushData = liveCoreSDKData.pushData) == null) ? -1 : pushData.pushStreamLevel;
        int i3 = b;
        if (i3 == -1 || i2 == i3) {
            return;
        }
        if (i2 < i3) {
            b(room);
        } else {
            c(room);
        }
        b = i2;
        c("audience_anchor_change");
    }

    private final void b(Room room) {
        LiveCoreSDKData.PullData pullData;
        String streamData;
        if (d == null) {
            return;
        }
        StreamUrl streamUrl = room.getStreamUrl();
        l.b(streamUrl, "sceneRoom.streamUrl");
        LiveCoreSDKData liveCoreSDKData = streamUrl.getLiveCoreSDKData();
        if (liveCoreSDKData == null || (pullData = liveCoreSDKData.getPullData()) == null || (streamData = pullData.getStreamData()) == null) {
            return;
        }
        StreamUrl streamUrl2 = room.getStreamUrl();
        l.b(streamUrl2, "sceneRoom.streamUrl");
        List qualityList = streamUrl2.getQualityList();
        if (qualityList.size() == 1 && ((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(qualityList.get(0), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).level == 1) {
            d(room);
            return;
        }
        StreamUrl streamUrl3 = room.getStreamUrl();
        l.b(streamUrl3, "sceneRoom.streamUrl");
        List qualityList2 = streamUrl3.getQualityList();
        l.b(qualityList2, "sceneRoom.streamUrl.qualityList");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(qualityList2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(Integer.valueOf(((LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(it.next(), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite")).level));
        }
        List<Integer> list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) ZeusTransformUtils.preCheckCast(it2.next(), LiveCoreSDKData.Quality.class, "com.byted.broadcast.lite");
            quality.enable = a.a(quality.level, list);
        }
        a(liveCoreSDKData, streamData);
    }

    private final void c(Room room) {
        LiveCoreSDKData.PullData pullData;
        String streamData;
        StreamUrl streamUrl = room.getStreamUrl();
        l.b(streamUrl, "sceneRoom.streamUrl");
        LiveCoreSDKData liveCoreSDKData = streamUrl.getLiveCoreSDKData();
        if (liveCoreSDKData == null || (pullData = liveCoreSDKData.getPullData()) == null || (streamData = pullData.getStreamData()) == null) {
            return;
        }
        d(room);
        a(liveCoreSDKData, streamData);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[EDGE_INSN: B:13:0x003a->B:14:0x003a BREAK  A[LOOP:0: B:2:0x0010->B:46:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[LOOP:0: B:2:0x0010->B:46:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r9, java.lang.String r10) {
        /*
            r8 = this;
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.c
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            r3 = 0
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r6 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r6, r2)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r6 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r6
            boolean r7 = r6.enable
            if (r7 == 0) goto L35
            int r6 = r6.level
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r7 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.d
            if (r7 == 0) goto L35
            int r7 = r7.level
            if (r6 != r7) goto L35
            r6 = 1
            goto L36
        L35:
            r6 = 0
        L36:
            if (r6 == 0) goto L10
            goto L3a
        L39:
            r1 = r5
        L3a:
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r0, r2)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
            if (r0 != 0) goto L80
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.c
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L76
            java.lang.Object r1 = r0.next()
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r6 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r6, r2)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r6 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r6
            int r6 = r6.level
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r7 = r9.getDefaultQuality()
            if (r7 == 0) goto L72
            int r7 = r7.level
            if (r6 != r7) goto L72
            r6 = 1
            goto L73
        L72:
            r6 = 0
        L73:
            if (r6 == 0) goto L52
            goto L77
        L76:
            r1 = r5
        L77:
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality> r9 = com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r9, r2)
            r0 = r9
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
        L80:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r9 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.d
            if (r9 == 0) goto L8b
            int r9 = r9.level
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L8c
        L8b:
            r9 = r5
        L8c:
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.d = r0
            if (r0 == 0) goto L96
            int r0 = r0.level
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L96:
            boolean r9 = kotlin.jvm.internal.l.a(r5, r9)
            r9 = r9 ^ r4
            if (r9 == 0) goto La0
            r8.e(r10)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.a(com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData, java.lang.String):void");
    }

    private final boolean a(int i2, List<Integer> list) {
        return ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).contains(Integer.valueOf(i2));
    }

    private final void e(String str) {
        LiveCoreSDKData.Quality quality = d;
        if (quality != null) {
            quality.enable = true;
            ac acVar = new ac(quality.name, str, "", null);
            acVar.e = true;
            acVar.f = quality.sdkKey;
            acVar.g = false;
            com.bytedance.android.livesdk.ak.a.a().a(acVar);
        }
    }

    private final void d(Room room) {
        ArrayList<LiveCoreSDKData.Quality> arrayList = c;
        arrayList.clear();
        StreamUrl streamUrl = room.getStreamUrl();
        l.b(streamUrl, "room.streamUrl");
        List qualityList = streamUrl.getQualityList();
        l.b(qualityList, "room.streamUrl.qualityList");
        arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(s.i((Iterable) ZeusTransformUtils.preCheckCast(qualityList, Iterable.class, "com.byted.broadcast.lite")), Collection.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final boolean c() {
        AudienceVideoResolutionManager audienceVideoResolutionManager = a;
        if (!audienceVideoResolutionManager.d()) {
            return false;
        }
        Object value = audienceVideoResolutionManager.h().getValue();
        l.b(value, "redDotNeedShow.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean d() {
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.LIVE_AUDIENCE_RESOLUTION_SWITCH;
        l.b(settingKey, "LiveConfigSettingKeys.LI…UDIENCE_RESOLUTION_SWITCH");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num != null && num.intValue() == 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0014. Please report as an issue. */
    public final int e() {
        LiveCoreSDKData.Quality quality = d;
        String str = quality != null ? quality.name : null;
        if (str != null) {
            switch (str.hashCode()) {
                case 693628:
                    if (str.equals("原画")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_origin, "drawable", "ttlive_icon_toolbar_resolution_origin");
                    }
                    break;
                case 853726:
                    if (str.equals("标清")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_ld, "drawable", "ttlive_icon_toolbar_resolution_ld");
                    }
                    break;
                case 1052158:
                    if (str.equals("自动")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_auto, "drawable", "ttlive_icon_toolbar_resolution_auto");
                    }
                    break;
                case 1075212:
                    if (str.equals("蓝光")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_uhd, "drawable", "ttlive_icon_toolbar_resolution_uhd");
                    }
                    break;
                case 1151264:
                    if (str.equals("超清")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd");
                    }
                    break;
                case 1257005:
                    if (str.equals("高清")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_sd, "drawable", "ttlive_icon_toolbar_resolution_sd");
                    }
                    break;
            }
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_sd, "drawable", "ttlive_icon_toolbar_resolution_sd");
    }

    private final void i() {
        String str;
        Room room;
        com.bytedance.ies.sdk.widgets.a aVar;
        WeakReference<Room> weakReference = e;
        LiveMode liveMode = null;
        if ((weakReference != null ? (Room) ZeusTransformUtils.preCheckCast(weakReference.get(), Room.class, "com.byted.broadcast.lite") : null) == null) {
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("show_type", "icon");
        ar arVar = ar.a;
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference2 = f;
        if (weakReference2 != null && (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference2.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) != null) {
            liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        }
        hashMap.put("live_type", arVar.a(liveMode));
        WeakReference<Room> weakReference3 = e;
        if (weakReference3 == null || (room = (Room) ZeusTransformUtils.preCheckCast(weakReference3.get(), Room.class, "com.byted.broadcast.lite")) == null || (str = room.getLog_pb()) == null) {
            str = "";
        }
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, str);
        a2.a("livesdk_definition_setting_button_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, com.bytedance.android.livesdk.log.model.s.class});
    }

    public final void b(String str) {
        com.bytedance.ies.sdk.widgets.a aVar;
        l.d(str, "resolution");
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference = f;
        LiveMode liveMode = null;
        if ((weakReference != null ? (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite") : null) == null) {
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("show_type", "icon");
        hashMap.put("definition", str);
        ar arVar = ar.a;
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference2 = f;
        if (weakReference2 != null && (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference2.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) != null) {
            liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        }
        hashMap.put("live_type", arVar.a(liveMode));
        a2.a("livesdk_definition_setting", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new com.bytedance.android.livesdk.log.model.s().a("live_detail").b("live").f("other")});
    }

    @JvmStatic
    public static final void c(String str) {
        String str2;
        String str3;
        com.bytedance.ies.sdk.widgets.a aVar;
        k a2;
        com.bytedance.ies.sdk.widgets.a aVar2;
        String str4;
        String a3;
        com.bytedance.ies.sdk.widgets.a aVar3;
        l.d(str, "reason");
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference = f;
        LiveMode liveMode = null;
        if (((weakReference == null || (aVar3 = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) == null) ? null : (LiveMode) ZeusTransformUtils.preCheckCast(aVar3.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite")) != LiveMode.AUDIO) {
            WeakReference<Room> weakReference2 = e;
            if ((weakReference2 != null ? (Room) ZeusTransformUtils.preCheckCast(weakReference2.get(), Room.class, "com.byted.broadcast.lite") : null) == null || d == null) {
                return;
            }
            com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
            HashMap hashMap = new HashMap();
            LiveCoreSDKData.Quality quality = d;
            if (quality == null || (str2 = quality.name) == null) {
                str2 = "自动";
            }
            hashMap.put("definition", str2);
            hashMap.put("definition_reason", str);
            LiveCoreSDKData.Quality quality2 = d;
            String str5 = "";
            if (quality2 == null || (str3 = quality2.resolution) == null) {
                str3 = "";
            }
            hashMap.put("resolution", str3);
            LiveCoreSDKData.Quality quality3 = d;
            if (quality3 != null && (str4 = quality3.encodeFormat) != null && (a3 = kotlin.e.n.a(str4, "h", "", false, 4, (Object) null)) != null) {
                str5 = a3;
            }
            hashMap.put("encoding_format", str5);
            ar arVar = ar.a;
            WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference3 = f;
            if (weakReference3 != null && (aVar2 = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference3.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) != null) {
                liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(aVar2.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
            }
            hashMap.put("live_type", arVar.a(liveMode));
            WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference4 = f;
            hashMap.put("is_anchor", (weakReference4 == null || (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference4.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar)) == null || !a2.c()) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            a4.a("livesdk_performance_definition_monitor", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, com.bytedance.android.livesdk.log.model.s.class});
        }
    }

    @JvmStatic
    public static final void f() {
        String str;
        Room room;
        com.bytedance.ies.sdk.widgets.a aVar;
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("show_type", "icon");
        ar arVar = ar.a;
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference = f;
        hashMap.put("live_type", arVar.a((weakReference == null || (aVar = (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite")) == null) ? null : (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite")));
        WeakReference<Room> weakReference2 = e;
        if (weakReference2 == null || (room = (Room) ZeusTransformUtils.preCheckCast(weakReference2.get(), Room.class, "com.byted.broadcast.lite")) == null || (str = room.getLog_pb()) == null) {
            str = "";
        }
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, str);
        a2.a("livesdk_definition_setting_button", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new com.bytedance.android.livesdk.log.model.s().b("live").f("click")});
    }

    public final void g() {
        e = (WeakReference) ZeusTransformUtils.preCheckCast((Object) null, WeakReference.class, "com.byted.broadcast.lite");
        Disposable disposable = h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void j() {
        c.clear();
        Disposable disposable = h;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
