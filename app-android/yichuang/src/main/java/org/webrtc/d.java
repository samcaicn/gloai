package org.webrtc;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.webrtc.EglBase;

/* compiled from: EglBaseCheckerHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    protected static WeakReference<EglBase.a> a;

    public static void a() {
        WeakReference<EglBase.a> weakReference = a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((EglBase.a) ZeusTransformUtils.preCheckCast(a.get(), EglBase.a.class, "com.byted.broadcast.lite")).a();
    }

    public static void b() {
        WeakReference<EglBase.a> weakReference = a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((EglBase.a) ZeusTransformUtils.preCheckCast(a.get(), EglBase.a.class, "com.byted.broadcast.lite")).b();
    }
}
