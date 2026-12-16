package com.google.android.material.a;

import android.util.Property;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ChildrenAlphaProperty.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends Property<ViewGroup, Float> {
    public static final Property<ViewGroup, Float> a = new d("childrenAlpha");

    @Override // android.util.Property
    public /* synthetic */ Float get(ViewGroup viewGroup) {
        return a((ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.util.Property
    public /* synthetic */ void set(ViewGroup viewGroup, Float f) {
        a((ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Float) ZeusTransformUtils.preCheckCast(f, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private d(String str) {
        super(Float.class, str);
    }

    public Float a(ViewGroup viewGroup) {
        Float f = (Float) ZeusTransformUtils.preCheckCast(viewGroup.getTag(ZeusTransformUtils.mapRes(R.id.mtrl_internal_children_alpha_tag, "id", "mtrl_internal_children_alpha_tag")), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return f != null ? f : Float.valueOf(1.0f);
    }

    public void a(ViewGroup viewGroup, Float f) {
        float floatValue = f.floatValue();
        viewGroup.setTag(ZeusTransformUtils.mapRes(R.id.mtrl_internal_children_alpha_tag, "id", "mtrl_internal_children_alpha_tag"), Float.valueOf(floatValue));
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setAlpha(floatValue);
        }
    }
}
