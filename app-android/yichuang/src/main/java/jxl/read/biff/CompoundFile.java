package jxl.read.biff;

import common.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import jxl.WorkbookSettings;
import jxl.biff.BaseCompoundFile;
import jxl.biff.IntegerHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class CompoundFile extends BaseCompoundFile {
    public static /* synthetic */ Class class$jxl$read$biff$CompoundFile;
    private static Logger logger;
    private int[] bigBlockChain;
    private int[] bigBlockDepotBlocks;
    private byte[] data;
    private int extensionBlock;
    private int numBigBlockDepotBlocks;
    private int numExtensionBlocks;
    private ArrayList propertySets;
    private byte[] rootEntry;
    private int rootStartBlock;
    private int sbdStartBlock;
    private WorkbookSettings settings;
    private int[] smallBlockChain;

    static {
        Class cls = class$jxl$read$biff$CompoundFile;
        if (cls == null) {
            cls = class$("jxl.read.biff.CompoundFile");
            class$jxl$read$biff$CompoundFile = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public CompoundFile(byte[] bArr, WorkbookSettings workbookSettings) {
        int i2;
        this.data = bArr;
        this.settings = workbookSettings;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            byte[] bArr2 = BaseCompoundFile.IDENTIFIER;
            if (i4 < bArr2.length) {
                if (this.data[i4] != bArr2[i4]) {
                    throw new BiffException(BiffException.unrecognizedOLEFile);
                }
                i4++;
            } else {
                this.propertySets = new ArrayList();
                byte[] bArr3 = this.data;
                this.numBigBlockDepotBlocks = IntegerHelper.getInt(bArr3[44], bArr3[45], bArr3[46], bArr3[47]);
                byte[] bArr4 = this.data;
                this.sbdStartBlock = IntegerHelper.getInt(bArr4[60], bArr4[61], bArr4[62], bArr4[63]);
                byte[] bArr5 = this.data;
                this.rootStartBlock = IntegerHelper.getInt(bArr5[48], bArr5[49], bArr5[50], bArr5[51]);
                byte[] bArr6 = this.data;
                this.extensionBlock = IntegerHelper.getInt(bArr6[68], bArr6[69], bArr6[70], bArr6[71]);
                byte[] bArr7 = this.data;
                int i5 = IntegerHelper.getInt(bArr7[72], bArr7[73], bArr7[74], bArr7[75]);
                this.numExtensionBlocks = i5;
                int i6 = this.numBigBlockDepotBlocks;
                this.bigBlockDepotBlocks = new int[i6];
                int i7 = 76;
                i6 = i5 != 0 ? 109 : i6;
                for (int i8 = 0; i8 < i6; i8++) {
                    this.bigBlockDepotBlocks[i8] = IntegerHelper.getInt(bArr[i7], bArr[i7 + 1], bArr[i7 + 2], bArr[i7 + 3]);
                    i7 += 4;
                }
                while (i3 < this.numExtensionBlocks) {
                    int i9 = (this.extensionBlock + 1) * BaseCompoundFile.BIG_BLOCK_SIZE;
                    int min = Math.min(this.numBigBlockDepotBlocks - i6, 127);
                    int i10 = i6;
                    while (true) {
                        i2 = i6 + min;
                        if (i10 >= i2) {
                            break;
                        }
                        this.bigBlockDepotBlocks[i10] = IntegerHelper.getInt(bArr[i9], bArr[i9 + 1], bArr[i9 + 2], bArr[i9 + 3]);
                        i9 += 4;
                        i10++;
                    }
                    if (i2 < this.numBigBlockDepotBlocks) {
                        this.extensionBlock = IntegerHelper.getInt(bArr[i9], bArr[i9 + 1], bArr[i9 + 2], bArr[i9 + 3]);
                    }
                    i3++;
                    i6 = i2;
                }
                readBigBlockDepot();
                readSmallBlockDepot();
                this.rootEntry = readData(this.rootStartBlock);
                readPropertySets();
                return;
            }
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private byte[] getBigBlockStream(BaseCompoundFile.PropertyStorage propertyStorage) {
        int i2 = propertyStorage.size;
        int i3 = i2 / BaseCompoundFile.BIG_BLOCK_SIZE;
        if (i2 % BaseCompoundFile.BIG_BLOCK_SIZE != 0) {
            i3++;
        }
        byte[] bArr = new byte[i3 * BaseCompoundFile.BIG_BLOCK_SIZE];
        int i4 = propertyStorage.startBlock;
        int i5 = 0;
        while (i4 != -2 && i5 < i3) {
            System.arraycopy(this.data, (i4 + 1) * BaseCompoundFile.BIG_BLOCK_SIZE, bArr, i5 * BaseCompoundFile.BIG_BLOCK_SIZE, BaseCompoundFile.BIG_BLOCK_SIZE);
            i5++;
            i4 = this.bigBlockChain[i4];
        }
        if (i4 != -2 && i5 == i3) {
            logger.warn("Property storage size inconsistent with block chain.");
        }
        return bArr;
    }

    private BaseCompoundFile.PropertyStorage getPropertyStorage(String str) {
        Iterator it = this.propertySets.iterator();
        boolean z = false;
        BaseCompoundFile.PropertyStorage propertyStorage = null;
        while (!z && it.hasNext()) {
            propertyStorage = (BaseCompoundFile.PropertyStorage) it.next();
            if (propertyStorage.name.equalsIgnoreCase(str)) {
                z = true;
            }
        }
        if (z) {
            return propertyStorage;
        }
        throw new BiffException(BiffException.streamNotFound);
    }

    private byte[] getSmallBlockStream(BaseCompoundFile.PropertyStorage propertyStorage) {
        BaseCompoundFile.PropertyStorage propertyStorage2;
        try {
            propertyStorage2 = getPropertyStorage(BaseCompoundFile.ROOT_ENTRY_NAME);
        } catch (BiffException unused) {
            propertyStorage2 = (BaseCompoundFile.PropertyStorage) this.propertySets.get(0);
        }
        byte[] readData = readData(propertyStorage2.startBlock);
        byte[] bArr = new byte[0];
        int i2 = propertyStorage.startBlock;
        while (i2 != -2) {
            byte[] bArr2 = new byte[bArr.length + 64];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(readData, i2 * 64, bArr2, bArr.length, 64);
            int i3 = this.smallBlockChain[i2];
            if (i3 == -1) {
                Logger logger2 = logger;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Incorrect terminator for small block stream ");
                stringBuffer.append(propertyStorage.name);
                logger2.warn(stringBuffer.toString());
                i2 = -2;
            } else {
                i2 = i3;
            }
            bArr = bArr2;
        }
        return bArr;
    }

    private void readBigBlockDepot() {
        this.bigBlockChain = new int[(this.numBigBlockDepotBlocks * BaseCompoundFile.BIG_BLOCK_SIZE) / 4];
        int i2 = 0;
        for (int i3 = 0; i3 < this.numBigBlockDepotBlocks; i3++) {
            int i4 = (this.bigBlockDepotBlocks[i3] + 1) * BaseCompoundFile.BIG_BLOCK_SIZE;
            for (int i5 = 0; i5 < 128; i5++) {
                int[] iArr = this.bigBlockChain;
                byte[] bArr = this.data;
                iArr[i2] = IntegerHelper.getInt(bArr[i4], bArr[i4 + 1], bArr[i4 + 2], bArr[i4 + 3]);
                i4 += 4;
                i2++;
            }
        }
    }

    private byte[] readData(int i2) {
        byte[] bArr = new byte[0];
        while (i2 != -2) {
            byte[] bArr2 = new byte[bArr.length + BaseCompoundFile.BIG_BLOCK_SIZE];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(this.data, (i2 + 1) * BaseCompoundFile.BIG_BLOCK_SIZE, bArr2, bArr.length, BaseCompoundFile.BIG_BLOCK_SIZE);
            int[] iArr = this.bigBlockChain;
            if (iArr[i2] != i2) {
                i2 = iArr[i2];
                bArr = bArr2;
            } else {
                throw new BiffException(BiffException.corruptFileFormat);
            }
        }
        return bArr;
    }

    private void readPropertySets() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.rootEntry;
            if (i2 >= bArr.length) {
                return;
            }
            byte[] bArr2 = new byte[BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE];
            System.arraycopy(bArr, i2, bArr2, 0, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
            BaseCompoundFile.PropertyStorage propertyStorage = new BaseCompoundFile.PropertyStorage(bArr2);
            String str = propertyStorage.name;
            if (str == null || str.length() == 0) {
                if (propertyStorage.type == 5) {
                    propertyStorage.name = BaseCompoundFile.ROOT_ENTRY_NAME;
                    Logger logger2 = logger;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Property storage name for ");
                    stringBuffer.append(propertyStorage.type);
                    stringBuffer.append(" is empty - setting to ");
                    stringBuffer.append(BaseCompoundFile.ROOT_ENTRY_NAME);
                    logger2.warn(stringBuffer.toString());
                } else if (propertyStorage.size != 0) {
                    Logger logger3 = logger;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Property storage type ");
                    stringBuffer2.append(propertyStorage.type);
                    stringBuffer2.append(" is non-empty and has no associated name");
                    logger3.warn(stringBuffer2.toString());
                }
            }
            this.propertySets.add(propertyStorage);
            i2 += BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE;
        }
    }

    private void readSmallBlockDepot() {
        int i2 = this.sbdStartBlock;
        this.smallBlockChain = new int[0];
        int i3 = 0;
        while (i2 != -2) {
            int[] iArr = this.smallBlockChain;
            int[] iArr2 = new int[iArr.length + BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE];
            this.smallBlockChain = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            int i4 = (i2 + 1) * BaseCompoundFile.BIG_BLOCK_SIZE;
            for (int i5 = 0; i5 < 128; i5++) {
                int[] iArr3 = this.smallBlockChain;
                byte[] bArr = this.data;
                iArr3[i3] = IntegerHelper.getInt(bArr[i4], bArr[i4 + 1], bArr[i4 + 2], bArr[i4 + 3]);
                i4 += 4;
                i3++;
            }
            i2 = this.bigBlockChain[i2];
        }
    }

    public BaseCompoundFile.PropertyStorage getPropertySet(String str) {
        Iterator it = this.propertySets.iterator();
        boolean z = false;
        BaseCompoundFile.PropertyStorage propertyStorage = null;
        while (it.hasNext() && !z) {
            propertyStorage = (BaseCompoundFile.PropertyStorage) it.next();
            if (propertyStorage.name.equalsIgnoreCase(str)) {
                z = true;
            }
        }
        if (z) {
            return propertyStorage;
        }
        return null;
    }

    public String[] getPropertySetNames() {
        int size = this.propertySets.size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = ((BaseCompoundFile.PropertyStorage) this.propertySets.get(i2)).name;
        }
        return strArr;
    }

    public byte[] getStream(String str) {
        BaseCompoundFile.PropertyStorage propertyStorage = getPropertyStorage(str);
        if (propertyStorage.size < 4096 && !str.equalsIgnoreCase(BaseCompoundFile.ROOT_ENTRY_NAME)) {
            return getSmallBlockStream(propertyStorage);
        }
        return getBigBlockStream(propertyStorage);
    }
}
