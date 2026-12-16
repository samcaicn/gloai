package com.lynx.tasm.behavior.ui;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: ViewGroupDrawingOrderHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    private final ViewGroup a;
    private int b = 0;
    private int[] c;

    public h(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public void a(View view) {
        if (UIGroup.getViewZIndex(view) != null) {
            this.b++;
        }
        this.c = null;
    }

    public void b(View view) {
        if (UIGroup.getViewZIndex(view) != null) {
            this.b--;
        }
        this.c = null;
    }

    public boolean a() {
        return this.b > 0;
    }

    public int a(int i, int i2) {
        if (this.c == null) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i; i3++) {
                arrayList.add(this.a.getChildAt(i3));
            }
            Collections.sort(arrayList, new Comparator<View>() { // from class: com.lynx.tasm.behavior.ui.h.1
                @Override // java.util.Comparator
                public /* synthetic */ int compare(View view, View view2) {
                    return a((View) ZeusTransformUtils.preCheckCast(view, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (View) ZeusTransformUtils.preCheckCast(view2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public int a(View view, View view2) {
                    Integer viewZIndex = UIGroup.getViewZIndex(view);
                    if (viewZIndex == null) {
                        viewZIndex = r0;
                    }
                    Integer viewZIndex2 = UIGroup.getViewZIndex(view2);
                    return viewZIndex.intValue() - (viewZIndex2 != null ? viewZIndex2 : 0).intValue();
                }
            });
            this.c = new int[i];
            for (int i4 = 0; i4 < i; i4++) {
                this.c[i4] = this.a.indexOfChild((View) ZeusTransformUtils.preCheckCast(arrayList.get(i4), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        return this.c[i2];
    }

    public void update() {
        this.b = 0;
        for (int i = 0; i < this.a.getChildCount(); i++) {
            if (UIGroup.getViewZIndex(this.a.getChildAt(i)) != null) {
                this.b++;
            }
        }
        this.c = null;
    }
}
