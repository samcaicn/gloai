package com.bytedance.ies.xelement.picker.b;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.e.g;
import com.bytedance.ies.xelement.picker.e.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SelectorPickerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends a<c> {
    private com.bytedance.ies.xelement.picker.c.b a;

    public c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.ies.xelement.picker.c.b bVar = new com.bytedance.ies.xelement.picker.c.b();
        this.a = bVar;
        bVar.f = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.xelement.picker.b.a
    com.bytedance.ies.xelement.picker.c.a a() {
        return this.a;
    }

    public c a(h hVar) {
        this.a.E = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public c a(List<List<String>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            this.a.F = null;
        } else {
            this.a.F = new ArrayList(list2);
        }
        return this;
    }

    public c b(List<Integer> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            this.a.H = null;
        } else {
            this.a.H = new ArrayList(list2);
        }
        return this;
    }

    public c a(g gVar) {
        this.a.D = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public c a(LocalizeAdapter localizeAdapter) {
        this.a.L = (LocalizeAdapter) ZeusTransformUtils.wrapperContextForParams(localizeAdapter, LocalizeAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public com.bytedance.ies.xelement.picker.view.c b() {
        return new com.bytedance.ies.xelement.picker.view.c(this.a);
    }
}
