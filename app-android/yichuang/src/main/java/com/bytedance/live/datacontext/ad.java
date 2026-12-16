package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.d;
import kotlin.c.g;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.x;

/* compiled from: Mutable.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final /* synthetic */ class ad extends o {
    public static final g a = new ad();

    ad() {
    }

    public String getName() {
        return "value";
    }

    public d getOwner() {
        return x.b(IMutableMember.class);
    }

    public String getSignature() {
        return "getValue()Ljava/lang/Object;";
    }

    public Object a(Object obj) {
        return ((IMutableMember) ZeusTransformUtils.preCheckCast(obj, IMutableMember.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }
}
