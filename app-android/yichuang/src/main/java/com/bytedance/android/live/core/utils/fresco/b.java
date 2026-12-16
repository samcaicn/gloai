package com.bytedance.android.live.core.utils.fresco;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoViewCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {
    public static void a(View view, View.OnAttachStateChangeListener onAttachStateChangeListener) {
        a.a(view, (View.OnAttachStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onAttachStateChangeListener, View.OnAttachStateChangeListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: FrescoViewCompat.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        private View f3663a;

        /* renamed from: b, reason: collision with root package name */
        private View.OnAttachStateChangeListener f3664b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3665c;
        private boolean d;

        static /* synthetic */ void a(View view, View.OnAttachStateChangeListener onAttachStateChangeListener) {
            b(view, (View.OnAttachStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onAttachStateChangeListener, View.OnAttachStateChangeListener.class, "com.byted.broadcast.lite"));
        }

        private static void b(View view, View.OnAttachStateChangeListener onAttachStateChangeListener) {
            new a(view, (View.OnAttachStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onAttachStateChangeListener, View.OnAttachStateChangeListener.class, "com.byted.broadcast.lite"));
        }

        a(View view, View.OnAttachStateChangeListener onAttachStateChangeListener) {
            View.OnAttachStateChangeListener onAttachStateChangeListener2 = (View.OnAttachStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onAttachStateChangeListener, View.OnAttachStateChangeListener.class, "com.byted.broadcast.lite");
            this.f3663a = view;
            this.f3664b = onAttachStateChangeListener2;
            boolean a2 = a(view);
            this.f3665c = a2;
            this.d = false;
            if (a2) {
                this.f3663a.getViewTreeObserver().addOnPreDrawListener(this);
            }
            this.f3663a.addOnAttachStateChangeListener(this);
            update();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (this.f3665c) {
                return;
            }
            this.f3665c = true;
            this.f3663a.getViewTreeObserver().addOnPreDrawListener(this);
            update();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (this.f3665c) {
                this.f3665c = false;
                this.f3663a.getViewTreeObserver().removeOnPreDrawListener(this);
                update();
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            update();
            return true;
        }

        private void update() {
            boolean a2 = a();
            if (this.d != a2) {
                this.d = a2;
                if (a2) {
                    this.f3664b.onViewAttachedToWindow(this.f3663a);
                } else {
                    this.f3664b.onViewDetachedFromWindow(this.f3663a);
                }
            }
        }

        private boolean a() {
            if (!this.f3665c) {
                return false;
            }
            View view = this.f3663a;
            while (true) {
                ViewParent parent = view.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
                    break;
                }
                view = (View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite");
            }
            return view == this.f3663a.getRootView();
        }

        private boolean a(View view) {
            if (Build.VERSION.SDK_INT >= 19) {
                return view.isAttachedToWindow();
            }
            return view.getWindowToken() != null;
        }
    }
}
