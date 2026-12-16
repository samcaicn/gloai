package com.luxin.yichuang.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.reflect.Field;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CustomBehavior extends AppBarLayout.Behavior {
    public CustomBehavior() {
    }

    public final Field a() {
        Class<? super Object> superclass = getClass().getSuperclass();
        if (Build.VERSION.SDK_INT > 27) {
            Class<? super Object> superclass2 = superclass.getSuperclass().getSuperclass();
            if (superclass2 != null) {
                return superclass2.getDeclaredField("flingRunnable");
            }
            return null;
        }
        Class<? super Object> superclass3 = superclass != null ? superclass.getSuperclass() : null;
        if (superclass3 != null) {
            return superclass3.getDeclaredField("mFlingRunnable");
        }
        return null;
    }

    public final Field b() {
        Class<? super Object> superclass = getClass().getSuperclass();
        if (Build.VERSION.SDK_INT > 27) {
            Class<? super Object> superclass2 = superclass.getSuperclass().getSuperclass();
            if (superclass2 != null) {
                return superclass2.getDeclaredField("scroller");
            }
            return null;
        }
        Class<? super Object> superclass3 = superclass != null ? superclass.getSuperclass() : null;
        if (superclass3 != null) {
            return superclass3.getDeclaredField("mScroller");
        }
        return null;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            d(appBarLayout);
        }
        return super/*com.google.android.material.appbar.HeaderBehavior*/.onInterceptTouchEvent(coordinatorLayout, appBarLayout, motionEvent);
    }

    public final void d(AppBarLayout appBarLayout) {
        try {
            Field a = a();
            if (a != null) {
                a.setAccessible(true);
                Runnable runnable = (Runnable) a.get(this);
                if (runnable != null) {
                    appBarLayout.removeCallbacks(runnable);
                    a.set(this, null);
                }
            }
            Field b = b();
            if (b != null) {
                b.setAccessible(true);
                OverScroller overScroller = (OverScroller) b.get(this);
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

    public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
        super/*androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior*/.onAttachedToLayoutParams(layoutParams);
    }

    public void onDetachedFromLayoutParams() {
        super/*androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior*/.onDetachedFromLayoutParams();
    }

    public CustomBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
