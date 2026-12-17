package com.bytedance.android.livesdk.ceremony.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.ceremony.CeremonyEffectPlayEvent;
import com.bytedance.android.livesdk.ceremony.model.VerticalPrizeNoticeModel;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dd;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CeremonyPrizeNoticeWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u001cH\u0002J\u001f\u0010\"\u001a\u00020\u001e2\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\u001f\u0010'\u001a\u00020\u001e2\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\b\u0010(\u001a\u00020\u001eH\u0016J\u0012\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010+\u001a\u00020\u001eH\u0002J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J0\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00107\u001a\u000204H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/view/CeremonyPrizeNoticeWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomRecyclableWidget;", "()V", "animator", "Landroid/animation/ObjectAnimator;", "imageAnimationDisposable", "Lio/reactivex/disposables/Disposable;", "isPlaying", "", "pendingList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/ceremony/model/VerticalPrizeNoticeModel;", "Lkotlin/collections/ArrayList;", "playerController", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController;", "prizeNoticeImageView", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getPrizeNoticeImageView", "()Landroid/widget/ImageView;", "prizeNoticeImageView$delegate", "Lkotlin/Lazy;", "prizeNoticeVideoView", "Landroid/widget/FrameLayout;", "getPrizeNoticeVideoView", "()Landroid/widget/FrameLayout;", "prizeNoticeVideoView$delegate", "viewModel", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyViewModel;", "finishPlaying", "", "getLayoutId", "", "getViewModel", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "showPrizeNotice", "prizeNoticeModel", "startHideImageAnimation", "startShowImageAnimation", "duration", "", "stopAnimation", "tryStartImageAnimation", "imageInfo", "Lcom/bytedance/android/livesdk/message/model/PrizeNoticeMessage$ImageInfo;", "videoWidth", "", "videoHeight", "xOffset", "yOffset", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CeremonyPrizeNoticeWidget extends RoomRecyclableWidget {
    private CeremonyViewModel a;
    private Disposable e;
    private ObjectAnimator f;
    private boolean g;
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
    private CeremonyPlayerController d = new CeremonyPlayerController();
    private final ArrayList<VerticalPrizeNoticeModel> i = new ArrayList<>();

    private final FrameLayout b() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.b.a(), FrameLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView c() {
        return (ImageView) ZeusTransformUtils.preCheckCast(this.c.a(), ImageView.class, "com.byted.broadcast.lite");
    }

    public void a(Object[] objArr) {
    }

    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "verticalPrizeModel", "Lcom/bytedance/android/livesdk/ceremony/model/VerticalPrizeNoticeModel;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Observer<VerticalPrizeNoticeModel> {
        a() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((VerticalPrizeNoticeModel) ZeusTransformUtils.preCheckCast(obj, VerticalPrizeNoticeModel.class, "com.byted.broadcast.lite"));
        }

        public final void a(VerticalPrizeNoticeModel verticalPrizeNoticeModel) {
            CeremonyPrizeNoticeWidget.this.a(verticalPrizeNoticeModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Long> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CeremonyPrizeNoticeWidget.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CeremonyPrizeNoticeWidget.kt */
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Long> {
        final /* synthetic */ long b;

        i(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CeremonyPrizeNoticeWidget.this.a(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Throwable> {
        public static final j a = new j();

        j() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<FrameLayout> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FrameLayout invoke() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(CeremonyPrizeNoticeWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.prize_notice_video_view, "id", "prize_notice_video_view")), FrameLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<ImageView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ImageView invoke() {
            return (ImageView) ZeusTransformUtils.preCheckCast(CeremonyPrizeNoticeWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.prize_notice_image_view, "id", "prize_notice_image_view")), ImageView.class, "com.byted.broadcast.lite");
        }
    }

    private final CeremonyViewModel d() {
        r<ViewModel> w;
        RoomContext l = getH();
        return (CeremonyViewModel) ZeusTransformUtils.preCheckCast((l == null || (w = l.w()) == null) ? null : (ViewModel) ZeusTransformUtils.preCheckCast(w.c(), ViewModel.class, "com.byted.broadcast.lite"), CeremonyViewModel.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(VerticalPrizeNoticeModel verticalPrizeNoticeModel) {
        String filePath;
        if (this.g) {
            if (verticalPrizeNoticeModel != null) {
                this.i.add(verticalPrizeNoticeModel);
                return;
            }
            return;
        }
        if (verticalPrizeNoticeModel == null || (filePath = verticalPrizeNoticeModel.getFilePath()) == null) {
            return;
        }
        CeremonyPlayerController ceremonyPlayerController = this.d;
        if (ceremonyPlayerController != null) {
            ceremonyPlayerController.a((CeremonyPlayerController.a) ZeusTransformUtils.preCheckCast(new d(verticalPrizeNoticeModel), CeremonyPlayerController.a.class, "com.byted.broadcast.lite"));
        }
        this.g = true;
        CeremonyPlayerController ceremonyPlayerController2 = this.d;
        if (ceremonyPlayerController2 != null) {
            Context context = this.context;
            l.b(context, "context");
            FrameLayout b2 = b();
            l.b(b2, "prizeNoticeVideoView");
            ceremonyPlayerController2.a(context, b2, filePath, false);
        }
        com.bytedance.android.livesdk.ak.a.a().a(new CeremonyEffectPlayEvent(verticalPrizeNoticeModel.getEffectId()));
    }

    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J(\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/ceremony/view/CeremonyPrizeNoticeWidget$showPrizeNotice$2$1", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$CeremonyPlayActionListener;", "onEnd", "", "onStop", "updateTextEffect", "videoWidth", "", "videoHeight", "xOffset", "yOffset", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements CeremonyPlayerController.a {
        final /* synthetic */ VerticalPrizeNoticeModel b;

        d(VerticalPrizeNoticeModel verticalPrizeNoticeModel) {
            this.b = verticalPrizeNoticeModel;
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController.a
        public void a(float f, float f2, float f3, float f4) {
            dd.a imageInfo = this.b.getImageInfo();
            if (imageInfo != null) {
                CeremonyPrizeNoticeWidget.this.a(imageInfo, f, f2, f3, f4);
            }
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController.a
        public void a() {
            CeremonyPrizeNoticeWidget.this.e();
        }

        @Override // com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyPlayerController.a
        public void b() {
            CeremonyPrizeNoticeWidget.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        this.g = false;
        if (this.i.isEmpty()) {
            CeremonyPlayerController ceremonyPlayerController = this.d;
            if (ceremonyPlayerController != null) {
                ceremonyPlayerController.c();
                return;
            }
            return;
        }
        a((VerticalPrizeNoticeModel) ZeusTransformUtils.preCheckCast(this.i.remove(0), VerticalPrizeNoticeModel.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(dd.a aVar, float f2, float f3, float f4, float f5) {
        if (aVar.a == null) {
            return;
        }
        ImageView c2 = c();
        l.b(c2, "prizeNoticeImageView");
        ViewGroup.LayoutParams layoutParams = c2.getLayoutParams();
        layoutParams.width = (int) (aVar.c() * f2);
        layoutParams.height = (int) (aVar.d() * f3);
        ImageView c3 = c();
        l.b(c3, "prizeNoticeImageView");
        c3.setLayoutParams(layoutParams);
        ImageView c4 = c();
        l.b(c4, "prizeNoticeImageView");
        c4.setX((aVar.a() * f2) + f4);
        ImageView c5 = c();
        l.b(c5, "prizeNoticeImageView");
        c5.setY((aVar.b() * f3) + f5);
        if (aVar.h) {
            com.bytedance.android.livesdk.chatroom.utils.l.b(c(), aVar.a);
        } else {
            com.bytedance.android.livesdk.chatroom.utils.l.a(c(), aVar.a);
        }
        long j2 = aVar.b;
        long j3 = aVar.c;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = Observable.timer(j2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(j3), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(j.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2) {
        j();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c(), "alpha", 0.0f, 1.0f);
        this.f = ofFloat;
        if (ofFloat != null) {
            ofFloat.setDuration(50L);
        }
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new f(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        ObjectAnimator objectAnimator2 = this.f;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = Observable.timer(j2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(h.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/ceremony/view/CeremonyPrizeNoticeWidget$startShowImageAnimation$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            ImageView c = CeremonyPrizeNoticeWidget.this.c();
            l.b(c, "prizeNoticeImageView");
            c.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        j();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c(), "alpha", 1.0f, 0.0f);
        this.f = ofFloat;
        if (ofFloat != null) {
            ofFloat.setDuration(50L);
        }
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new e(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        ObjectAnimator objectAnimator2 = this.f;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
    }

    /* compiled from: CeremonyPrizeNoticeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/ceremony/view/CeremonyPrizeNoticeWidget$startHideImageAnimation$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }

        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ImageView c = CeremonyPrizeNoticeWidget.this.c();
            l.b(c, "prizeNoticeImageView");
            c.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            ImageView c = CeremonyPrizeNoticeWidget.this.c();
            l.b(c, "prizeNoticeImageView");
            c.setVisibility(8);
        }
    }

    private final void j() {
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
        }
        this.f = (ObjectAnimator) ZeusTransformUtils.preCheckCast((Object) null, ObjectAnimator.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        com.bytedance.ies.sdk.widgets.e<VerticalPrizeNoticeModel> a2;
        CeremonyViewModel d2 = d();
        this.a = d2;
        if (d2 != null) {
            d2.d();
        }
        CeremonyViewModel ceremonyViewModel = this.a;
        if (ceremonyViewModel == null || (a2 = ceremonyViewModel.a()) == null) {
            return;
        }
        a2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new a(), Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        CeremonyPlayerController ceremonyPlayerController = this.d;
        if (ceremonyPlayerController != null) {
            ceremonyPlayerController.c();
        }
        this.d = (CeremonyPlayerController) ZeusTransformUtils.preCheckCast((Object) null, CeremonyPlayerController.class, "com.byted.broadcast.lite");
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        j();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_ceremony_prize_notice_widget, "layout", "ttlive_ceremony_prize_notice_widget");
    }
}
