package android.icu.message2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class StringView implements CharSequence {
    final int offset;
    final String text;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StringView(String text, int offset) {
        this.offset = offset;
        this.text = text;
    }

    StringView(String text) {
        this(text, 0);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.text.length() - this.offset;
    }

    @Override // java.lang.CharSequence
    public char charAt(int index) {
        return this.text.charAt(this.offset + index);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int start, int end) {
        return this.text.subSequence(this.offset + start, this.offset + end);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text.substring(this.offset);
    }
}
