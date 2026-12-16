package jxl.biff;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class IntegerHelper {
    private IntegerHelper() {
    }

    public static byte[] getFourBytes(int i2) {
        byte[] bArr = new byte[4];
        getTwoBytes(65535 & i2, bArr, 0);
        getTwoBytes((i2 & (-65536)) >> 16, bArr, 2);
        return bArr;
    }

    public static int getInt(byte b, byte b2) {
        return (b & 255) | ((b2 & 255) << 8);
    }

    public static int getInt(byte b, byte b2, byte b3, byte b4) {
        return getInt(b, b2) | (getInt(b3, b4) << 16);
    }

    public static short getShort(byte b, byte b2) {
        return (short) (((short) (b & 255)) | (((short) (b2 & 255)) << 8));
    }

    public static void getTwoBytes(int i2, byte[] bArr, int i3) {
        byte[] twoBytes = getTwoBytes(i2);
        bArr[i3] = twoBytes[0];
        bArr[i3 + 1] = twoBytes[1];
    }

    public static byte[] getTwoBytes(int i2) {
        return new byte[]{(byte) (i2 & 255), (byte) ((i2 & 65280) >> 8)};
    }

    public static void getFourBytes(int i2, byte[] bArr, int i3) {
        byte[] fourBytes = getFourBytes(i2);
        bArr[i3] = fourBytes[0];
        bArr[i3 + 1] = fourBytes[1];
        bArr[i3 + 2] = fourBytes[2];
        bArr[i3 + 3] = fourBytes[3];
    }
}
