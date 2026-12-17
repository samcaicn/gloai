package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.gift.model.GiftOperation;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveGiftTopTabStyleWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010%\u001a\u00020!H\u0016J\u001a\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020!H\u0002J\u0018\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0012\u0010.\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J\u0012\u00101\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u000102H\u0002J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000bH\u0016J\b\u00105\u001a\u00020'H\u0016J\b\u00106\u001a\u00020'H\u0016J\u0010\u00107\u001a\u00020'2\u0006\u0010/\u001a\u000202H\u0002J \u00107\u001a\u00020'2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0012092\b\u0010:\u001a\u0004\u0018\u00010\u0012H\u0002J \u0010;\u001a\u00020'2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0012092\b\u0010:\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u00020\rH\u0002J\u0010\u0010?\u001a\u00020'2\u0006\u0010>\u001a\u00020\rH\u0002J\b\u0010@\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020'H\u0002J$\u0010B\u001a\u00020'2\b\u0010C\u001a\u0004\u0018\u00010\u000b2\u0006\u0010A\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010E\u001a\u00020'2\b\u0010:\u001a\u0004\u0018\u00010\u0012H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020!0 j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020!`\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006F"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftTopTabStyleWidget;", "Lcom/bytedance/ies/sdk/widgets/Widget;", "Landroid/view/View$OnClickListener;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "mCurrentTabOperation", "Lcom/bytedance/android/livesdk/gift/model/GiftOperation;", "mCursorAnimator", "Landroid/animation/ObjectAnimator;", "mCursorView", "Landroid/view/View;", "mDefaultShowProps", "", "mFirstChargeSuccessEventDisposable", "Lio/reactivex/disposables/Disposable;", "mGiftPages", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "Lkotlin/collections/ArrayList;", "mLeftOperationIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mNeedShowRedPoint", "mOperationText", "Landroid/widget/TextView;", "mPropTv", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/GiftTabTextView;", "mRightOperationIcon", "mSelectedTv", "mTabParentView", "Landroid/widget/LinearLayout;", "mTextViewMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "getLayoutId", "handleOperation", "", "operation", "operationType", "handleOperationScheme", "schemeUrl", "", "eventName", "handleState", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "handleStateChange", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onClick", v.a, "onCreate", "onDestroy", "onTabSelected", "pages", "", "currentPage", "setGiftPages", "giftPages", "showPropExpireTip", "isShowed", "showPropRedPoint", "showPropRedPointIfNeeded", "updateCursor", "updateSelectedTv", "tv", "page", "updateView", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftTopTabStyleWidget extends Widget implements View.OnClickListener {
    private final ArrayList<GiftPage> a;
    private final HashMap<View, Integer> b;
    private LinearLayout c;
    private View d;
    private View e;
    private ObjectAnimator f;
    private boolean g;
    private GiftTabTextView h;
    private boolean i;
    private HSImageView j;
    private TextView k;
    private HSImageView l;
    private GiftOperation m;
    private Disposable n;
    private final r o;

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        l.d(v, v.a);
    }

    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/event/FirstRechargeSuccessEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.livesdk.TobGoldBoxHelper.c> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.TobGoldBoxHelper.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.c cVar) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast((Object) null, GiftPage.class, "com.byted.broadcast.lite");
            Iterator it = LiveGiftTopTabStyleWidget.this.a.iterator();
            while (it.hasNext()) {
                GiftPage giftPage2 = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
                if (giftPage2.pageType == 5) {
                    giftPage = giftPage2;
                }
            }
            LiveGiftTopTabStyleWidget liveGiftTopTabStyleWidget = LiveGiftTopTabStyleWidget.this;
            liveGiftTopTabStyleWidget.a((View) ZeusTransformUtils.preCheckCast(liveGiftTopTabStyleWidget.h, View.class, "com.byted.broadcast.lite"), true, giftPage);
        }
    }

    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
            LiveGiftTopTabStyleWidget.this.a(eVar);
        }
    }

    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Observer<GiftStateMachineConfig.g> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveGiftTopTabStyleWidget.a(LiveGiftTopTabStyleWidget.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    public LiveGiftTopTabStyleWidget(r rVar) {
        l.d(rVar, "viewModel");
        this.o = rVar;
        this.a = new ArrayList<>();
        this.b = new HashMap<>();
    }

    public static final /* synthetic */ void a(LiveGiftTopTabStyleWidget liveGiftTopTabStyleWidget, GiftStateMachineConfig.g gVar) {
        liveGiftTopTabStyleWidget.a((GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final r getO() {
        return this.o;
    }

    public void onCreate() {
        Disposable disposable;
        super.onCreate();
        this.c = (LinearLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tab_list_view, "id", "tab_list_view")), LinearLayout.class, "com.byted.broadcast.lite");
        this.e = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.cursor, "id", "cursor"));
        this.j = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.operation_left_icon, "id", "operation_left_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.operation_text, "id", "operation_text")), TextView.class, "com.byted.broadcast.lite");
        this.l = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.operation_right_icon, "id", "operation_right_icon")), HSImageView.class, "com.byted.broadcast.lite");
        Disposable disposable2 = this.n;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.n) != null) {
            disposable.dispose();
        }
        this.n = com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.TobGoldBoxHelper.c.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        this.o.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e>) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.util.a.a("GifDialogViewModel", (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"), false, 8, null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        com.bytedance.android.livesdk.gift.model.c cVar;
        if (eVar == null) {
            return;
        }
        int a2 = eVar.a();
        if (a2 == 1) {
            b(eVar);
            return;
        }
        if (a2 != 2) {
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b2 = eVar.b();
        GiftOperation giftOperation = null;
        Object y = b2 != null ? b2.y() : null;
        if (ZeusTransformUtils.instanceOf(y, com.bytedance.android.livesdk.gift.model.c.class)) {
            giftOperation = ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).D();
        } else if (ZeusTransformUtils.instanceOf(y, Prop.class) && (cVar = ((Prop) ZeusTransformUtils.preCheckCast(y, Prop.class, "com.byted.broadcast.lite")).gift) != null) {
            giftOperation = cVar.D();
        }
        a(giftOperation, 1);
    }

    private final void a(GiftStateMachineConfig.g gVar) {
        com.bytedance.android.livesdk.gift.model.c cVar;
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class)) {
            Object y = ((GiftStateMachineConfig.a.d) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.d.class, "com.byted.broadcast.lite")).e().y();
            GiftOperation giftOperation = null;
            if (ZeusTransformUtils.instanceOf(y, com.bytedance.android.livesdk.gift.model.c.class)) {
                giftOperation = ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).D();
            } else if (ZeusTransformUtils.instanceOf(y, Prop.class) && (cVar = ((Prop) ZeusTransformUtils.preCheckCast(y, Prop.class, "com.byted.broadcast.lite")).gift) != null) {
                giftOperation = cVar.D();
            }
            a(giftOperation, 1);
            return;
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class)) {
            a(com.bytedance.android.livesdk.gift.util.f.g(), com.bytedance.android.livesdk.gift.util.f.h());
        }
    }

    private final void a(List<? extends GiftPage> list, GiftPage giftPage) {
        Boolean bool;
        List<? extends GiftPage> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(giftPage != null ? giftPage.eventName : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            String str = giftPage != null ? giftPage.eventName : null;
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            boolean z = true;
            if (aVar2 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")) != null) {
                z = bool.booleanValue();
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(str, room, z);
        }
        b(list2, giftPage);
    }

    private final void b(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        Boolean bool;
        List<GiftPage> c2 = eVar.c();
        GiftPage h = eVar.h();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(h != null ? h.eventName : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            String str = h != null ? h.eventName : null;
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            Room room = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite") : null;
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            boolean z = true;
            if (aVar2 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")) != null) {
                z = bool.booleanValue();
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.c.a(str, room, z);
        }
        l.b(c2, "pages");
        b(c2, h);
    }

    private final void b() {
        if (this.g) {
            com.bytedance.android.livesdk.gift.platform.core.manager.f.a().d();
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cI;
        l.b(cVar, "LivePluginProperties.SHOW_GIFT_DIALOG_PROP_RED_DOT");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.SHO…DIALOG_PROP_RED_DOT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.i = true;
        }
    }

    private final void b(List<? extends GiftPage> list, GiftPage giftPage) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a.clear();
        this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        a(giftPage);
    }

    private final void a(GiftPage giftPage) {
        View view;
        if (this.a.isEmpty()) {
            ViewGroup viewGroup = this.containerView;
            l.b(viewGroup, "containerView");
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        l.b(viewGroup2, "containerView");
        viewGroup2.setVisibility(0);
        this.b.clear();
        Object obj = null;
        this.d = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        Iterator<GiftPage> it = this.a.iterator();
        while (it.hasNext()) {
            GiftPage giftPage2 = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage2.display) {
                int i = giftPage2.pageType;
                if (i == 5) {
                    GiftTabTextView giftTabTextView = new GiftTabTextView(this.context);
                    giftTabTextView.setText(giftPage2.pageName);
                    Context context = this.context;
                    l.b(context, "context");
                    giftTabTextView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_live_panel_top_text_color, "color", "ttlive_live_panel_top_text_color")));
                    giftTabTextView.setTextSize(14.0f);
                    giftTabTextView.setGravity(17);
                    view = (View) ZeusTransformUtils.preCheckCast(giftTabTextView, View.class, "com.byted.broadcast.lite");
                    this.h = giftTabTextView;
                    if (this.i) {
                        a(true);
                    }
                } else {
                    TextView textView = new TextView(this.context);
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(giftPage2.pageName, CharSequence.class, "com.byted.broadcast.lite"));
                    Context context2 = this.context;
                    l.b(context2, "context");
                    textView.setTextColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_live_panel_top_text_color, "color", "ttlive_live_panel_top_text_color")));
                    textView.setTextSize(1, 14.0f);
                    textView.setGravity(17);
                    textView.setTag(Integer.valueOf(i));
                    view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
                }
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 == null) {
                    l.a();
                }
                linearLayout2.addView(view);
                if (ZeusTransformUtils.instanceOf(view.getLayoutParams(), LinearLayout.LayoutParams.class)) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                    layoutParams2.leftMargin = (int) bs.b(this.context, 16.0f);
                    if (Build.VERSION.SDK_INT >= 17) {
                        layoutParams2.setMarginStart((int) bs.b(this.context, 16.0f));
                    }
                    view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
                ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, "com.byted.broadcast.lite")).put(view, Integer.valueOf(i));
                view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(view, giftPage2), View.OnClickListener.class, "com.byted.broadcast.lite"));
                if (this.d == null) {
                    if (i == (giftPage != null ? giftPage.pageType : 1)) {
                        a(view, false, giftPage2);
                        view.post((Runnable) ZeusTransformUtils.preCheckCast(new g(), Runnable.class, "com.byted.broadcast.lite"));
                    }
                }
            }
            obj = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View b;
        final /* synthetic */ GiftPage c;

        f(View view, GiftPage giftPage) {
            this.b = view;
            this.c = giftPage;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveGiftTopTabStyleWidget.this.a(this.b, true, this.c);
            if (this.c.pageType == 5) {
                LiveGiftTopTabStyleWidget.this.a(false);
                com.bytedance.android.livesdk.gift.platform.core.manager.f.a().d();
            }
            LiveGiftTopTabStyleWidget.this.getO().a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(5, Integer.valueOf(this.c.pageType)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveGiftTopTabStyleWidget.this.c();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_configurable_gift_tab_widget, "layout", "ttlive_dialog_configurable_gift_tab_widget");
    }

    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        this.o.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        Disposable disposable2 = this.n;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.n) != null) {
            disposable.dispose();
        }
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
        }
        this.d = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
        this.h = (GiftTabTextView) ZeusTransformUtils.preCheckCast((Object) null, GiftTabTextView.class, "com.byted.broadcast.lite");
        this.i = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, boolean z, GiftPage giftPage) {
        GiftTabTextView giftTabTextView;
        GiftTabTextView giftTabTextView2;
        if (view == null || giftPage == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.d, TextView.class)) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.d, TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                Context context = this.context;
                l.b(context, "context");
                textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_live_panel_top_text_color, "color", "ttlive_live_panel_top_text_color")));
            }
        } else if (ZeusTransformUtils.instanceOf(this.d, GiftTabTextView.class) && (giftTabTextView = (GiftTabTextView) ZeusTransformUtils.preCheckCast(this.d, GiftTabTextView.class, "com.byted.broadcast.lite")) != null) {
            Context context2 = this.context;
            l.b(context2, "context");
            giftTabTextView.setTextColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_live_panel_top_text_color, "color", "ttlive_live_panel_top_text_color")));
        }
        this.d = view;
        if (ZeusTransformUtils.instanceOf(view, TextView.class)) {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.d, TextView.class, "com.byted.broadcast.lite");
            if (textView2 != null) {
                Context context3 = this.context;
                l.b(context3, "context");
                textView2.setTextColor(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white")));
            }
        } else if (ZeusTransformUtils.instanceOf(this.d, GiftTabTextView.class) && (giftTabTextView2 = (GiftTabTextView) ZeusTransformUtils.preCheckCast(this.d, GiftTabTextView.class, "com.byted.broadcast.lite")) != null) {
            Context context4 = this.context;
            l.b(context4, "context");
            giftTabTextView2.setTextColor(ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white")));
        }
        if (z) {
            c();
        }
        a(giftPage.operation, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        if (this.d == null) {
            return;
        }
        View view = this.e;
        int width = view != null ? view.getWidth() : 0;
        View view2 = this.d;
        float x = view2 != null ? view2.getX() : 0.0f;
        View view3 = this.d;
        int width2 = view3 != null ? view3.getWidth() : 0;
        if (ZeusTransformUtils.instanceOf(this.d, GiftTabTextView.class)) {
            View view4 = this.d;
            if (view4 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView");
            }
            if (((GiftTabTextView) ZeusTransformUtils.preCheckCast(view4, GiftTabTextView.class, "com.byted.broadcast.lite")).a()) {
                width2 -= an.a(8.0f);
            }
        }
        if (width <= 0 || width2 <= 0) {
            return;
        }
        int i = (width2 - width) / 2;
        if (i < 0) {
            i = 0;
        }
        float f2 = x + i;
        View view5 = this.e;
        float x2 = view5 != null ? view5.getX() : 0.0f;
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            if (objectAnimator == null) {
                l.a();
            }
            objectAnimator.cancel();
            ObjectAnimator objectAnimator2 = this.f;
            if (objectAnimator2 == null) {
                l.a();
            }
            objectAnimator2.removeAllListeners();
        }
        View view6 = this.e;
        if (view6 != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view6, "x", x2, f2);
            this.f = ofFloat;
            if (ofFloat != null) {
                ofFloat.setDuration(200L);
            }
            ObjectAnimator objectAnimator3 = this.f;
            if (objectAnimator3 != null) {
                objectAnimator3.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new e(view6), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            }
            ObjectAnimator objectAnimator4 = this.f;
            if (objectAnimator4 != null) {
                objectAnimator4.start();
            }
        }
    }

    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftTopTabStyleWidget$updateCursor$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends AnimatorListenerAdapter {
        final /* synthetic */ View a;

        e(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            super.onAnimationEnd(animation);
            if (this.a.getVisibility() != 0) {
                this.a.setVisibility(0);
            }
        }
    }

    private final void a(GiftOperation giftOperation, int i) {
        if (i == 0) {
            this.m = giftOperation;
        } else if (giftOperation == null) {
            giftOperation = this.m;
        }
        if (giftOperation == null) {
            HSImageView hSImageView = this.j;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            HSImageView hSImageView2 = this.l;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(8);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        ImageModel imageModel = giftOperation.leftImage;
        ImageModel imageModel2 = giftOperation.rightImage;
        String str = giftOperation.title;
        String str2 = giftOperation.titleColor;
        int i2 = giftOperation.titleSize;
        String str3 = giftOperation.schemeUrl;
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.j, imageModel);
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.l, imageModel2);
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        try {
            TextView textView3 = this.k;
            if (textView3 != null) {
                textView3.setTextColor(Color.parseColor(str2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setTextSize(1, i2);
        }
        TextView textView5 = this.k;
        if (textView5 != null) {
            textView5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(str3, giftOperation), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView3 = this.j;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(imageModel != null ? 0 : 8);
        }
        TextView textView6 = this.k;
        if (textView6 != null) {
            textView6.setVisibility(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) ? 8 : 0);
        }
        HSImageView hSImageView4 = this.l;
        if (hSImageView4 != null) {
            hSImageView4.setVisibility(imageModel2 != null ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftTopTabStyleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ String b;
        final /* synthetic */ GiftOperation c;

        a(String str, GiftOperation giftOperation) {
            this.b = str;
            this.c = giftOperation;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveGiftTopTabStyleWidget liveGiftTopTabStyleWidget = LiveGiftTopTabStyleWidget.this;
            String str = this.b;
            l.b(str, "schemeUrl");
            String str2 = this.c.eventName;
            l.b(str2, "selectedOperation.eventName");
            liveGiftTopTabStyleWidget.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        String str3;
        com.bytedance.android.livesdk.user.f user;
        String b2;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        Uri build = Uri.parse(str).buildUpon().appendQueryParameter("status_bar_height", String.valueOf((int) an.e(aq.a(this.context)))).build();
        com.bytedance.android.livesdk.schema.interfaces.b bVar = (com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            bVar.handle(this.context, build);
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        if (iUserService == null || (user = iUserService.user()) == null || (b2 = user.b()) == null || (str3 = b2.toString()) == null) {
            str3 = "";
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", str3);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "gift");
        h.a().a(str2, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s(), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        this.i = z;
        if (this.h == null) {
            return;
        }
        if (z) {
            com.bytedance.android.livesdk.gift.platform.core.h.b(5);
        }
        GiftTabTextView giftTabTextView = this.h;
        if (giftTabTextView != null) {
            giftTabTextView.a(z);
        }
    }
}
