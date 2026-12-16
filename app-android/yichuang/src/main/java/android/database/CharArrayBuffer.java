package android.database;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class CharArrayBuffer {
    public char[] data;
    public int sizeCopied;

    public CharArrayBuffer(int size) {
        this.data = new char[size];
    }

    public CharArrayBuffer(char[] buf) {
        this.data = buf;
    }
}
