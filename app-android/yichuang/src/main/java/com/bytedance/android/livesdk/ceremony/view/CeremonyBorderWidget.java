package com.bytedance.android.livesdk.ceremony.view;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.ceremony.model.DynamicBorderModel;
import com.bytedance.android.livesdk.ceremony.model.StaticBorderModel;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CeremonyBorderWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0012\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/view/CeremonyBorderWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "()V", "dynamicBorderView", "Landroid/widget/FrameLayout;", "getDynamicBorderView", "()Landroid/widget/FrameLayout;", "dynamicBorderView$delegate", "Lkotlin/Lazy;", "dynamicTimerDisposable", "Lio/reactivex/disposables/Disposable;", "playerController", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController;", "staticBorderView", "Lcom/bytedance/android/livesdk/ceremony/view/StaticBorderView;", "getStaticBorderView", "()Lcom/bytedance/android/livesdk/ceremony/view/StaticBorderView;", "staticBorderView$delegate", "viewModel", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel;", "getLayoutId", "", "getViewModel", "onCreate", "", "onDestroy", "showDynamicBorder", "dynamicBorderModel", "Lcom/bytedance/android/livesdk/ceremony/model/DynamicBorderModel;", "showStaticBorder", "staticBorderModel", "Lcom/bytedance/android/livesdk/ceremony/model/StaticBorderModel;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CeremonyBorderWidget extends RoomWidget {
    private CeremonyViewModel a;
    private Disposable d;
    private final kotlin.g b = h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g c = h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
    private CeremonyPlayerController e = new CeremonyPlayerController();

    private final FrameLayout a() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.b.a(), FrameLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StaticBorderView b() {
        return (StaticBorderView) ZeusTransformUtils.preCheckCast(this.c.a(), StaticBorderView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "staticBorderModel", "Lcom/bytedance/android/livesdk/ceremony/model/StaticBorderModel;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<StaticBorderModel> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((StaticBorderModel) ZeusTransformUtils.preCheckCast(obj, StaticBorderModel.class, "com.byted.broadcast.lite"));
        }

        public final void a(StaticBorderModel staticBorderModel) {
            CeremonyBorderWidget.this.a(staticBorderModel);
        }
    }

    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dynamicBorderModel", "Lcom/bytedance/android/livesdk/ceremony/model/DynamicBorderModel;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<DynamicBorderModel> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((DynamicBorderModel) ZeusTransformUtils.preCheckCast(obj, DynamicBorderModel.class, "com.byted.broadcast.lite"));
        }

        public final void a(DynamicBorderModel dynamicBorderModel) {
            CeremonyBorderWidget.this.a(dynamicBorderModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V", "com/bytedance/android/livesdk/ceremony/view/CeremonyBorderWidget$showDynamicBorder$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Long> {
        final /* synthetic */ DynamicBorderModel b;

        e(DynamicBorderModel dynamicBorderModel) {
            this.b = dynamicBorderModel;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CeremonyPlayerController ceremonyPlayerController = CeremonyBorderWidget.this.e;
            if (ceremonyPlayerController != null) {
                ceremonyPlayerController.b();
            }
            if (CeremonyBorderWidget.this.b().getC()) {
                CeremonyBorderWidget.this.b().setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<FrameLayout> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FrameLayout invoke() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(CeremonyBorderWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.dynamic_border_view, "id", "dynamic_border_view")), FrameLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/ceremony/view/StaticBorderView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function0<StaticBorderView> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StaticBorderView invoke() {
            return (StaticBorderView) ZeusTransformUtils.preCheckCast(CeremonyBorderWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.static_border_view, "id", "static_border_view")), StaticBorderView.class, "com.byted.broadcast.lite");
        }
    }

    public void onCreate() {
        com.bytedance.ies.sdk.widgets.e<DynamicBorderModel> c2;
        com.bytedance.ies.sdk.widgets.e<StaticBorderModel> b2;
        super.onCreate();
        CeremonyViewModel c3 = c();
        this.a = c3;
        if (c3 != null) {
            c3.d();
        }
        CeremonyViewModel ceremonyViewModel = this.a;
        if (ceremonyViewModel != null && (b2 = ceremonyViewModel.b()) != null) {
            b2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
        }
        CeremonyViewModel ceremonyViewModel2 = this.a;
        if (ceremonyViewModel2 != null && (c2 = ceremonyViewModel2.c()) != null) {
            c2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        }
        CeremonyViewModel ceremonyViewModel3 = this.a;
        if (ceremonyViewModel3 != null) {
            ceremonyViewModel3.e();
        }
    }

    private final CeremonyViewModel c() {
        r<ViewModel> w;
        RoomContext roomContext = getDataContext();
        return (CeremonyViewModel) ZeusTransformUtils.preCheckCast((roomContext == null || (w = roomContext.w()) == null) ? null : (ViewModel) ZeusTransformUtils.preCheckCast(w.c(), ViewModel.class, "com.byted.broadcast.lite"), CeremonyViewModel.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(StaticBorderModel staticBorderModel) {
        CeremonyPlayerController ceremonyPlayerController = this.e;
        if (ceremonyPlayerController != null) {
            ceremonyPlayerController.b();
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        if (staticBorderModel != null) {
            b().a(staticBorderModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DynamicBorderModel dynamicBorderModel) {
        String filePath;
        b().setAlpha(0.0f);
        if (dynamicBorderModel == null || (filePath = dynamicBorderModel.getFilePath()) == null) {
            return;
        }
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            CeremonyPlayerController ceremonyPlayerController = this.e;
            if (ceremonyPlayerController != null) {
                ceremonyPlayerController.b();
            }
            Disposable disposable2 = this.d;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        CeremonyPlayerController ceremonyPlayerController2 = this.e;
        if (ceremonyPlayerController2 != null) {
            ceremonyPlayerController2.a((CeremonyPlayerController.a) ZeusTransformUtils.preCheckCast(new d(dynamicBorderModel), CeremonyPlayerController.a.class, "com.byted.broadcast.lite"));
        }
        CeremonyPlayerController ceremonyPlayerController3 = this.e;
        if (ceremonyPlayerController3 != null) {
            Context context = this.context;
            l.b(context, "context");
            ceremonyPlayerController3.a(context, a(), filePath, true);
        }
        this.d = Observable.timer(dynamicBorderModel.getDuration() + 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(dynamicBorderModel), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CeremonyBorderWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J(\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/ceremony/view/CeremonyBorderWidget$showDynamicBorder$1$1", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$CeremonyPlayActionListener;", "onEnd", "", "onStop", "updateTextEffect", "videoWidth", "", "videoHeight", "xOffset", "yOffset", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements CeremonyPlayerController.a {
        final /* synthetic */ DynamicBorderModel b;

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController.a
        public void a(float f, float f2, float f3, float f4) {
        }

        d(DynamicBorderModel dynamicBorderModel) {
            this.b = dynamicBorderModel;
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController.a
        public void a() {
            CeremonyPlayerController ceremonyPlayerController = CeremonyBorderWidget.this.e;
            if (ceremonyPlayerController != null) {
                ceremonyPlayerController.c();
            }
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController.a
        public void b() {
            CeremonyPlayerController ceremonyPlayerController = CeremonyBorderWidget.this.e;
            if (ceremonyPlayerController != null) {
                ceremonyPlayerController.c();
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        CeremonyPlayerController ceremonyPlayerController = this.e;
        if (ceremonyPlayerController != null) {
            ceremonyPlayerController.c();
        }
        this.e = (CeremonyPlayerController) ZeusTransformUtils.preCheckCast((Object) null, CeremonyPlayerController.class, "com.byted.broadcast.lite");
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_ceremony_border_widget, "layout", "ttlive_ceremony_border_widget");
    }
}
