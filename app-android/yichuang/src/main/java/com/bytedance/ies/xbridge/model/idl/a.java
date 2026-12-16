package com.bytedance.ies.xbridge.model.idl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IDLXDynamic.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getValue", "", "Lcom/bytedance/ies/xbridge/model/idl/IDLXDynamic;", "x-bridge-core-api_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a {
    public static final Object a(IDLXDynamic iDLXDynamic) {
        IDLXDynamic iDLXDynamic2 = (IDLXDynamic) ZeusTransformUtils.wrapperContextForParams(iDLXDynamic, IDLXDynamic.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iDLXDynamic2, "$this$getValue");
        switch (b.a[iDLXDynamic2.getType().ordinal()]) {
            case 1:
                return iDLXDynamic2.asString();
            case 2:
                return Double.valueOf(iDLXDynamic2.asDouble());
            case 3:
                return Boolean.valueOf(iDLXDynamic2.asBoolean());
            case 4:
                return Long.valueOf(iDLXDynamic2.asLong());
            case 5:
                return Integer.valueOf(iDLXDynamic2.asInt());
            case 6:
                return iDLXDynamic2.asMap();
            case 7:
                return iDLXDynamic2.asArray();
            case 8:
                return iDLXDynamic2.asByteArray();
            case 9:
                return null;
            default:
                throw new kotlin.l();
        }
    }
}
