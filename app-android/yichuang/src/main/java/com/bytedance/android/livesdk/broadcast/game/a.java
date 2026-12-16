package com.bytedance.android.livesdk.broadcast.game;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.model.f;
import com.bytedance.android.live.broadcast.api.model.r;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.api.GamePromoteRetrofitApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.prefs.Property;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;

/* compiled from: GamePromotionManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u0000\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u000328\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n\u001a\u0010\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u001a\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0002\u001a\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0004\u001a\u0018\u0010\u0013\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u0004\u001ac\u0010\u0015\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u000328\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n\u001am\u0010\u0015\u001a\u00020\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\r2!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u000328\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n\u001aw\u0010\u0015\u001a\u00020\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\r2!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u000328\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\nH\u0002\u001aX\u0010\u0017\u001a\u00020\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\b0\u001828\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n\u001aV\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001a\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u001a28\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n\u001az\u0010\u001c\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u001a2:\b\b\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n2#\b\u0004\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u0011H\u001b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003H\u0086\b¨\u0006\u001e"}, d2 = {"checkGamePromotePermission", "Lio/reactivex/disposables/Disposable;", "onResult", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "result", "", "onFail", "Lkotlin/Function2;", "", "errorCode", "", "errMsg", "getRoomPromoteStatus", "roomId", "getSp", "Lcom/bytedance/android/livesdkapi/depend/prefs/Property;", "saveRoomPromoteStatus", "promoting", "startGamePromotion", "enterFrom", "stopGamePromotion", "Lkotlin/Function0;", "onApiServerFailed", "Lio/reactivex/Observable;", "T", "simpleSubscribe", "onSuccess", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a {
    private static final Property<Boolean> b(String str) {
        return new Property<>("tob_game_promote", str, false);
    }

    public static final void a(String str, boolean z) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        b(str).setValue(Boolean.valueOf(z));
    }

    public static final void a(boolean z) {
        IService a = e.a(m.class);
        l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        a(currentRoom != null ? currentRoom.getIdStr() : null, z);
    }

    public static final boolean a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        Object value = b(str).getValue();
        l.b(value, "getSp(roomId).value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public static final Disposable a(Function1<? super Boolean, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        String gameId = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameId();
        if (gameId == null) {
            gameId = "";
        }
        l.b(gameId, "ServiceManager.getServic…lass.java).gameId() ?: \"\"");
        Observable observeOn = ((GamePromoteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GamePromoteRetrofitApi.class), GamePromoteRetrofitApi.class, "com.byted.broadcast.lite")).checkGamePromotePermission(gameId, BDLiveSdk.getAppInfo().hostAppId(), LoginStatusStub.INSTANCE.getUid(), IHostAction.IBeautyValueChangeService.GENDER_MALE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "roomApi.checkGamePromote…dSchedulers.mainThread())");
        Disposable subscribe = a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new C0045a(function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "roomApi.checkGamePromote…romote == true)\n        }");
        return subscribe;
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/broadcast/api/model/GamePromotePermissionResponse;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class C0045a<T> implements Consumer<com.bytedance.android.live.network.response.d<f>> {
        final /* synthetic */ Function1 a;

        C0045a(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<f> dVar) {
            l.d(dVar, "response");
            this.a.invoke(Boolean.valueOf(l.a(((f) ZeusTransformUtils.preCheckCast(dVar.data, f.class, "com.byted.broadcast.lite")).a(), true)));
        }
    }

    public static final Disposable b(Function1<? super Boolean, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        return a(null, "4", function12, function22);
    }

    public static final Disposable a(String str, Function1<? super Boolean, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function12, "onResult");
        l.d(function22, "onFail");
        return a(str, "6", function12, function22);
    }

    private static final Disposable a(String str, String str2, Function1<? super Boolean, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        String gameId = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameId();
        GamePromoteRetrofitApi gamePromoteRetrofitApi = (GamePromoteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GamePromoteRetrofitApi.class), GamePromoteRetrofitApi.class, "com.byted.broadcast.lite");
        HashMap<String, String> hashMap = new HashMap<>();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (gameId == null) {
            gameId = "";
        }
        map.put("game_id", gameId);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, str != null ? str : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("biz_mode", "-1");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", str2);
        Observable observeOn = gamePromoteRetrofitApi.startGamePromotion(hashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "roomApi.startGamePromoti…dSchedulers.mainThread())");
        Disposable subscribe = a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(str, function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "roomApi.startGamePromoti…PromoteSuccess)\n        }");
        return subscribe;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/broadcast/api/model/StartPromoteResponse;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<r>> {
        final /* synthetic */ String a;
        final /* synthetic */ Function1 b;

        c(String str, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = str;
            this.b = function12;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<r> dVar) {
            l.d(dVar, "response");
            boolean a = l.a(((r) ZeusTransformUtils.preCheckCast(dVar.data, r.class, "com.byted.broadcast.lite")).a(), true);
            a.a(this.a, a);
            this.b.invoke(Boolean.valueOf(a));
        }
    }

    public static final Disposable a(String str, Function0<ab> function0, Function2<? super Integer, ? super String, ab> function2) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(function02, "onResult");
        l.d(function22, "onFail");
        String gameId = ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameId();
        GamePromoteRetrofitApi gamePromoteRetrofitApi = (GamePromoteRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(GamePromoteRetrofitApi.class), GamePromoteRetrofitApi.class, "com.byted.broadcast.lite");
        HashMap<String, String> hashMap = new HashMap<>();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (gameId == null) {
            gameId = "";
        }
        map.put("game_id", gameId);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, str != null ? str : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Observable observeOn = gamePromoteRetrofitApi.stopGamePromotion(hashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "roomApi.stopGamePromotio…dSchedulers.mainThread())");
        Disposable subscribe = a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(str, function02), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "roomApi.stopGamePromotio…Result.invoke()\n        }");
        return subscribe;
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        final /* synthetic */ String a;
        final /* synthetic */ Function0 b;

        d(String str, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = str;
            this.b = function02;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            l.d(dVar, "response");
            a.a(this.a, false);
            this.b.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ Function2 a;

        b(Function2 function2) {
            this.a = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                this.a.invoke(Integer.valueOf(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b()), ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else {
                th.printStackTrace();
                this.a.invoke(-1, th.getMessage());
            }
        }
    }

    public static final <T> Observable<T> a(Observable<T> observable, Function2<? super Integer, ? super String, ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(observable, "$this$onApiServerFailed");
        l.d(function22, "onFail");
        Observable<T> onErrorResumeNext = observable.doOnError((Consumer) ZeusTransformUtils.preCheckCast(new b(function22), Consumer.class, "com.byted.broadcast.lite")).onErrorResumeNext((ObservableSource) ZeusTransformUtils.preCheckCast(Observable.empty(), ObservableSource.class, "com.byted.broadcast.lite"));
        l.b(onErrorResumeNext, "doOnError { throwable ->…xt(Observable.empty<T>())");
        return onErrorResumeNext;
    }
}
