package android.icu.message2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class InputSource {
    final String buffer;
    private int cursor;
    private int lastReadCursor = -1;
    private int lastReadCount = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InputSource(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string should not be null");
        }
        this.buffer = input;
        this.cursor = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean atEnd() {
        return this.cursor >= this.buffer.length();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int peekChar() {
        if (atEnd()) {
            return -1;
        }
        return this.buffer.charAt(this.cursor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int readCodePoint() {
        if (this.lastReadCursor != this.cursor) {
            this.lastReadCursor = this.cursor;
            this.lastReadCount = 1;
        } else {
            this.lastReadCount++;
            if (this.lastReadCount >= 10) {
                throw new RuntimeException("Stuck in a loop!");
            }
        }
        if (atEnd()) {
            return -1;
        }
        String str = this.buffer;
        int i = this.cursor;
        this.cursor = i + 1;
        char c = str.charAt(i);
        if (Character.isHighSurrogate(c) && !atEnd()) {
            String str2 = this.buffer;
            int i2 = this.cursor;
            this.cursor = i2 + 1;
            char c2 = str2.charAt(i2);
            if (Character.isLowSurrogate(c2)) {
                return Character.toCodePoint(c, c2);
            }
            this.cursor--;
            return c;
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void backup(int amount) {
        this.cursor -= amount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPosition() {
        return this.cursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void skip(int amount) {
        this.cursor += amount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void gotoPosition(int position) {
        this.cursor = position;
    }
}
