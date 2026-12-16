package jxl.biff.drawing;

import common.Assert;
import common.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DrawingData implements EscherStream {
    public static /* synthetic */ Class class$jxl$biff$drawing$DrawingData;
    private static Logger logger;
    private EscherRecord[] spgrChildren;
    private int numDrawings = 0;
    private byte[] drawingData = null;
    private boolean initialized = false;

    static {
        Class cls = class$jxl$biff$drawing$DrawingData;
        if (cls == null) {
            cls = class$("jxl.biff.drawing.DrawingData");
            class$jxl$biff$drawing$DrawingData = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void initialize() {
        EscherRecordData escherRecordData = new EscherRecordData(this, 0);
        Assert.verify(escherRecordData.isContainer());
        EscherContainer escherContainer = new EscherContainer(escherRecordData);
        escherContainer.getChildren();
        EscherRecord[] children = escherContainer.getChildren();
        EscherContainer escherContainer2 = null;
        for (int i2 = 0; i2 < children.length && escherContainer2 == null; i2++) {
            EscherRecord escherRecord = children[i2];
            if (escherRecord.getType() == EscherRecordType.SPGR_CONTAINER) {
                escherContainer2 = (EscherContainer) escherRecord;
            }
        }
        Assert.verify(escherContainer2 != null);
        this.spgrChildren = escherContainer2.getChildren();
        this.initialized = true;
    }

    public void addData(byte[] bArr) {
        addRawData(bArr);
        this.numDrawings++;
    }

    public void addRawData(byte[] bArr) {
        byte[] bArr2 = this.drawingData;
        if (bArr2 == null) {
            this.drawingData = bArr;
            return;
        }
        byte[] bArr3 = new byte[bArr2.length + bArr.length];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, 0, bArr3, this.drawingData.length, bArr.length);
        this.drawingData = bArr3;
        this.initialized = false;
    }

    @Override // jxl.biff.drawing.EscherStream
    public byte[] getData() {
        return this.drawingData;
    }

    public final int getNumDrawings() {
        return this.numDrawings;
    }

    public EscherContainer getSpContainer(int i2) {
        if (!this.initialized) {
            initialize();
        }
        EscherContainer escherContainer = (EscherContainer) this.spgrChildren[i2 + 1];
        Assert.verify(escherContainer != null);
        return escherContainer;
    }
}
