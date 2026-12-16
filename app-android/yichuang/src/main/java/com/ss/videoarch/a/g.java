package com.ss.videoarch.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* compiled from: MyInvocationHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g implements InvocationHandler {
    private final WeakReference<i> a;

    public g(i iVar) {
        this.a = new WeakReference<>(iVar);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        i iVar = (i) ZeusTransformUtils.preCheckCast(this.a.get(), i.class, "com.byted.broadcast.lite");
        if (iVar == null) {
            return null;
        }
        if (method.getName().equals("updateFrameTerminatedDTS") && objArr.length >= 3) {
            iVar.a(((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, "com.byted.broadcast.lite")).intValue(), ((Long) ZeusTransformUtils.preCheckCast(objArr[1], Long.class, "com.byted.broadcast.lite")).longValue(), ((Long) ZeusTransformUtils.preCheckCast(objArr[2], Long.class, "com.byted.broadcast.lite")).longValue());
        } else if (method.getName().equals("frameDTSNotify") && objArr.length >= 3) {
            iVar.b(((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, "com.byted.broadcast.lite")).intValue(), ((Long) ZeusTransformUtils.preCheckCast(objArr[1], Long.class, "com.byted.broadcast.lite")).longValue(), ((Long) ZeusTransformUtils.preCheckCast(objArr[2], Long.class, "com.byted.broadcast.lite")).longValue());
        } else if (method.getName().equals("receiveBinarySei") && objArr.length >= 1) {
            iVar.a((ByteBuffer) ZeusTransformUtils.preCheckCast(objArr[0], ByteBuffer.class, "com.byted.broadcast.lite"));
        }
        return null;
    }
}
