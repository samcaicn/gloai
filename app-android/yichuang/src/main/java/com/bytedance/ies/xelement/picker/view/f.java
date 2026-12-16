package com.bytedance.ies.xelement.picker.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.picker.view.WheelView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: WheelSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private View a;
    private List<List<String>> c;
    private com.bytedance.ies.xelement.picker.e.g e;
    private com.bytedance.ies.xelement.picker.c.b f;
    private List<WheelView> b = new ArrayList();
    private List<Integer> d = new ArrayList();

    public void a(com.bytedance.ies.xelement.picker.e.g gVar) {
        this.e = (com.bytedance.ies.xelement.picker.e.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.ies.xelement.picker.e.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(List<List<String>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            this.c = null;
            this.b.clear();
            if (ZeusTransformUtils.instanceOf(this.a, ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(this.a, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeAllViews();
                return;
            }
            return;
        }
        List<List<String>> list3 = this.c;
        if (list3 == null) {
            this.c = new ArrayList();
        } else {
            list3.clear();
        }
        this.c.addAll(list2);
        for (final int i = 0; i < list2.size(); i++) {
            List list4 = (List) ZeusTransformUtils.preCheckCast(list2.get(i), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list4 == null) {
                throw new IllegalArgumentException("items can not be null");
            }
            while (this.b.size() <= i) {
                WheelView a = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                a.setOnItemSelectedListener(new com.bytedance.ies.xelement.picker.e.f() { // from class: com.bytedance.ies.xelement.picker.view.f.1
                    @Override // com.bytedance.ies.xelement.picker.e.f
                    public void a(int i2) {
                        f.this.d.set(i, Integer.valueOf(i2));
                        ArrayList arrayList = new ArrayList(f.this.d);
                        if (f.this.e != null) {
                            f.this.e.a(arrayList, i, Integer.valueOf(i2));
                        }
                    }
                });
                if (ZeusTransformUtils.instanceOf(this.a, ViewGroup.class)) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(this.a, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).addView(a);
                }
                this.b.add(a);
            }
            ((WheelView) ZeusTransformUtils.preCheckCast(this.b.get(i), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setAdapter(new com.bytedance.ies.xelement.picker.a.a(list4));
        }
        if (this.d.size() != this.c.size()) {
            b((List<Integer>) null);
        }
    }

    private WheelView a(Context context) {
        WheelView wheelView = new WheelView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        wheelView.setLocalizeAdapter(this.f.L);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        wheelView.setLayoutParams(layoutParams);
        return wheelView;
    }

    public List<Integer> a() {
        return new ArrayList(this.d);
    }

    public void b(List<Integer> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c == null) {
            this.d.clear();
            return;
        }
        if (list2 == null) {
            list2 = new ArrayList();
            for (int i = 0; i < this.c.size(); i++) {
                list2.add(0);
            }
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                throw new IllegalArgumentException("index can not be null");
            }
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            WheelView wheelView = (WheelView) ZeusTransformUtils.preCheckCast(this.b.get(i2), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (i2 < list2.size()) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(list2.get(i2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                List<List<String>> list3 = this.c;
                if (list3 != null && i2 < list3.size() && intValue < ((List) ZeusTransformUtils.preCheckCast(this.c.get(i2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).size()) {
                    wheelView.setCurrentIndex(intValue);
                } else {
                    list2.set(i2, 0);
                    wheelView.setCurrentIndex(0);
                }
            } else {
                wheelView.setCurrentIndex(0);
            }
        }
        this.d.clear();
        this.d.addAll(list2);
    }

    public f(View view) {
        this.a = view;
    }

    public void a(com.bytedance.ies.xelement.picker.c.b bVar) {
        this.f = bVar;
    }

    public void a(int i) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTextSize(i);
        }
    }

    public void c(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            WheelView wheelView = (WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = null;
            if (list2 != null && !list2.isEmpty()) {
                str = (String) ZeusTransformUtils.preCheckCast(list2.remove(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            wheelView.setLabel(str);
        }
    }

    public void d(List<Integer> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            WheelView wheelView = (WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Integer num = null;
            if (list2 != null && !list2.isEmpty()) {
                num = (Integer) ZeusTransformUtils.preCheckCast(list2.remove(0), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (num != null) {
                wheelView.setTextXOffset(num.intValue());
            }
        }
    }

    public void a(boolean z) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setCyclic(z);
        }
    }

    public void e(List<Boolean> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            WheelView wheelView = (WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Boolean bool = null;
            if (list2 != null && !list2.isEmpty()) {
                bool = (Boolean) ZeusTransformUtils.preCheckCast(list2.remove(0), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (bool != null) {
                wheelView.setCyclic(bool.booleanValue());
            } else {
                wheelView.setCyclic(false);
            }
        }
    }

    public void a(Typeface typeface) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTypeface(typeface);
        }
    }

    public void b(int i) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setItemsVisibleCount(i);
        }
    }

    public void b(boolean z) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setAlphaGradient(z);
        }
    }

    public void c(int i) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setDividerColor(i);
        }
    }

    public void a(WheelView.b bVar) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setDividerType(bVar);
        }
    }

    public void d(int i) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTextColorCenter(i);
        }
    }

    public void e(int i) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTextColorOut(i);
        }
    }

    public void c(boolean z) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z);
        }
    }

    public void a(float f) {
        Iterator<WheelView> it = this.b.iterator();
        while (it.hasNext()) {
            ((WheelView) ZeusTransformUtils.preCheckCast(it.next(), WheelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setLineSpacingMultiplier(f);
        }
    }
}
