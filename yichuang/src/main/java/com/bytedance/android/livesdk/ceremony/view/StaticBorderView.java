package com.bytedance.android.livesdk.ceremony.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.ceremony.model.StaticBorderModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.EdgeTransparentView;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StaticBorderView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u0012H\u0014R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/view/StaticBorderView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isShow", "", "()Z", "setShow", "(Z)V", "loadingDisposable", "Lio/reactivex/disposables/Disposable;", "timerDisposable", "bindData", "", "data", "Lcom/bytedance/android/livesdk/ceremony/model/StaticBorderModel;", "createLoadImageTask", "Lio/reactivex/Observable;", "view", "Lcom/bytedance/android/live/core/widget/HSImageView;", "container", "Landroid/view/View;", "image", "Lcom/bytedance/android/live/base/model/ImageModel;", "ratio", "", "loadOthers", "onDetachedFromWindow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StaticBorderView extends FrameLayout {
    private Disposable a;
    private Disposable b;
    private boolean c;
    private HashMap d;

    public StaticBorderView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View a(int i) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StaticBorderView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Integer> {
        public static final c a = new c();

        c() {
        }

        public final void a(Integer num) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StaticBorderView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            StaticBorderView.this.setAlpha(0.0f);
        }
    }

    public /* synthetic */ StaticBorderView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public static final /* synthetic */ void a(StaticBorderView staticBorderView, Disposable disposable) {
        staticBorderView.a = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StaticBorderView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.view.StaticBorderView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: a, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    public final void setShow(boolean z) {
        this.c = z;
    }

    public final void a(StaticBorderModel staticBorderModel) {
        l.d(staticBorderModel, "data");
        x.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ceremony_top_border, "id", "ceremony_top_border")), HSImageView.class, "com.byted.broadcast.lite"), staticBorderModel.getStaticBorderInfo().top, (z.a) ZeusTransformUtils.preCheckCast(new a(staticBorderModel), z.a.class, "com.byted.broadcast.lite"), false);
    }

    /* compiled from: StaticBorderView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/ceremony/view/StaticBorderView$bindData$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements z.a {
        final /* synthetic */ StaticBorderModel b;

        public void a(ImageModel imageModel) {
        }

        public void a(ImageModel imageModel, Exception exc) {
        }

        a(StaticBorderModel staticBorderModel) {
            this.b = staticBorderModel;
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            float b = an.b() / i;
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(StaticBorderView.this.a(ZeusTransformUtils.mapRes(R.id.ceremony_top_border, "id", "ceremony_top_border")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView, "ceremony_top_border");
            ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
            layoutParams.width = an.b();
            layoutParams.height = (int) (i2 * b);
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(StaticBorderView.this.a(ZeusTransformUtils.mapRes(R.id.ceremony_top_border, "id", "ceremony_top_border")), HSImageView.class, "com.byted.broadcast.lite");
            l.b(hSImageView2, "ceremony_top_border");
            hSImageView2.setLayoutParams(layoutParams);
            StaticBorderView.this.a(this.b, b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(StaticBorderModel staticBorderModel, float f) {
        RoomBorderInfo.StaticBorderInfo staticBorderInfo = staticBorderModel.getStaticBorderInfo();
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ceremony_left_border, "id", "ceremony_left_border")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "ceremony_left_border");
        EdgeTransparentView edgeTransparentView = (EdgeTransparentView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.left_border_container, "id", "left_border_container")), EdgeTransparentView.class, "com.byted.broadcast.lite");
        l.b(edgeTransparentView, "left_border_container");
        Observable<Integer> a2 = a(hSImageView, (View) ZeusTransformUtils.preCheckCast(edgeTransparentView, View.class, "com.byted.broadcast.lite"), staticBorderInfo.left, f);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ceremony_right_border, "id", "ceremony_right_border")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView2, "ceremony_right_border");
        EdgeTransparentView edgeTransparentView2 = (EdgeTransparentView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.right_border_container, "id", "right_border_container")), EdgeTransparentView.class, "com.byted.broadcast.lite");
        l.b(edgeTransparentView2, "right_border_container");
        Observable<Integer> a3 = a(hSImageView2, (View) ZeusTransformUtils.preCheckCast(edgeTransparentView2, View.class, "com.byted.broadcast.lite"), staticBorderInfo.right, f);
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.ceremony_bottom_border, "id", "ceremony_bottom_border")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView3, "ceremony_bottom_border");
        EdgeTransparentView edgeTransparentView3 = (EdgeTransparentView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.bottom_border_container, "id", "bottom_border_container")), EdgeTransparentView.class, "com.byted.broadcast.lite");
        l.b(edgeTransparentView3, "bottom_border_container");
        Observable<Integer> a4 = a(hSImageView3, (View) ZeusTransformUtils.preCheckCast(edgeTransparentView3, View.class, "com.byted.broadcast.lite"), staticBorderInfo.bottom, f);
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = Observable.merge((ObservableSource) ZeusTransformUtils.preCheckCast(a2, ObservableSource.class, "com.byted.broadcast.lite"), (ObservableSource) ZeusTransformUtils.preCheckCast(a3, ObservableSource.class, "com.byted.broadcast.lite"), (ObservableSource) ZeusTransformUtils.preCheckCast(a4, ObservableSource.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.preCheckCast(new e(staticBorderModel), Action.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StaticBorderView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Action {
        final /* synthetic */ StaticBorderModel b;

        e(StaticBorderModel staticBorderModel) {
            this.b = staticBorderModel;
        }

        public final void run() {
            StaticBorderView.this.setAlpha(1.0f);
            StaticBorderView.this.setShow(true);
            Disposable disposable = StaticBorderView.this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            StaticBorderView.a(StaticBorderView.this, Observable.timer(this.b.getDuration(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.ceremony.view.StaticBorderView.e.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    StaticBorderView.this.setShow(false);
                    StaticBorderView.this.setAlpha(0.0f);
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StaticBorderView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/ObservableEmitter;", "", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements ObservableOnSubscribe<T> {
        final /* synthetic */ HSImageView a;
        final /* synthetic */ ImageModel b;
        final /* synthetic */ float c;

        b(HSImageView hSImageView, ImageModel imageModel, float f) {
            this.a = hSImageView;
            this.b = imageModel;
            this.c = f;
        }

        public final void subscribe(ObservableEmitter<Integer> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "it");
            x.a(this.a, this.b, (z.a) ZeusTransformUtils.preCheckCast(new z.a(this, observableEmitter2) { // from class: com.bytedance.android.livesdk.ceremony.view.StaticBorderView.b.1
                final /* synthetic */ b a;
                final /* synthetic */ ObservableEmitter b;

                public void a(ImageModel imageModel) {
                }

                {
                    ObservableEmitter observableEmitter3 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                    this.a = this;
                    this.b = observableEmitter3;
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = this.a.a.getLayoutParams();
                    layoutParams.width = (int) (i * this.a.c);
                    layoutParams.height = (int) (i2 * this.a.c);
                    this.a.a.setLayoutParams(layoutParams);
                    this.b.onComplete();
                }

                public void a(ImageModel imageModel, Exception exc) {
                    this.b.onError(new Throwable());
                }
            }, z.a.class, "com.byted.broadcast.lite"), false);
        }
    }

    private final Observable<Integer> a(HSImageView hSImageView, View view, ImageModel imageModel, float f) {
        Observable<Integer> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new b(hSImageView, imageModel, f), ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        l.b(create, "Observable.create {\n    …      }, false)\n        }");
        return create;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.a;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }
}
