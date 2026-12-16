package com.bytedance.ies.xelement.viewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.android.material.appbar.AppBarLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;

@CoordinatorLayout.DefaultBehavior(Behavior.class)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CustomAppBarLayout extends AppBarLayout implements CoordinatorLayout.AttachedBehavior {
    private boolean a;
    private boolean b;

    public void setScrollEnable(boolean z) {
        this.b = z;
    }

    public boolean a() {
        return this.b;
    }

    public CustomAppBarLayout(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = true;
        this.b = true;
    }

    public CoordinatorLayout.Behavior getBehavior() {
        return new Behavior();
    }

    public void setIsEnableTabbarDrag(boolean z) {
        this.a = z;
    }

    public boolean b() {
        return this.a;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Behavior extends AppBarLayout.Behavior {
        private boolean a;
        private boolean b;

        @Override // com.google.android.material.appbar.HeaderBehavior
        public /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return a(coordinatorLayout, (AppBarLayout) ZeusTransformUtils.preCheckCast(view, AppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            onNestedPreScroll(coordinatorLayout, (AppBarLayout) ZeusTransformUtils.preCheckCast(view, AppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), view2, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
            onNestedScroll(coordinatorLayout, (AppBarLayout) ZeusTransformUtils.preCheckCast(view, AppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), view2, i, i2, i3, i4, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return onStartNestedScroll(coordinatorLayout, (AppBarLayout) ZeusTransformUtils.preCheckCast(view, AppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), view2, view3, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            onStopNestedScroll(coordinatorLayout, (AppBarLayout) ZeusTransformUtils.preCheckCast(view, AppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), view2, i);
        }

        public Behavior() {
            a();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a();
        }

        public boolean a(AppBarLayout appBarLayout) {
            if (appBarLayout == null || !ZeusTransformUtils.instanceOf(appBarLayout, CustomAppBarLayout.class)) {
                return true;
            }
            return ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(appBarLayout, CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }

        public void a() {
            setDragCallback(new AppBarLayout.BaseBehavior.a() { // from class: com.bytedance.ies.xelement.viewpager.CustomAppBarLayout.Behavior.1
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.a
                public boolean a(AppBarLayout appBarLayout) {
                    return !ZeusTransformUtils.instanceOf(appBarLayout, CustomAppBarLayout.class) || ((CustomAppBarLayout) ZeusTransformUtils.preCheckCast(appBarLayout, CustomAppBarLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() || ((long) (Behavior.this.getTopAndBottomOffset() / appBarLayout.getTotalScrollRange())) > -1;
                }
            });
        }

        public boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, MotionEvent motionEvent) {
            this.b = this.a;
            if (motionEvent.getActionMasked() == 0) {
                b(appBarLayout);
            }
            if (a(appBarLayout)) {
                return super.onInterceptTouchEvent(coordinatorLayout, appBarLayout, motionEvent);
            }
            return true;
        }

        private Field b() throws NoSuchFieldException {
            Class<? super Object> superclass;
            Class<? super Object> superclass2 = getClass().getSuperclass();
            if (superclass2 != null) {
                try {
                    superclass = superclass2.getSuperclass();
                } catch (NoSuchFieldException e) {
                    e.printStackTrace();
                    Class<? super Object> superclass3 = superclass2.getSuperclass().getSuperclass();
                    if (superclass3 != null) {
                        return superclass3.getDeclaredField("flingRunnable");
                    }
                }
            } else {
                superclass = null;
            }
            if (superclass != null) {
                return superclass.getDeclaredField("mFlingRunnable");
            }
            return null;
        }

        private Field c() throws NoSuchFieldException {
            Class<? super Object> superclass;
            Class<? super Object> superclass2 = getClass().getSuperclass();
            if (superclass2 != null) {
                try {
                    superclass = superclass2.getSuperclass();
                } catch (NoSuchFieldException e) {
                    e.printStackTrace();
                    Class<? super Object> superclass3 = superclass2.getSuperclass().getSuperclass();
                    if (superclass3 != null) {
                        return superclass3.getDeclaredField("scroller");
                    }
                }
            } else {
                superclass = null;
            }
            if (superclass != null) {
                return superclass.getDeclaredField("mScroller");
            }
            return null;
        }

        private void b(AppBarLayout appBarLayout) {
            try {
                Field b = b();
                if (b != null) {
                    b.setAccessible(true);
                    Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(b.get(this), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (runnable != null) {
                        appBarLayout.removeCallbacks(runnable);
                        b.set(this, null);
                    }
                }
                Field c = c();
                if (c != null) {
                    c.setAccessible(true);
                    OverScroller overScroller = (OverScroller) ZeusTransformUtils.preCheckCast(c.get(this), OverScroller.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (overScroller == null || overScroller.isFinished()) {
                        return;
                    }
                    overScroller.abortAnimation();
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            b(appBarLayout);
            return super.onStartNestedScroll(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            if (i3 == 1) {
                this.a = true;
            }
            if (this.b || !a(appBarLayout)) {
                return;
            }
            super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            if (this.b) {
                return;
            }
            try {
                if (a(appBarLayout)) {
                    super.onNestedScroll(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.onStopNestedScroll(coordinatorLayout, appBarLayout, view, i);
            this.a = false;
            this.b = false;
        }
    }
}
