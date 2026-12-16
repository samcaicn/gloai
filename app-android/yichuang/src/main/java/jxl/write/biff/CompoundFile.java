package jxl.write.biff;

import common.Logger;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import jxl.biff.BaseCompoundFile;
import jxl.biff.IntegerHelper;
import jxl.read.biff.BiffException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class CompoundFile extends BaseCompoundFile {
    public static /* synthetic */ Class class$jxl$write$biff$CompoundFile;
    private static Logger logger;
    private int additionalPropertyBlocks;
    private ArrayList additionalPropertySets;
    private int bbdPos;
    private int bbdStartBlock;
    private byte[] bigBlockDepot;
    private byte[] excelData;
    private int excelDataBlocks;
    private int excelDataStartBlock;
    private int extensionBlock;
    private int numBigBlockDepotBlocks;
    private int numExtensionBlocks;
    private int numPropertySets;
    private int numRootEntryBlocks;
    private int numSmallBlockDepotBlocks;
    private int numSmallBlockDepotChainBlocks;
    private int numSmallBlocks;
    private OutputStream out;
    private HashMap readPropertySets;
    private int requiredSize;
    private ReadPropertyStorage rootEntryPropertySet;
    private int rootStartBlock;
    private int sbdStartBlock;
    private int sbdStartBlockChain;
    private int size;
    private int[] standardPropertySetMappings;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class ReadPropertyStorage {
        public byte[] data;
        public int number;
        public BaseCompoundFile.PropertyStorage propertyStorage;

        public ReadPropertyStorage(BaseCompoundFile.PropertyStorage propertyStorage, byte[] bArr, int i2) {
            this.propertyStorage = propertyStorage;
            this.data = bArr;
            this.number = i2;
        }
    }

    static {
        Class cls = class$jxl$write$biff$CompoundFile;
        if (cls == null) {
            cls = class$("jxl.write.biff.CompoundFile");
            class$jxl$write$biff$CompoundFile = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public CompoundFile(byte[] bArr, int i2, OutputStream outputStream, jxl.read.biff.CompoundFile compoundFile) {
        this.size = i2;
        this.excelData = bArr;
        readAdditionalPropertySets(compoundFile);
        this.numRootEntryBlocks = 1;
        ArrayList arrayList = this.additionalPropertySets;
        this.numPropertySets = (arrayList != null ? arrayList.size() : 0) + 4;
        if (this.additionalPropertySets != null) {
            this.numSmallBlockDepotChainBlocks = getBigBlocksRequired(this.numSmallBlocks * 4);
            this.numSmallBlockDepotBlocks = getBigBlocksRequired(this.numSmallBlocks * 64);
            this.numRootEntryBlocks += getBigBlocksRequired(this.additionalPropertySets.size() * BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        }
        int bigBlocksRequired = getBigBlocksRequired(i2);
        if (i2 < 4096) {
            this.requiredSize = 4096;
        } else {
            this.requiredSize = bigBlocksRequired * BaseCompoundFile.BIG_BLOCK_SIZE;
        }
        this.out = outputStream;
        int i3 = this.requiredSize / BaseCompoundFile.BIG_BLOCK_SIZE;
        this.excelDataBlocks = i3;
        this.numBigBlockDepotBlocks = 1;
        int i4 = i3 + 8 + 8 + this.additionalPropertyBlocks + this.numSmallBlockDepotBlocks + this.numSmallBlockDepotChainBlocks + this.numRootEntryBlocks;
        this.numBigBlockDepotBlocks = (int) Math.ceil((i4 + 1) / 128.0d);
        int ceil = (int) Math.ceil((r10 + i4) / 128.0d);
        this.numBigBlockDepotBlocks = ceil;
        int i5 = i4 + ceil;
        if (ceil > 108) {
            this.extensionBlock = 0;
            this.numExtensionBlocks = (int) Math.ceil(((ceil - 109) + 1) / 127.0d);
            int ceil2 = (int) Math.ceil(((r8 + i4) + this.numBigBlockDepotBlocks) / 128.0d);
            this.numBigBlockDepotBlocks = ceil2;
            i5 = i4 + this.numExtensionBlocks + ceil2;
        } else {
            this.extensionBlock = -2;
            this.numExtensionBlocks = 0;
        }
        int i6 = this.numExtensionBlocks;
        this.excelDataStartBlock = i6;
        this.sbdStartBlock = -2;
        if (this.additionalPropertySets != null) {
            this.sbdStartBlock = this.excelDataBlocks + i6 + this.additionalPropertyBlocks + 16;
        }
        this.sbdStartBlockChain = -2;
        int i7 = this.sbdStartBlock;
        if (i7 != -2) {
            this.sbdStartBlockChain = i7 + this.numSmallBlockDepotBlocks;
        }
        int i8 = this.sbdStartBlockChain;
        if (i8 != -2) {
            this.bbdStartBlock = i8 + this.numSmallBlockDepotChainBlocks;
        } else {
            this.bbdStartBlock = i6 + this.excelDataBlocks + this.additionalPropertyBlocks + 16;
        }
        int i9 = this.bbdStartBlock + this.numBigBlockDepotBlocks;
        this.rootStartBlock = i9;
        if (i5 != i9 + this.numRootEntryBlocks) {
            logger.warn("Root start block and total blocks are inconsistent  generated file may be corrupt");
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("RootStartBlock ");
            stringBuffer.append(this.rootStartBlock);
            stringBuffer.append(" totalBlocks ");
            stringBuffer.append(i5);
            logger2.warn(stringBuffer.toString());
        }
    }

    private void checkBbdPos() {
        if (this.bbdPos >= 512) {
            this.out.write(this.bigBlockDepot);
            this.bigBlockDepot = new byte[BaseCompoundFile.BIG_BLOCK_SIZE];
            this.bbdPos = 0;
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private int getBigBlocksRequired(int i2) {
        int i3 = i2 / BaseCompoundFile.BIG_BLOCK_SIZE;
        return i2 % BaseCompoundFile.BIG_BLOCK_SIZE > 0 ? i3 + 1 : i3;
    }

    private int getSmallBlocksRequired(int i2) {
        int i3 = i2 / 64;
        return i2 % 64 > 0 ? i3 + 1 : i3;
    }

    private void readAdditionalPropertySets(jxl.read.biff.CompoundFile compoundFile) {
        if (compoundFile == null) {
            return;
        }
        this.additionalPropertySets = new ArrayList();
        this.readPropertySets = new HashMap();
        String[] propertySetNames = compoundFile.getPropertySetNames();
        this.standardPropertySetMappings = new int[BaseCompoundFile.STANDARD_PROPERTY_SETS.length];
        int i2 = 0;
        for (int i3 = 0; i3 < propertySetNames.length; i3++) {
            BaseCompoundFile.PropertyStorage propertySet = compoundFile.getPropertySet(propertySetNames[i3]);
            int i4 = 0;
            boolean z = false;
            while (true) {
                String[] strArr = BaseCompoundFile.STANDARD_PROPERTY_SETS;
                if (i4 >= strArr.length || z) {
                    break;
                }
                if (propertySetNames[i3].equalsIgnoreCase(strArr[i4])) {
                    this.readPropertySets.put(propertySetNames[i3], new ReadPropertyStorage(propertySet, null, i3));
                    z = true;
                }
                i4++;
            }
            if (!z) {
                try {
                    byte[] stream = propertySet.size > 0 ? compoundFile.getStream(propertySet.name) : new byte[0];
                    ReadPropertyStorage readPropertyStorage = new ReadPropertyStorage(propertySet, stream, i3);
                    this.readPropertySets.put(propertySetNames[i3], readPropertyStorage);
                    this.additionalPropertySets.add(readPropertyStorage);
                    if (stream.length > 4096) {
                        i2 += getBigBlocksRequired(stream.length);
                    } else {
                        this.numSmallBlocks += getSmallBlocksRequired(stream.length);
                    }
                } catch (BiffException e) {
                    logger.error(e);
                    throw new CopyAdditionalPropertySetsException();
                }
            }
        }
        this.additionalPropertyBlocks = i2;
    }

    private void writeAdditionalPropertySetBlockChains() {
        ArrayList arrayList = this.additionalPropertySets;
        if (arrayList == null) {
            return;
        }
        int i2 = this.excelDataStartBlock + this.excelDataBlocks + 16;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ReadPropertyStorage readPropertyStorage = (ReadPropertyStorage) it.next();
            byte[] bArr = readPropertyStorage.data;
            if (bArr.length > 4096) {
                String str = readPropertyStorage.propertyStorage.name;
                int bigBlocksRequired = getBigBlocksRequired(bArr.length);
                writeBlockChain(i2, bigBlocksRequired);
                i2 += bigBlocksRequired;
            }
        }
    }

    private void writeAdditionalPropertySets() {
        ArrayList arrayList = this.additionalPropertySets;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr = ((ReadPropertyStorage) it.next()).data;
            if (bArr.length > 4096) {
                int bigBlocksRequired = getBigBlocksRequired(bArr.length) * BaseCompoundFile.BIG_BLOCK_SIZE;
                this.out.write(bArr, 0, bArr.length);
                int length = bigBlocksRequired - bArr.length;
                this.out.write(new byte[length], 0, length);
            }
        }
    }

    private void writeBigBlockDepot() {
        this.bigBlockDepot = new byte[BaseCompoundFile.BIG_BLOCK_SIZE];
        this.bbdPos = 0;
        for (int i2 = 0; i2 < this.numExtensionBlocks; i2++) {
            IntegerHelper.getFourBytes(-3, this.bigBlockDepot, this.bbdPos);
            this.bbdPos += 4;
            checkBbdPos();
        }
        writeBlockChain(this.excelDataStartBlock, this.excelDataBlocks);
        int i3 = this.excelDataStartBlock + this.excelDataBlocks + this.additionalPropertyBlocks;
        int i4 = i3;
        while (i4 < i3 + 7) {
            i4++;
            IntegerHelper.getFourBytes(i4, this.bigBlockDepot, this.bbdPos);
            this.bbdPos += 4;
            checkBbdPos();
        }
        IntegerHelper.getFourBytes(-2, this.bigBlockDepot, this.bbdPos);
        this.bbdPos += 4;
        checkBbdPos();
        int i5 = i3 + 8;
        while (i5 < i3 + 15) {
            i5++;
            IntegerHelper.getFourBytes(i5, this.bigBlockDepot, this.bbdPos);
            this.bbdPos += 4;
            checkBbdPos();
        }
        IntegerHelper.getFourBytes(-2, this.bigBlockDepot, this.bbdPos);
        this.bbdPos += 4;
        checkBbdPos();
        writeAdditionalPropertySetBlockChains();
        int i6 = this.sbdStartBlock;
        if (i6 != -2) {
            writeBlockChain(i6, this.numSmallBlockDepotBlocks);
            writeBlockChain(this.sbdStartBlockChain, this.numSmallBlockDepotChainBlocks);
        }
        for (int i7 = 0; i7 < this.numBigBlockDepotBlocks; i7++) {
            IntegerHelper.getFourBytes(-3, this.bigBlockDepot, this.bbdPos);
            this.bbdPos += 4;
            checkBbdPos();
        }
        writeBlockChain(this.rootStartBlock, this.numRootEntryBlocks);
        int i8 = this.bbdPos;
        if (i8 != 0) {
            while (i8 < 512) {
                this.bigBlockDepot[i8] = -1;
                i8++;
            }
            this.out.write(this.bigBlockDepot);
        }
    }

    private void writeBlockChain(int i2, int i3) {
        int i4 = i3 - 1;
        int i5 = i2 + 1;
        while (i4 > 0) {
            int min = Math.min(i4, (512 - this.bbdPos) / 4);
            for (int i6 = 0; i6 < min; i6++) {
                IntegerHelper.getFourBytes(i5, this.bigBlockDepot, this.bbdPos);
                this.bbdPos += 4;
                i5++;
            }
            i4 -= min;
            checkBbdPos();
        }
        IntegerHelper.getFourBytes(-2, this.bigBlockDepot, this.bbdPos);
        this.bbdPos += 4;
        checkBbdPos();
    }

    private void writeDocumentSummaryData() {
        this.out.write(new byte[4096]);
    }

    private void writeExcelData() {
        this.out.write(this.excelData, 0, this.size);
        this.out.write(new byte[this.requiredSize - this.size]);
    }

    private void writeHeader() {
        int i2;
        byte[] bArr = new byte[BaseCompoundFile.BIG_BLOCK_SIZE];
        int i3 = this.numExtensionBlocks * BaseCompoundFile.BIG_BLOCK_SIZE;
        byte[] bArr2 = new byte[i3];
        byte[] bArr3 = BaseCompoundFile.IDENTIFIER;
        System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
        bArr[24] = 62;
        bArr[26] = 3;
        bArr[28] = -2;
        bArr[29] = -1;
        bArr[30] = 9;
        bArr[32] = 6;
        bArr[57] = 16;
        IntegerHelper.getFourBytes(this.numBigBlockDepotBlocks, bArr, 44);
        IntegerHelper.getFourBytes(this.sbdStartBlockChain, bArr, 60);
        IntegerHelper.getFourBytes(this.numSmallBlockDepotChainBlocks, bArr, 64);
        IntegerHelper.getFourBytes(this.extensionBlock, bArr, 68);
        IntegerHelper.getFourBytes(this.numExtensionBlocks, bArr, 72);
        IntegerHelper.getFourBytes(this.rootStartBlock, bArr, 48);
        int min = Math.min(this.numBigBlockDepotBlocks, 109);
        int i4 = 76;
        int i5 = 0;
        for (int i6 = 0; i6 < min; i6++) {
            IntegerHelper.getFourBytes(this.bbdStartBlock + i6, bArr, i4);
            i4 += 4;
            i5++;
        }
        while (i4 < 512) {
            bArr[i4] = -1;
            i4++;
        }
        this.out.write(bArr);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i2 = this.numExtensionBlocks;
            if (i7 >= i2) {
                break;
            }
            int min2 = Math.min(this.numBigBlockDepotBlocks - i5, 127);
            for (int i9 = 0; i9 < min2; i9++) {
                IntegerHelper.getFourBytes(this.bbdStartBlock + i5 + i9, bArr2, i8);
                i8 += 4;
            }
            i5 += min2;
            IntegerHelper.getFourBytes(i5 == this.numBigBlockDepotBlocks ? -2 : i7 + 1, bArr2, i8);
            i8 += 4;
            i7++;
        }
        if (i2 > 0) {
            while (i8 < i3) {
                bArr2[i8] = -1;
                i8++;
            }
            this.out.write(bArr2);
        }
    }

    private void writePropertySets() {
        int[] iArr;
        int i2;
        int i3;
        int i4;
        ReadPropertyStorage readPropertyStorage;
        int smallBlocksRequired;
        String[] strArr;
        int i5 = this.numRootEntryBlocks;
        int i6 = BaseCompoundFile.BIG_BLOCK_SIZE;
        byte[] bArr = new byte[i5 * BaseCompoundFile.BIG_BLOCK_SIZE];
        int i7 = 1;
        if (this.additionalPropertySets != null) {
            iArr = new int[this.numPropertySets];
            int i8 = 0;
            while (true) {
                strArr = BaseCompoundFile.STANDARD_PROPERTY_SETS;
                if (i8 >= strArr.length) {
                    break;
                }
                ReadPropertyStorage readPropertyStorage2 = (ReadPropertyStorage) this.readPropertySets.get(strArr[i8]);
                if (readPropertyStorage2 != null) {
                    iArr[readPropertyStorage2.number] = i8;
                } else {
                    Logger logger2 = logger;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Standard property set ");
                    stringBuffer.append(strArr[i8]);
                    stringBuffer.append(" not present in source file");
                    logger2.warn(stringBuffer.toString());
                }
                i8++;
            }
            int length = strArr.length;
            Iterator it = this.additionalPropertySets.iterator();
            while (it.hasNext()) {
                iArr[((ReadPropertyStorage) it.next()).number] = length;
                length++;
            }
        } else {
            iArr = null;
        }
        if (this.additionalPropertySets != null) {
            i2 = (getBigBlocksRequired(this.requiredSize) * BaseCompoundFile.BIG_BLOCK_SIZE) + 0 + (getBigBlocksRequired(4096) * BaseCompoundFile.BIG_BLOCK_SIZE) + (getBigBlocksRequired(4096) * BaseCompoundFile.BIG_BLOCK_SIZE);
            Iterator it2 = this.additionalPropertySets.iterator();
            while (it2.hasNext()) {
                BaseCompoundFile.PropertyStorage propertyStorage = ((ReadPropertyStorage) it2.next()).propertyStorage;
                if (propertyStorage.type != 1) {
                    int i9 = propertyStorage.size;
                    if (i9 >= 4096) {
                        smallBlocksRequired = getBigBlocksRequired(i9) * BaseCompoundFile.BIG_BLOCK_SIZE;
                    } else {
                        smallBlocksRequired = getSmallBlocksRequired(i9) * 64;
                    }
                    i2 += smallBlocksRequired;
                }
            }
        } else {
            i2 = 0;
        }
        BaseCompoundFile.PropertyStorage propertyStorage2 = new BaseCompoundFile.PropertyStorage(BaseCompoundFile.ROOT_ENTRY_NAME);
        propertyStorage2.setType(5);
        propertyStorage2.setStartBlock(this.sbdStartBlock);
        propertyStorage2.setSize(i2);
        propertyStorage2.setPrevious(-1);
        propertyStorage2.setNext(-1);
        propertyStorage2.setColour(0);
        propertyStorage2.setChild(this.additionalPropertySets != null ? iArr[((ReadPropertyStorage) this.readPropertySets.get(BaseCompoundFile.ROOT_ENTRY_NAME)).propertyStorage.child] : 1);
        System.arraycopy(propertyStorage2.data, 0, bArr, 0, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        BaseCompoundFile.PropertyStorage propertyStorage3 = new BaseCompoundFile.PropertyStorage(BaseCompoundFile.WORKBOOK_NAME);
        propertyStorage3.setType(2);
        propertyStorage3.setStartBlock(this.excelDataStartBlock);
        propertyStorage3.setSize(this.requiredSize);
        int i10 = 3;
        if (this.additionalPropertySets != null) {
            BaseCompoundFile.PropertyStorage propertyStorage4 = ((ReadPropertyStorage) this.readPropertySets.get(BaseCompoundFile.WORKBOOK_NAME)).propertyStorage;
            int i11 = propertyStorage4.previous;
            i4 = i11 != -1 ? iArr[i11] : -1;
            int i12 = propertyStorage4.next;
            i3 = i12 != -1 ? iArr[i12] : -1;
        } else {
            i3 = -1;
            i4 = 3;
        }
        propertyStorage3.setPrevious(i4);
        propertyStorage3.setNext(i3);
        propertyStorage3.setChild(-1);
        System.arraycopy(propertyStorage3.data, 0, bArr, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        BaseCompoundFile.PropertyStorage propertyStorage5 = new BaseCompoundFile.PropertyStorage(BaseCompoundFile.SUMMARY_INFORMATION_NAME);
        propertyStorage5.setType(2);
        propertyStorage5.setStartBlock(this.excelDataStartBlock + this.excelDataBlocks);
        propertyStorage5.setSize(4096);
        if (this.additionalPropertySets != null && (readPropertyStorage = (ReadPropertyStorage) this.readPropertySets.get(BaseCompoundFile.SUMMARY_INFORMATION_NAME)) != null) {
            BaseCompoundFile.PropertyStorage propertyStorage6 = readPropertyStorage.propertyStorage;
            int i13 = propertyStorage6.previous;
            int i14 = i13 != -1 ? iArr[i13] : -1;
            int i15 = propertyStorage6.next;
            i10 = i15 != -1 ? iArr[i15] : -1;
            i7 = i14;
        }
        propertyStorage5.setPrevious(i7);
        propertyStorage5.setNext(i10);
        propertyStorage5.setChild(-1);
        System.arraycopy(propertyStorage5.data, 0, bArr, 256, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        BaseCompoundFile.PropertyStorage propertyStorage7 = new BaseCompoundFile.PropertyStorage(BaseCompoundFile.DOCUMENT_SUMMARY_INFORMATION_NAME);
        propertyStorage7.setType(2);
        propertyStorage7.setStartBlock(this.excelDataStartBlock + this.excelDataBlocks + 8);
        propertyStorage7.setSize(4096);
        propertyStorage7.setPrevious(-1);
        propertyStorage7.setNext(-1);
        propertyStorage7.setChild(-1);
        System.arraycopy(propertyStorage7.data, 0, bArr, 384, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        ArrayList arrayList = this.additionalPropertySets;
        if (arrayList == null) {
            this.out.write(bArr);
            return;
        }
        int i16 = this.excelDataStartBlock + this.excelDataBlocks + 16;
        Iterator it3 = arrayList.iterator();
        int i17 = 0;
        while (it3.hasNext()) {
            ReadPropertyStorage readPropertyStorage3 = (ReadPropertyStorage) it3.next();
            int i18 = readPropertyStorage3.data.length > 4096 ? i16 : i17;
            BaseCompoundFile.PropertyStorage propertyStorage8 = new BaseCompoundFile.PropertyStorage(readPropertyStorage3.propertyStorage.name);
            propertyStorage8.setType(readPropertyStorage3.propertyStorage.type);
            propertyStorage8.setStartBlock(i18);
            propertyStorage8.setSize(readPropertyStorage3.propertyStorage.size);
            BaseCompoundFile.PropertyStorage propertyStorage9 = readPropertyStorage3.propertyStorage;
            int i19 = propertyStorage9.previous;
            int i20 = i19 != -1 ? iArr[i19] : -1;
            int i21 = propertyStorage9.next;
            int i22 = i21 != -1 ? iArr[i21] : -1;
            int i23 = propertyStorage9.child;
            int i24 = i23 != -1 ? iArr[i23] : -1;
            propertyStorage8.setPrevious(i20);
            propertyStorage8.setNext(i22);
            propertyStorage8.setChild(i24);
            System.arraycopy(propertyStorage8.data, 0, bArr, i6, BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
            i6 += BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE;
            byte[] bArr2 = readPropertyStorage3.data;
            if (bArr2.length > 4096) {
                i16 += getBigBlocksRequired(bArr2.length);
            } else {
                i17 += getSmallBlocksRequired(bArr2.length);
            }
        }
        this.out.write(bArr);
    }

    private void writeSmallBlockDepot() {
        ArrayList arrayList = this.additionalPropertySets;
        if (arrayList == null) {
            return;
        }
        byte[] bArr = new byte[this.numSmallBlockDepotBlocks * BaseCompoundFile.BIG_BLOCK_SIZE];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            ReadPropertyStorage readPropertyStorage = (ReadPropertyStorage) it.next();
            byte[] bArr2 = readPropertyStorage.data;
            if (bArr2.length <= 4096) {
                int smallBlocksRequired = getSmallBlocksRequired(bArr2.length) * 64;
                byte[] bArr3 = readPropertyStorage.data;
                System.arraycopy(bArr3, 0, bArr, i2, bArr3.length);
                i2 += smallBlocksRequired;
            }
        }
        this.out.write(bArr);
    }

    private void writeSmallBlockDepotChain() {
        if (this.sbdStartBlockChain == -2) {
            return;
        }
        byte[] bArr = new byte[this.numSmallBlockDepotChainBlocks * BaseCompoundFile.BIG_BLOCK_SIZE];
        Iterator it = this.additionalPropertySets.iterator();
        int i2 = 0;
        int i3 = 1;
        while (it.hasNext()) {
            byte[] bArr2 = ((ReadPropertyStorage) it.next()).data;
            if (bArr2.length <= 4096 && bArr2.length != 0) {
                int smallBlocksRequired = getSmallBlocksRequired(bArr2.length);
                for (int i4 = 0; i4 < smallBlocksRequired - 1; i4++) {
                    IntegerHelper.getFourBytes(i3, bArr, i2);
                    i2 += 4;
                    i3++;
                }
                IntegerHelper.getFourBytes(-2, bArr, i2);
                i2 += 4;
                i3++;
            }
        }
        this.out.write(bArr);
    }

    private void writeSummaryData() {
        this.out.write(new byte[4096]);
    }

    public void write() {
        writeHeader();
        writeExcelData();
        writeDocumentSummaryData();
        writeSummaryData();
        writeAdditionalPropertySets();
        writeSmallBlockDepot();
        writeSmallBlockDepotChain();
        writeBigBlockDepot();
        writePropertySets();
    }
}
