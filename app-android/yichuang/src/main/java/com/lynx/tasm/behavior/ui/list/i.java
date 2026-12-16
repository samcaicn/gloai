package com.lynx.tasm.behavior.ui.list;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.list.h;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;

/* compiled from: UIListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends RecyclerView.Adapter<h> {
    JavaOnlyArray c;
    private final UIList f;
    private JavaOnlyArray g;
    private JavaOnlyArray h;
    private JavaOnlyArray i;
    private JavaOnlyArray j;
    private JavaOnlyArray k;
    private final com.lynx.tasm.behavior.ui.list.a n;
    boolean a = false;
    boolean b = false;
    private int m = 0;
    private final HashMap<String, Integer> d = new HashMap<>();
    private final HashMap<Long, h> e = new HashMap<>();
    private final a l = new a();

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((h) ZeusTransformUtils.preCheckCast(viewHolder, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        a((h) ZeusTransformUtils.preCheckCast(viewHolder, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a((h) ZeusTransformUtils.preCheckCast(viewHolder, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        b((h) ZeusTransformUtils.preCheckCast(viewHolder, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public i(UIList uIList, com.lynx.tasm.behavior.ui.list.a aVar) {
        this.f = uIList;
        this.n = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        JavaOnlyArray javaOnlyArray = this.c;
        boolean z = (javaOnlyArray == null || this.g == null || javaOnlyArray.size() != this.g.size()) ? false : true;
        JavaOnlyMap a2 = this.f.a();
        if (a2 == null || a2.isEmpty()) {
            return;
        }
        this.g = a2.getArray("fullspan");
        this.c = a2.getArray("viewTypes");
        this.h = a2.getArray("stickyTop");
        this.i = a2.getArray("stickyBottom");
        this.j = a2.getArray("estimatedHeight");
        this.k = a2.getArray("estimatedHeightPx");
        boolean z2 = a2.getBoolean("diffable");
        this.a = a2.getBoolean("newarch");
        c();
        if (!z && z2 && this.b) {
            this.l.update(a2.getMap("diffResult"));
            this.l.a();
        } else {
            notifyDataSetChanged();
        }
    }

    private void c() {
        for (int i = 0; i < this.c.size(); i++) {
            String string = this.c.getString(i);
            if (!this.d.containsKey(string)) {
                HashMap<String, Integer> hashMap = this.d;
                hashMap.put(string, Integer.valueOf(hashMap.size()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        long sign = this.f.getSign() << 32;
        int i = this.m;
        this.m = i + 1;
        return sign + i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public h onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (UIList.f) {
            LLog.c("UIList", "Adapter onCreateViewHolder " + i);
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        h.a aVar = new h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        aVar.setLayoutParams(layoutParams);
        return new h(aVar);
    }

    public void a(h hVar, int i, List<Object> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a) {
            if (!list2.isEmpty()) {
                i = ((Integer) ZeusTransformUtils.preCheckCast((Integer) ZeusTransformUtils.preCheckCast(list2.get(list2.size() - 1), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            }
            b(hVar, Integer.valueOf(i).intValue());
            return;
        }
        if (list2.isEmpty()) {
            a(hVar, i);
            return;
        }
        if (hVar.b() == null) {
            return;
        }
        long b = b();
        Integer num = (Integer) ZeusTransformUtils.preCheckCast((Integer) ZeusTransformUtils.preCheckCast(list2.get(list2.size() - 1), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e.put(Long.valueOf(b), hVar);
        this.n.b(hVar);
        hVar.a.a = 1;
        this.f.a(hVar.b(), num.intValue(), b);
        this.n.a(hVar);
        JavaOnlyArray javaOnlyArray = this.k;
        if (javaOnlyArray != null && javaOnlyArray.size() > i) {
            hVar.a((int) com.lynx.tasm.utils.h.a(((Integer) ZeusTransformUtils.preCheckCast(this.k.get(i), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
        }
        JavaOnlyArray javaOnlyArray2 = this.j;
        if (javaOnlyArray2 == null || javaOnlyArray2.size() <= i) {
            return;
        }
        hVar.a(((Integer) ZeusTransformUtils.preCheckCast(this.j.get(i), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
    }

    public void a(h hVar, int i) {
        if (UIList.f) {
            LLog.c("UIList", "Adapter onBindViewHolder " + i);
        }
        if (this.a) {
            b(hVar, i);
            return;
        }
        long b = b();
        this.e.put(Long.valueOf(b), hVar);
        if (hVar.b() == null) {
            UIComponent uIComponent = (UIComponent) ZeusTransformUtils.preCheckCast(this.f.a(i, b), UIComponent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (uIComponent != null) {
                hVar.a(uIComponent);
                this.n.c(hVar);
            }
        } else {
            hVar.a.a = 1;
            this.f.a(hVar.b(), i, b);
        }
        JavaOnlyArray javaOnlyArray = this.k;
        if (javaOnlyArray != null && javaOnlyArray.size() > i) {
            hVar.a((int) com.lynx.tasm.utils.h.a(((Integer) ZeusTransformUtils.preCheckCast(this.k.get(i), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
        }
        JavaOnlyArray javaOnlyArray2 = this.j;
        if (javaOnlyArray2 == null || javaOnlyArray2.size() <= i) {
            return;
        }
        hVar.a(((Integer) ZeusTransformUtils.preCheckCast(this.j.get(i), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
    }

    public void a(h hVar) {
        if (this.a && hVar.b() == null) {
            b(hVar, hVar.getAdapterPosition());
        }
        this.n.a(hVar);
        int adapterPosition = hVar.getAdapterPosition();
        boolean z = true;
        int itemCount = (getItemCount() - hVar.getAdapterPosition()) - 1;
        if (itemCount != 0 && (itemCount >= this.f.a || e(adapterPosition) != -1)) {
            z = false;
        }
        if (!z) {
            hVar.a.b = this.f.b;
        } else {
            hVar.a.b = 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(hVar.itemView.getLayoutParams(), RecyclerView.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class)) {
            ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setFullSpan(a(adapterPosition));
        }
    }

    public void b(h hVar) {
        this.n.b(hVar);
        if (this.a) {
            c(hVar);
        }
    }

    public int getItemCount() {
        JavaOnlyArray javaOnlyArray = this.c;
        if (javaOnlyArray != null) {
            return javaOnlyArray.size();
        }
        return 0;
    }

    public int getItemViewType(int i) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.d.get(this.c.getString(i)), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public long getItemId(int i) {
        if (hasStableIds()) {
            return i;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        if (UIList.f) {
            LLog.c("UIList", "Adapter onLayoutFinish " + (65535 & j));
        }
        h hVar = (h) ZeusTransformUtils.preCheckCast(this.e.remove(Long.valueOf(j)), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar == null) {
            return;
        }
        UIComponent b = hVar.b();
        if (b != null) {
            b.setTop(0);
            b.setLeft(0);
            b.requestLayout();
            boolean z = b.getWidth() != hVar.itemView.getWidth();
            boolean z2 = b.getHeight() != hVar.itemView.getHeight();
            if (z || z2) {
                hVar.itemView.requestLayout();
            }
            if (UIList.f) {
                LLog.c("UIList", String.format("UIComponent layout finish, position %d (w %d, h %d)", Integer.valueOf(hVar.getAdapterPosition()), Integer.valueOf(b.getWidth()), Integer.valueOf(b.getHeight())));
            }
        }
        hVar.a.a = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i) {
        return this.g.contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(int i) {
        return this.h.contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(int i) {
        return this.i.contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d(int i) {
        for (int size = this.g.size() - 1; size >= 0; size--) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.g.get(size), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num.intValue() <= i) {
                return num.intValue();
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e(int i) {
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.g.get(i2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num.intValue() >= i) {
                return num.intValue();
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UIListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a {
        private ReadableArray b;
        private ReadableArray c;
        private ReadableArray d;
        private ReadableArray e;
        private ReadableArray f;
        private ReadableArray g;

        private a() {
        }

        void update(ReadableMap readableMap) {
            ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = readableMap2.getArray("insertions");
            this.c = readableMap2.getArray("removals");
            this.d = readableMap2.getArray("updateFrom");
            this.e = readableMap2.getArray("updateTo");
            this.f = readableMap2.getArray("moveFrom");
            this.g = readableMap2.getArray("moveTo");
            if (this.b.size() > 0 || this.c.size() > 0 || this.d.size() > 0 || this.e.size() > 0 || this.f.size() > 0 || this.g.size() > 0) {
                i.this.b = false;
            }
        }

        void a() {
            for (int i = 0; i < this.d.size(); i++) {
                i.this.notifyItemChanged(this.d.getInt(i), Integer.valueOf(this.e.getInt(i)));
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                i.this.notifyItemMoved(this.f.getInt(i2), this.g.getInt(i2));
            }
            for (int size = this.c.size() - 1; size >= 0; size--) {
                i.this.notifyItemRemoved(this.c.getInt(size));
            }
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                i.this.notifyItemInserted(this.b.getInt(i3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View] */
    public void b(h hVar, int i) {
        long b = b();
        this.e.put(Long.valueOf(b), hVar);
        UIComponent uIComponent = (UIComponent) ZeusTransformUtils.preCheckCast(this.f.b(i, b), UIComponent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uIComponent == null || ViewCompat.isAttachedToWindow((View) uIComponent.getView())) {
            this.e.remove(Long.valueOf(b));
            return;
        }
        if (uIComponent != hVar.b()) {
            if (((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(uIComponent.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent() != null) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(((com.lynx.tasm.behavior.ui.view.a) ZeusTransformUtils.preCheckCast(uIComponent.getView(), com.lynx.tasm.behavior.ui.view.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(uIComponent.getView());
            }
            c(hVar);
            hVar.a(uIComponent);
            this.n.c(hVar);
        }
        ViewGroup.LayoutParams layoutParams = hVar.itemView.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class)) {
            ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setFullSpan(a(i));
        }
        JavaOnlyArray javaOnlyArray = this.k;
        if (javaOnlyArray != null && javaOnlyArray.size() > i) {
            hVar.a((int) com.lynx.tasm.utils.h.a(((Integer) ZeusTransformUtils.preCheckCast(this.k.get(i), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
        }
        JavaOnlyArray javaOnlyArray2 = this.j;
        if (javaOnlyArray2 == null || javaOnlyArray2.size() <= i) {
            return;
        }
        hVar.a(((Integer) ZeusTransformUtils.preCheckCast(this.j.get(i), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
    }

    void c(h hVar) {
        UIComponent b = hVar.b();
        if (b != null) {
            hVar.a();
            this.f.b(b);
        }
    }
}
