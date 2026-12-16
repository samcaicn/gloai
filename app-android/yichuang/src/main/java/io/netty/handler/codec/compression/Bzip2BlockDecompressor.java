package io.netty.handler.codec.compression;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class Bzip2BlockDecompressor {
    private final int blockCRC;
    private final boolean blockRandomised;
    private final byte[] bwtBlock;
    private int bwtBlockLength;
    private int bwtBytesDecoded;
    private int bwtCurrentMergedPointer;
    private int[] bwtMergedPointers;
    private final int bwtStartPointer;
    public int huffmanEndOfBlockSymbol;
    public int huffmanInUse16;
    private int mtfValue;
    private int randomIndex;
    private final Bzip2BitReader reader;
    private int repeatCount;
    private int rleAccumulator;
    private int rleRepeat;
    private final Crc32 crc = new Crc32();
    public final byte[] huffmanSymbolMap = new byte[256];
    private final int[] bwtByteCounts = new int[256];
    private int rleLastDecodedByte = -1;
    private int randomCount = Bzip2Rand.rNums(0) - 1;
    private final Bzip2MoveToFrontTable symbolMTF = new Bzip2MoveToFrontTable();
    private int repeatIncrement = 1;

    public Bzip2BlockDecompressor(int i2, int i3, boolean z, int i4, Bzip2BitReader bzip2BitReader) {
        this.bwtBlock = new byte[i2];
        this.blockCRC = i3;
        this.blockRandomised = z;
        this.bwtStartPointer = i4;
        this.reader = bzip2BitReader;
    }

    private int decodeNextBWTByte() {
        int i2 = this.bwtCurrentMergedPointer;
        int i3 = i2 & 255;
        this.bwtCurrentMergedPointer = this.bwtMergedPointers[i2 >>> 8];
        if (this.blockRandomised) {
            int i4 = this.randomCount - 1;
            this.randomCount = i4;
            if (i4 == 0) {
                i3 ^= 1;
                int i5 = (this.randomIndex + 1) % 512;
                this.randomIndex = i5;
                this.randomCount = Bzip2Rand.rNums(i5);
            }
        }
        this.bwtBytesDecoded++;
        return i3;
    }

    private void initialiseInverseBWT() {
        int i2 = this.bwtStartPointer;
        byte[] bArr = this.bwtBlock;
        int i3 = this.bwtBlockLength;
        int[] iArr = new int[i3];
        int[] iArr2 = new int[256];
        if (i2 < 0 || i2 >= i3) {
            throw new DecompressionException("start pointer invalid");
        }
        System.arraycopy((Object) this.bwtByteCounts, 0, (Object) iArr2, 1, 255);
        for (int i4 = 2; i4 <= 255; i4++) {
            iArr2[i4] = iArr2[i4] + iArr2[i4 - 1];
        }
        for (int i5 = 0; i5 < this.bwtBlockLength; i5++) {
            int i6 = bArr[i5] & 255;
            int i7 = iArr2[i6];
            iArr2[i6] = i7 + 1;
            iArr[i7] = (i5 << 8) + i6;
        }
        this.bwtMergedPointers = iArr;
        this.bwtCurrentMergedPointer = iArr[i2];
    }

    public int blockLength() {
        return this.bwtBlockLength;
    }

    public int checkCRC() {
        int crc = this.crc.getCRC();
        if (this.blockCRC == crc) {
            return crc;
        }
        throw new DecompressionException("block CRC error");
    }

    public boolean decodeHuffmanData(Bzip2HuffmanStageDecoder bzip2HuffmanStageDecoder) {
        Bzip2BitReader bzip2BitReader = this.reader;
        byte[] bArr = this.bwtBlock;
        byte[] bArr2 = this.huffmanSymbolMap;
        int length = bArr.length;
        int i2 = this.huffmanEndOfBlockSymbol;
        int[] iArr = this.bwtByteCounts;
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = this.symbolMTF;
        int i3 = this.bwtBlockLength;
        int i4 = this.repeatCount;
        int i5 = this.repeatIncrement;
        int i6 = this.mtfValue;
        while (bzip2BitReader.hasReadableBits(23)) {
            int nextSymbol = bzip2HuffmanStageDecoder.nextSymbol();
            if (nextSymbol == 0) {
                i4 += i5;
                i5 <<= 1;
            } else if (nextSymbol == 1) {
                i5 <<= 1;
                i4 += i5;
            } else {
                if (i4 > 0) {
                    if (i3 + i4 > length) {
                        throw new DecompressionException("block exceeds declared block size");
                    }
                    byte b2 = bArr2[i6];
                    int i7 = b2 & 255;
                    iArr[i7] = iArr[i7] + i4;
                    while (true) {
                        i4--;
                        if (i4 < 0) {
                            break;
                        }
                        bArr[i3] = b2;
                        i3++;
                    }
                    i4 = 0;
                    i5 = 1;
                }
                if (nextSymbol == i2) {
                    this.bwtBlockLength = i3;
                    initialiseInverseBWT();
                    return true;
                }
                if (i3 >= length) {
                    throw new DecompressionException("block exceeds declared block size");
                }
                i6 = bzip2MoveToFrontTable.indexToFront(nextSymbol - 1) & 255;
                byte b3 = bArr2[i6];
                int i8 = b3 & 255;
                iArr[i8] = iArr[i8] + 1;
                bArr[i3] = b3;
                i3++;
            }
        }
        this.bwtBlockLength = i3;
        this.repeatCount = i4;
        this.repeatIncrement = i5;
        this.mtfValue = i6;
        return false;
    }

    public int read() {
        while (true) {
            int i2 = this.rleRepeat;
            if (i2 >= 1) {
                this.rleRepeat = i2 - 1;
                return this.rleLastDecodedByte;
            }
            if (this.bwtBytesDecoded == this.bwtBlockLength) {
                return -1;
            }
            int decodeNextBWTByte = decodeNextBWTByte();
            if (decodeNextBWTByte != this.rleLastDecodedByte) {
                this.rleLastDecodedByte = decodeNextBWTByte;
                this.rleRepeat = 1;
                this.rleAccumulator = 1;
                this.crc.updateCRC(decodeNextBWTByte);
            } else {
                int i3 = this.rleAccumulator + 1;
                this.rleAccumulator = i3;
                if (i3 == 4) {
                    int decodeNextBWTByte2 = decodeNextBWTByte() + 1;
                    this.rleRepeat = decodeNextBWTByte2;
                    this.rleAccumulator = 0;
                    this.crc.updateCRC(decodeNextBWTByte, decodeNextBWTByte2);
                } else {
                    this.rleRepeat = 1;
                    this.crc.updateCRC(decodeNextBWTByte);
                }
            }
        }
    }
}
