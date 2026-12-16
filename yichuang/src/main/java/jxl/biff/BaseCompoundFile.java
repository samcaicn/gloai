package jxl.biff;

import common.Assert;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class BaseCompoundFile {
    public static final int BIG_BLOCK_DEPOT_BLOCKS_POS = 76;
    public static final int BIG_BLOCK_SIZE = 512;
    private static final int CHILD_POS = 76;
    private static final int COLOUR_POS = 67;
    public static final String COMP_OBJ_NAME = "\u0001CompObj";
    public static final int DIRECTORY_PS_TYPE = 1;
    public static final int EXTENSION_BLOCK_POS = 68;
    public static final int FILE_PS_TYPE = 2;
    private static final int NEXT_POS = 72;
    public static final int NONE_PS_TYPE = 0;
    public static final int NUM_BIG_BLOCK_DEPOT_BLOCKS_POS = 44;
    public static final int NUM_EXTENSION_BLOCK_POS = 72;
    public static final int NUM_SMALL_BLOCK_DEPOT_BLOCKS_POS = 64;
    private static final int PREVIOUS_POS = 68;
    public static final int PROPERTY_STORAGE_BLOCK_SIZE = 128;
    public static final int ROOT_ENTRY_PS_TYPE = 5;
    public static final int ROOT_START_BLOCK_POS = 48;
    private static final int SIZE_OF_NAME_POS = 64;
    private static final int SIZE_POS = 120;
    public static final int SMALL_BLOCK_DEPOT_BLOCK_POS = 60;
    public static final int SMALL_BLOCK_SIZE = 64;
    public static final int SMALL_BLOCK_THRESHOLD = 4096;
    private static final int START_BLOCK_POS = 116;
    private static final int TYPE_POS = 66;
    public static final byte[] IDENTIFIER = {-48, -49, 17, -32, -95, -79, BinaryMemcacheOpcodes.PREPENDQ, -31};
    public static final String ROOT_ENTRY_NAME = "Root Entry";
    public static final String WORKBOOK_NAME = "Workbook";
    public static final String SUMMARY_INFORMATION_NAME = "\u0005SummaryInformation";
    public static final String DOCUMENT_SUMMARY_INFORMATION_NAME = "\u0005DocumentSummaryInformation";
    public static final String[] STANDARD_PROPERTY_SETS = {ROOT_ENTRY_NAME, WORKBOOK_NAME, SUMMARY_INFORMATION_NAME, DOCUMENT_SUMMARY_INFORMATION_NAME};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class PropertyStorage {
        public int child;
        public int colour;
        public byte[] data;
        public String name;
        public int next;
        public int previous;
        public int size;
        public int startBlock;
        public int type;

        public PropertyStorage(byte[] bArr) {
            this.data = bArr;
            int i2 = IntegerHelper.getInt(bArr[64], bArr[65]);
            byte[] bArr2 = this.data;
            this.type = bArr2[66];
            this.colour = bArr2[67];
            this.startBlock = IntegerHelper.getInt(bArr2[116], bArr2[117], bArr2[118], bArr2[119]);
            byte[] bArr3 = this.data;
            this.size = IntegerHelper.getInt(bArr3[120], bArr3[121], bArr3[122], bArr3[123]);
            byte[] bArr4 = this.data;
            this.previous = IntegerHelper.getInt(bArr4[68], bArr4[69], bArr4[70], bArr4[71]);
            byte[] bArr5 = this.data;
            this.next = IntegerHelper.getInt(bArr5[72], bArr5[73], bArr5[74], bArr5[75]);
            byte[] bArr6 = this.data;
            this.child = IntegerHelper.getInt(bArr6[76], bArr6[77], bArr6[78], bArr6[79]);
            int i3 = i2 > 2 ? (i2 - 1) / 2 : 0;
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i4 = 0; i4 < i3; i4++) {
                stringBuffer.append((char) this.data[i4 * 2]);
            }
            this.name = stringBuffer.toString();
        }

        public void setChild(int i2) {
            this.child = i2;
            IntegerHelper.getFourBytes(i2, this.data, 76);
        }

        public void setColour(int i2) {
            int i3 = i2 == 0 ? 0 : 1;
            this.colour = i3;
            this.data[67] = (byte) i3;
        }

        public void setNext(int i2) {
            this.next = i2;
            IntegerHelper.getFourBytes(i2, this.data, 72);
        }

        public void setPrevious(int i2) {
            this.previous = i2;
            IntegerHelper.getFourBytes(i2, this.data, 68);
        }

        public void setSize(int i2) {
            this.size = i2;
            IntegerHelper.getFourBytes(i2, this.data, 120);
        }

        public void setStartBlock(int i2) {
            this.startBlock = i2;
            IntegerHelper.getFourBytes(i2, this.data, 116);
        }

        public void setType(int i2) {
            this.type = i2;
            this.data[66] = (byte) i2;
        }

        public PropertyStorage(String str) {
            this.data = new byte[BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE];
            Assert.verify(str.length() < 32);
            IntegerHelper.getTwoBytes((str.length() + 1) * 2, this.data, 64);
            for (int i2 = 0; i2 < str.length(); i2++) {
                this.data[i2 * 2] = (byte) str.charAt(i2);
            }
        }
    }
}
