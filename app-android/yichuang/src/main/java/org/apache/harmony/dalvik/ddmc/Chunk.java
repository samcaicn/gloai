package org.apache.harmony.dalvik.ddmc;

import android.annotation.SystemApi;
import java.nio.ByteBuffer;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class Chunk {
    public byte[] data;
    public int length;
    public int offset;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public int type;

    public Chunk() {
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Chunk(int type, byte[] data, int offset, int length) {
        this.type = type;
        this.data = data;
        this.offset = offset;
        this.length = length;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public Chunk(int type, ByteBuffer buf) {
        this.type = type;
        this.data = buf.array();
        this.offset = buf.arrayOffset();
        this.length = buf.position();
    }
}
