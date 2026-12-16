package jxl.biff.drawing;

import common.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ClientData extends EscherAtom {
    public static /* synthetic */ Class class$jxl$biff$drawing$ClientData;
    private static Logger logger;
    private byte[] data;

    static {
        Class cls = class$jxl$biff$drawing$ClientData;
        if (cls == null) {
            cls = class$("jxl.biff.drawing.ClientData");
            class$jxl$biff$drawing$ClientData = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public ClientData(EscherRecordData escherRecordData) {
        super(escherRecordData);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.biff.drawing.EscherAtom, jxl.biff.drawing.EscherRecord
    public byte[] getData() {
        byte[] bArr = new byte[0];
        this.data = bArr;
        return setHeaderData(bArr);
    }

    public ClientData() {
        super(EscherRecordType.CLIENT_DATA);
    }
}
