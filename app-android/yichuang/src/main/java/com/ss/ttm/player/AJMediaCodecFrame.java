package com.ss.ttm.player;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AJMediaCodecFrame implements Cloneable {
    public ByteBuffer data;
    public int flags;
    public int index;
    public long pts = -269488145;
    public int size;

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AJMediaCodecFrame m30clone() {
        try {
            return (AJMediaCodecFrame) ZeusTransformUtils.preCheckCast(super.clone(), AJMediaCodecFrame.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
