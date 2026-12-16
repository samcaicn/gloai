package java.text;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
final class EntryPair {
    public String entryName;
    public boolean fwd;
    public int value;

    public EntryPair(String name, int value) {
        this(name, value, true);
    }

    public EntryPair(String name, int value, boolean fwd) {
        this.entryName = name;
        this.value = value;
        this.fwd = fwd;
    }
}
