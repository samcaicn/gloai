package com.lynx.tasm.behavior.ui.list;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.n;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ListEventManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends RecyclerView.OnScrollListener {
    private final com.lynx.tasm.c b;
    private final RecyclerView c;
    private final UIList k;
    private int d = 0;
    private int e = 200;
    private int f = 50;
    private int g = 50;
    private int h = 0;
    private int i = 0;
    private long j = 0;
    private boolean l = true;
    private int m = 0;
    private int n = 1;
    boolean a = false;

    private boolean a(int i) {
        return (i & 1) != 0;
    }

    private boolean b(int i) {
        return (i & 2) != 0;
    }

    private boolean c(int i) {
        return (i & 4) != 0;
    }

    private boolean d(int i) {
        return (i & 8) != 0;
    }

    public e(com.lynx.tasm.c cVar, RecyclerView recyclerView, UIList uIList) {
        this.b = cVar;
        this.c = recyclerView;
        recyclerView.addOnScrollListener(this);
        this.k = uIList;
    }

    public void a(Map<String, com.lynx.tasm.b.a> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = 0;
        if (map2 == null) {
            return;
        }
        this.d = map2.containsKey("scroll") ? this.d | 1 : this.d;
        this.d = map2.containsKey("scrolltoupper") ? this.d | 2 : this.d;
        this.d = map2.containsKey("scrolltolower") ? this.d | 4 : this.d;
        this.d = map2.containsKey("scrollstatechange") ? this.d | 8 : this.d;
        this.d = map2.containsKey("layoutcomplete") ? this.d | 16 : this.d;
    }

    public boolean a() {
        return (this.d & 16) != 0;
    }

    public void a(JavaOnlyArray javaOnlyArray) {
        if (a()) {
            com.lynx.tasm.b.c cVar = new com.lynx.tasm.b.c(this.k.getSign(), "layoutcomplete");
            cVar.a("timestamp", Long.valueOf(new Date().getTime()));
            cVar.a("cells", javaOnlyArray);
            this.b.a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.lynx.react.bridge.a aVar) {
        this.f = a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 50);
        this.h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(com.lynx.react.bridge.a aVar) {
        this.g = a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 50);
        this.i = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(com.lynx.react.bridge.a aVar) {
        this.h = a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        this.f = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(com.lynx.react.bridge.a aVar) {
        this.i = a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
        this.g = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(com.lynx.react.bridge.a aVar) {
        this.e = a((com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 200);
    }

    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.m += i2;
        if (System.currentTimeMillis() - this.j > this.e) {
            a("scroll", 1, 0, this.m, i, i2);
            this.j = System.currentTimeMillis();
        }
        int c = c();
        boolean z = a(c) && !a(this.n);
        boolean z2 = c(c) && !c(this.n);
        boolean z3 = b(c) && !b(this.n);
        boolean z4 = d(c) && !d(this.n);
        if (i2 < 0 && (z || z2)) {
            a("scrolltoupper", 2, 0, this.m, 0, 0);
        } else if (i2 > 0 && (z3 || z4)) {
            a("scrolltolower", 4, 0, this.m, 0, 0);
        }
        this.n = c;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        this.k.recognizeGesturere();
        if (i == 0) {
            a(1, "scrollstatechange");
            if (this.k.isEnableScrollMonitor()) {
                ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().b(new n.b(recyclerView, this.k.getTagName(), this.k.getScrollMonitorTag()));
            }
            this.k.notifyScrollStateChanged(0);
            return;
        }
        if (i == 1) {
            this.l = false;
            a(2, "scrollstatechange");
            if (this.k.isEnableScrollMonitor()) {
                ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().a(new n.b(recyclerView, this.k.getTagName(), this.k.getScrollMonitorTag()));
            }
            this.k.notifyScrollStateChanged(1);
            return;
        }
        if (i != 2) {
            return;
        }
        a(3, "scrollstatechange");
        if (this.k.isEnableScrollMonitor()) {
            ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().c(new n.b(recyclerView, this.k.getTagName(), this.k.getScrollMonitorTag()));
        }
        this.k.notifyScrollStateChanged(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2) {
        if (this.l || i2 != 0) {
            return;
        }
        if (i > 0) {
            a("scrolltolower", 4, 0, this.m, 0, 0);
            this.l = true;
        } else if (i < 0) {
            this.m = 0;
            a("scrolltoupper", 2, 0, 0, 0, 0);
            this.l = true;
        }
    }

    private int c() {
        int i;
        RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
        int childCount = this.c.getChildCount();
        int itemCount = layoutManager.getItemCount();
        int paddingTop = layoutManager.getPaddingTop();
        int height = layoutManager.getHeight() - layoutManager.getPaddingBottom();
        int i2 = this.h;
        if (i2 > 0 || this.i > 0) {
            int i3 = (itemCount - this.i) - 1;
            int i4 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            int i5 = Integer.MIN_VALUE;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.c.getChildAt(i6);
                int childLayoutPosition = this.c.getChildLayoutPosition(childAt);
                int decoratedTop = layoutManager.getDecoratedTop(childAt);
                if (layoutManager.getDecoratedBottom(childAt) > paddingTop) {
                    i4 = Math.min(childLayoutPosition, i4);
                }
                if (decoratedTop < height) {
                    i5 = Math.max(childLayoutPosition, i5);
                }
            }
            i = i4 < i2 ? 4 : 0;
            if (i5 > i3) {
                i |= 8;
            }
        } else {
            i = 0;
        }
        boolean z = this.c.findViewHolderForLayoutPosition(0) != null;
        boolean z2 = this.c.findViewHolderForLayoutPosition(itemCount - 1) != null;
        if (!z && !z2) {
            return i;
        }
        int i7 = Integer.MIN_VALUE;
        int i8 = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = this.c.getChildAt(i9);
            i8 = Math.min(layoutManager.getDecoratedTop(childAt2), i8);
            i7 = Math.max(layoutManager.getDecoratedBottom(childAt2), i7);
        }
        if (z) {
            if (i8 == paddingTop) {
                this.m = 0;
            }
            if (i8 > paddingTop - this.f) {
                int i10 = i | 1;
                if (this.h > 0) {
                    i10 &= -5;
                }
                i = i10;
            }
        }
        if (!z2 || i7 >= height + this.g) {
            return i;
        }
        int i11 = i | 2;
        return this.i > 0 ? i11 & (-9) : i11;
    }

    private void a(String str, int i, int i2, int i3, int i4, int i5) {
        if ((i & this.d) != 0) {
            com.lynx.tasm.b.g a = com.lynx.tasm.b.g.a(this.k.getSign(), str);
            a.a(i2, i3, i4, i5, this.a ? b() : null);
            this.b.a(a);
        }
    }

    private void a(int i, String str) {
        if ((this.d & 8) == 0) {
            return;
        }
        com.lynx.tasm.b.g a = com.lynx.tasm.b.g.a(this.k.getSign(), str);
        a.a(i, this.a ? b() : null);
        this.b.a(a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JavaOnlyArray b() {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        if (DisplayMetricsHolder.b() == null) {
            return javaOnlyArray;
        }
        ArrayList arrayList = new ArrayList();
        RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            int findLastVisibleItemPosition = ((LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).findLastVisibleItemPosition();
            for (int findFirstVisibleItemPosition = r2.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                arrayList.add(Integer.valueOf(findFirstVisibleItemPosition));
            }
        } else if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int[] findFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions((int[]) null);
            int[] findLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions((int[]) null);
            int i = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            int i2 = Integer.MIN_VALUE;
            for (int i3 : findFirstVisibleItemPositions) {
                arrayList.add(Integer.valueOf(i3));
                i2 = Math.max(i2, i3);
            }
            for (int i4 : findLastVisibleItemPositions) {
                arrayList.add(Integer.valueOf(i4));
                i = Math.min(i, i4);
            }
            while (true) {
                i2++;
                if (i2 >= i) {
                    break;
                }
                arrayList.add(Integer.valueOf(i2));
            }
            Collections.sort(arrayList);
        }
        float f = DisplayMetricsHolder.b().density;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            h hVar = (h) ZeusTransformUtils.preCheckCast(this.c.findViewHolderForLayoutPosition(intValue), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (hVar != null && hVar.b() != null) {
                View view = hVar.itemView;
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                javaOnlyMap.put("id", hVar.b().getIdSelector());
                javaOnlyMap.put("position", Integer.valueOf(intValue));
                javaOnlyMap.put("top", Float.valueOf(view.getTop() / f));
                javaOnlyMap.put("bottom", Float.valueOf(view.getBottom() / f));
                javaOnlyMap.put("left", Float.valueOf(view.getLeft() / f));
                javaOnlyMap.put("right", Float.valueOf(view.getRight() / f));
                javaOnlyArray.add(javaOnlyMap);
            }
        }
        return javaOnlyArray;
    }

    public static int a(com.lynx.react.bridge.a aVar, int i) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableType type = aVar2.getType();
        if (type != ReadableType.String) {
            return (type == ReadableType.Int || type == ReadableType.Number || type == ReadableType.Long) ? aVar2.d() : i;
        }
        try {
            return Integer.parseInt(aVar2.f());
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return i;
        }
    }

    public static boolean a(com.lynx.react.bridge.a aVar, boolean z) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return z;
        }
        ReadableType type = aVar2.getType();
        if (type == ReadableType.String) {
            return Boolean.parseBoolean(aVar2.f());
        }
        return (type == ReadableType.Int || type == ReadableType.Number || type == ReadableType.Long) ? aVar2.d() != 0 : type == ReadableType.Boolean ? aVar2.b() : z;
    }

    public static String a(com.lynx.react.bridge.a aVar, String str) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return str;
        }
        ReadableType type = aVar2.getType();
        if (type == ReadableType.String) {
            return aVar2.f();
        }
        return (type == ReadableType.Int || type == ReadableType.Number || type == ReadableType.Long) ? String.valueOf(aVar2.d()) : str;
    }
}
