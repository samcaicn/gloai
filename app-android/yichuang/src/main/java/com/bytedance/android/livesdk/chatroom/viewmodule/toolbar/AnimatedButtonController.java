package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.view.IWebpAnimationView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* compiled from: AnimatedButtonController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u00103\u001a\u00020\u001bH\u0016J\u0010\u00104\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u0004H\u0016J\t\u00106\u001a\u00020\u0017H\u0096\u0001J\b\u00107\u001a\u00020\u001bH\u0016J\b\u00108\u001a\u00020\u001bH\u0016J\b\u00109\u001a\u00020\u001bH\u0016J\b\u0010:\u001a\u00020\u001bH\u0002J\b\u0010;\u001a\u00020\u001bH\u0016J\b\u0010<\u001a\u00020\u001bH\u0016J\b\u0010=\u001a\u00020\u001bH\u0002J\f\u0010>\u001a\u00020\u0002*\u00020\u0002H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000RH\u0010\u0015\u001a0\u0012\u0004\u0012\u00020\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0016j\u0004\u0018\u0001`\u001c¢\u0006\u0002\b\u001dX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\u0014X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006?"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AnimatedButtonController;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IAnimatedButtonController;", "Lio/reactivex/disposables/Disposable;", "delaySeconds", "", "periodSeconds", "disposable", "Lio/reactivex/disposables/CompositeDisposable;", "(JJLio/reactivex/disposables/CompositeDisposable;)V", "animatedImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "getAnimatedImage", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setAnimatedImage", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "currentRoomId", "lastAnimationStartTime", "mutedRooms", "", "", "", "onAnimationPrepareListener", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "wouldPlay", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/OnAnimationPrepareListener;", "Lkotlin/ExtensionFunctionType;", "getOnAnimationPrepareListener", "()Lkotlin/jvm/functions/Function2;", "setOnAnimationPrepareListener", "(Lkotlin/jvm/functions/Function2;)V", "staticImage", "Landroid/graphics/drawable/Drawable;", "getStaticImage", "()Landroid/graphics/drawable/Drawable;", "setStaticImage", "(Landroid/graphics/drawable/Drawable;)V", "tag", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "view", "Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;", "getView", "()Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;", "setView", "(Lcom/bytedance/android/livesdkapi/view/IWebpAnimationView;)V", "dispose", "init", "roomId", "isDisposed", "muteCurrentRoomAnim", "pause", "resume", "setupTimer", "start", "stop", "tryPlayAnimation", "disposeOnClear", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnimatedButtonController implements IAnimatedButtonController, Disposable {
    private String a;
    private long b;
    private long c;
    private IWebpAnimationView d;
    private Drawable e;
    private ImageModel f;
    private Function2<? super IAnimatedButtonController, ? super Boolean, kotlin.ab> g;
    private final Map<Long, Set<String>> h;
    private long i;
    private final long j;
    private final CompositeDisposable k;

    public AnimatedButtonController() {
        this(0L, 0L, null, 7, null);
    }

    public AnimatedButtonController(long j, long j2) {
        this(j, j2, null, 4, null);
    }

    public boolean isDisposed() {
        return this.k.isDisposed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedButtonController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<Long> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            AnimatedButtonController.this.i();
        }
    }

    public AnimatedButtonController(long j, long j2, CompositeDisposable compositeDisposable) {
        kotlin.jvm.internal.l.d(compositeDisposable, "disposable");
        this.i = j;
        this.j = j2;
        this.k = compositeDisposable;
        this.a = "";
        this.h = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ AnimatedButtonController(long r7, long r9, io.reactivex.disposables.CompositeDisposable r11, int r12, kotlin.jvm.internal.g r13) {
        /*
            r6 = this;
            r13 = r12 & 1
            if (r13 == 0) goto L6
            r7 = 5
        L6:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto L29
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Long> r7 = com.bytedance.android.livesdk.config.LiveSettingKeys.LIVE_EC_SHOP_CART_LOOP_TIME
            java.lang.String r8 = "LIVE_EC_SHOP_CART_LOOP_TIME"
            kotlin.jvm.internal.l.b(r7, r8)
            java.lang.Object r7 = r7.getValue()
            java.lang.String r8 = "LIVE_EC_SHOP_CART_LOOP_TIME.value"
            kotlin.jvm.internal.l.b(r7, r8)
            java.lang.Class<java.lang.Number> r8 = java.lang.Number.class
            java.lang.String r9 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r9)
            java.lang.Number r7 = (java.lang.Number) r7
            long r9 = r7.longValue()
        L29:
            r3 = r9
            r7 = r12 & 4
            if (r7 == 0) goto L33
            io.reactivex.disposables.CompositeDisposable r11 = new io.reactivex.disposables.CompositeDisposable
            r11.<init>()
        L33:
            r5 = r11
            r0 = r6
            r0.<init>(r1, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnimatedButtonController.<init>(long, long, io.reactivex.disposables.CompositeDisposable, int, kotlin.jvm.internal.g):void");
    }

    /* renamed from: a, reason: from getter */
    public String getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.a = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void a(IWebpAnimationView iWebpAnimationView) {
        this.d = (IWebpAnimationView) ZeusTransformUtils.wrapperContextForParams(iWebpAnimationView, IWebpAnimationView.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public IWebpAnimationView getD() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void a(Drawable drawable) {
        this.e = drawable;
    }

    /* renamed from: c, reason: from getter */
    public Drawable getE() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void a(ImageModel imageModel) {
        this.f = imageModel;
    }

    /* renamed from: d, reason: from getter */
    public ImageModel getF() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void a(Function2<? super IAnimatedButtonController, ? super Boolean, kotlin.ab> function2) {
        this.g = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
    }

    public Function2<IAnimatedButtonController, Boolean, kotlin.ab> e() {
        return this.g;
    }

    public void dispose() {
        this.b = 0L;
        a((IWebpAnimationView) ZeusTransformUtils.preCheckCast((Object) null, IWebpAnimationView.class, "com.byted.broadcast.lite"));
        a((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
        a((ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite"));
        a((Function2<? super IAnimatedButtonController, ? super Boolean, kotlin.ab>) ZeusTransformUtils.preCheckCast((Object) null, Function2.class, "com.byted.broadcast.lite"));
        this.k.dispose();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void a(long j) {
        if (isDisposed() || this.b != 0 || j == 0) {
            return;
        }
        this.b = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void f() {
        IWebpAnimationView d = getD();
        Drawable e = getE();
        if (d != null && e != null) {
            d.setStaticImage(e);
        }
        if (this.k.size() == 0) {
            h();
            this.c = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController
    public void g() {
        if (!this.h.containsKey(Long.valueOf(this.b))) {
            this.h.put(Long.valueOf(this.b), (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, "com.byted.broadcast.lite"));
        }
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.h.get(Long.valueOf(this.b)), Set.class, "com.byted.broadcast.lite");
        if (set != null) {
            set.add(getA());
        }
    }

    public Disposable a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(disposable2, "$this$disposeOnClear");
        this.k.add(disposable2);
        return disposable2;
    }

    private final void h() {
        Disposable subscribe = com.bytedance.android.live.core.rxutils.ObservableCompat.a.a(this.i, this.j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "ObservableCompat.interva…be { tryPlayAnimation() }");
        a(subscribe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.h.get(Long.valueOf(this.b)), Set.class, "com.byted.broadcast.lite");
        boolean z = true;
        if (set != null && set.contains(getA())) {
            z = false;
        }
        Function2<IAnimatedButtonController, Boolean, kotlin.ab> e = e();
        if (e != null) {
        }
        if (z) {
            IWebpAnimationView d = getD();
            ImageModel f = getF();
            if (d == null || f == null) {
                return;
            }
            d.playAnimationOnce(f);
        }
    }
}
