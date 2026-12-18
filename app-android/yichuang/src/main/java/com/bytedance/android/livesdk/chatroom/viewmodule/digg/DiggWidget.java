package com.bytedance.android.livesdk.chatroom.viewmodule.digg;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.barrage.IAnimationController;
import com.bytedance.android.livesdk.barrage.OthersDiggAnimationController;
import com.bytedance.android.livesdk.chatroom.barrage.barrage.DiggBarrage;
import com.bytedance.android.livesdk.chatroom.barrage.controller.DiggController;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.service.BarrageInternalService;
import com.bytedance.android.livesdk.chatroom.utils.FollowMoveDownStyleUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.AvatarAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.DiggCountFlipperLayoutControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.HeartAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.OthersDiggAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.ThankAnimationControllerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.BottomSelfDiggView;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTapView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bk;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleConverter;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;

/* compiled from: DiggWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0004hijkB\u0005¢\u0006\u0002\u0010\u0005J\b\u0010K\u001a\u00020 H\u0002J\b\u0010L\u001a\u00020\rH\u0016J\n\u0010M\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010N\u001a\u00020 2\b\u0010O\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010P\u001a\u00020 H\u0016J\u0010\u0010Q\u001a\u00020 2\u0006\u0010R\u001a\u00020SH\u0002J\u001f\u0010T\u001a\u00020 2\u0010\u0010U\u001a\f\u0012\u0006\b\u0001\u0012\u00020W\u0018\u00010VH\u0016¢\u0006\u0002\u0010XJ\u001f\u0010Y\u001a\u00020 2\u0010\u0010U\u001a\f\u0012\u0006\b\u0001\u0012\u00020W\u0018\u00010VH\u0016¢\u0006\u0002\u0010XJ\u0012\u0010Z\u001a\u00020 2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u000e\u0010]\u001a\u00020$2\u0006\u0010R\u001a\u00020^J\b\u0010_\u001a\u00020 H\u0002J\b\u0010`\u001a\u00020 H\u0016J\n\u0010a\u001a\u0004\u0018\u00010\u0010H\u0002J\u000e\u0010b\u001a\u00020 2\u0006\u0010c\u001a\u00020\rJ\u000e\u0010d\u001a\u00020$2\u0006\u0010e\u001a\u00020fJ\b\u0010g\u001a\u00020 H\u0002R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\u000e\u001a&\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010 \u0011*\u0012\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u00060)R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\u0004\u0018\u00010+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010?\u001a\u00060@R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010E\u001a\u0004\u0018\u00010F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "avatarAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl;", "getAvatarAnimationController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/AvatarAnimationControllerImpl;", "bottomSelfDiggView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView;", "consecutiveDiggCount", "", "customBitmaps", "", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "", "customImageModels", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/base/model/ImageModel;", "defaultBitmaps", "Landroid/util/SparseArray;", "diggBarrageView", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "diggCountFlipperLayoutController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl;", "getDiggCountFlipperLayoutController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/DiggCountFlipperLayoutControllerImpl;", "diggCountSubject", "Lio/reactivex/subjects/PublishSubject;", "", "diggTapCountView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTabCountView;", "digging", "", "getDigging", "()Z", "drawableIds", "flowController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$FlowController;", "heartAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl;", "getHeartAnimationController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl;", "hideOthersDiggAnimation", "isAnchor", "lastTapMillis", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "othersDiggAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/OthersDiggAnimationControllerImpl;", "portrait", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "roomDiggCount", "getRoomDiggCount", "()I", "setRoomDiggCount", "(I)V", "roomId", "tapController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$TapController;", "tapLottieContainer", "Landroid/widget/FrameLayout;", "tapView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView;", "thankAnimationController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl;", "getThankAnimationController", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl;", "timeoutDisposable", "Lio/reactivex/disposables/Disposable;", "fetchCustomResources", "getLayoutId", "obtainRandomIcon", "onChanged", "kvData", "onClear", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onScreenTap", "Landroid/view/MotionEvent;", "onSingleRoundFinished", "onUnload", "randomLocalDrawableBitmaps", "setInteractionVisibility", "visibility", "shouldShowTextMessage", "diggMessage", "Lcom/bytedance/android/livesdk/message/model/DiggMessage;", "tryShowFirstReceiveMessage", "Companion", "Controller", "FlowController", "TapController", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private static final int y = an.a(85.0f);
    private static final int z = an.a(32.0f);
    private FrameLayout b;
    private DiggTapView c;
    private BottomSelfDiggView d;
    private BarrageLayout e;
    private DiggTabCountView f;
    private OthersDiggAnimationControllerImpl i;
    private long n;
    private int o;
    private long p;
    private Room q;
    private boolean r;
    private boolean s;
    private Disposable t;
    private com.ss.ugc.live.b.a.c_.d u;
    private PublishSubject<ab> v;
    private int w;
    private boolean x;
    private final d g = new d();
    private final c h = new c();
    private final ArrayList<Integer> j = new ArrayList<>();
    private final SparseArray<Bitmap> k = new SparseArray<>();
    private final ArrayList<ImageModel> l = new ArrayList<>();
    private final Set<Bitmap> m = Collections.newSetFromMap((Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite"));

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggIconResult;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T, R> implements Function<T, ObservableSource<? extends R>> {
        e() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final Observable<Bitmap> a(com.bytedance.android.live.network.response.d<DiggIconResult> dVar) {
            Observable<Bitmap> empty;
            kotlin.jvm.internal.l.d(dVar, "response");
            List<? extends ImageModel> list = ((DiggIconResult) ZeusTransformUtils.preCheckCast(dVar.data, DiggIconResult.class, "com.byted.broadcast.lite")).a;
            if (list != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(s.b((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(DiggWidget.this.l, Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite");
                Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                for (T t : iterable) {
                    String str = ((ImageModel) ZeusTransformUtils.preCheckCast(t, ImageModel.class, "com.byted.broadcast.lite")).mUri;
                    Object obj = map.get(str);
                    if (obj == null) {
                        obj = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                        map.put(str, obj);
                    }
                    ((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite")).add(t);
                }
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                Iterator it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).size() == 1) {
                        map2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!map2.isEmpty()) {
                    Set set = DiggWidget.this.m;
                    Iterator<T> it2 = ((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        ((Bitmap) ZeusTransformUtils.preCheckCast(it2.next(), Bitmap.class, "com.byted.broadcast.lite")).recycle();
                    }
                    set.clear();
                    ArrayList arrayList = DiggWidget.this.l;
                    arrayList.clear();
                    arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
                    Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(DiggWidget.this.l, Iterable.class, "com.byted.broadcast.lite");
                    Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
                    Iterator<T> it3 = iterable2.iterator();
                    while (it3.hasNext()) {
                        collection.add(com.bytedance.android.livesdk.chatroom.utils.l.a((ImageModel) ZeusTransformUtils.preCheckCast(it3.next(), ImageModel.class, "com.byted.broadcast.lite")));
                    }
                    empty = Observable.merge((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
                } else {
                    empty = Observable.empty();
                }
                if (empty != null) {
                    return empty;
                }
            }
            Set set2 = DiggWidget.this.m;
            Iterator<T> it4 = ((Iterable) ZeusTransformUtils.preCheckCast(set2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it4.hasNext()) {
                ((Bitmap) ZeusTransformUtils.preCheckCast(it4.next(), Bitmap.class, "com.byted.broadcast.lite")).recycle();
            }
            set2.clear();
            DiggWidget.this.l.clear();
            return Observable.empty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Predicate<Bitmap> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(Bitmap bitmap) {
            kotlin.jvm.internal.l.d(bitmap, "it");
            return !bitmap.isRecycled();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Bitmap> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final void a(Bitmap bitmap) {
            DiggWidget.this.m.add(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Throwable> {
        public static final h a = new h();

        h() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\u00020\u00012(\u0010\u0002\u001a$\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "", "", "kotlin.jvm.PlatformType", "", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Predicate<List<ab>> {
        public static final j a = new j();

        j() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(List<ab> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list2, "it");
            return list2.size() > 0;
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012(\u0010\u0004\u001a$\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00030\u0003 \u0006*\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00030\u00030\u00070\u0005H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "", "it", "", "kotlin.jvm.PlatformType", "", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T, R> implements Function<T, ObservableSource<? extends R>> {
        k() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final Observable<com.bytedance.android.live.network.response.d<ab>> a(List<ab> list) {
            String str;
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list2, "it");
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("like_amount", String.valueOf(list2.size()));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            ar arVar = ar.a;
            Room room = DiggWidget.this.q;
            map.put("live_type", arVar.a(room != null ? room.getStreamType() : null));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room2 = DiggWidget.this.q;
            if (room2 == null || (str = room2.getOwnerUserId()) == null) {
                str = "";
            }
            map2.put("to_user_id", str);
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(DiggWidget.this.q), Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_like", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new com.bytedance.android.livesdk.log.model.s(), Room.class, com.bytedance.android.livesdk.log.model.j.a()});
            return ((DiggApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DiggApi.class), DiggApi.class, "com.byted.broadcast.lite")).digg(DiggWidget.this.p, list2.size());
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/network/response/Response;", "", "it", "", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T, R> implements Function<Throwable, com.bytedance.android.live.network.response.d<ab>> {
        l() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final com.bytedance.android.live.network.response.d<ab> a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "it");
            com.bytedance.android.live.core.utils.o.a(DiggWidget.this.context, th);
            return new com.bytedance.android.live.network.response.d<>();
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0004*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Consumer<com.bytedance.android.live.network.response.d<ab>> {
        public static final m a = new m();

        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<ab> dVar) {
            if (dVar.statusCode != 0) {
                au.a(dVar.error.message);
            }
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n<T> implements Consumer<LandscapeRootViewChangeEvent> {
        n() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LandscapeRootViewChangeEvent) ZeusTransformUtils.preCheckCast(obj, LandscapeRootViewChangeEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
            DiggWidget diggWidget = DiggWidget.this;
            kotlin.jvm.internal.l.b(landscapeRootViewChangeEvent, "it");
            diggWidget.a(landscapeRootViewChangeEvent);
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o<T> implements Consumer<Long> {
        o() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            DiggWidget.this.p();
        }
    }

    public DiggWidget() {
        PublishSubject<ab> create = PublishSubject.create();
        kotlin.jvm.internal.l.b(create, "PublishSubject.create()");
        this.v = create;
    }

    public static final /* synthetic */ DiggTapView a(DiggWidget diggWidget) {
        DiggTapView diggTapView = diggWidget.c;
        if (diggTapView == null) {
            kotlin.jvm.internal.l.c("tapView");
        }
        return diggTapView;
    }

    public static final /* synthetic */ FrameLayout b(DiggWidget diggWidget) {
        FrameLayout frameLayout = diggWidget.b;
        if (frameLayout == null) {
            kotlin.jvm.internal.l.c("tapLottieContainer");
        }
        return frameLayout;
    }

    public static final /* synthetic */ DiggTabCountView d(DiggWidget diggWidget) {
        DiggTabCountView diggTabCountView = diggWidget.f;
        if (diggTabCountView == null) {
            kotlin.jvm.internal.l.c("diggTapCountView");
        }
        return diggTabCountView;
    }

    public static final /* synthetic */ BarrageLayout g(DiggWidget diggWidget) {
        BarrageLayout barrageLayout = diggWidget.e;
        if (barrageLayout == null) {
            kotlin.jvm.internal.l.c("diggBarrageView");
        }
        return barrageLayout;
    }

    public static final /* synthetic */ BottomSelfDiggView h(DiggWidget diggWidget) {
        BottomSelfDiggView bottomSelfDiggView = diggWidget.d;
        if (bottomSelfDiggView == null) {
            kotlin.jvm.internal.l.c("bottomSelfDiggView");
        }
        return bottomSelfDiggView;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AvatarAnimationControllerImpl f() {
        return BarrageInternalService.a.b();
    }

    private final HeartAnimationControllerImpl j() {
        return BarrageInternalService.a.c();
    }

    private final ThankAnimationControllerImpl k() {
        return BarrageInternalService.a.d();
    }

    private final DiggCountFlipperLayoutControllerImpl l() {
        return BarrageInternalService.a.e();
    }

    public final boolean b() {
        return this.o != 0;
    }

    /* renamed from: c, reason: from getter */
    public final int getW() {
        return this.w;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_new_style_digg, "layout", "ttlive_layout_new_style_digg");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tap_container, "id", "tap_container"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById(R.id.tap_container)");
        this.b = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tap_view, "id", "tap_view"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.tap_view)");
        this.c = (DiggTapView) ZeusTransformUtils.preCheckCast(findViewById2, DiggTapView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.self_digg_view, "id", "self_digg_view"));
        kotlin.jvm.internal.l.b(findViewById3, "contentView.findViewById(R.id.self_digg_view)");
        this.d = (BottomSelfDiggView) ZeusTransformUtils.preCheckCast(findViewById3, BottomSelfDiggView.class, "com.byted.broadcast.lite");
        View findViewById4 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.digg_barrage_view, "id", "digg_barrage_view"));
        kotlin.jvm.internal.l.b(findViewById4, "contentView.findViewById(R.id.digg_barrage_view)");
        this.e = (BarrageLayout) ZeusTransformUtils.preCheckCast(findViewById4, BarrageLayout.class, "com.byted.broadcast.lite");
        View findViewById5 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.digg_tap_count_view, "id", "digg_tap_count_view"));
        kotlin.jvm.internal.l.b(findViewById5, "contentView.findViewById(R.id.digg_tap_count_view)");
        this.f = (DiggTabCountView) ZeusTransformUtils.preCheckCast(findViewById5, DiggTabCountView.class, "com.byted.broadcast.lite");
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        TypedArray obtainTypedArray = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").obtainTypedArray(ZeusTransformUtils.mapRes(R.array.ttlive_barrage, "array", "ttlive_barrage"));
        int length = obtainTypedArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            this.j.add(Integer.valueOf(obtainTypedArray.getResourceId(i2, 0)));
        }
        obtainTypedArray.recycle();
        this.g.a();
        this.h.a();
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = new OthersDiggAnimationControllerImpl((OthersDiggAnimationController.a) ZeusTransformUtils.preCheckCast(new i(), OthersDiggAnimationController.a.class, "com.byted.broadcast.lite"));
        this.i = othersDiggAnimationControllerImpl;
        if (othersDiggAnimationControllerImpl != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            othersDiggAnimationControllerImpl.a(aVar);
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$onInit$2", "Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;", "provideAnimationController", "Lcom/bytedance/android/livesdk/barrage/IAnimationController;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements OthersDiggAnimationController.a {
        i() {
        }

        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$onInit$2$provideAnimationController$1", "Lcom/bytedance/android/livesdk/barrage/IAnimationController;", "showAnimation", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements IAnimationController {
            a() {
            }

            @Override // com.bytedance.android.livesdk.barrage.IAnimationController
            public void a() {
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("show_digg");
                DiggWidget.this.h.e();
            }
        }

        @Override // com.bytedance.android.livesdk.barrage.OthersDiggAnimationController.a
        public IAnimationController a() {
            return (IAnimationController) ZeusTransformUtils.preCheckCast(new a(), IAnimationController.class, "com.byted.broadcast.lite");
        }
    }

    public void b(Object[] objArr) {
        this.o = 0;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        com.bytedance.android.live.core.utils.DataCenterCommonFields a2 = com.bytedance.android.live.core.utils.l.a(aVar);
        this.q = a2.a();
        this.r = a2.b();
        this.s = a2.c();
        Room room = this.q;
        this.p = room != null ? room.getId() : 0L;
        com.ss.ugc.live.b.a.c_.d dVar = null;
        com.ss.ugc.live.b.a.c_.d dVar2 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            dVar2.a(MessageType.LIKE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
            dVar = dVar2;
        }
        this.u = dVar;
        BarrageInternalService.a.a((DiggWidget) ZeusTransformUtils.preCheckCast(this, DiggWidget.class, "com.byted.broadcast.lite"));
        this.g.b();
        this.h.b();
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i;
        if (othersDiggAnimationControllerImpl != null) {
            othersDiggAnimationControllerImpl.b();
        }
        this.x = DiggABHelper.a.a(this.s);
        com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.gU;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…OW_SCORE_DOWNGRADE_ENABLE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            this.x = true;
        }
        if (this.x) {
            BarrageLayout barrageLayout = this.e;
            if (barrageLayout == null) {
                kotlin.jvm.internal.l.c("diggBarrageView");
            }
            barrageLayout.setVisibility(8);
        } else {
            BarrageLayout barrageLayout2 = this.e;
            if (barrageLayout2 == null) {
                kotlin.jvm.internal.l.c("diggBarrageView");
            }
            barrageLayout2.setVisibility(0);
        }
        ((y) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(this.v.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.c.a(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).b(2L, TimeUnit.SECONDS).filter((Predicate) ZeusTransformUtils.preCheckCast(j.a, Predicate.class, "com.byted.broadcast.lite")).observeOn(Schedulers.io()).flatMap((Function) ZeusTransformUtils.preCheckCast(new k(), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).onErrorReturn((Function) ZeusTransformUtils.preCheckCast(new l(), Function.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(m.a, Consumer.class, "com.byted.broadcast.lite"));
        m();
        Room room2 = this.q;
        int i2 = room2 != null ? room2.diggCount : 0;
        this.w = i2;
        DiggCountFlipperLayoutControllerImpl l2 = l();
        if (l2 != null) {
            l2.a(i2);
        }
        if (FollowMoveDownStyleUtils.a.b() && !this.s) {
            BottomSelfDiggView bottomSelfDiggView = this.d;
            if (bottomSelfDiggView == null) {
                kotlin.jvm.internal.l.c("bottomSelfDiggView");
            }
            ae.g((View) ZeusTransformUtils.preCheckCast(bottomSelfDiggView, View.class, "com.byted.broadcast.lite"), (int) UIUtils.dip2Px(this.context, 30.0f));
            BarrageLayout barrageLayout3 = this.e;
            if (barrageLayout3 == null) {
                kotlin.jvm.internal.l.c("diggBarrageView");
            }
            ae.g((View) ZeusTransformUtils.preCheckCast(barrageLayout3, View.class, "com.byted.broadcast.lite"), (int) UIUtils.dip2Px(this.context, 30.0f));
        }
        this.dataCenter.a("data_hiboard_showing", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_is_portrait", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(LandscapeRootViewChangeEvent.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new n(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        this.g.c();
        this.h.c();
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i;
        if (othersDiggAnimationControllerImpl != null) {
            othersDiggAnimationControllerImpl.c();
        }
        BarrageInternalService.a.a((DiggWidget) ZeusTransformUtils.preCheckCast((Object) null, DiggWidget.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.b.a.c_.d dVar = this.u;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }

    public void q_() {
        this.g.d();
        this.h.d();
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i;
        if (othersDiggAnimationControllerImpl != null) {
            othersDiggAnimationControllerImpl.d();
        }
        int size = this.k.size() - 1;
        for (int i2 = 0; i2 < size; i2++) {
            ((Bitmap) ZeusTransformUtils.preCheckCast(this.k.valueAt(i2), Bitmap.class, "com.byted.broadcast.lite")).recycle();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bk.class) && this.isViewValid) {
            this.w = ((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d;
            Room room = this.q;
            if (room != null) {
                room.diggCount = ((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d;
            }
            if (DiggABHelper.a.a()) {
                DiggCountFlipperLayoutControllerImpl l2 = l();
                if (l2 != null) {
                    l2.a(((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).d);
                }
                if ((!kotlin.jvm.internal.l.a(((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).a() != null ? r0.getId() : null, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) && !this.x) {
                    if (DiggABHelper.a.d()) {
                        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i;
                        if (othersDiggAnimationControllerImpl != null) {
                            othersDiggAnimationControllerImpl.a(((bk) ZeusTransformUtils.preCheckCast(bVar2, bk.class, "com.byted.broadcast.lite")).e);
                        }
                    } else {
                        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("show_digg");
                        this.h.e();
                    }
                }
                q();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x006a, code lost:
    
        if (r14.s == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.a(android.view.MotionEvent):boolean");
    }

    public final void a(int i2) {
        if (i2 == 0) {
            BottomSelfDiggView bottomSelfDiggView = this.d;
            if (bottomSelfDiggView == null) {
                kotlin.jvm.internal.l.c("bottomSelfDiggView");
            }
            bottomSelfDiggView.setVisibility(0);
            BarrageLayout barrageLayout = this.e;
            if (barrageLayout == null) {
                kotlin.jvm.internal.l.c("diggBarrageView");
            }
            barrageLayout.setVisibility(0);
            return;
        }
        if (i2 == 4 || i2 == 8) {
            BottomSelfDiggView bottomSelfDiggView2 = this.d;
            if (bottomSelfDiggView2 == null) {
                kotlin.jvm.internal.l.c("bottomSelfDiggView");
            }
            bottomSelfDiggView2.setVisibility(4);
            BarrageLayout barrageLayout2 = this.e;
            if (barrageLayout2 == null) {
                kotlin.jvm.internal.l.c("diggBarrageView");
            }
            barrageLayout2.setVisibility(4);
        }
    }

    public final boolean a(com.bytedance.android.livesdk.message.model.ae aeVar) {
        kotlin.jvm.internal.l.d(aeVar, "diggMessage");
        return DiggABHelper.a.a();
    }

    private final void m() {
        ((y) ZeusTransformUtils.preCheckCast(((DiggApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DiggApi.class), DiggApi.class, "com.byted.broadcast.lite")).getIcons(this.p).subscribeOn(Schedulers.io()).flatMap((Function) ZeusTransformUtils.preCheckCast(new e(), Function.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(glide.a, Predicate.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(h.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap n() {
        kotlin.jvm.internal.l.b(this.m, "customBitmaps");
        if (!((Collection) ZeusTransformUtils.preCheckCast(r0, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Room room = this.q;
            if (room != null && room.isD3Room()) {
                Set<Bitmap> set = this.m;
                kotlin.jvm.internal.l.b(set, "customBitmaps");
                return (Bitmap) ZeusTransformUtils.preCheckCast(s.a((Collection) ZeusTransformUtils.preCheckCast(set, Collection.class, "com.byted.broadcast.lite"), (kotlin.random.d) ZeusTransformUtils.preCheckCast(kotlin.random.d.a, kotlin.random.d.class, "com.byted.broadcast.lite")), Bitmap.class, "com.byted.broadcast.lite");
            }
            if (kotlin.random.d.a_.a(0, this.m.size()) - this.m.size() < 0) {
                Set<Bitmap> set2 = this.m;
                kotlin.jvm.internal.l.b(set2, "customBitmaps");
                return (Bitmap) ZeusTransformUtils.preCheckCast(s.a((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"), (kotlin.random.d) ZeusTransformUtils.preCheckCast(kotlin.random.d.a, kotlin.random.d.class, "com.byted.broadcast.lite")), Bitmap.class, "com.byted.broadcast.lite");
            }
            return o();
        }
        return o();
    }

    private final Bitmap o() {
        if (this.context == null) {
            return null;
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(s.a((Collection) ZeusTransformUtils.preCheckCast(this.j, Collection.class, "com.byted.broadcast.lite"), (kotlin.random.d) ZeusTransformUtils.preCheckCast(kotlin.random.d.a, kotlin.random.d.class, "com.byted.broadcast.lite")), Number.class, "com.byted.broadcast.lite")).intValue();
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.k.get(intValue), Bitmap.class, "com.byted.broadcast.lite");
        if (bitmap != null) {
            return bitmap;
        }
        Context context = this.context;
        Resources resources = context != null ? ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") : null;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_4444;
        Bitmap decodeResource = BitmapFactory.decodeResource(resources, intValue, options);
        this.k.put(intValue, decodeResource);
        return decodeResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        this.t = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        int i2 = this.o;
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.DIGG_ANIM_STAGE_2_COUNT;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.DIGG_ANIM_STAGE_2_COUNT");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.DI…_ANIM_STAGE_2_COUNT.value");
        if (kotlin.jvm.internal.l.a(i2, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue()) < 0) {
            AvatarAnimationControllerImpl f2 = f();
            if (f2 != null) {
                f2.f();
            }
        } else {
            HeartAnimationControllerImpl j2 = j();
            if (j2 != null) {
                j2.b(this.o);
            }
        }
        this.o = 0;
        BarrageLayout barrageLayout = this.e;
        if (barrageLayout == null) {
            kotlin.jvm.internal.l.c("diggBarrageView");
        }
        ay.c((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"));
    }

    private final void q() {
        if (this.s) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ef;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.DIG…RST_RECEIVE_MESSAGE_SHOWN");
            if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return;
            }
            com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.ef;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.DIG…RST_RECEIVE_MESSAGE_SHOWN");
            cVar2.a(true);
            dy a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(this.p, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_digg_first_receive_message, "string", "ttlive_digg_first_receive_message")));
            com.ss.ugc.live.b.a.c_.d dVar = this.u;
            if (dVar != null) {
                dVar.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(a2, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b¢\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$Controller;", "", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;)V", "clear", "", "init", "load", "unload", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private abstract class b {
        public void a() {
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
        }

        public b() {
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\nH\u0016J\u0014\u0010\u0015\u001a\u00020\n*\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\f\u0010\u0016\u001a\u00020\n*\u00020\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$TapController;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$Controller;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;)V", "reusedBitmaps", "Ljava/util/HashSet;", "Landroid/graphics/Bitmap;", "reusedLottieViews", "Lcom/airbnb/lottie/LottieAnimationView;", "clear", "", "init", "load", "obtainLottieView", "point", "Landroid/graphics/PointF;", "trigger", "bitmap", "event", "Landroid/view/MotionEvent;", "unload", "prepare", "reuse", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class d extends b {
        private final HashSet<Bitmap> c;
        private final HashSet<LottieAnimationView> d;

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void b() {
        }

        public d() {
            super();
            this.c = new HashSet<>();
            this.d = new HashSet<>();
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void a() {
            HashSet<Bitmap> hashSet = this.c;
            Context context = DiggWidget.this.context;
            kotlin.jvm.internal.l.b(context, "context");
            hashSet.add(BitmapFactory.decodeResource(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_big_diamond, "drawable", "ttlive_ic_big_diamond")));
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void c() {
            DiggWidget.a(DiggWidget.this).a();
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void d() {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((Bitmap) ZeusTransformUtils.preCheckCast(it.next(), Bitmap.class, "com.byted.broadcast.lite")).recycle();
            }
        }

        public final void a(Bitmap bitmap, MotionEvent motionEvent) {
            PointF pointF;
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            kotlin.jvm.internal.l.d(motionEvent, "event");
            if (!FollowMoveDownStyleUtils.a.a()) {
                DiggWidget.b(DiggWidget.this).getLocationOnScreen(new int[2]);
                a(new PointF((motionEvent.getRawX() - r0[0]) - (DiggWidget.y / 2), (motionEvent.getRawY() - r0[1]) - (DiggWidget.y / 2))).playAnimation();
            }
            DiggWidget.a(DiggWidget.this).getLocationOnScreen(new int[2]);
            PointF pointF2 = new PointF(motionEvent.getRawX() - r0[0], motionEvent.getRawY() - r0[1]);
            DiggTapView a2 = DiggWidget.a(DiggWidget.this);
            AvatarAnimationControllerImpl f = DiggWidget.this.f();
            if (f == null || (pointF = glide.g()) == null) {
                pointF = new PointF();
            }
            com.bytedance.ies.sdk.widgets.a aVar = DiggWidget.this.dataCenter;
            a2.a(bitmap, pointF2, pointF, aVar != null ? com.bytedance.android.live.core.utils.l.b(aVar, false, 1, (Object) null) : true);
            if (DiggABHelper.a.b()) {
                DiggWidget.d(DiggWidget.this).a(DiggWidget.this.o, pointF2);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (DiggWidget.this.s && DiggABHelper.a.c()) {
                    return;
                }
                DiggWidget.a(DiggWidget.this).performHapticFeedback(1, 2);
            }
        }

        private final LottieAnimationView a(PointF pointF) {
            LottieAnimationView lottieAnimationView;
            HashSet<LottieAnimationView> hashSet = this.d;
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(hashSet, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                hashSet = null;
            }
            if (hashSet != null && (lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(s.d((Iterable) ZeusTransformUtils.preCheckCast(hashSet, Iterable.class, "com.byted.broadcast.lite")), LottieAnimationView.class, "com.byted.broadcast.lite")) != null) {
                this.d.remove(lottieAnimationView);
                a(lottieAnimationView, pointF);
                return lottieAnimationView;
            }
            LottieAnimationView lottieAnimationView2 = new LottieAnimationView(DiggWidget.this.context);
            a(lottieAnimationView2, pointF);
            lottieAnimationView2.setAnimation("digg_tap/data.json");
            lottieAnimationView2.setImageAssetsFolder("digg_tap/images");
            DiggWidget.b(DiggWidget.this).addView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView2, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(DiggWidget.y, DiggWidget.y), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            return lottieAnimationView2;
        }

        private final void a(LottieAnimationView lottieAnimationView, PointF pointF) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setX(pointF.x);
            lottieAnimationView.setY(pointF.y);
            c cVar = new c(lottieAnimationView);
            ((ac) ZeusTransformUtils.preCheckCast(Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new a(lottieAnimationView, cVar), SingleOnSubscribe.class, "com.byted.broadcast.lite")).doOnDispose((Action) ZeusTransformUtils.preCheckCast(new b(lottieAnimationView, cVar), Action.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(DiggWidget.this.autoDispose(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a();
        }

        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$TapController$prepare$listener$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends AnimatorListenerAdapter {
            final /* synthetic */ LottieAnimationView b;

            c(LottieAnimationView lottieAnimationView) {
                this.b = lottieAnimationView;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                kotlin.jvm.internal.l.d(animation, "animation");
                this.b.removeAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(this, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
                d.this.a(this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/SingleEmitter;", "Landroid/animation/Animator$AnimatorListener;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<T> implements SingleOnSubscribe<T> {
            final /* synthetic */ LottieAnimationView a;
            final /* synthetic */ c b;

            a(LottieAnimationView lottieAnimationView, c cVar) {
                this.a = lottieAnimationView;
                this.b = cVar;
            }

            public final void subscribe(SingleEmitter<Animator.AnimatorListener> singleEmitter) {
                kotlin.jvm.internal.l.d((SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite"), "it");
                this.a.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(this.b, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements Action {
            final /* synthetic */ LottieAnimationView b;
            final /* synthetic */ c c;

            b(LottieAnimationView lottieAnimationView, c cVar) {
                this.b = lottieAnimationView;
                this.c = cVar;
            }

            public final void run() {
                this.b.removeAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(this.c, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
                d.this.a(this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(LottieAnimationView lottieAnimationView) {
            lottieAnimationView.setVisibility(4);
            if (this.d.size() >= 5) {
                DiggWidget.b(DiggWidget.this).removeView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"));
            } else {
                this.d.add(lottieAnimationView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007J\b\u0010\u000f\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$FlowController;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$Controller;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget;)V", "diggController", "Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggController;", "selfBitmap", "Landroid/graphics/Bitmap;", "clear", "", "init", "load", "showNormal", "showSelf", "bitmap", "unload", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class c extends b {
        private Bitmap c;
        private DiggController d;

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void d() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "it", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<T, R> implements Function<T, R> {
            public static final a a = new a();

            a() {
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final Bitmap a(Bitmap bitmap) {
                kotlin.jvm.internal.l.d(bitmap, "it");
                return DiggWidget.a.a(bitmap, DiggWidget.z, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b<T> implements Consumer<Bitmap> {
            b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final void a(Bitmap bitmap) {
                c.this.c = bitmap;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0080c<T> implements Consumer<Throwable> {
            public static final C0080c a = new C0080c();

            C0080c() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d<T, R> implements Function<T, ObservableSource<? extends R>> {
            public static final d a = new d();

            d() {
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            }

            public final Observable<Bitmap> a(com.bytedance.android.live.base.model.user.h hVar) {
                com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(hVar2, "it");
                return com.bytedance.android.livesdk.chatroom.utils.l.a(hVar2.getAvatarThumb());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "it", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e<T, R> implements Function<T, R> {
            public static final e a = new e();

            e() {
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final Bitmap a(Bitmap bitmap) {
                kotlin.jvm.internal.l.d(bitmap, "it");
                return DiggWidget.a.a(bitmap, DiggWidget.z, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f<T> implements Consumer<Bitmap> {
            f() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final void a(Bitmap bitmap) {
                c.this.c = bitmap;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g<T> implements Consumer<Throwable> {
            public static final g a = new g();

            g() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$FlowController$showNormal$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h<T> implements Consumer<Bitmap> {
            h() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final void a(Bitmap bitmap) {
                DiggController a = c.a(c.this);
                kotlin.jvm.internal.l.b(bitmap, "bitmap");
                a.a((com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(new DiggBarrage(bitmap, kotlin.random.d.a_.d()), com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite"), false);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "bp", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i<T, R> implements Function<T, R> {
            public static final i a = new i();

            i() {
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
            }

            public final Bitmap a(Bitmap bitmap) {
                kotlin.jvm.internal.l.d(bitmap, "bp");
                int a2 = an.a(34.0f);
                return Bitmap.createScaledBitmap(bitmap, a2, a2, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "th", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class j<T> implements Consumer<Throwable> {
            public static final j a = new j();

            j() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                com.bytedance.android.livesdk.log.j.b().a("DiggWidget", th);
            }
        }

        public c() {
            super();
        }

        public static final /* synthetic */ DiggController a(c cVar) {
            DiggController diggController = cVar.d;
            if (diggController == null) {
                kotlin.jvm.internal.l.c("diggController");
            }
            return diggController;
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void a() {
            Observable<Bitmap> a2;
            Observable observeOn;
            Observable map;
            Observable observeOn2;
            y yVar;
            this.d = new DiggController(DiggWidget.g(DiggWidget.this), (int) (DiggABHelper.a.d() ? 2000L : 1400L));
            BarrageLayout g2 = DiggWidget.g(DiggWidget.this);
            DiggController diggController = this.d;
            if (diggController == null) {
                kotlin.jvm.internal.l.c("diggController");
            }
            g2.a((com.ss.ugc.live.barrage.controller.AbsBarrageController) ZeusTransformUtils.preCheckCast(diggController, com.ss.ugc.live.barrage.controller.AbsBarrageController.class, "com.byted.broadcast.lite"));
            if (DiggABHelper.a.d()) {
                UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(DiggWidget.g(DiggWidget.this), View.class, "com.byted.broadcast.lite"), ay.b(68.0f), ay.b(220.0f));
                UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(DiggWidget.h(DiggWidget.this), View.class, "com.byted.broadcast.lite"), ay.b(68.0f), ay.b(220.0f));
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(DiggWidget.h(DiggWidget.this), View.class, "com.byted.broadcast.lite"), -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DiggWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f));
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(DiggWidget.g(DiggWidget.this), View.class, "com.byted.broadcast.lite"), -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DiggWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f));
            } else if (com.bytedance.android.livesdk.chatroom.utils.f.a(DiggWidget.this.dataCenter)) {
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(DiggWidget.h(DiggWidget.this), View.class, "com.byted.broadcast.lite"), -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DiggWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f));
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(DiggWidget.g(DiggWidget.this), View.class, "com.byted.broadcast.lite"), -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DiggWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f));
            }
            for (int i2 = 0; i2 < 10; i2++) {
                if (DiggABHelper.a.d()) {
                    int a3 = kotlin.random.d.a_.a(-16, 16);
                    int a4 = an.a(25.0f);
                    DiggController diggController2 = this.d;
                    if (diggController2 == null) {
                        kotlin.jvm.internal.l.c("diggController");
                    }
                    Path path = new Path();
                    float f2 = a3;
                    path.moveTo(an.a(46.0f) + f2, an.a(200.0f));
                    path.quadTo((an.a(46.0f) + f2) - (a4 / 2), an.a(150.0f) / 2, an.a(46.0f) + f2, an.a(55.0f));
                    diggController2.a(path);
                } else {
                    DiggController diggController3 = this.d;
                    if (diggController3 == null) {
                        kotlin.jvm.internal.l.c("diggController");
                    }
                    Path path2 = new Path();
                    path2.moveTo(an.a(94.0f), an.a(150.0f));
                    path2.quadTo(an.a(((i2 - 5) * 8) + 94.0f), an.a(150.0f), an.a((i2 - 40) + 94.0f), an.a(40.0f));
                    diggController3.a(path2);
                }
            }
            com.bytedance.android.live.base.model.user.h a5 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a5, "ServiceManager.getServic….java).user().currentUser");
            ImageModel avatarThumb = a5.getAvatarThumb();
            if (avatarThumb == null || (a2 = com.bytedance.android.livesdk.chatroom.utils.l.a(avatarThumb)) == null || (observeOn = a2.observeOn(Schedulers.io())) == null || (map = observeOn.map((Function) ZeusTransformUtils.preCheckCast(a.a, Function.class, "com.byted.broadcast.lite"))) == null || (observeOn2 = map.observeOn(AndroidSchedulers.mainThread())) == null || (yVar = (y) ZeusTransformUtils.preCheckCast(observeOn2.as((ObservableConverter) ZeusTransformUtils.preCheckCast(DiggWidget.this.autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(C0080c.a, Consumer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void b() {
            ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().l().flatMap((Function) ZeusTransformUtils.preCheckCast(d.a, Function.class, "com.byted.broadcast.lite")).observeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(e.a, Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(DiggWidget.this.autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggWidget.b
        public void c() {
            DiggWidget.h(DiggWidget.this).a();
        }

        public final void a(Bitmap bitmap) {
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            Bitmap bitmap2 = this.c;
            if (bitmap2 != null) {
                if (DiggABHelper.a.d()) {
                    float a2 = kotlin.random.d.a_.a(1, 100);
                    SettingKey<Float> settingKey = LiveConfigSettingKeys.LIVE_DIGG_ANIM_DENSITY_PERCENT;
                    kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…DIGG_ANIM_DENSITY_PERCENT");
                    if (a2 < ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).floatValue() * 100) {
                        return;
                    }
                    float a3 = an.a(34.0f) + (kotlin.random.d.a_.a(-32, 32) / 2);
                    float a4 = an.a(200.0f);
                    float f2 = 3;
                    DiggWidget.h(DiggWidget.this).a(DiggWidget.this.o, bitmap2, bitmap, new PointF(a3, an.a(192.0f)), new PointF(a3, (2 * a4) / f2), new PointF(a3, an.a(55.0f)), new PointF(a3 + 32, a4 / f2));
                    return;
                }
                float a5 = 94.0f - (kotlin.random.d.a_.a(2, 6) * 8);
                DiggWidget.h(DiggWidget.this).a(bitmap2, bitmap, new PointF(an.a(94.0f) - (bitmap2.getWidth() / 2), an.a(150.0f)), new PointF(an.a(a5), an.a(150.0f) - (bitmap2.getHeight() / 2)), new PointF(an.a(a5), an.a(40.0f)));
            }
        }

        public final void e() {
            Bitmap n;
            DiggController diggController = this.d;
            if (diggController == null) {
                kotlin.jvm.internal.l.c("diggController");
            }
            if (diggController.a() < 24 && (n = DiggWidget.this.n()) != null) {
                if (DiggABHelper.a.d()) {
                    ((y) ZeusTransformUtils.preCheckCast(Observable.just(n).map((Function) ZeusTransformUtils.preCheckCast(i.a, Function.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(DiggWidget.this.autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(j.a, Consumer.class, "com.byted.broadcast.lite"));
                    return;
                }
                DiggController diggController2 = this.d;
                if (diggController2 == null) {
                    kotlin.jvm.internal.l.c("diggController");
                }
                diggController2.a((com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(new DiggBarrage(n, kotlin.random.d.a_.d()), com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite"), false);
            }
        }
    }

    /* compiled from: DiggWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/DiggWidget$Companion;", "", "()V", "AVATAR_DIAMETER", "", "DIGG_CONTAINER_HEIGHT_OPTIMIZATION", "", "DIGG_CONTAINER_WIDTH_OPTIMIZATION", "DIGG_FLOW_DURATION", "", "DIGG_FLOW_DURATION_OPTIMIZATION", "DIGG_FLOW_HEIGHT", "DIGG_FLOW_HEIGHT_OPTIMIZATION", "DIGG_FLOW_MAX_COUNT", "DIGG_FLOW_PADDING_LEFT", "DIGG_FLOW_PADDING_LEFT_OTHERS_OPTIMIZATION", "DIGG_FLOW_PADDING_TOP", "DIGG_FLOW_PADDING_TOP_OPTIMIZATION", "DIGG_FLOW_PATH_COUNT", "LOTTIE_VIEW_SIZE", "VIEW_RECYCLE_MAX_COUNT", "getRoundedRectBitmap", "Landroid/graphics/Bitmap;", "bitmap", "diameter", "withStroke", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ Bitmap a(a aVar, Bitmap bitmap, int i, boolean z, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = bitmap.getWidth();
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            return aVar.a(bitmap, i, z);
        }

        public final Bitmap a(Bitmap bitmap, int i, boolean z) {
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Rect rect = new Rect(0, 0, i, i);
            RectF rectF = new RectF(rect);
            float f = i / 2;
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(-12434878);
            canvas.drawRoundRect(rectF, f, f, paint);
            paint.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN), Xfermode.class, "com.byted.broadcast.lite"));
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (z) {
                paint.setColor(Color.parseColor("#ffffff"));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(an.a(1.3f));
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2, paint);
            }
            kotlin.jvm.internal.l.b(createBitmap, "result");
            return createBitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        if (com.bytedance.android.live.core.utils.l.a(aVar).b()) {
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar2, "dataCenter");
        if (com.bytedance.android.livesdk.utils.b.a.a(com.bytedance.android.live.core.utils.l.a(aVar2).b()) && this.isViewValid) {
            BottomSelfDiggView bottomSelfDiggView = this.d;
            if (bottomSelfDiggView == null) {
                kotlin.jvm.internal.l.c("bottomSelfDiggView");
            }
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(bottomSelfDiggView, View.class, "com.byted.broadcast.lite"), -3, -3, landscapeRootViewChangeEvent.getMarginEnd() + an.a(2.0f), -3);
            BarrageLayout barrageLayout = this.e;
            if (barrageLayout == null) {
                kotlin.jvm.internal.l.c("diggBarrageView");
            }
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"), -3, -3, landscapeRootViewChangeEvent.getMarginEnd() + an.a(2.0f), -3);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode == -1349952138) {
            if (!a2.equals("data_hiboard_showing") || dVar.b() == null) {
                return;
            }
            Object b2 = dVar.b();
            if (b2 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(b2, "kvData.getData<Boolean>()!!");
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
            return;
        }
        if (hashCode == -1143525893 && a2.equals("data_is_portrait") && ((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(true), Boolean.class, "com.byted.broadcast.lite")) != null) {
            Object b3 = dVar.b();
            if (b3 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(b3, "kvData.getData<Boolean>()!!");
            if (((Boolean) ZeusTransformUtils.preCheckCast(b3, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                BottomSelfDiggView bottomSelfDiggView = this.d;
                if (bottomSelfDiggView == null) {
                    kotlin.jvm.internal.l.c("bottomSelfDiggView");
                }
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(bottomSelfDiggView, View.class, "com.byted.broadcast.lite"), -3, -3, 0, -3);
                BarrageLayout barrageLayout = this.e;
                if (barrageLayout == null) {
                    kotlin.jvm.internal.l.c("diggBarrageView");
                }
                UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"), -3, -3, 0, -3);
            }
        }
    }
}
