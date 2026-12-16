package com.bytedance.android.live.core.utils;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* compiled from: AndroidBug5497Workaround.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<View> f3635a;

    /* renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f3636b;

    /* renamed from: c, reason: collision with root package name */
    private int f3637c;
    private ViewGroup.LayoutParams d;

    public static void a(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            new b(view);
        }
    }

    private b(View view) {
        if (view != null) {
            this.f3635a = new WeakReference<>(view);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f3636b = viewTreeObserver;
            viewTreeObserver.addOnGlobalLayoutListener(this);
            this.d = view.getLayoutParams();
        }
    }

    private int b(View view) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        if (Build.VERSION.SDK_INT >= 23) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return rect.bottom;
            }
            if (rootWindowInsets.getStableInsetTop() == rect.top) {
                return rect.bottom;
            }
            if (rootWindowInsets.getStableInsetTop() < rect.top) {
                return rect.bottom - (rect.top - rootWindowInsets.getStableInsetTop());
            }
        }
        return rect.bottom;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        final View view = (View) ZeusTransformUtils.preCheckCast(this.f3635a.get(), View.class, "com.byted.broadcast.lite");
        if (view == null) {
            if (this.f3636b.isAlive()) {
                this.f3636b.removeGlobalOnLayoutListener(this);
                return;
            }
            return;
        }
        int b2 = b(view);
        if (b2 != this.f3637c) {
            this.d.height = b2;
            view.setLayoutParams(this.d);
            view.getClass();
            view.post(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$pHiXYOzyqldVx7MH_WKDcc_QTLo
                @Override // java.lang.Runnable
                public final void run() {
                    view.requestLayout();
                }
            });
            this.f3637c = b2;
        }
    }
}
