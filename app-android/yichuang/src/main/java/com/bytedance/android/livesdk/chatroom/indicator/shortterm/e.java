package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.eh;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermIconFramework;
import com.bytedance.c.a.r;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.t;

/* compiled from: STIDebugHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a \u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a@\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002\u001a \u0010\u001d\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a(\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a(\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!H\u0002\u001a\u0010\u0010\"\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0014\u0010#\u001a\u00020$*\u00020%2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a*\u0010&\u001a\u00020\u000b*\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0*H\u0002\u001a/\u0010+\u001a\u00020,*\u00020\u00112\u0006\u0010-\u001a\u00020(2\u0019\b\u0002\u0010.\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\t0*¢\u0006\u0002\b/H\u0002\u001a\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u000101*\u00020\u00032\b\b\u0002\u00102\u001a\u00020\u0001H\u0002\u001aH\u00103\u001a\u00020\u000b\"\n\b\u0000\u00104\u0018\u0001*\u000205*\u00020\u000b2\b\b\u0002\u00106\u001a\u00020\u00012\b\b\u0002\u00107\u001a\u00020\u00012\u0019\b\u0002\u0010.\u001a\u0013\u0012\u0004\u0012\u0002H4\u0012\u0004\u0012\u00020\t0*¢\u0006\u0002\b/H\u0082\b\u001a/\u00108\u001a\u000209*\u00020\u00112\u0006\u0010:\u001a\u00020\u00012\u0019\b\u0002\u0010.\u001a\u0013\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\t0*¢\u0006\u0002\b/H\u0002\u001a\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020!01*\u00020\u00032\b\b\u0002\u00102\u001a\u00020!H\u0002\u001a\u001e\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0=*\b\u0012\u0004\u0012\u00020A0@H\u0002\u001a\u0012\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001a01*\u00020\u0003H\u0002\u001a1\u0010'\u001a\u00020\u0003*\u00020\u00112\b\b\u0002\u0010'\u001a\u00020(2\u0019\b\u0002\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0*¢\u0006\u0002\b/H\u0002\"(\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006C"}, d2 = {"value", "", "textColor", "Landroid/widget/TextView;", "getTextColor", "(Landroid/widget/TextView;)I", "setTextColor", "(Landroid/widget/TextView;I)V", "addBorder", "", v.a, "Landroid/view/View;", "color", "createDebugView", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "container", "Landroid/view/ViewGroup;", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "onClickAddCommon", "context", "Landroid/content/Context;", "typeId", "priority", "lynxUrl", "", "h5Url", "imageUrl", "onClickConfig", "onClickDeleteCommon", "onClickMock", "time", "", "toggleVisibility", "bind", "", "Lio/reactivex/disposables/Disposable;", "button", "text", "", "onClick", "Lkotlin/Function1;", "edit", "Landroid/widget/EditText;", "hint", "block", "Lkotlin/ExtensionFunctionType;", "intGetter", "Lkotlin/Function0;", "default", "layout", "LP", "Landroid/view/ViewGroup$LayoutParams;", "width", "height", "linear", "Landroid/widget/LinearLayout;", "orientation", "longGetter", "stateChanged", "Lio/reactivex/Observable;", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "stringGetter", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        public static final p a = new p();

        p() {
            super(1);
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "$receiver");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    public static final /* synthetic */ View a(ViewGroup viewGroup, CharSequence charSequence, Function1 function1) {
        return e(viewGroup, (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ Observable a(r rVar) {
        return b((r<IShortTermIndicatorManager>) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ void a(Context context, RoomContext roomContext, int i2, int i3) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), roomContext, i2, i3);
    }

    public static final /* synthetic */ void a(Context context, RoomContext roomContext, int i2, int i3, String str, String str2, String str3) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), roomContext, i2, i3, str, str2, str3);
    }

    public static final /* synthetic */ void a(Context context, RoomContext roomContext, int i2, long j2) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), roomContext, i2, j2);
    }

    public static final /* synthetic */ boolean a(Disposable disposable, CompositeDisposable compositeDisposable) {
        return b((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"), compositeDisposable);
    }

    public static final /* synthetic */ EditText b(ViewGroup viewGroup, CharSequence charSequence, Function1 function1) {
        return d(viewGroup, (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(View view, int i2) {
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setStroke((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.0f), i2);
            com.bytedance.android.live.uikit.c.a.a(view, (Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(View view) {
        if (view != null) {
            if (view.getVisibility() == 0) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    private static final Observable<List<ShortTermIcon>> b(r<IShortTermIndicatorManager> rVar) {
        Observable<List<ShortTermIcon>> onIconChanged;
        r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite");
        if (rVar2.d()) {
            IShortTermIndicatorManager iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(rVar2.c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
            if (iShortTermIndicatorManager != null && (onIconChanged = iShortTermIndicatorManager.getOnIconChanged()) != null) {
                return onIconChanged;
            }
            Observable<List<ShortTermIcon>> empty = Observable.empty();
            kotlin.jvm.internal.l.b(empty, "Observable.empty()");
            return empty;
        }
        Observable<List<ShortTermIcon>> flatMapObservable = rVar2.e().flatMapObservable((Function) ZeusTransformUtils.preCheckCast(n.a, Function.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(flatMapObservable, "onValueSet.flatMapObserv…ervable.empty()\n        }");
        return flatMapObservable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "opt", "Lcom/bytedance/live/datacontext/util/Optional;", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n<T, R> implements Function<T, ObservableSource<? extends R>> {
        public static final n a = new n();

        n() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.c.a.a.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.c.a.a.b.class, "com.byted.broadcast.lite"));
        }

        public final Observable<List<ShortTermIcon>> a(com.bytedance.c.a.a.b<? extends IShortTermIndicatorManager> bVar) {
            Observable<List<ShortTermIcon>> onIconChanged;
            kotlin.jvm.internal.l.d(bVar, "opt");
            IShortTermIndicatorManager iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(com.bytedance.c.a.a.c.a(bVar), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
            if (iShortTermIndicatorManager != null && (onIconChanged = iShortTermIndicatorManager.getOnIconChanged()) != null) {
                return onIconChanged;
            }
            Observable<List<ShortTermIcon>> empty = Observable.empty();
            kotlin.jvm.internal.l.b(empty, "Observable.empty()");
            return empty;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View b(RoomContext roomContext, ViewGroup viewGroup, CompositeDisposable compositeDisposable) {
        LinearLayout linearLayout = new LinearLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Function1 function1 = (Function1) ZeusTransformUtils.preCheckCast(h.a, Function1.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.preCheckCast(k.a, Function1.class, "com.byted.broadcast.lite");
        Function1 function13 = (Function1) ZeusTransformUtils.preCheckCast(j.a, Function1.class, "com.byted.broadcast.lite");
        Function1 function14 = (Function1) ZeusTransformUtils.preCheckCast(new i(roomContext), Function1.class, "com.byted.broadcast.lite");
        c((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("短效触达区域调试", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(g.a, Function1.class, "com.byted.broadcast.lite"));
        a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), null, (Function1) ZeusTransformUtils.preCheckCast(new a(roomContext, function13, compositeDisposable, function12, function14, viewGroup, function1), Function1.class, "com.byted.broadcast.lite"), 1, null);
        a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), null, (Function1) ZeusTransformUtils.preCheckCast(new b(roomContext, function13, compositeDisposable, function12, function14, viewGroup, function1), Function1.class, "com.byted.broadcast.lite"), 1, null);
        a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), 0, (Function1<? super LinearLayout, ab>) ZeusTransformUtils.preCheckCast(new c(roomContext, function13, compositeDisposable, function12, function14, viewGroup, function1), Function1.class, "com.byted.broadcast.lite"));
        a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), 0, (Function1<? super LinearLayout, ab>) ZeusTransformUtils.preCheckCast(new d(roomContext, function13, compositeDisposable, function12, function14, viewGroup, function1), Function1.class, "com.byted.broadcast.lite"));
        a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), 0, (Function1<? super LinearLayout, ab>) ZeusTransformUtils.preCheckCast(new C0061e(roomContext, function13, compositeDisposable, function12, function14, viewGroup, function1), Function1.class, "com.byted.broadcast.lite"));
        a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), 0, (Function1<? super LinearLayout, ab>) ZeusTransformUtils.preCheckCast(new f(roomContext, function13, compositeDisposable, function12, function14, viewGroup, function1), Function1.class, "com.byted.broadcast.lite"));
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(1862270976);
        int b2 = ay.b(5);
        linearLayout.setPadding(b2, b2, b2, b2);
        return (View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        public static final h a = new h();

        h() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            textView.setTextColor(-256);
            textView.setHintTextColor(-1);
            textView.setMaxWidth(an.a(70.0f));
            textView.setSingleLine();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        public static final k a = new k();

        k() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "it");
            textView.setTextColor(-256);
            textView.setHintTextColor(-1);
            textView.setSingleLine();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "list", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends kotlin.jvm.internal.m implements Function1<List<? extends ShortTermIcon>, String> {
        public static final j a = new j();

        j() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final String a(List<ShortTermIcon> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list2, "list");
            return "图标数量：" + list2.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "list", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends kotlin.jvm.internal.m implements Function1<List<? extends ShortTermIcon>, String> {
        final /* synthetic */ RoomContext a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(RoomContext roomContext) {
            super(1);
            this.a = roomContext;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final String a(List<ShortTermIcon> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(list2, "list");
            Object c = this.a.k().c();
            if (!ZeusTransformUtils.instanceOf(c, ShortTermIndicatorManager.class)) {
                c = null;
            }
            return "详情：" + s.a((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(",", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) ZeusTransformUtils.preCheckCast(new a((ShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(c, ShortTermIndicatorManager.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite"), 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "ic", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends kotlin.jvm.internal.m implements Function1<ShortTermIcon, String> {
            final /* synthetic */ ShortTermIndicatorManager a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ShortTermIndicatorManager shortTermIndicatorManager) {
                super(1);
                this.a = shortTermIndicatorManager;
            }

            public /* synthetic */ Object invoke(Object obj) {
                return a((ShortTermIcon) ZeusTransformUtils.preCheckCast(obj, ShortTermIcon.class, "com.byted.broadcast.lite"));
            }

            public final String a(ShortTermIcon shortTermIcon) {
                kotlin.jvm.internal.l.d(shortTermIcon, "ic");
                ShortTermIndicatorManager shortTermIndicatorManager = this.a;
                return '[' + shortTermIcon.getTypeId() + ":P" + (shortTermIndicatorManager != null ? Integer.valueOf(shortTermIndicatorManager.a(shortTermIcon.getTypeId())) : "?") + ']';
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        public static final g a = new g();

        g() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "$receiver");
            e.c(textView, -1);
            View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(LinearLayout.LayoutParams.class.getConstructor(Integer.TYPE, Integer.TYPE).newInstance(-2, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(layoutParams, "lp");
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).gravity = 1;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CompositeDisposable c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(RoomContext roomContext, Function1 function1, CompositeDisposable compositeDisposable, Function1 function12, Function1 function13, ViewGroup viewGroup, Function1 function14) {
            super(1);
            Function1 function15 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function1 function16 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            Function1 function17 = (Function1) ZeusTransformUtils.wrapperContextForParams(function13, Function1.class, "com.byted.broadcast.lite");
            Function1 function18 = (Function1) ZeusTransformUtils.wrapperContextForParams(function14, Function1.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = function15;
            this.c = compositeDisposable;
            this.d = function16;
            this.e = function17;
            this.f = viewGroup;
            this.g = function18;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "$receiver");
            e.a(com.bytedance.android.live.core.rxutils.k.a(e.a(this.a.k()), com.bytedance.android.live.core.rxutils.k.a(textView), this.b), this.c);
            this.d.invoke(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Landroid/widget/TextView;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function1<TextView, ab> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CompositeDisposable c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RoomContext roomContext, Function1 function1, CompositeDisposable compositeDisposable, Function1 function12, Function1 function13, ViewGroup viewGroup, Function1 function14) {
            super(1);
            Function1 function15 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function1 function16 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            Function1 function17 = (Function1) ZeusTransformUtils.wrapperContextForParams(function13, Function1.class, "com.byted.broadcast.lite");
            Function1 function18 = (Function1) ZeusTransformUtils.wrapperContextForParams(function14, Function1.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = function15;
            this.c = compositeDisposable;
            this.d = function16;
            this.e = function17;
            this.f = viewGroup;
            this.g = function18;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TextView) ZeusTransformUtils.preCheckCast(obj, TextView.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TextView textView) {
            kotlin.jvm.internal.l.d(textView, "$receiver");
            e.a(com.bytedance.android.live.core.rxutils.k.a(e.a(this.a.k()), com.bytedance.android.live.core.rxutils.k.a(textView), this.e), this.c);
            this.d.invoke(textView);
            View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(LinearLayout.LayoutParams.class.getConstructor(Integer.TYPE, Integer.TYPE).newInstance(-1, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(layoutParams, "lp");
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Landroid/widget/LinearLayout;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$4"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function1<LinearLayout, ab> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CompositeDisposable c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RoomContext roomContext, Function1 function1, CompositeDisposable compositeDisposable, Function1 function12, Function1 function13, ViewGroup viewGroup, Function1 function14) {
            super(1);
            Function1 function15 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function1 function16 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            Function1 function17 = (Function1) ZeusTransformUtils.wrapperContextForParams(function13, Function1.class, "com.byted.broadcast.lite");
            Function1 function18 = (Function1) ZeusTransformUtils.wrapperContextForParams(function14, Function1.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = function15;
            this.c = compositeDisposable;
            this.d = function16;
            this.e = function17;
            this.f = viewGroup;
            this.g = function18;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LinearLayout) ZeusTransformUtils.preCheckCast(obj, LinearLayout.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$4$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<View, ab> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "it");
                View findViewById = c.this.f.findViewById(ZeusTransformUtils.mapRes(R.id.task_indicator_container, "id", "task_indicator_container"));
                kotlin.jvm.internal.l.b(findViewById, "container.findViewById(R…task_indicator_container)");
                e.b(findViewById);
            }
        }

        public final void a(LinearLayout linearLayout) {
            kotlin.jvm.internal.l.d(linearLayout, "$receiver");
            e.a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("切换任务指示器", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
            e.a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("切换活动指示器", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$4$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$c$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function1<View, ab> {
            AnonymousClass2() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "it");
                View findViewById = c.this.f.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_container, "id", "activity_indicator_container"));
                kotlin.jvm.internal.l.b(findViewById, "container.findViewById(R…vity_indicator_container)");
                e.b(findViewById);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Landroid/widget/LinearLayout;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$5"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function1<LinearLayout, ab> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CompositeDisposable c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(RoomContext roomContext, Function1 function1, CompositeDisposable compositeDisposable, Function1 function12, Function1 function13, ViewGroup viewGroup, Function1 function14) {
            super(1);
            Function1 function15 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function1 function16 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            Function1 function17 = (Function1) ZeusTransformUtils.wrapperContextForParams(function13, Function1.class, "com.byted.broadcast.lite");
            Function1 function18 = (Function1) ZeusTransformUtils.wrapperContextForParams(function14, Function1.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = function15;
            this.c = compositeDisposable;
            this.d = function16;
            this.e = function17;
            this.f = viewGroup;
            this.g = function18;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LinearLayout) ZeusTransformUtils.preCheckCast(obj, LinearLayout.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LinearLayout linearLayout) {
            kotlin.jvm.internal.l.d(linearLayout, "$receiver");
            e.a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("模拟", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(this, linearLayout, e.a((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("优先级", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"), 0, 1, (Object) null), e.a((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("时长", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"), 0L, 1, (Object) null)), Function1.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$5$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$d$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<View, ab> {
            final /* synthetic */ d a;
            final /* synthetic */ LinearLayout b;
            final /* synthetic */ Function0 c;
            final /* synthetic */ Function0 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(d dVar, LinearLayout linearLayout, Function0 function0, Function0 function02) {
                super(1);
                Function0 function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
                Function0 function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
                this.a = dVar;
                this.b = linearLayout;
                this.c = function03;
                this.d = function04;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "it");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                e.a(context, this.a.a, ((Number) ZeusTransformUtils.preCheckCast(this.c.invoke(), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(this.d.invoke(), Number.class, "com.byted.broadcast.lite")).longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Landroid/widget/LinearLayout;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$6"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0061e extends kotlin.jvm.internal.m implements Function1<LinearLayout, ab> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CompositeDisposable c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0061e(RoomContext roomContext, Function1 function1, CompositeDisposable compositeDisposable, Function1 function12, Function1 function13, ViewGroup viewGroup, Function1 function14) {
            super(1);
            Function1 function15 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function1 function16 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            Function1 function17 = (Function1) ZeusTransformUtils.wrapperContextForParams(function13, Function1.class, "com.byted.broadcast.lite");
            Function1 function18 = (Function1) ZeusTransformUtils.wrapperContextForParams(function14, Function1.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = function15;
            this.c = compositeDisposable;
            this.d = function16;
            this.e = function17;
            this.f = viewGroup;
            this.g = function18;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LinearLayout) ZeusTransformUtils.preCheckCast(obj, LinearLayout.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LinearLayout linearLayout) {
            kotlin.jvm.internal.l.d(linearLayout, "$receiver");
            e.a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("配置", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(this, e.a((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("图标类型", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"), 0, 1, (Object) null), e.a((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("优先级", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"), 0, 1, (Object) null)), Function1.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$6$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$e$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<View, ab> {
            final /* synthetic */ C0061e a;
            final /* synthetic */ Function0 b;
            final /* synthetic */ Function0 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(C0061e c0061e, Function0 function0, Function0 function02) {
                super(1);
                Function0 function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
                Function0 function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
                this.a = c0061e;
                this.b = function03;
                this.c = function04;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "it");
                e.b(this.a.a, ((Number) ZeusTransformUtils.preCheckCast(this.b.invoke(), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(this.c.invoke(), Number.class, "com.byted.broadcast.lite")).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Landroid/widget/LinearLayout;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$7"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function1<LinearLayout, ab> {
        final /* synthetic */ RoomContext a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ CompositeDisposable c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ Function1 e;
        final /* synthetic */ ViewGroup f;
        final /* synthetic */ Function1 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(RoomContext roomContext, Function1 function1, CompositeDisposable compositeDisposable, Function1 function12, Function1 function13, ViewGroup viewGroup, Function1 function14) {
            super(1);
            Function1 function15 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function1 function16 = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            Function1 function17 = (Function1) ZeusTransformUtils.wrapperContextForParams(function13, Function1.class, "com.byted.broadcast.lite");
            Function1 function18 = (Function1) ZeusTransformUtils.wrapperContextForParams(function14, Function1.class, "com.byted.broadcast.lite");
            this.a = roomContext;
            this.b = function15;
            this.c = compositeDisposable;
            this.d = function16;
            this.e = function17;
            this.f = viewGroup;
            this.g = function18;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LinearLayout) ZeusTransformUtils.preCheckCast(obj, LinearLayout.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LinearLayout linearLayout) {
            kotlin.jvm.internal.l.d(linearLayout, "$receiver");
            Function0 a = e.a((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("类型", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"), 0, 1, (Object) null);
            Function0 a2 = e.a((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("优先级", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"), 0, 1, (Object) null);
            e.a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("新增ICON", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(this, linearLayout, a, a2, e.b((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("Lynx", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite")), e.b((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("h5", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite")), e.b((TextView) ZeusTransformUtils.preCheckCast(e.b((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("image", CharSequence.class, "com.byted.broadcast.lite"), this.g), TextView.class, "com.byted.broadcast.lite"))), Function1.class, "com.byted.broadcast.lite"));
            e.a((ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout, ViewGroup.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("删除", CharSequence.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(this, linearLayout, a, a2), Function1.class, "com.byted.broadcast.lite"));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$7$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$f$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<View, ab> {
            final /* synthetic */ f a;
            final /* synthetic */ LinearLayout b;
            final /* synthetic */ Function0 c;
            final /* synthetic */ Function0 d;
            final /* synthetic */ Function0 e;
            final /* synthetic */ Function0 f;
            final /* synthetic */ Function0 g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(f fVar, LinearLayout linearLayout, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
                super(1);
                Function0 function06 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
                Function0 function07 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
                Function0 function08 = (Function0) ZeusTransformUtils.wrapperContextForParams(function03, Function0.class, "com.byted.broadcast.lite");
                Function0 function09 = (Function0) ZeusTransformUtils.wrapperContextForParams(function04, Function0.class, "com.byted.broadcast.lite");
                Function0 function010 = (Function0) ZeusTransformUtils.wrapperContextForParams(function05, Function0.class, "com.byted.broadcast.lite");
                this.a = fVar;
                this.b = linearLayout;
                this.c = function06;
                this.d = function07;
                this.e = function08;
                this.f = function09;
                this.g = function010;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "it");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                e.a(context, this.a.a, ((Number) ZeusTransformUtils.preCheckCast(this.c.invoke(), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(this.d.invoke(), Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(this.e.invoke(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(this.f.invoke(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(this.g.invoke(), String.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: STIDebugHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke", "com/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelperKt$createDebugView$1$7$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.e$f$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements Function1<View, ab> {
            final /* synthetic */ f a;
            final /* synthetic */ LinearLayout b;
            final /* synthetic */ Function0 c;
            final /* synthetic */ Function0 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(f fVar, LinearLayout linearLayout, Function0 function0, Function0 function02) {
                super(1);
                Function0 function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
                Function0 function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
                this.a = fVar;
                this.b = linearLayout;
                this.c = function03;
                this.d = function04;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "it");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                e.a(context, this.a.a, ((Number) ZeusTransformUtils.preCheckCast(this.c.invoke(), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(this.d.invoke(), Number.class, "com.byted.broadcast.lite")).intValue());
            }
        }
    }

    private static final boolean b(Disposable disposable, CompositeDisposable compositeDisposable) {
        return compositeDisposable.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    private static final void b(Context context, RoomContext roomContext, int i2, long j2) {
        IShortTermIconFramework iShortTermIconFramework;
        IShortTermIndicatorManager iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(roomContext.k().c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        if (iShortTermIndicatorManager == null || (iShortTermIconFramework = (IShortTermIconFramework) ZeusTransformUtils.preCheckCast(roomContext.l().c(), IShortTermIconFramework.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ShortTermIndicatorConfig shortTermIndicatorConfig = new ShortTermIndicatorConfig();
        int i3 = i2 + 1000;
        Integer valueOf = Integer.valueOf(i3);
        ShortTermIndicatorConfig.Element element = new ShortTermIndicatorConfig.Element();
        element.type = i3;
        element.priority = i2;
        shortTermIndicatorConfig.elements = ak.a(t.a(valueOf, element));
        iShortTermIndicatorManager.config(shortTermIndicatorConfig);
        MockIconModel mockIconModel = new MockIconModel(i3, j2, i2);
        iShortTermIconFramework.load((IIconModel) ZeusTransformUtils.preCheckCast(mockIconModel, IIconModel.class, "com.byted.broadcast.lite"), Integer.valueOf(mockIconModel.hashCode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(RoomContext roomContext, int i2, int i3) {
        IShortTermIndicatorManager iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(roomContext.k().c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        if (iShortTermIndicatorManager != null) {
            ShortTermIndicatorConfig shortTermIndicatorConfig = new ShortTermIndicatorConfig();
            Integer valueOf = Integer.valueOf(i2);
            ShortTermIndicatorConfig.Element element = new ShortTermIndicatorConfig.Element();
            element.type = i2;
            element.priority = i3;
            shortTermIndicatorConfig.elements = ak.a(t.a(valueOf, element));
            iShortTermIndicatorManager.config(shortTermIndicatorConfig);
            au.a("当前房间内图标类型" + i2 + "的优先级为P" + i3);
        }
    }

    private static final void b(Context context, RoomContext roomContext, int i2, int i3, String str, String str2, String str3) {
        eh ehVar = new eh();
        ehVar.a = 1;
        com.bytedance.android.live.base.model.f fVar = new com.bytedance.android.live.base.model.f();
        fVar.a = i2;
        fVar.b = i3;
        fVar.d = 2;
        fVar.c = 0;
        com.bytedance.android.live.base.model.h hVar = new com.bytedance.android.live.base.model.h();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            hVar.a = str;
            hVar.b = str2;
            hVar.c = 1;
        } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            hVar.a = str;
            hVar.b = "";
            hVar.c = 1;
        } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            hVar.a = str2;
            hVar.b = str2;
            hVar.c = 2;
        } else {
            hVar.a = "";
            hVar.b = "";
            hVar.c = 1;
        }
        hVar.d = 36;
        hVar.e = 36;
        hVar.i = 1;
        hVar.j = 1;
        hVar.f = str3;
        fVar.f = hVar;
        ehVar.b = fVar;
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(roomContext.i().c(), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.preCheckCast(ehVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"), true);
        }
    }

    private static final void b(Context context, RoomContext roomContext, int i2, int i3) {
        eh ehVar = new eh();
        ehVar.a = 2;
        com.bytedance.android.live.base.model.f fVar = new com.bytedance.android.live.base.model.f();
        fVar.a = i2;
        fVar.d = 2;
        fVar.c = 0;
        ehVar.b = fVar;
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(roomContext.i().c(), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.preCheckCast(ehVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"), true);
        }
    }

    private static final LinearLayout a(ViewGroup viewGroup, int i2, Function1<? super LinearLayout, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        LinearLayout linearLayout = new LinearLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        linearLayout.setOrientation(i2);
        function12.invoke(linearLayout);
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
        return linearLayout;
    }

    static /* synthetic */ TextView a(ViewGroup viewGroup, CharSequence charSequence, Function1 function1, int i2, Object obj) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if ((i2 & 1) != 0) {
            charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite");
        }
        if ((i2 & 2) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast(p.a, Function1.class, "com.byted.broadcast.lite");
        }
        return c(viewGroup, charSequence2, function12);
    }

    private static final TextView c(ViewGroup viewGroup, CharSequence charSequence, Function1<? super TextView, ab> function1) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setText(charSequence2);
        function12.invoke(textView);
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
        return textView;
    }

    private static final EditText d(ViewGroup viewGroup, CharSequence charSequence, Function1<? super EditText, ab> function1) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        EditText editText = new EditText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        editText.setHint(charSequence2);
        function12.invoke(editText);
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(editText, View.class, "com.byted.broadcast.lite"));
        return editText;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends kotlin.jvm.internal.m implements Function0<Integer> {
        final /* synthetic */ TextView a;
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(TextView textView, int i) {
            super(0);
            this.a = textView;
            this.b = i;
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            Integer c = kotlin.e.n.c(this.a.getText().toString());
            return c != null ? c.intValue() : this.b;
        }
    }

    static /* synthetic */ Function0 a(TextView textView, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return b(textView, i2);
    }

    private static final Function0<Integer> b(TextView textView, int i2) {
        return (Function0) ZeusTransformUtils.preCheckCast(new l(textView, i2), Function0.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function0<Long> {
        final /* synthetic */ TextView a;
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(TextView textView, long j) {
            super(0);
            this.a = textView;
            this.b = j;
        }

        public /* synthetic */ Object invoke() {
            return Long.valueOf(a());
        }

        public final long a() {
            Long d = kotlin.e.n.d(this.a.getText().toString());
            return d != null ? d.longValue() : this.b;
        }
    }

    private static final Function0<Long> a(TextView textView, long j2) {
        return (Function0) ZeusTransformUtils.preCheckCast(new m(textView, j2), Function0.class, "com.byted.broadcast.lite");
    }

    static /* synthetic */ Function0 a(TextView textView, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 0;
        }
        return a(textView, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o extends kotlin.jvm.internal.m implements Function0<String> {
        final /* synthetic */ TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(TextView textView) {
            super(0);
            this.a = textView;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.a.getText().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<String> b(TextView textView) {
        return (Function0) ZeusTransformUtils.preCheckCast(new o(textView), Function0.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(TextView textView, int i2) {
        textView.setTextColor(i2);
    }

    private static final View e(ViewGroup viewGroup, CharSequence charSequence, Function1<? super View, ab> function1) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setText(charSequence2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(ay.b(1), -1);
        gradientDrawable.setCornerRadius(ay.a(3));
        if (Build.VERSION.SDK_INT >= 21) {
            gradientDrawable.setColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]}, new int[]{-256, 0}));
        }
        textView.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, "com.byted.broadcast.lite"));
        int b2 = ay.b(6);
        textView.setPadding(b2, b2, b2, b2);
        textView.setTextColor(-1);
        if (function12 != null) {
            function12 = new com.bytedance.android.livesdk.chatroom.indicator.shortterm.f(function12);
        }
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(function12, View.OnClickListener.class, "com.byted.broadcast.lite"));
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
        return (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
    }
}
