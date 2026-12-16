package jxl.write.biff;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Window1Record extends WritableRecordData {
    private byte[] data;

    public Window1Record() {
        super(Type.WINDOW1);
        this.data = new byte[]{104, 1, BinaryMemcacheOpcodes.APPEND, 1, 92, 58, -66, BinaryMemcacheOpcodes.GATK, 56, 0, 0, 0, 0, 0, 1, 0, 88, 2};
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}
