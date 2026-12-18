package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.w;

/* compiled from: ClearScreenWaterMarkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001f\u0010\u0010\u001a\u00020\n2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\nH\u0002J\b\u0010\u0018\u001a\u00020\nH\u0002J\b\u0010\u0019\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/ClearScreenWaterMarkWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "counterDisposable", "Lio/reactivex/disposables/Disposable;", "goneAnimator", "Landroid/view/ViewPropertyAnimator;", "adjustWaterMarkPosition", "", "it", "", "countWaterMarkType2", "getLayoutId", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "resetWaterMarkType2", "useWaterMarkType1", "useWaterMarkType2", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ClearScreenWaterMarkWidget extends LiveRecyclableWidget {
    private final CompositeDisposable a = new CompositeDisposable();
    private ViewPropertyAnimator b;
    private Disposable c;

    public void a(Object[] objArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "apply", "(Ljava/lang/Long;)J"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T, R> implements Function<T, R> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final long a(Long l) {
            kotlin.jvm.internal.l.d(l, "it");
            return l.longValue() + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            Logger.d("water mark count = " + l);
            ClearScreenWaterMarkWidget clearScreenWaterMarkWidget = ClearScreenWaterMarkWidget.this;
            kotlin.jvm.internal.l.b(l, "it");
            clearScreenWaterMarkWidget.a(l.longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/ClearScreenEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.livesdk.chatroom.event.f> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.chatroom.event.f) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.chatroom.event.f.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.chatroom.event.f fVar) {
            if (!fVar.a) {
                ClearScreenWaterMarkWidget.this.c();
            } else {
                ClearScreenWaterMarkWidget.this.b();
            }
        }
    }

    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Long> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            View view = ClearScreenWaterMarkWidget.this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
            ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
            if (ZeusTransformUtils.instanceOf(ClearScreenWaterMarkWidget.this.contentView, RelativeLayout.class) && ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class)) {
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).addRule(9, -1);
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).addRule(10, -1);
                View view2 = ClearScreenWaterMarkWidget.this.contentView;
                kotlin.jvm.internal.l.b(view2, "contentView");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
                if (textView2 != null) {
                    textView2.setLayoutParams(layoutParams);
                }
                View view3 = ClearScreenWaterMarkWidget.this.contentView;
                kotlin.jvm.internal.l.b(view3, "contentView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
                if (textView3 != null) {
                    textView3.setGravity(3);
                }
                View view4 = ClearScreenWaterMarkWidget.this.contentView;
                kotlin.jvm.internal.l.b(view4, "contentView");
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
                if (textView4 != null) {
                    textView4.requestLayout();
                }
            }
        }
    }

    public void b(Object[] objArr) {
        SettingKey<Integer> settingKey = LiveSettingKeys.WATER_MARK_TYPE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.WATER_MARK_TYPE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            ViewGroup viewGroup = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup, "containerView");
            viewGroup.setVisibility(8);
        } else if (num != null && num.intValue() == 1) {
            d();
        } else if (num != null && num.intValue() == 2) {
            e();
        }
        this.a.add(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.chatroom.event.f.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.c == null) {
            Disposable subscribe = com.bytedance.android.live.core.rxutils.ObservableCompat.a.a(60L, 60L, TimeUnit.SECONDS).map((Function) ZeusTransformUtils.preCheckCast(b.a, Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
            this.c = subscribe;
            this.a.add(subscribe);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        SettingKey<Integer> settingKey = LiveSettingKeys.WATER_MARK_TYPE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.WATER_MARK_TYPE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 2) {
            Disposable disposable = this.c;
            if (disposable != null) {
                disposable.dispose();
            }
            this.c = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
            this.a.add(Observable.timer(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    private final void d() {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        User owner = room != null ? room.getOwner() : null;
        com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.water_mark_avatar, "id", "water_mark_avatar")), ImageView.class, "com.byted.broadcast.lite"), owner != null ? owner.getAvatarThumb() : null);
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark_name, "id", "tv_water_mark_name")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(owner != null ? owner.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void e() {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        User owner = room != null ? room.getOwner() : null;
        String a2 = kotlin.jvm.internal.l.a(owner != null ? owner.getNickName() : null, "\n");
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_hotsoon_id, "string", "ttlive_live_profile_hotsoon_id");
        Object[] objArr = new Object[1];
        objArr[0] = owner != null ? owner.displayId : null;
        String a3 = kotlin.jvm.internal.l.a(a2, an.a(mapRes, objArr));
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a3, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        w.b bVar = new w.b();
        bVar.a = 9;
        w.b bVar2 = new w.b();
        bVar2.a = 10;
        w.b bVar3 = new w.b();
        bVar3.a = 3;
        int i = bVar.a;
        int i2 = bVar2.a;
        long j2 = j % 4;
        if (j2 == 0) {
            bVar.a = 9;
            bVar2.a = 10;
            bVar3.a = 3;
        } else if (j2 == 1) {
            bVar.a = 11;
            bVar2.a = 10;
            bVar3.a = 5;
        } else if (j2 == 2) {
            bVar.a = 11;
            bVar2.a = 12;
            bVar3.a = 5;
        } else if (j2 == 3) {
            bVar.a = 9;
            bVar2.a = 12;
            bVar3.a = 3;
        }
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        ViewPropertyAnimator interpolator = ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite")).animate().alpha(0.0f).setDuration(400L).setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.d(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        this.b = interpolator;
        if (interpolator != null) {
            interpolator.setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(layoutParams, i, i2, bVar, bVar2, bVar3), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        ViewPropertyAnimator viewPropertyAnimator = this.b;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.start();
        }
    }

    /* compiled from: ClearScreenWaterMarkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/ClearScreenWaterMarkWidget$adjustWaterMarkPosition$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup.LayoutParams b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ w.b e;
        final /* synthetic */ w.b f;
        final /* synthetic */ w.b g;

        a(ViewGroup.LayoutParams layoutParams, int i, int i2, w.b bVar, w.b bVar2, w.b bVar3) {
            this.b = layoutParams;
            this.c = i;
            this.d = i2;
            this.e = bVar;
            this.f = bVar2;
            this.g = bVar3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ViewPropertyAnimator animate;
            ViewPropertyAnimator alpha;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator interpolator;
            ViewPropertyAnimator listener;
            ViewPropertyAnimator startDelay;
            if (ZeusTransformUtils.instanceOf(ClearScreenWaterMarkWidget.this.contentView, RelativeLayout.class) && ZeusTransformUtils.instanceOf(this.b, RelativeLayout.LayoutParams.class)) {
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).addRule(this.c, 0);
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).addRule(this.d, 0);
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).addRule(this.e.a, -1);
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).addRule(this.f.a, -1);
                View view = ClearScreenWaterMarkWidget.this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
                if (textView != null) {
                    textView.setLayoutParams(this.b);
                }
                View view2 = ClearScreenWaterMarkWidget.this.contentView;
                kotlin.jvm.internal.l.b(view2, "contentView");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
                if (textView2 != null) {
                    textView2.setGravity(this.g.a);
                }
                View view3 = ClearScreenWaterMarkWidget.this.contentView;
                kotlin.jvm.internal.l.b(view3, "contentView");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
                if (textView3 != null) {
                    textView3.requestLayout();
                }
            }
            View view4 = ClearScreenWaterMarkWidget.this.contentView;
            kotlin.jvm.internal.l.b(view4, "contentView");
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.tv_water_mark, "id", "tv_water_mark")), TextView.class, "com.byted.broadcast.lite");
            if (textView4 == null || (animate = textView4.animate()) == null || (alpha = animate.alpha(1.0f)) == null || (duration = alpha.setDuration(400L)) == null || (interpolator = duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.d(), TimeInterpolator.class, "com.byted.broadcast.lite"))) == null || (listener = interpolator.setListener(null)) == null || (startDelay = listener.setStartDelay(400L)) == null) {
                return;
            }
            startDelay.start();
        }
    }

    public int getLayoutId() {
        SettingKey<Integer> settingKey = LiveSettingKeys.WATER_MARK_TYPE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.WATER_MARK_TYPE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_water_mark, "layout", "ttlive_widget_water_mark");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_water_mark_pure_text, "layout", "ttlive_widget_water_mark_pure_text");
    }

    public void a_() {
        Disposable disposable;
        this.a.clear();
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.b;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }
}
