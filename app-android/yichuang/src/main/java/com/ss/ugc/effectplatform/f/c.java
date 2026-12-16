package com.ss.ugc.effectplatform.f;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StreamEx.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"convertToString", "", "Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;", "effect_base_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {
    public static final String a(ByteReadStream byteReadStream) {
        ByteReadStream convertToString = (ByteReadStream) ZeusTransformUtils.wrapperContextForParams(byteReadStream, ByteReadStream.class, "com.byted.broadcast.lite");
        l.d(convertToString, "$this$convertToString");
        if (!convertToString.b()) {
            return "";
        }
        c.a.d.a.a aVar = new c.a.d.a.a(0, 1, (g) null);
        byte[] bArr = new byte[MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION];
        for (int a = convertToString.a(bArr, 0, MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION); a >= 0; a = convertToString.a(bArr, 0, MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION)) {
            aVar.a(bArr, 0, a);
        }
        convertToString.a();
        return com.ss.ugc.effectplatform.util.b.a(aVar.c(), c.a.d.a.b.a);
    }
}
