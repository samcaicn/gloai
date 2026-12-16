package java.io;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Bits {
    Bits() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getBoolean(byte[] b, int off) {
        return b[off] != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static char getChar(byte[] b, int off) {
        return (char) ((b[off + 1] & Character.DIRECTIONALITY_UNDEFINED) + (b[off] << 8));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static short getShort(byte[] b, int off) {
        return (short) ((b[off + 1] & Character.DIRECTIONALITY_UNDEFINED) + (b[off] << 8));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getInt(byte[] b, int off) {
        return (b[off + 3] & Character.DIRECTIONALITY_UNDEFINED) + ((b[off + 2] & Character.DIRECTIONALITY_UNDEFINED) << 8) + ((b[off + 1] & Character.DIRECTIONALITY_UNDEFINED) << 16) + (b[off] << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float getFloat(byte[] b, int off) {
        return Float.intBitsToFloat(getInt(b, off));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long getLong(byte[] b, int off) {
        return (b[off + 7] & 255) + ((b[off + 6] & 255) << 8) + ((b[off + 5] & 255) << 16) + ((b[off + 4] & 255) << 24) + ((b[off + 3] & 255) << 32) + ((b[off + 2] & 255) << 40) + ((255 & b[off + 1]) << 48) + (b[off] << 56);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static double getDouble(byte[] b, int off) {
        return Double.longBitsToDouble(getLong(b, off));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putBoolean(byte[] bArr, int i, boolean z) {
        bArr[i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putChar(byte[] b, int off, char val) {
        b[off + 1] = (byte) val;
        b[off] = (byte) (val >>> '\b');
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putShort(byte[] b, int off, short val) {
        b[off + 1] = (byte) val;
        b[off] = (byte) (val >>> 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putInt(byte[] b, int off, int val) {
        b[off + 3] = (byte) val;
        b[off + 2] = (byte) (val >>> 8);
        b[off + 1] = (byte) (val >>> 16);
        b[off] = (byte) (val >>> 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putFloat(byte[] b, int off, float val) {
        putInt(b, off, Float.floatToIntBits(val));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putLong(byte[] b, int off, long val) {
        b[off + 7] = (byte) val;
        b[off + 6] = (byte) (val >>> 8);
        b[off + 5] = (byte) (val >>> 16);
        b[off + 4] = (byte) (val >>> 24);
        b[off + 3] = (byte) (val >>> 32);
        b[off + 2] = (byte) (val >>> 40);
        b[off + 1] = (byte) (val >>> 48);
        b[off] = (byte) (val >>> 56);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void putDouble(byte[] b, int off, double val) {
        putLong(b, off, Double.doubleToLongBits(val));
    }
}
