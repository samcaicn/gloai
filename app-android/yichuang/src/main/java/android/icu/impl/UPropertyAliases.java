package android.icu.impl;

import android.icu.impl.ICUBinary;
import android.icu.util.BytesTrie;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class UPropertyAliases {
    private static final int DATA_FORMAT = 1886282093;
    public static final UPropertyAliases INSTANCE;
    private static final IsAcceptable IS_ACCEPTABLE = new IsAcceptable();
    private static final int IX_BYTE_TRIES_OFFSET = 1;
    private static final int IX_NAME_GROUPS_OFFSET = 2;
    private static final int IX_RESERVED3_OFFSET = 3;
    private static final int IX_VALUE_MAPS_OFFSET = 0;
    private byte[] bytesTries;
    private String nameGroups;
    private int[] valueMaps;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class IsAcceptable implements ICUBinary.Authenticate {
        private IsAcceptable() {
        }

        @Override // android.icu.impl.ICUBinary.Authenticate
        public boolean isDataVersionAcceptable(byte[] version) {
            return version[0] == 2;
        }
    }

    static {
        try {
            INSTANCE = new UPropertyAliases();
        } catch (IOException e) {
            MissingResourceException mre = new MissingResourceException("Could not construct UPropertyAliases. Missing pnames.icu", "", "");
            mre.initCause(e);
            throw mre;
        }
    }

    private void load(ByteBuffer bytes) throws IOException {
        ICUBinary.readHeader(bytes, DATA_FORMAT, IS_ACCEPTABLE);
        int indexesLength = bytes.getInt() / 4;
        if (indexesLength < 8) {
            throw new IOException("pnames.icu: not enough indexes");
        }
        int[] inIndexes = new int[indexesLength];
        inIndexes[0] = indexesLength * 4;
        for (int i = 1; i < indexesLength; i++) {
            inIndexes[i] = bytes.getInt();
        }
        int i2 = inIndexes[0];
        int nextOffset = inIndexes[1];
        int numInts = (nextOffset - i2) / 4;
        this.valueMaps = ICUBinary.getInts(bytes, numInts, 0);
        int nextOffset2 = inIndexes[2];
        this.bytesTries = new byte[nextOffset2 - nextOffset];
        bytes.get(this.bytesTries);
        int numBytes = inIndexes[3] - nextOffset2;
        StringBuilder sb = new StringBuilder(numBytes);
        for (int i3 = 0; i3 < numBytes; i3++) {
            sb.append((char) bytes.get());
        }
        this.nameGroups = sb.toString();
    }

    private UPropertyAliases() throws IOException {
        ByteBuffer bytes = ICUBinary.getRequiredData("pnames.icu");
        load(bytes);
    }

    private int findProperty(int property) {
        int i = 1;
        for (int numRanges = this.valueMaps[0]; numRanges > 0; numRanges--) {
            int start = this.valueMaps[i];
            int limit = this.valueMaps[i + 1];
            int i2 = i + 2;
            if (property < start) {
                break;
            }
            if (property < limit) {
                return ((property - start) * 2) + i2;
            }
            i = i2 + ((limit - start) * 2);
        }
        return 0;
    }

    private int findPropertyValueNameGroup(int valueMapIndex, int value) {
        if (valueMapIndex == 0) {
            return 0;
        }
        int valueMapIndex2 = valueMapIndex + 1;
        int valueMapIndex3 = valueMapIndex2 + 1;
        int numRanges = this.valueMaps[valueMapIndex2];
        if (numRanges >= 16) {
            int nameGroupOffsetsStart = (valueMapIndex3 + numRanges) - 16;
            do {
                int v = this.valueMaps[valueMapIndex3];
                if (value < v) {
                    break;
                }
                if (value == v) {
                    return this.valueMaps[(nameGroupOffsetsStart + valueMapIndex3) - valueMapIndex3];
                }
                valueMapIndex3++;
            } while (valueMapIndex3 < nameGroupOffsetsStart);
        } else {
            while (numRanges > 0) {
                int start = this.valueMaps[valueMapIndex3];
                int limit = this.valueMaps[valueMapIndex3 + 1];
                int valueMapIndex4 = valueMapIndex3 + 2;
                if (value < start) {
                    break;
                }
                if (value < limit) {
                    return this.valueMaps[(valueMapIndex4 + value) - start];
                }
                valueMapIndex3 = valueMapIndex4 + (limit - start);
                numRanges--;
            }
        }
        return 0;
    }

    private String getName(int nameGroupsIndex, int nameIndex) {
        int nameGroupsIndex2;
        int nameGroupsIndex3 = nameGroupsIndex + 1;
        int numNames = this.nameGroups.charAt(nameGroupsIndex);
        if (nameIndex < 0 || numNames <= nameIndex) {
            throw new IllegalIcuArgumentException("Invalid property (value) name choice");
        }
        while (nameIndex > 0) {
            while (true) {
                nameGroupsIndex2 = nameGroupsIndex3 + 1;
                if (this.nameGroups.charAt(nameGroupsIndex3) != 0) {
                    nameGroupsIndex3 = nameGroupsIndex2;
                }
            }
            nameIndex--;
            nameGroupsIndex3 = nameGroupsIndex2;
        }
        int nameStart = nameGroupsIndex3;
        while (this.nameGroups.charAt(nameGroupsIndex3) != 0) {
            nameGroupsIndex3++;
        }
        if (nameStart == nameGroupsIndex3) {
            return null;
        }
        return this.nameGroups.substring(nameStart, nameGroupsIndex3);
    }

    private static int asciiToLowercase(int c) {
        return (65 > c || c > 90) ? c : c + 32;
    }

    private boolean containsName(BytesTrie trie, CharSequence name) {
        BytesTrie.Result result = BytesTrie.Result.NO_VALUE;
        for (int i = 0; i < name.length(); i++) {
            int c = name.charAt(i);
            if (c != 45 && c != 95 && c != 32 && (9 > c || c > 13)) {
                if (!result.hasNext()) {
                    return false;
                }
                result = trie.next(asciiToLowercase(c));
            }
        }
        return result.hasValue();
    }

    public String getPropertyName(int property, int nameChoice) {
        int valueMapIndex = findProperty(property);
        if (valueMapIndex == 0) {
            throw new IllegalArgumentException("Invalid property enum " + property + " (0x" + Integer.toHexString(property) + ")");
        }
        return getName(this.valueMaps[valueMapIndex], nameChoice);
    }

    public String getPropertyValueName(int property, int value, int nameChoice) {
        int valueMapIndex = findProperty(property);
        if (valueMapIndex == 0) {
            throw new IllegalArgumentException("Invalid property enum " + property + " (0x" + Integer.toHexString(property) + ")");
        }
        int nameGroupOffset = findPropertyValueNameGroup(this.valueMaps[valueMapIndex + 1], value);
        if (nameGroupOffset == 0) {
            throw new IllegalArgumentException("Property " + property + " (0x" + Integer.toHexString(property) + ") does not have named values");
        }
        return getName(nameGroupOffset, nameChoice);
    }

    private int getPropertyOrValueEnum(int bytesTrieOffset, CharSequence alias) {
        BytesTrie trie = new BytesTrie(this.bytesTries, bytesTrieOffset);
        if (containsName(trie, alias)) {
            return trie.getValue();
        }
        return -1;
    }

    public int getPropertyEnum(CharSequence alias) {
        return getPropertyOrValueEnum(0, alias);
    }

    public int getPropertyValueEnum(int property, CharSequence alias) {
        int valueMapIndex = findProperty(property);
        if (valueMapIndex == 0) {
            throw new IllegalArgumentException("Invalid property enum " + property + " (0x" + Integer.toHexString(property) + ")");
        }
        int valueMapIndex2 = this.valueMaps[valueMapIndex + 1];
        if (valueMapIndex2 == 0) {
            throw new IllegalArgumentException("Property " + property + " (0x" + Integer.toHexString(property) + ") does not have named values");
        }
        return getPropertyOrValueEnum(this.valueMaps[valueMapIndex2], alias);
    }

    public int getPropertyValueEnumNoThrow(int property, CharSequence alias) {
        int valueMapIndex;
        int valueMapIndex2 = findProperty(property);
        if (valueMapIndex2 == 0 || (valueMapIndex = this.valueMaps[valueMapIndex2 + 1]) == 0) {
            return -1;
        }
        return getPropertyOrValueEnum(this.valueMaps[valueMapIndex], alias);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int compare(java.lang.String r8, java.lang.String r9) {
        /*
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
        L4:
            int r4 = r8.length()
            if (r0 >= r4) goto L15
            char r2 = r8.charAt(r0)
            switch(r2) {
                case 9: goto L12;
                case 10: goto L12;
                case 11: goto L12;
                case 12: goto L12;
                case 13: goto L12;
                case 32: goto L12;
                case 45: goto L12;
                case 95: goto L12;
                default: goto L11;
            }
        L11:
            goto L15
        L12:
            int r0 = r0 + 1
            goto L4
        L15:
            int r4 = r9.length()
            if (r1 >= r4) goto L26
            char r3 = r9.charAt(r1)
            switch(r3) {
                case 9: goto L23;
                case 10: goto L23;
                case 11: goto L23;
                case 12: goto L23;
                case 13: goto L23;
                case 32: goto L23;
                case 45: goto L23;
                case 95: goto L23;
                default: goto L22;
            }
        L22:
            goto L26
        L23:
            int r1 = r1 + 1
            goto L15
        L26:
            int r4 = r8.length()
            r5 = 0
            r6 = 1
            if (r0 != r4) goto L30
            r4 = r6
            goto L31
        L30:
            r4 = r5
        L31:
            int r7 = r9.length()
            if (r1 != r7) goto L38
            goto L39
        L38:
            r6 = r5
        L39:
            if (r4 == 0) goto L40
            if (r6 == 0) goto L3e
            return r5
        L3e:
            r2 = 0
            goto L43
        L40:
            if (r6 == 0) goto L43
            r3 = 0
        L43:
            int r5 = asciiToLowercase(r2)
            int r7 = asciiToLowercase(r3)
            int r5 = r5 - r7
            if (r5 == 0) goto L4f
            return r5
        L4f:
            int r0 = r0 + 1
            int r1 = r1 + 1
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.UPropertyAliases.compare(java.lang.String, java.lang.String):int");
    }
}
