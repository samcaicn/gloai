package com.facebook.imagepipeline;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: SizeDeterminer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    static Integer a;
    boolean b;
    private final WeakReference<View> c;
    private final List<b> d = new ArrayList();
    private ViewTreeObserverOnPreDrawListenerC0126a e;

    private boolean a(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    public a(View view) {
        this.c = new WeakReference<>(view);
    }

    private static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            Display defaultDisplay = ((WindowManager) ZeusTransformUtils.preCheckCast(h.a((WindowManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("window"), WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            a = Integer.valueOf(Math.max(point.x, point.y));
        }
        return a.intValue();
    }

    private void a(int i, int i2) {
        Iterator it = new ArrayList(this.d).iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, i2);
        }
    }

    void a() {
        View b;
        if (this.d.isEmpty() || (b = b()) == null) {
            return;
        }
        int b2 = b(b);
        int a2 = a(b);
        if (b(b2, a2)) {
            a(b2, a2);
            c();
        }
    }

    public View b() {
        return (View) ZeusTransformUtils.preCheckCast(this.c.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View b = b();
        if (b == null) {
            return;
        }
        int b2 = b(b);
        int a2 = a(b);
        if (b(b2, a2)) {
            bVar2.a(b2, a2);
            return;
        }
        if (!this.d.contains(bVar2)) {
            this.d.add(bVar2);
        }
        if (this.e == null) {
            ViewTreeObserver viewTreeObserver = b.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC0126a viewTreeObserverOnPreDrawListenerC0126a = new ViewTreeObserverOnPreDrawListenerC0126a(this);
            this.e = viewTreeObserverOnPreDrawListenerC0126a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0126a);
        }
    }

    public void b(b bVar) {
        this.d.remove((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void c() {
        View b = b();
        if (b != null) {
            ViewTreeObserver viewTreeObserver = b.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.e);
            }
        }
        this.e = null;
        this.d.clear();
    }

    private boolean b(int i, int i2) {
        return a(i) && a(i2);
    }

    private int a(View view) {
        int paddingTop = view.getPaddingTop() + view.getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return a(view.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop, view);
    }

    private int b(View view) {
        int paddingLeft = view.getPaddingLeft() + view.getPaddingRight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft, view);
    }

    private int a(int i, int i2, int i3, View view) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        if (this.b && view.isLayoutRequested()) {
            return 0;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        if (view.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        if (Log.isLoggable("SizeDeterminer", 4)) {
            Log.i("SizeDeterminer", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        return a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SizeDeterminer.java */
    /* renamed from: com.facebook.imagepipeline.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ViewTreeObserverOnPreDrawListenerC0126a implements ViewTreeObserver.OnPreDrawListener {
        private final WeakReference<a> a;

        ViewTreeObserverOnPreDrawListenerC0126a(a aVar) {
            this.a = new WeakReference<>(aVar);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (Log.isLoggable("SizeDeterminer", 2)) {
                Log.v("SizeDeterminer", "OnGlobalLayoutListener called attachStateListener=" + this);
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null) {
                return true;
            }
            aVar.a();
            return true;
        }
    }
}
