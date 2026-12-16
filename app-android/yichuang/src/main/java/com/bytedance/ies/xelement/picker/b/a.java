package com.bytedance.ies.xelement.picker.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.picker.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasePickerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<T extends a> {
    abstract com.bytedance.ies.xelement.picker.c.a a();

    public T a(com.bytedance.ies.xelement.picker.e.a aVar) {
        a().a = (com.bytedance.ies.xelement.picker.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.xelement.picker.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public T a(int i) {
        a().j = i;
        return this;
    }

    public T b(int i) {
        a().k = i;
        return this;
    }

    public T a(String str) {
        a().i = str;
        return this;
    }

    public T c(int i) {
        a().l = i;
        return this;
    }

    public T d(int i) {
        a().p = i;
        return this;
    }
}
