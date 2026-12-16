package com.bytedance.android.livesdk.chatroom.miniapp.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.customview.widget.ViewDragHelper;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: TTLiveDragRelativeLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u0001:\u0001 B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J$\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/views/TTLiveDragRelativeLayout;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dockMarginBottom", "", "dockMarginLeft", "dockMarginRight", "dockMarginTop", "dockMode", "dragView", "Landroid/view/View;", "intercepted", "", "viewDragHelper", "Landroidx/customview/widget/ViewDragHelper;", "initDragHelper", "", "initializeAttributes", "isInside", "event", "Landroid/view/MotionEvent;", "onFinishInflate", "onInterceptTouchEvent", "onTouchEvent", "smoothViewTo", "view", "x", "y", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TTLiveDragRelativeLayout extends RelativeLayout {
    public static final a a = new a(null);
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private ViewDragHelper g;
    private View h;
    private boolean i;

    /* compiled from: TTLiveDragRelativeLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/miniapp/views/TTLiveDragRelativeLayout$Companion;", "", "()V", "DOCK_MODE_ALL", "", "DOCK_MODE_LEFT_RIGHT", "DOCK_MODE_NONE", "DOCK_MODE_TOP_BOTTOM", "VALUE_250", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TTLiveDragRelativeLayout(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            r2.a(r4)
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.miniapp.views.TTLiveDragRelativeLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private final void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), R.styleable.TTLiveDragRelativeLayout);
        this.b = obtainStyledAttributes.getInt(ZeusTransformUtils.mapRes(R.styleable.TTLiveDragRelativeLayout_ttlive_dock_mode, "styleable", "TTLiveDragRelativeLayout_ttlive_dock_mode"), ZeusTransformUtils.mapRes(R.id.drag_layout, "id", "drag_layout"));
        this.c = obtainStyledAttributes.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.TTLiveDragRelativeLayout_ttlive_dock_margin_left, "styleable", "TTLiveDragRelativeLayout_ttlive_dock_margin_left"), 0);
        this.d = obtainStyledAttributes.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.TTLiveDragRelativeLayout_ttlive_dock_margin_right, "styleable", "TTLiveDragRelativeLayout_ttlive_dock_margin_right"), 0);
        this.e = obtainStyledAttributes.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.TTLiveDragRelativeLayout_ttlive_dock_margin_top, "styleable", "TTLiveDragRelativeLayout_ttlive_dock_margin_top"), 0);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.TTLiveDragRelativeLayout_ttlive_dock_margin_bottom, "styleable", "TTLiveDragRelativeLayout_ttlive_dock_margin_bottom"), 0);
        obtainStyledAttributes.recycle();
    }

    /* compiled from: TTLiveDragRelativeLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¨\u0006\u0017"}, d2 = {"com/bytedance/android/livesdk/chatroom/miniapp/views/TTLiveDragRelativeLayout$initDragHelper$1", "Landroidx/customview/widget/ViewDragHelper$Callback;", "clampViewPositionHorizontal", "", "child", "Landroid/view/View;", "left", "dx", "clampViewPositionVertical", "top", "dy", "getViewHorizontalDragRange", "getViewVerticalDragRange", "onViewReleased", "", "releasedChild", "xvel", "", "yvel", "tryCaptureView", "", "view", "i", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends ViewDragHelper.Callback {
        b() {
        }

        public boolean tryCaptureView(View view, int i) {
            l.d(view, "view");
            return view == TTLiveDragRelativeLayout.this.h;
        }

        public int clampViewPositionHorizontal(View child, int left, int dx) {
            l.d(child, "child");
            if (left > TTLiveDragRelativeLayout.this.getWidth() - child.getWidth()) {
                return TTLiveDragRelativeLayout.this.getWidth() - child.getWidth();
            }
            if (left < 0) {
                return 0;
            }
            return left;
        }

        public int clampViewPositionVertical(View child, int top, int dy) {
            l.d(child, "child");
            if (top > TTLiveDragRelativeLayout.this.getHeight() - child.getHeight()) {
                return TTLiveDragRelativeLayout.this.getHeight() - child.getHeight();
            }
            if (top < 0) {
                return 0;
            }
            return top;
        }

        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            l.d(releasedChild, "releasedChild");
            if (releasedChild == TTLiveDragRelativeLayout.this.h && TTLiveDragRelativeLayout.this.b != 3) {
                int width = TTLiveDragRelativeLayout.this.getWidth() - releasedChild.getWidth();
                int height = TTLiveDragRelativeLayout.this.getHeight() - releasedChild.getHeight();
                int left = releasedChild.getLeft();
                int top = releasedChild.getTop();
                if (left < (TTLiveDragRelativeLayout.this.getWidth() / 2) - (releasedChild.getWidth() / 2)) {
                    if (top < (TTLiveDragRelativeLayout.this.getHeight() / 2) - (releasedChild.getWidth() / 2)) {
                        int i = top - TTLiveDragRelativeLayout.this.e;
                        int i2 = left - TTLiveDragRelativeLayout.this.c;
                        int i3 = TTLiveDragRelativeLayout.this.b;
                        if (i3 == 0) {
                            if (left > top) {
                                TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, -i, 2, null);
                                return;
                            } else {
                                TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, -i2, 0, 4, null);
                                return;
                            }
                        }
                        if (i3 == 1) {
                            TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, -i, 2, null);
                            return;
                        } else {
                            if (i3 != 2) {
                                return;
                            }
                            TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, -i2, 0, 4, null);
                            return;
                        }
                    }
                    int i4 = height - top;
                    int i5 = i4 - TTLiveDragRelativeLayout.this.f;
                    int i6 = left - TTLiveDragRelativeLayout.this.c;
                    int i7 = TTLiveDragRelativeLayout.this.b;
                    if (i7 == 0) {
                        if (left > i4) {
                            TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, i5, 2, null);
                            return;
                        } else {
                            TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, -i6, 0, 4, null);
                            return;
                        }
                    }
                    if (i7 == 1) {
                        TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, i5, 2, null);
                        return;
                    } else {
                        if (i7 != 2) {
                            return;
                        }
                        TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, -i6, 0, 4, null);
                        return;
                    }
                }
                if (top < (TTLiveDragRelativeLayout.this.getHeight() / 2) - (releasedChild.getWidth() / 2)) {
                    int i8 = top - TTLiveDragRelativeLayout.this.e;
                    int i9 = width - left;
                    int i10 = i9 - TTLiveDragRelativeLayout.this.d;
                    int i11 = TTLiveDragRelativeLayout.this.b;
                    if (i11 == 0) {
                        if (i9 > top) {
                            TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, -i8, 2, null);
                            return;
                        } else {
                            TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, i10, 0, 4, null);
                            return;
                        }
                    }
                    if (i11 == 1) {
                        TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, -i8, 2, null);
                        return;
                    } else {
                        if (i11 != 2) {
                            return;
                        }
                        TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, i10, 0, 4, null);
                        return;
                    }
                }
                int i12 = height - top;
                int i13 = i12 - TTLiveDragRelativeLayout.this.f;
                int i14 = width - left;
                int i15 = i14 - TTLiveDragRelativeLayout.this.d;
                int i16 = TTLiveDragRelativeLayout.this.b;
                if (i16 == 0) {
                    if (i14 > i12) {
                        TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, i13, 2, null);
                        return;
                    } else {
                        TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, i15, 0, 4, null);
                        return;
                    }
                }
                if (i16 == 1) {
                    TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, 0, i13, 2, null);
                } else {
                    if (i16 != 2) {
                        return;
                    }
                    TTLiveDragRelativeLayout.a(TTLiveDragRelativeLayout.this, releasedChild, i15, 0, 4, null);
                }
            }
        }

        public int getViewHorizontalDragRange(View child) {
            l.d(child, "child");
            return TTLiveDragRelativeLayout.this.getMeasuredWidth() - child.getMeasuredWidth();
        }

        public int getViewVerticalDragRange(View child) {
            l.d(child, "child");
            return TTLiveDragRelativeLayout.this.getMeasuredHeight() - child.getMeasuredHeight();
        }
    }

    private final void a() {
        this.g = ViewDragHelper.create((ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), 1.0f, (ViewDragHelper.Callback) ZeusTransformUtils.preCheckCast(new b(), ViewDragHelper.Callback.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        l.d(event, "event");
        boolean a2 = a(event);
        this.i = a2;
        if (a2) {
            ViewDragHelper viewDragHelper = this.g;
            if (viewDragHelper != null) {
                return viewDragHelper.shouldInterceptTouchEvent(event);
            }
            return false;
        }
        return super.onInterceptTouchEvent(event);
    }

    private final boolean a(MotionEvent motionEvent) {
        View view = this.h;
        int left = view != null ? view.getLeft() : 0;
        View view2 = this.h;
        int top = view2 != null ? view2.getTop() : 0;
        View view3 = this.h;
        int right = view3 != null ? view3.getRight() : 0;
        View view4 = this.h;
        return motionEvent.getX() >= ((float) left) && motionEvent.getX() <= ((float) right) && motionEvent.getY() >= ((float) top) && motionEvent.getY() <= ((float) (view4 != null ? view4.getBottom() : 0));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        l.d(event, "event");
        if (this.i) {
            try {
                getParent().requestDisallowInterceptTouchEvent(true);
                ViewDragHelper viewDragHelper = this.g;
                if (viewDragHelper == null) {
                    return true;
                }
                viewDragHelper.processTouchEvent(event);
                return true;
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.h = getChildAt(0);
    }

    static /* synthetic */ void a(TTLiveDragRelativeLayout tTLiveDragRelativeLayout, View view, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        tTLiveDragRelativeLayout.a(view, i, i2);
    }

    private final void a(View view, int i, int i2) {
        int left = view.getLeft();
        int top = view.getTop();
        ValueAnimator valueAnimator = (ValueAnimator) ZeusTransformUtils.preCheckCast((Object) null, ValueAnimator.class, "com.byted.broadcast.lite");
        if (i != 0) {
            valueAnimator = ValueAnimator.ofInt(0, i);
            valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(view, left, top), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        } else if (i2 != 0) {
            valueAnimator = ValueAnimator.ofInt(0, i2);
            valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(view, left, top), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        }
        if (valueAnimator != null) {
            valueAnimator.setDuration(250L);
        }
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTLiveDragRelativeLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        c(View view, int i, int i2) {
            this.a = view;
            this.b = i;
            this.c = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.b(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            View view = this.a;
            int i = this.b;
            int i2 = this.c;
            view.layout(i + intValue, i2, i + intValue + width, height + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTLiveDragRelativeLayout.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        d(View view, int i, int i2) {
            this.a = view;
            this.b = i;
            this.c = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.b(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            View view = this.a;
            int i = this.b;
            int i2 = this.c;
            view.layout(i, i2 + intValue, width + i, i2 + intValue + height);
        }
    }
}
