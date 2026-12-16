package jxl.biff.drawing;

import common.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SpgrContainer extends EscherContainer {
    public static /* synthetic */ Class class$jxl$biff$drawing$SpgrContainer;
    private static final Logger logger;

    static {
        Class cls = class$jxl$biff$drawing$SpgrContainer;
        if (cls == null) {
            cls = class$("jxl.biff.drawing.SpgrContainer");
            class$jxl$biff$drawing$SpgrContainer = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public SpgrContainer() {
        super(EscherRecordType.SPGR_CONTAINER);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public SpgrContainer(EscherRecordData escherRecordData) {
        super(escherRecordData);
    }
}
