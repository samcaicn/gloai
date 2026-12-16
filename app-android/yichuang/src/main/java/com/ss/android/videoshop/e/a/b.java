package com.ss.android.videoshop.e.a;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.videoshop.b.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: BaseVideoLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class b implements WeakHandler.IHandler, com.ss.android.videoshop.e.a, Comparable<b> {
    private com.ss.android.videoshop.e.b b;
    private Map<ViewGroup, List<View>> c = new HashMap();
    protected WeakHandler a = new WeakHandler(this);

    public List<Pair<View, RelativeLayout.LayoutParams>> a(Context context, LayoutInflater layoutInflater) {
        return null;
    }

    public Map<View, RelativeLayout.LayoutParams> a(Context context) {
        return null;
    }

    @Override // com.ss.android.videoshop.e.a
    public boolean a(k kVar) {
        return false;
    }

    public void g() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        List<Pair<View, RelativeLayout.LayoutParams>> a = a(context, b(context));
        if (a != null && !a.isEmpty()) {
            Iterator<Pair<View, RelativeLayout.LayoutParams>> it = a.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                if (pair != null) {
                    a((View) ZeusTransformUtils.preCheckCast(pair.first, View.class, "com.byted.broadcast.lite"), i(), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(pair.second, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
            }
            return;
        }
        Map<View, RelativeLayout.LayoutParams> a2 = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (a2 == null || a2.isEmpty()) {
            return;
        }
        Iterator it2 = new HashMap(a2).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            a((View) ZeusTransformUtils.preCheckCast(entry.getKey(), View.class, "com.byted.broadcast.lite"), i(), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(entry.getValue(), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    public com.ss.android.videoshop.e.b h() {
        return this.b;
    }

    public void a(View view, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        List<View> linkedList;
        if (view == null || viewGroup == null || view.getParent() != null || h() == null) {
            return;
        }
        int a = a(a(viewGroup), viewGroup) + 1;
        if (a < 0) {
            a = h().a(this, viewGroup);
        }
        if (a >= 0) {
            if (layoutParams != null) {
                viewGroup.addView(view, a, layoutParams);
            } else {
                viewGroup.addView(view, a);
            }
            if (this.c.containsKey(viewGroup)) {
                linkedList = (List) ZeusTransformUtils.preCheckCast(this.c.get(viewGroup), List.class, "com.byted.broadcast.lite");
            } else {
                linkedList = new LinkedList<>();
            }
            if (linkedList != null) {
                linkedList.add(0, view);
                this.c.put(viewGroup, linkedList);
            }
        }
    }

    @Override // com.ss.android.videoshop.e.a
    public View a(ViewGroup viewGroup) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.c.get(viewGroup), List.class, "com.byted.broadcast.lite");
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (View) ZeusTransformUtils.preCheckCast(list.get(0), View.class, "com.byted.broadcast.lite");
    }

    public int a(View view, ViewGroup viewGroup) {
        if (view == null || viewGroup == null) {
            return -2;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (view == viewGroup.getChildAt(i)) {
                return i;
            }
        }
        return -2;
    }

    public ViewGroup i() {
        com.ss.android.videoshop.e.b h = h();
        if (h != null) {
            return h.a();
        }
        return null;
    }

    public Context getContext() {
        if (h() != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h().getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public LayoutInflater b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        return LayoutInflater.from(context2);
    }
}
