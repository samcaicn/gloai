package com.bytedance.android.livesdk.broadcast.floatwindow;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.textmessage.api.ITextMessageService;
import com.bytedance.android.live.textmessage.api.TextWidgetType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.broadcast.dialog.GameAlertDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.FloatWindowLifeCycleManager;
import com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.k;
import com.bytedance.android.livesdk.broadcast.lottery.LotteryService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: PublicScreenFloatWindowManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 >2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0001>B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010*\u001a\u00020(H\u0016J+\u0010+\u001a\u00020(2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020(0-H\u0016J\b\u00101\u001a\u00020(H\u0002J\u0010\u00102\u001a\u00020(2\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020(H\u0016J\n\u00106\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u00107\u001a\u00020\u0011H\u0016J\b\u00108\u001a\u00020\u0019H\u0016J\b\u00109\u001a\u00020%H\u0016J\u0012\u0010:\u001a\u00020(2\b\u0010;\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010<\u001a\u00020(2\u0006\u00103\u001a\u000204H\u0016J+\u0010=\u001a\u00020(2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020(0-H\u0016R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/PublicScreenFloatWindowManager;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow$IFloatWindowAdapter;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/IBroadcastFloatWindow;", "callerActivity", "Landroid/app/Activity;", "callback", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/IBroadcastFloatWindow$IBroadcastFloatWindowCallback;", "(Landroid/app/Activity;Lcom/bytedance/android/livesdk/broadcast/floatwindow/IBroadcastFloatWindow$IBroadcastFloatWindowCallback;)V", "appContext", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "application", "Landroid/app/Application;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "disposable", "Lio/reactivex/disposables/Disposable;", "floatWindow", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/IPublicScreenFloatWindow;", "floatWindowLifeCycleManager", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/FloatWindowLifeCycleManager;", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getLifecycleRegistry", "()Landroid/arch/lifecycle/LifecycleRegistry;", "lifecycleRegistry$delegate", "Lkotlin/Lazy;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "openRoomId", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "canAttach", "", "activity", "clickLottery", "", "clickMore", "closeBroadcast", "closeGamePromote", "onResult", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "success", "create", "createRoom", "config", "Lorg/json/JSONObject;", "destroy", "getCurrentActivity", "getDataCenter", "getLifecycle", "isShowing", "onChanged", "kvData", "show", "startGamePromote", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PublicScreenFloatWindowManager implements LifecycleOwner, Observer<com.bytedance.ies.sdk.widgets.d>, IBroadcastFloatWindow, IPublicScreenFloatWindow.a {
    public static final a a = new a(null);
    private static boolean m;
    private final Application b;
    private final Context c;
    private final FloatWindowLifeCycleManager d;
    private final IPublicScreenFloatWindow e;
    private final Room f;
    private String g;
    private com.bytedance.ies.sdk.widgets.a h;
    private com.ss.ugc.live.b.a.c_.d i;
    private Disposable j;
    private final g k;
    private final IBroadcastFloatWindow.a l;

    private final LifecycleRegistry i() {
        return (LifecycleRegistry) ZeusTransformUtils.preCheckCast(this.k.a(), LifecycleRegistry.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PublicScreenFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function1<GameAlertDialog, ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameAlertDialog) ZeusTransformUtils.preCheckCast(obj, GameAlertDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameAlertDialog gameAlertDialog) {
            l.d(gameAlertDialog, "dialog");
            gameAlertDialog.dismiss();
            PublicScreenFloatWindowManager.this.a();
            PublicScreenFloatWindowManager.this.l.a();
        }
    }

    /* compiled from: PublicScreenFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dialog", "Lcom/bytedance/android/livesdk/broadcast/dialog/GameAlertDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function1<GameAlertDialog, ab> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((GameAlertDialog) ZeusTransformUtils.preCheckCast(obj, GameAlertDialog.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(GameAlertDialog gameAlertDialog) {
            l.d(gameAlertDialog, "dialog");
            gameAlertDialog.dismiss();
        }
    }

    public PublicScreenFloatWindowManager(Activity activity, IBroadcastFloatWindow.a aVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBroadcastFloatWindow.a aVar2 = (IBroadcastFloatWindow.a) ZeusTransformUtils.wrapperContextForParams(aVar, IBroadcastFloatWindow.a.class, "com.byted.broadcast.lite");
        l.d(activity2, "callerActivity");
        l.d(aVar2, "callback");
        this.l = aVar2;
        this.b = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activity2.getApplication(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activity2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.c = wrapperContext;
        this.d = new FloatWindowLifeCycleManager(activity2);
        this.e = (IPublicScreenFloatWindow) ZeusTransformUtils.preCheckCast(new k(wrapperContext, (IPublicScreenFloatWindow.a) ZeusTransformUtils.preCheckCast(this, IPublicScreenFloatWindow.a.class, "com.byted.broadcast.lite")), IPublicScreenFloatWindow.class, "com.byted.broadcast.lite");
        this.f = new Room();
        this.g = "";
        this.k = h.a((Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, "com.byted.broadcast.lite"));
        j();
    }

    public /* synthetic */ Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(d(), Lifecycle.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PublicScreenFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/PublicScreenFloatWindowManager$Companion;", "", "()V", "isGiftInited", "", "initGift", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a() {
            if (PublicScreenFloatWindowManager.m) {
                return;
            }
            ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).initGiftResourceManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            PublicScreenFloatWindowManager.m = true;
        }
    }

    /* compiled from: PublicScreenFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LifecycleRegistry;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<LifecycleRegistry> {
        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LifecycleRegistry invoke() {
            return new LifecycleRegistry((LifecycleOwner) ZeusTransformUtils.preCheckCast(PublicScreenFloatWindowManager.this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        }
    }

    public LifecycleRegistry d() {
        return i();
    }

    private final void j() {
        i().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "config");
        if (Lifecycle.State.CREATED != i().getCurrentState()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(Lifecycle.State.DESTROYED == i().getCurrentState() ? "Can not reuse a destroyed float window" : "Current float window is showing"), Throwable.class, "com.byted.broadcast.lite"));
        }
        i().handleLifecycleEvent(Lifecycle.Event.ON_START);
        b(jSONObject);
        this.e.b();
        this.d.a((FloatWindowLifeCycleManager.a) ZeusTransformUtils.preCheckCast(this.e, FloatWindowLifeCycleManager.a.class, "com.byted.broadcast.lite"));
        this.b.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(this.d, Application.ActivityLifecycleCallbacks.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow
    public void a() {
        Lifecycle.State currentState = i().getCurrentState();
        l.b(currentState, "lifecycleRegistry.currentState");
        i().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        if (Lifecycle.State.STARTED != currentState) {
            return;
        }
        this.b.unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) ZeusTransformUtils.preCheckCast(this.d, Application.ActivityLifecycleCallbacks.class, "com.byted.broadcast.lite"));
        this.d.b();
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new e(), Runnable.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.b.a.c_.d dVar = this.i;
        if (dVar != null) {
            dVar.a(true);
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.h;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        this.e.c();
        LotteryService.a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PublicScreenFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Disposable disposable = PublicScreenFloatWindowManager.this.j;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar != null) {
            String a2 = dVar.a();
            int hashCode = a2.hashCode();
            if (hashCode != -21025169) {
                if (hashCode == 951935644 && a2.equals("cmd_open_lite_broadcast_end")) {
                    a();
                    this.l.a(1);
                    return;
                }
                return;
            }
            if (a2.equals("cmd_open_lite_broadcast_baned")) {
                a();
                this.l.a(2);
            }
        }
    }

    private final void b(JSONObject jSONObject) {
        IAppLog appLog;
        long optLong = jSONObject.optLong(DefaultLivePlayerActivity.ROOM_ID);
        this.f.setId(optLong);
        this.f.setIdStr(String.valueOf(optLong));
        this.g = jSONObject.optString("open_room_id");
        String optString = jSONObject.optString("openid");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite")) && (appLog = BDLiveSdk.appLog()) != null) {
            appLog.addCustomHeader("openid", optString);
        }
        boolean optBoolean = jSONObject.optBoolean("promotePermission");
        boolean optBoolean2 = jSONObject.optBoolean("gamePromoting");
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).setCurrentRoom(this.f);
        com.bytedance.android.live.base.model.user.h a3 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (!ZeusTransformUtils.instanceOf(a3, User.class)) {
            a3 = null;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(a3, User.class, "com.byted.broadcast.lite");
        if (user != null) {
            this.f.setOwner(user);
            this.f.setOwnerUserId(user.getUserId());
        }
        com.bytedance.ies.sdk.widgets.a aVar = new com.bytedance.ies.sdk.widgets.a();
        aVar.br = (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite");
        n a4 = j.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
        this.j = (Disposable) ZeusTransformUtils.preCheckCast(a4.b(), Disposable.class, "com.byted.broadcast.lite");
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(a4.a(), RoomContext.class, "com.byted.broadcast.lite");
        roomContext.a().a(this.f);
        aVar.a("data_room", this.f).a("data_room_id", Long.valueOf(this.f.getId())).a("data_is_anchor", true).a("data_live_anchor_game_promote_float_window_show", Boolean.valueOf(optBoolean)).a("data_live_anchor_game_promote_float_window_status", Boolean.valueOf(optBoolean2));
        roomContext.h().b(true);
        i a5 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        l.b(a5, "LiveLogger.inst().getFilter(Room::class.java)");
        if (!ZeusTransformUtils.instanceOf(a5, y.class)) {
            a5 = null;
        }
        y yVar = (y) ZeusTransformUtils.preCheckCast(a5, y.class, "com.byted.broadcast.lite");
        if (yVar != null) {
            yVar.a(this.f);
        }
        this.f.setLiteTobBroadcast(true);
        com.ss.ugc.live.b.a.c_.d a6 = ba.a(this.f.getId(), true, this.c);
        this.i = a6;
        aVar.a("data_message_manager", a6);
        LiveRecyclableWidget liveRecyclableWidget = (LiveRecyclableWidget) ZeusTransformUtils.preCheckCast(((ITextMessageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextMessageService.class), ITextMessageService.class, "com.byted.broadcast.lite")).getTextWidget(TextWidgetType.WIDGET_TYPE_FLOAT, null).newInstance(), LiveRecyclableWidget.class, "com.byted.broadcast.lite");
        if (liveRecyclableWidget != null) {
            liveRecyclableWidget.context = ZeusTransformUtils.wrapperContext(this.c, "com.byted.broadcast.lite");
            liveRecyclableWidget.dataCenter = aVar;
            d().addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(liveRecyclableWidget, LifecycleObserver.class, "com.byted.broadcast.lite"));
        }
        roomContext.i().b(this.i);
        com.ss.ugc.live.b.a.c_.d dVar = this.i;
        if (dVar != null) {
            dVar.a();
        }
        a.a();
        roomContext.a(aVar, this.f);
        aVar.a("cmd_open_lite_broadcast_baned", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("cmd_open_lite_broadcast_end", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PublicScreenFloatWindowManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class d extends kotlin.jvm.internal.j implements Function0<RoomContext> {
        public static final d a = new d();

        d() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return x.b(RoomContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RoomContext invoke() {
            return new RoomContext();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public void e() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
            new GameAlertDialog.a(activity).a("确认结束直播").a("结束直播", (Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite")).b("再播一会", (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, "com.byted.broadcast.lite")).h();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public void f() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
            LotteryService.a.a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public void g() {
        this.l.b();
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public void a(Function1<? super Boolean, ab> function1) {
        Function1<? super Boolean, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        this.l.a(function12);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public void b(Function1<? super Boolean, ab> function1) {
        Function1<? super Boolean, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        this.l.b(function12);
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public com.bytedance.ies.sdk.widgets.a b() {
        com.bytedance.ies.sdk.widgets.a aVar = this.h;
        if (aVar == null) {
            l.a();
        }
        return aVar;
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.IBroadcastFloatWindow, com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public Activity c() {
        return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.broadcast.floatwindow.game.IPublicScreenFloatWindow.a
    public boolean a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        return this.l.a(activity2);
    }
}
