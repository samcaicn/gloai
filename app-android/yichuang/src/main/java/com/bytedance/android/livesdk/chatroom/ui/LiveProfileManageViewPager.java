package com.bytedance.android.livesdk.chatroom.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: LiveProfileManageViewPager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 <2\u00020\u0001:\u0002<=B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J2\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0014J\u0010\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\"H\u0016J\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020\bH\u0002J\u0012\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0018\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\"2\u0006\u0010/\u001a\u00020\"H\u0015J\u0012\u00100\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0012\u00101\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0006\u00104\u001a\u00020(J\u0006\u00105\u001a\u00020(J\u0006\u00106\u001a\u00020(J\u000e\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\"J\u0006\u00109\u001a\u00020(J\u0012\u0010:\u001a\u00020(2\b\u0010;\u001a\u0004\u0018\u00010\u001fH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006>"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager;", "Lcom/bytedance/android/live/uikit/viewpager/SSViewPager;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "IsFirstMeasure", "", "heightAnimator", "Landroid/animation/ValueAnimator;", "getHeightAnimator", "()Landroid/animation/ValueAnimator;", "setHeightAnimator", "(Landroid/animation/ValueAnimator;)V", "mAdapter", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter;", "getMAdapter", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter;", "setMAdapter", "(Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter;)V", "mSwipeEnabled", "<set-?>", "Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;", "manageViewFactory", "getManageViewFactory", "()Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;", "setManageViewFactory", "(Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;)V", "canScroll", v.a, "Landroid/view/View;", "checkV", "dx", "", "x", "y", "canScrollHorizontally", "direction", "fitKeyBoardHeight", "", "isPortrait", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "setAdapter", "adapter", "Landroidx/viewpager/widget/PagerAdapter;", "switchToActionView", "switchToAdminManageList", "switchToLiveManageList", "switchToManageList", "manageType", "switchToPermissionView", "updateHeight", "content", "Companion", "ProfileManageViewAdapter", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveProfileManageViewPager extends SSViewPager {
    public static final a a = new a(null);
    private com.bytedance.android.livesdk.roommanage.g b;
    private boolean c;
    private b d;
    private boolean e;
    private ValueAnimator f;

    public LiveProfileManageViewPager(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.e = true;
        StringBuilder sb = new StringBuilder();
        sb.append("manageViewFactory=");
        com.bytedance.android.livesdk.roommanage.g gVar = this.b;
        sb.append(gVar != null ? gVar.toString() : null);
        com.bytedance.android.live.core.b_.a.e("ttlive_room_manage", sb.toString());
        if (this.b == null) {
            com.bytedance.android.live.core.b_.a.b("ttlive_room_manage", (Throwable) ZeusTransformUtils.preCheckCast(new Exception("manageViewFactory is null"), Throwable.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.di.b.a().a(this);
    }

    /* compiled from: LiveProfileManageViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$Companion;", "", "()V", "HEIGHT_ANIM_DURATION", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: getManageViewFactory, reason: from getter */
    public final com.bytedance.android.livesdk.roommanage.g getB() {
        return this.b;
    }

    @Inject
    public final void setManageViewFactory(com.bytedance.android.livesdk.roommanage.g gVar) {
        this.b = (com.bytedance.android.livesdk.roommanage.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.roommanage.g.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getMAdapter, reason: from getter */
    public final b getD() {
        return this.d;
    }

    public final void setMAdapter(b bVar) {
        this.d = bVar;
    }

    public void setAdapter(PagerAdapter adapter) {
        super.setAdapter(adapter);
        if (adapter == null || !ZeusTransformUtils.instanceOf(adapter, b.class)) {
            return;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(adapter, b.class, "com.byted.broadcast.lite");
        this.d = bVar;
        if (bVar != null) {
            bVar.a(this.b);
        }
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager
    public boolean onTouchEvent(MotionEvent ev) {
        boolean z = this.c;
        return z ? super.onTouchEvent(ev) : z;
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean z = this.c;
        return z ? super.onInterceptTouchEvent(ev) : z;
    }

    public boolean canScroll(View v, boolean checkV, int dx, int x, int y) {
        boolean z = this.c;
        return z ? super.canScroll(v, checkV, dx, x, y) : z;
    }

    public boolean canScrollHorizontally(int direction) {
        boolean z = this.c;
        return z ? super.canScrollHorizontally(direction) : z;
    }

    public final void a() {
        b bVar = this.d;
        if (bVar != null) {
            setCurrentItem(0, false);
            a((View) ZeusTransformUtils.preCheckCast(bVar.getD(), View.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(int i) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(i);
            setCurrentItem(2, false);
            a((View) ZeusTransformUtils.preCheckCast(bVar.getE(), View.class, "com.byted.broadcast.lite"));
            if (i != 1) {
                return;
            }
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.b();
        }
    }

    public final void b() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.d();
            setCurrentItem(2, false);
            a(bVar.getI());
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.b();
        }
    }

    public final void c() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.e();
            setCurrentItem(2, false);
            a(bVar.getI());
        }
    }

    public final void d() {
        if (this.d != null) {
            setCurrentItem(3, false);
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.c();
        }
    }

    /* renamed from: getHeightAnimator, reason: from getter */
    public final ValueAnimator getF() {
        return this.f;
    }

    public final void setHeightAnimator(ValueAnimator valueAnimator) {
        this.f = valueAnimator;
    }

    private final void a(View view) {
        if (view == null || !f()) {
            return;
        }
        this.e = false;
        view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int measuredHeight2 = getMeasuredHeight();
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(measuredHeight2, measuredHeight);
        this.f = ofInt;
        if (ofInt != null) {
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(layoutParams), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofInt.setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveProfileManageViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$updateHeight$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ViewGroup.LayoutParams b;

        c(ViewGroup.LayoutParams layoutParams) {
            this.b = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.d(valueAnimator, "animation");
            ViewGroup.LayoutParams layoutParams = this.b;
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams.height = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            LiveProfileManageViewPager.this.setLayoutParams(this.b);
        }
    }

    public final void e() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.getD().measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = bVar.getD().getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = measuredHeight;
            setLayoutParams(layoutParams);
        }
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (!f()) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        if (this.e) {
            int i = 9999;
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.measure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
                if (childAt != null && ZeusTransformUtils.instanceOf(childAt, LiveProfileSettingView.class)) {
                    i = ((LiveProfileSettingView) ZeusTransformUtils.preCheckCast(childAt, LiveProfileSettingView.class, "com.byted.broadcast.lite")).getMeasuredHeight();
                }
            }
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    private final boolean f() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        if (ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") == null) {
            return false;
        }
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources, "context.resources");
        if (resources.getConfiguration() == null) {
            return false;
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context3, "context");
        Resources resources2 = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources2, "context.resources");
        return resources2.getConfiguration().orientation == 1;
    }

    /* compiled from: LiveProfileManageViewPager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001?\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\b\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020!H\u0002J$\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020D2\b\u0010H\u001a\u0004\u0018\u00010!2\b\u0010I\u001a\u0004\u0018\u00010JH\u0014J\u000e\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020DJ\b\u0010N\u001a\u00020\rH\u0002J\u000e\u0010O\u001a\u00020L2\u0006\u0010P\u001a\u00020\rJ\u0006\u0010Q\u001a\u00020LJ\u0006\u0010R\u001a\u00020LJ\u0012\u0010S\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u000106H\u0002J\u0012\u0010U\u001a\u00020L2\b\u0010V\u001a\u0004\u0018\u00010!H\u0016R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020!0=0<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@R\u0014\u0010A\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010)¨\u0006W"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter;", "Lcom/bytedance/android/live/uikit/viewpager/AbsPagerAdapter;", "context", "Landroid/content/Context;", "layoutInflater", "Landroid/view/LayoutInflater;", "manageClickCallback", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mUser", "Lcom/bytedance/android/live/base/model/user/User;", "mShowManageList", "", "mShowAdminAction", "(Landroid/content/Context;Landroid/view/LayoutInflater;Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/base/model/user/User;ZZ)V", "actionView", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView;", "getActionView", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView;", "setActionView", "(Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView;)V", "getContext", "()Landroid/content/Context;", "emptyView", "Landroid/widget/FrameLayout;", "getEmptyView", "()Landroid/widget/FrameLayout;", "emptyView$delegate", "Lkotlin/Lazy;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "liveRoomMangeView", "Landroid/view/View;", "getLiveRoomMangeView", "()Landroid/view/View;", "setLiveRoomMangeView", "(Landroid/view/View;)V", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMShowAdminAction", "()Z", "getMShowManageList", "getMUser", "()Lcom/bytedance/android/live/base/model/user/User;", "getManageClickCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "manageListView", "Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageListView;", "getManageListView", "()Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageListView;", "setManageListView", "(Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageListView;)V", "manageViewFactory", "Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;", "getManageViewFactory", "()Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;", "setManageViewFactory", "(Lcom/bytedance/android/livesdk/roommanage/ManageViewFactory;)V", "pageViewSuppliers", "", "Lcom/bytedance/android/live/core/utils/functional/Supplier;", "panelHandle", "com/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter$panelHandle$1", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter$panelHandle$1;", "useNewManageStyle", "getUseNewManageStyle", "getCount", "", "getPermissionView", "getView", "position", "convertView", "parent", "Landroid/view/ViewGroup;", "initManageListView", "", "manageType", "isAnchor", "onKeyBoardStateChange", "isShow", "resetLiveRoomAdminManageListView", "resetLiveRoomManageListView2", "setViewFactory", "viewFactory", "unbindView", v.a, "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.bytedance.android.live.uikit.viewpager.a {
        private LiveProfileSettingView d;
        private com.bytedance.android.livesdk.roommanage.f e;
        private com.bytedance.android.livesdk.roommanage.g f;
        private final h g;
        private final kotlin.g h;
        private View i;
        private final List<com.bytedance.android.live.core.utils.a.e<? extends View>> j;
        private final Context k;
        private final LayoutInflater l;
        private final LiveProfileManageDialogV2.b m;
        private final Room n;
        private final User o;
        private final boolean p;
        private final boolean q;

        /* JADX INFO: Access modifiers changed from: private */
        public final FrameLayout g() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(this.h.a(), FrameLayout.class, "com.byted.broadcast.lite");
        }

        /* renamed from: getContext, reason: from getter */
        public final Context getK() {
            return this.k;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(android.content.Context r9, android.view.LayoutInflater r10, com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.b r11, com.bytedance.android.livesdkapi.depend.model.live.Room r12, com.bytedance.android.live.base.model.user.User r13, boolean r14, boolean r15) {
            /*
                Method dump skipped, instructions count: 267
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager.b.<init>(android.content.Context, android.view.LayoutInflater, com.bytedance.android.livesdk.chatroom.ui.x$b, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.live.base.model.user.User, boolean, boolean):void");
        }

        private final boolean f() {
            if (i()) {
                return true;
            }
            i();
            return false;
        }

        /* renamed from: a, reason: from getter */
        public final LiveProfileSettingView getD() {
            return this.d;
        }

        /* renamed from: b, reason: from getter */
        public final com.bytedance.android.livesdk.roommanage.f getE() {
            return this.e;
        }

        public final void a(com.bytedance.android.livesdk.roommanage.g gVar) {
            this.f = (com.bytedance.android.livesdk.roommanage.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.roommanage.g.class, "com.byted.broadcast.lite");
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/LiveProfileManageViewPager$ProfileManageViewAdapter$panelHandle$1", "Lcom/bytedance/android/livesdk/roommanage/IPanelHandle;", "backToAction", "", "switchToManageView", "switchToPermissionView", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h implements com.bytedance.android.livesdk.roommanage.c {
            h() {
            }
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends kotlin.jvm.internal.m implements Function0<FrameLayout> {
            a() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FrameLayout invoke() {
                return new FrameLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.getK(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
        }

        /* renamed from: c, reason: from getter */
        public final View getI() {
            return this.i;
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView;", "get"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class C0068b<T> implements com.bytedance.android.live.core.utils.a.e<LiveProfileSettingView> {
            C0068b() {
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LiveProfileSettingView a() {
                return b.this.getD();
            }
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "get"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class c<T> implements com.bytedance.android.live.core.utils.a.e<FrameLayout> {
            c() {
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FrameLayout a() {
                return b.this.g();
            }
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "get"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class d<T> implements com.bytedance.android.live.core.utils.a.e<View> {
            d() {
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final View a() {
                return b.this.getI();
            }
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "get"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class e<T> implements com.bytedance.android.live.core.utils.a.e<View> {
            e() {
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final View a() {
                return b.this.h();
            }
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView;", "get"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class f<T> implements com.bytedance.android.live.core.utils.a.e<LiveProfileSettingView> {
            f() {
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LiveProfileSettingView a() {
                return b.this.getD();
            }
        }

        /* compiled from: LiveProfileManageViewPager.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/roommanage/LiveRoomManageListView;", "get"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class g<T> implements com.bytedance.android.live.core.utils.a.e<com.bytedance.android.livesdk.roommanage.f> {
            g() {
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final com.bytedance.android.livesdk.roommanage.f a() {
                return b.this.getE();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final View h() {
            com.bytedance.android.livesdk.roommanage.g gVar = this.f;
            if (gVar == null) {
                return (View) ZeusTransformUtils.preCheckCast(new FrameLayout(this.k), View.class, "com.byted.broadcast.lite");
            }
            if (gVar == null) {
                kotlin.jvm.internal.l.a();
            }
            return gVar.a(com.bytedance.android.livesdk.roommanage.h.a, this.k, this.n, (com.bytedance.android.livesdk.roommanage.c) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.roommanage.c.class, "com.byted.broadcast.lite"));
        }

        public final void d() {
            com.bytedance.android.livesdk.roommanage.g gVar = this.f;
            if (gVar != null) {
                this.i = gVar.a(com.bytedance.android.livesdk.roommanage.h.b, this.k, this.n, (com.bytedance.android.livesdk.roommanage.c) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.roommanage.c.class, "com.byted.broadcast.lite"));
            }
        }

        public final void e() {
            com.bytedance.android.livesdk.roommanage.g gVar = this.f;
            if (gVar != null) {
                this.i = gVar.a(com.bytedance.android.livesdk.roommanage.h.c, this.k, this.n, (com.bytedance.android.livesdk.roommanage.c) ZeusTransformUtils.preCheckCast(this.g, com.bytedance.android.livesdk.roommanage.c.class, "com.byted.broadcast.lite"));
            }
        }

        @Override // com.bytedance.android.live.uikit.viewpager.a
        public View a(int i, View view, ViewGroup viewGroup) {
            Object a2 = ((com.bytedance.android.live.core.utils.a.e) ZeusTransformUtils.preCheckCast(this.j.get(i), com.bytedance.android.live.core.utils.a.e.class, "com.byted.broadcast.lite")).a();
            View view2 = (View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(view2, com.bytedance.android.livesdk.roommanage.b.class)) {
                ((com.bytedance.android.livesdk.roommanage.b) ZeusTransformUtils.preCheckCast(view2, com.bytedance.android.livesdk.roommanage.b.class, "com.byted.broadcast.lite")).a();
            }
            kotlin.jvm.internal.l.b(a2, "pageViewSuppliers[positi…          }\n            }");
            return (View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.uikit.viewpager.a
        public void a(View view) {
            super.a(view);
            if (ZeusTransformUtils.instanceOf(view, com.bytedance.android.livesdk.roommanage.b.class)) {
                ((com.bytedance.android.livesdk.roommanage.b) ZeusTransformUtils.preCheckCast(view, com.bytedance.android.livesdk.roommanage.b.class, "com.byted.broadcast.lite")).b();
            }
        }

        public int getCount() {
            return this.j.size();
        }

        public final void a(int i) {
            this.e.a(i);
        }

        public final void a(boolean z) {
            this.d.b(z);
        }

        private final boolean i() {
            Room room = this.n;
            String ownerUserId = room != null ? room.getOwnerUserId() : null;
            com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
            return kotlin.jvm.internal.l.a(ownerUserId, g2 != null ? g2.b() : null);
        }
    }
}
