package com.ss.ttm.player;

import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface FrameMetadataListener {

    /* renamed from: com.ss.ttm.player.FrameMetadataListener$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final /* synthetic */ class CC {
        public static void $default$receiveBinarySei(FrameMetadataListener frameMetadataListener, ByteBuffer byteBuffer) {
        }
    }

    void frameDTSNotify(int i, long j, long j2);

    void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map);

    void receiveBinarySei(ByteBuffer byteBuffer);

    void updateFrameTerminatedDTS(int i, long j, long j2);
}
