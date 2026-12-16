package com.ss.ugc.effectplatform.bridge.network;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ByteReadStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/network/EmptyByteReadStream;", "Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;", "()V", "available", "", "close", "", "read", "", "b", "", "offset", "len", "effect_bridge_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EmptyByteReadStream implements ByteReadStream {
    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public int a(byte[] b, int i, int i2) {
        l.d(b, "b");
        return 0;
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public void a() {
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.ByteReadStream
    public boolean b() {
        return false;
    }
}
