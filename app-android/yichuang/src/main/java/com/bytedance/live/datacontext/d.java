package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.j;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;

/* compiled from: Constant.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final /* synthetic */ class d extends u {
    public static final j a = new d();

    d() {
    }

    public String getName() {
        return "value";
    }

    public kotlin.c.d getOwner() {
        return x.b(IConstantMember.class);
    }

    public String getSignature() {
        return "getValue()Ljava/lang/Object;";
    }

    public Object a(Object obj) {
        return ((IConstantMember) ZeusTransformUtils.preCheckCast(obj, IConstantMember.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
    }
}
