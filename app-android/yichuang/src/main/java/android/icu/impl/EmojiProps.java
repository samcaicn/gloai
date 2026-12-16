package android.icu.impl;

import android.icu.impl.ICUBinary;
import android.icu.text.UnicodeSet;
import android.icu.util.BytesTrie;
import android.icu.util.CharsTrie;
import android.icu.util.CodePointMap;
import android.icu.util.CodePointTrie;
import android.icu.util.ICUUncheckedIOException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class EmojiProps {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BIT_BASIC_EMOJI = 6;
    private static final int BIT_EMOJI = 0;
    private static final int BIT_EMOJI_COMPONENT = 4;
    private static final int BIT_EMOJI_MODIFIER = 2;
    private static final int BIT_EMOJI_MODIFIER_BASE = 3;
    private static final int BIT_EMOJI_PRESENTATION = 1;
    private static final int BIT_EXTENDED_PICTOGRAPHIC = 5;
    private static final int DATA_FORMAT = 1164799850;
    private static final int IX_BASIC_EMOJI_TRIE_OFFSET = 4;
    private static final int IX_CPTRIE_OFFSET = 0;
    private static final int IX_RGI_EMOJI_ZWJ_SEQUENCE_TRIE_OFFSET = 9;
    private CodePointTrie.Fast8 cpTrie;
    private String[] stringTries = new String[6];
    private static final IsAcceptable IS_ACCEPTABLE = new IsAcceptable();
    public static final EmojiProps INSTANCE = new EmojiProps();
    private static final byte[] bitFlags = {0, 1, 2, 3, 4, -1, -1, 5, 6, -1, -1, -1, -1, -1, 6};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class IsAcceptable implements ICUBinary.Authenticate {
        private IsAcceptable() {
        }

        @Override // android.icu.impl.ICUBinary.Authenticate
        public boolean isDataVersionAcceptable(byte[] version) {
            return version[0] == 1;
        }
    }

    private static int getStringTrieIndex(int i) {
        return i - 4;
    }

    private EmojiProps() {
        this.cpTrie = null;
        ByteBuffer bytes = ICUBinary.getRequiredData("uemoji.icu");
        try {
            ICUBinary.readHeaderAndDataVersion(bytes, DATA_FORMAT, IS_ACCEPTABLE);
            int startPos = bytes.position();
            int cpTrieOffset = bytes.getInt();
            int indexesLength = cpTrieOffset / 4;
            if (indexesLength <= 9) {
                throw new ICUUncheckedIOException("Emoji properties data: not enough indexes");
            }
            int[] inIndexes = new int[indexesLength];
            inIndexes[0] = cpTrieOffset;
            for (int i = 1; i < indexesLength; i++) {
                inIndexes[i] = bytes.getInt();
            }
            int i2 = 0 + 1;
            int i3 = inIndexes[0];
            int nextOffset = inIndexes[i2];
            this.cpTrie = CodePointTrie.Fast8.fromBinary(bytes);
            int pos = bytes.position() - startPos;
            ICUBinary.skipBytes(bytes, nextOffset - pos);
            ICUBinary.skipBytes(bytes, inIndexes[4] - nextOffset);
            for (int i4 = 4; i4 <= 9; i4++) {
                int offset = inIndexes[i4];
                int nextOffset2 = inIndexes[i4 + 1];
                if (nextOffset2 > offset) {
                    this.stringTries[getStringTrieIndex(i4)] = ICUBinary.getString(bytes, (nextOffset2 - offset) / 2, 0);
                }
            }
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    public UnicodeSet addPropertyStarts(UnicodeSet set) {
        CodePointMap.Range range = new CodePointMap.Range();
        for (int start = 0; this.cpTrie.getRange(start, null, range); start = range.getEnd() + 1) {
            set.add(start);
        }
        return set;
    }

    public boolean hasBinaryProperty(int c, int which) {
        int bit;
        if (which < 57 || 71 < which || (bit = bitFlags[which - 57]) < 0) {
            return false;
        }
        int bits = this.cpTrie.get(c);
        return ((bits >> bit) & 1) != 0;
    }

    public boolean hasBinaryProperty(CharSequence s, int which) {
        int length = s.length();
        if (length == 0 || which < 65 || 71 < which) {
            return false;
        }
        int firstProp = which;
        int lastProp = which;
        if (which == 71) {
            firstProp = 65;
            lastProp = 70;
        }
        for (int prop = firstProp; prop <= lastProp; prop++) {
            String trieUChars = this.stringTries[prop - 65];
            if (trieUChars != null) {
                CharsTrie trie = new CharsTrie(trieUChars, 0);
                BytesTrie.Result result = trie.next(s, 0, length);
                if (result.hasValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addStrings(int which, UnicodeSet set) {
        if (which < 65 || 71 < which) {
            return;
        }
        int firstProp = which;
        int lastProp = which;
        if (which == 71) {
            firstProp = 65;
            lastProp = 70;
        }
        for (int prop = firstProp; prop <= lastProp; prop++) {
            String trieUChars = this.stringTries[prop - 65];
            if (trieUChars != null) {
                CharsTrie trie = new CharsTrie(trieUChars, 0);
                Iterator<CharsTrie.Entry> iterator2 = trie.iterator2();
                while (iterator2.hasNext()) {
                    CharsTrie.Entry entry = iterator2.next();
                    set.add(entry.chars);
                }
            }
        }
    }
}
