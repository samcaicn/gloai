package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: AppearEventCourierImplV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements d {
    private final com.lynx.tasm.c a;
    private final Handler b;
    private final a c;
    private final RecyclerView d;
    private final HashSet<b> e = new HashSet<>();
    private final Rect f;
    private final int[] g;
    private final Rect h;
    private long i;

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void a(h hVar) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void b(h hVar) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void c(h hVar) {
    }

    public c(com.lynx.tasm.c cVar, RecyclerView recyclerView) {
        Rect rect = new Rect();
        this.f = rect;
        this.g = new int[2];
        this.h = new Rect();
        this.i = 0L;
        DisplayMetrics a2 = DisplayMetricsHolder.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(recyclerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        rect.set(0, 0, a2.widthPixels, a2.heightPixels);
        this.a = cVar;
        this.b = new Handler(Looper.getMainLooper());
        this.c = new a();
        this.d = recyclerView;
        recyclerView.addOnScrollListener(new C0158c());
        b();
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void a() {
        a(false);
    }

    private void b() {
        ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
        viewTreeObserver.addOnDrawListener(new ViewTreeObserver.OnDrawListener() { // from class: com.lynx.tasm.behavior.ui.list.c.1
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public void onDraw() {
                c.this.a(false);
            }
        });
        viewTreeObserver.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.lynx.tasm.behavior.ui.list.c.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                c.this.a(false);
            }
        });
    }

    private void a(String str, b bVar) {
        if (UIList.f) {
            LLog.c("UIList", "sendNodeEvent " + str + "  " + bVar.b + " " + bVar.c);
        }
        com.lynx.tasm.b.g a2 = com.lynx.tasm.b.g.a(bVar.a, str);
        a2.a("position", Integer.valueOf(bVar.b));
        a2.a(Api.KEY_ENCRYPT_RESP_KEY, bVar.c);
        this.a.a(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - this.i >= 200) {
            this.i = currentTimeMillis;
            this.b.removeCallbacks(this.c);
            long nanoTime = System.nanoTime();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.d.getChildCount(); i++) {
                View childAt = this.d.getChildAt(i);
                h hVar = (h) ZeusTransformUtils.preCheckCast(this.d.getChildViewHolder(childAt), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                UIComponent b2 = hVar.b();
                if (((b2 == null || b2.getEvents() == null) ? false : b2.getEvents().containsKey("nodeappear") | b2.getEvents().containsKey("nodedisappear")) && a(childAt)) {
                    b bVar = new b(hVar.b().getSign(), hVar.getLayoutPosition(), hVar.b().a());
                    hashSet.add(bVar);
                    if (!this.e.contains(bVar)) {
                        arrayList.add(bVar);
                    }
                }
            }
            this.e.removeAll(hashSet);
            Iterator<b> it = this.e.iterator();
            while (it.hasNext()) {
                a("nodedisappear", (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.e.clear();
            this.e.addAll(hashSet);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                a("nodeappear", (b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (UIList.f) {
                LLog.c("UIList", "onListContentChange time " + ((System.nanoTime() - nanoTime) / 1000) + " us");
            }
            if (z) {
                return;
            }
            this.b.postDelayed(this.c, 200L);
        }
    }

    private boolean a(View view) {
        this.h.set(0, 0, view.getWidth(), view.getHeight());
        view.getLocationOnScreen(this.g);
        Rect rect = this.h;
        int[] iArr = this.g;
        rect.offset(iArr[0], iArr[1]);
        return this.h.intersect(this.f);
    }

    /* compiled from: AppearEventCourierImplV2.java */
    /* renamed from: com.lynx.tasm.behavior.ui.list.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class C0158c extends RecyclerView.OnScrollListener {
        private C0158c() {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            c.this.a(false);
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                c.this.a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppearEventCourierImplV2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppearEventCourierImplV2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b {
        int a;
        int b;
        String c;

        public b(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
                return false;
            }
            b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return bVar.a == this.a && bVar.b == this.b && TextUtils.equals(bVar.c, this.c);
        }

        public int hashCode() {
            return this.a << (this.b + 16);
        }
    }
}
