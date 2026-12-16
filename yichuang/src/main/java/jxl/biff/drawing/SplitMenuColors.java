package jxl.biff.drawing;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SplitMenuColors extends EscherAtom {
    private byte[] data;

    public SplitMenuColors(EscherRecordData escherRecordData) {
        super(escherRecordData);
    }

    @Override // jxl.biff.drawing.EscherAtom, jxl.biff.drawing.EscherRecord
    public byte[] getData() {
        return setHeaderData(this.data);
    }

    public SplitMenuColors() {
        super(EscherRecordType.SPLIT_MENU_COLORS);
        setVersion(0);
        setInstance(4);
        this.data = new byte[]{13, 0, 0, 8, BinaryMemcacheOpcodes.GETK, 0, 0, 8, BinaryMemcacheOpcodes.QUITQ, 0, 0, 8, -9, 0, 0, 16};
    }
}
