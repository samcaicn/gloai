package android.icu.impl.coll;

import android.icu.impl.Normalizer2Impl;
import android.icu.text.ArabicShaping;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CollationFastLatin {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int BAIL_OUT = 1;
    public static final int BAIL_OUT_RESULT = -2;
    static final int CASE_AND_TERTIARY_MASK = 31;
    static final int CASE_MASK = 24;
    static final int COMMON_SEC = 160;
    static final int COMMON_SEC_PLUS_OFFSET = 192;
    static final int COMMON_TER = 0;
    static final int COMMON_TER_PLUS_OFFSET = 32;
    static final int CONTRACTION = 1024;
    static final int CONTR_CHAR_MASK = 511;
    static final int CONTR_LENGTH_SHIFT = 9;
    static final int EOS = 2;
    static final int EXPANSION = 2048;
    static final int INDEX_MASK = 1023;
    public static final int LATIN_LIMIT = 384;
    public static final int LATIN_MAX = 383;
    static final int LATIN_MAX_UTF8_LEAD = 197;
    static final int LONG_INC = 8;
    static final int LONG_PRIMARY_MASK = 65528;
    static final int LOWER_CASE = 8;
    static final int MAX_LONG = 4088;
    static final int MAX_SEC_AFTER = 352;
    static final int MAX_SEC_BEFORE = 128;
    static final int MAX_SEC_HIGH = 992;
    static final int MAX_SHORT = 64512;
    static final int MAX_TER_AFTER = 7;
    static final int MERGE_WEIGHT = 3;
    static final int MIN_LONG = 3072;
    static final int MIN_SEC_AFTER = 192;
    static final int MIN_SEC_BEFORE = 0;
    static final int MIN_SEC_HIGH = 384;
    static final int MIN_SHORT = 4096;
    static final int NUM_FAST_CHARS = 448;
    static final int PUNCT_LIMIT = 8256;
    static final int PUNCT_START = 8192;
    static final int SECONDARY_MASK = 992;
    static final int SEC_INC = 32;
    static final int SEC_OFFSET = 32;
    static final int SHORT_INC = 1024;
    static final int SHORT_PRIMARY_MASK = 64512;
    static final int TERTIARY_MASK = 7;
    static final int TER_OFFSET = 32;
    static final int TWO_CASES_MASK = 1572888;
    static final int TWO_COMMON_SEC_PLUS_OFFSET = 12583104;
    static final int TWO_COMMON_TER_PLUS_OFFSET = 2097184;
    static final int TWO_LONG_PRIMARIES_MASK = -458760;
    static final int TWO_LOWER_CASES = 524296;
    static final int TWO_SECONDARIES_MASK = 65012704;
    static final int TWO_SEC_OFFSETS = 2097184;
    static final int TWO_SHORT_PRIMARIES_MASK = -67044352;
    static final int TWO_TERTIARIES_MASK = 458759;
    static final int TWO_TER_OFFSETS = 2097184;
    public static final int VERSION = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getCharIndex(char c) {
        if (c <= 383) {
            return c;
        }
        if (8192 <= c && c < PUNCT_LIMIT) {
            return c - 7808;
        }
        return -1;
    }

    public static int getOptions(CollationData data, CollationSettings settings, char[] primaries) {
        int headerLength;
        int miniVarTop;
        int miniVarTop2;
        int p;
        char[] header = data.fastLatinTableHeader;
        if (header == null || primaries.length != 384) {
            return -1;
        }
        if ((settings.options & 12) == 0) {
            headerLength = 3071;
        } else {
            int headerLength2 = header[0] & 255;
            int i = settings.getMaxVariable() + 1;
            if (i >= headerLength2) {
                return -1;
            }
            headerLength = header[i];
        }
        int i2 = 0;
        if (!settings.hasReordering()) {
            miniVarTop = headerLength;
        } else {
            long prevStart = 0;
            long beforeDigitStart = 0;
            long digitStart = 0;
            long afterDigitStart = 0;
            int group = 4096;
            while (group < 4104) {
                int miniVarTop3 = headerLength;
                long start = settings.reorder(data.getFirstPrimaryForGroup(group));
                if (group == 4100) {
                    beforeDigitStart = prevStart;
                    digitStart = start;
                } else if (start == 0) {
                    continue;
                } else {
                    if (start < prevStart) {
                        return -1;
                    }
                    if (digitStart != 0 && afterDigitStart == 0 && prevStart == beforeDigitStart) {
                        afterDigitStart = start;
                    }
                    prevStart = start;
                }
                group++;
                headerLength = miniVarTop3;
            }
            miniVarTop = headerLength;
            long latinStart = settings.reorder(data.getFirstPrimaryForGroup(25));
            if (latinStart < prevStart) {
                return -1;
            }
            if (afterDigitStart == 0) {
                afterDigitStart = latinStart;
            }
            if (beforeDigitStart >= digitStart || digitStart >= afterDigitStart) {
                i2 = 1;
            }
        }
        char[] table = data.fastLatinTable;
        int c = 0;
        while (c < 384) {
            char c2 = table[c];
            if (c2 >= 4096) {
                p = c2 & 64512;
                miniVarTop2 = miniVarTop;
            } else {
                miniVarTop2 = miniVarTop;
                if (c2 > miniVarTop2) {
                    p = c2 & LONG_PRIMARY_MASK;
                } else {
                    p = 0;
                }
            }
            primaries[c] = (char) p;
            c++;
            miniVarTop = miniVarTop2;
        }
        int miniVarTop4 = miniVarTop;
        if (i2 != 0 || (settings.options & 2) != 0) {
            for (int c3 = 48; c3 <= 57; c3++) {
                primaries[c3] = 0;
            }
        }
        int c4 = miniVarTop4 << 16;
        return c4 | settings.options;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c6, code lost:
    
        if ((r5 & 2048) == 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c8, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01c9, code lost:
    
        if (r11 >= r14) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01cb, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ce, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01b0, code lost:
    
        if (r8 != 2) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01b3, code lost:
    
        r9 = 0;
        r8 = 0;
        r4 = 8192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x018c, code lost:
    
        r9 = getSecondariesFromOneShortCE(r9);
        r7 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0175, code lost:
    
        if (r4 > r7) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0179, code lost:
    
        if (r7 >= android.icu.impl.coll.CollationFastLatin.PUNCT_LIMIT) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x017b, code lost:
    
        r9 = r24[(r7 - 8192) + 384];
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0184, code lost:
    
        r9 = lookup(r24, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0164, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0149, code lost:
    
        r14 = nextPair(r24, r6, r8, r27, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x014f, code lost:
    
        if (r14 >= 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0151, code lost:
    
        r11 = r11 + 1;
        r14 = ~r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0154, code lost:
    
        r8 = getSecondaries(r3, (int) r14);
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x013d, code lost:
    
        r8 = getSecondariesFromOneShortCE(r8);
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0128, code lost:
    
        if (r4 > r6) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x012c, code lost:
    
        if (r6 >= android.icu.impl.coll.CollationFastLatin.PUNCT_LIMIT) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x012e, code lost:
    
        r8 = r24[(r6 - 8192) + 384];
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0135, code lost:
    
        r8 = lookup(r24, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x011b, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01e1, code lost:
    
        if ((r5 & 1024) == 0) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01e7, code lost:
    
        if (android.icu.impl.coll.CollationSettings.getStrength(r5) != 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01e9, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01ec, code lost:
    
        r7 = r29;
        r6 = r29;
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01f3, code lost:
    
        if (r8 != 0) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x01f9, code lost:
    
        if (r6 != r27.length()) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01fb, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0221, code lost:
    
        if (r9 != 0) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0227, code lost:
    
        if (r7 != r28.length()) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x022b, code lost:
    
        r11 = r7 + 1;
        r7 = r28.charAt(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0231, code lost:
    
        if (r7 > 383) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0233, code lost:
    
        r14 = r24[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x023a, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x023b, code lost:
    
        if (r9 >= android.icu.impl.coll.CollationFastLatin.MIN_LONG) goto L364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x023d, code lost:
    
        r14 = nextPair(r24, r7, r9, r28, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0243, code lost:
    
        if (r14 >= 0) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0245, code lost:
    
        r11 = r11 + 1;
        r14 = ~r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0248, code lost:
    
        r9 = (int) r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0249, code lost:
    
        r9 = getCases(r3, r4, r9);
        r7 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0236, code lost:
    
        r14 = lookup(r24, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0229, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x024f, code lost:
    
        if (r8 != r9) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0258, code lost:
    
        r14 = r8 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
        r15 = r9 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x025f, code lost:
    
        if (r14 == r15) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0271, code lost:
    
        if (r8 != 2) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0274, code lost:
    
        r8 = r8 >>> 16;
        r9 = r9 >>> 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0263, code lost:
    
        if ((r5 & 256) != 0) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0265, code lost:
    
        if (r14 >= r15) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0267, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0269, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x026b, code lost:
    
        if (r14 >= r15) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x026d, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x026f, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0251, code lost:
    
        if (r8 != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0254, code lost:
    
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x01fd, code lost:
    
        r11 = r6 + 1;
        r6 = r27.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0203, code lost:
    
        if (r6 > 383) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0205, code lost:
    
        r14 = r24[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x020c, code lost:
    
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x020d, code lost:
    
        if (r8 >= android.icu.impl.coll.CollationFastLatin.MIN_LONG) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x020f, code lost:
    
        r14 = nextPair(r24, r6, r8, r27, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0215, code lost:
    
        if (r14 >= 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0217, code lost:
    
        r11 = r11 + 1;
        r14 = ~r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x021a, code lost:
    
        r8 = (int) r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x021b, code lost:
    
        r8 = getCases(r3, r4, r8);
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0208, code lost:
    
        r14 = lookup(r24, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x01eb, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x027f, code lost:
    
        if (android.icu.impl.coll.CollationSettings.getStrength(r5) > 1) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0281, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0283, code lost:
    
        r11 = android.icu.impl.coll.CollationSettings.isTertiaryWithCaseBits(r5);
        r7 = r29;
        r6 = r29;
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x028e, code lost:
    
        if (r8 != 0) goto L366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0294, code lost:
    
        if (r6 != r27.length()) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0296, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02bd, code lost:
    
        if (r9 != 0) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x02c3, code lost:
    
        if (r7 != r28.length()) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x02c7, code lost:
    
        r4 = r7 + 1;
        r7 = r28.charAt(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x02cd, code lost:
    
        if (r7 > 383) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x02cf, code lost:
    
        r13 = r24[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02d6, code lost:
    
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x02d7, code lost:
    
        if (r9 >= android.icu.impl.coll.CollationFastLatin.MIN_LONG) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x02d9, code lost:
    
        r13 = nextPair(r24, r7, r9, r28, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x02df, code lost:
    
        if (r13 >= 0) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x02e1, code lost:
    
        r4 = r4 + 1;
        r13 = ~r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x02e4, code lost:
    
        r9 = (int) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x02e5, code lost:
    
        r9 = getTertiaries(r3, r11, r9);
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x02d2, code lost:
    
        r13 = lookup(r24, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x02c5, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x02eb, code lost:
    
        if (r8 != r9) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x02f7, code lost:
    
        r13 = r8 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
        r14 = r9 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x02fe, code lost:
    
        if (r13 == r14) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0313, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0314, code lost:
    
        if (r8 != 2) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x03a5, code lost:
    
        r8 = r8 >>> 16;
        r9 = r9 >>> 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x031a, code lost:
    
        if (android.icu.impl.coll.CollationSettings.getStrength(r5) > r4) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x031c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x031e, code lost:
    
        r7 = r29;
        r6 = r29;
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0325, code lost:
    
        if (r8 != 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x032b, code lost:
    
        if (r6 != r27.length()) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x032d, code lost:
    
        r8 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0353, code lost:
    
        if (r9 != 0) goto L395;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0359, code lost:
    
        if (r7 != r28.length()) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x035d, code lost:
    
        r4 = r7 + 1;
        r7 = r28.charAt(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0363, code lost:
    
        if (r7 > 383) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0365, code lost:
    
        r13 = r24[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x036c, code lost:
    
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x036d, code lost:
    
        if (r9 >= android.icu.impl.coll.CollationFastLatin.MIN_LONG) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x036f, code lost:
    
        r13 = nextPair(r24, r7, r9, r28, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0375, code lost:
    
        if (r13 >= 0) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0377, code lost:
    
        r4 = r4 + 1;
        r13 = ~r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x037a, code lost:
    
        r9 = (int) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x037b, code lost:
    
        r9 = getQuaternaries(r3, r9);
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0368, code lost:
    
        r13 = lookup(r24, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x035b, code lost:
    
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0381, code lost:
    
        if (r8 != r9) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x038b, code lost:
    
        r13 = r8 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
        r14 = r9 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0392, code lost:
    
        if (r13 == r14) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0399, code lost:
    
        if (r8 != 2) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x039e, code lost:
    
        r8 = r8 >>> 16;
        r9 = r9 >>> 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0394, code lost:
    
        if (r13 >= r14) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0396, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0384, code lost:
    
        if (r8 != 2) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0387, code lost:
    
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x039b, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x032f, code lost:
    
        r4 = r6 + 1;
        r6 = r27.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0335, code lost:
    
        if (r6 > 383) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0337, code lost:
    
        r13 = r24[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x033e, code lost:
    
        r8 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x033f, code lost:
    
        if (r8 >= android.icu.impl.coll.CollationFastLatin.MIN_LONG) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0341, code lost:
    
        r13 = nextPair(r24, r6, r8, r27, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0347, code lost:
    
        if (r13 >= 0) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0349, code lost:
    
        r4 = r4 + 1;
        r13 = ~r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x034c, code lost:
    
        r8 = (int) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x034d, code lost:
    
        r8 = getQuaternaries(r3, r8);
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x033a, code lost:
    
        r13 = lookup(r24, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0304, code lost:
    
        if (android.icu.impl.coll.CollationSettings.sortsTertiaryUpperCaseFirst(r5) == false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0307, code lost:
    
        if (r13 <= 3) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0309, code lost:
    
        r13 = r13 ^ 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x030b, code lost:
    
        if (r14 <= 3) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x030d, code lost:
    
        r14 = r14 ^ 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x030f, code lost:
    
        if (r13 >= r14) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0311, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x02ee, code lost:
    
        if (r8 != 2) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x02f2, code lost:
    
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x02f0, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0298, code lost:
    
        r4 = r6 + 1;
        r6 = r27.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x029e, code lost:
    
        if (r6 > 383) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x02a0, code lost:
    
        r14 = r24[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x02a7, code lost:
    
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x02a8, code lost:
    
        if (r8 >= android.icu.impl.coll.CollationFastLatin.MIN_LONG) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x02aa, code lost:
    
        r13 = nextPair(r24, r6, r8, r27, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x02b0, code lost:
    
        if (r13 >= 0) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x02b2, code lost:
    
        r4 = r4 + 1;
        r13 = ~r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x02b5, code lost:
    
        r8 = (int) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x02b6, code lost:
    
        r8 = getTertiaries(r3, r11, r8);
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x02a3, code lost:
    
        r14 = lookup(r24, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010b, code lost:
    
        if (android.icu.impl.coll.CollationSettings.getStrength(r5) < 1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010d, code lost:
    
        r7 = r29;
        r6 = r29;
        r9 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0113, code lost:
    
        if (r8 != 0) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0119, code lost:
    
        if (r6 != r27.length()) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011d, code lost:
    
        r11 = r6 + 1;
        r6 = r27.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0123, code lost:
    
        if (r6 > 383) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0125, code lost:
    
        r8 = r24[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013b, code lost:
    
        if (r8 < 4096) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0143, code lost:
    
        if (r8 <= r3) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0145, code lost:
    
        r8 = 192;
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015c, code lost:
    
        if (r9 != 0) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0162, code lost:
    
        if (r7 != r28.length()) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0168, code lost:
    
        r11 = r7 + 1;
        r7 = r28.charAt(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016e, code lost:
    
        if (r7 > 383) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0170, code lost:
    
        r9 = r24[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018a, code lost:
    
        if (r9 < 4096) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0192, code lost:
    
        if (r9 <= r3) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0198, code lost:
    
        r14 = nextPair(r24, r7, r9, r28, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019e, code lost:
    
        if (r14 >= 0) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a0, code lost:
    
        r11 = r11 + 1;
        r14 = ~r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a3, code lost:
    
        r9 = getSecondaries(r3, (int) r14);
        r7 = r11;
        r4 = 8192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0194, code lost:
    
        r9 = 192;
        r7 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ae, code lost:
    
        if (r8 != r9) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bb, code lost:
    
        r11 = r8 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
        r14 = r9 & android.icu.text.DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01c2, code lost:
    
        if (r11 == r14) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d1, code lost:
    
        if (r8 != 2) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d4, code lost:
    
        r8 = r8 >>> 16;
        r9 = r9 >>> 16;
        r4 = 8192;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12, types: [int] */
    /* JADX WARN: Type inference failed for: r13v23, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v16, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v52, types: [int] */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v59, types: [int] */
    /* JADX WARN: Type inference failed for: r8v60 */
    /* JADX WARN: Type inference failed for: r8v61, types: [char] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v57, types: [int] */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v65, types: [int] */
    /* JADX WARN: Type inference failed for: r9v66, types: [char] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int compareUTF16(char[] r24, char[] r25, int r26, java.lang.CharSequence r27, java.lang.CharSequence r28, int r29) {
        /*
            Method dump skipped, instructions count: 951
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationFastLatin.compareUTF16(char[], char[], int, java.lang.CharSequence, java.lang.CharSequence, int):int");
    }

    private static int lookup(char[] table, int c) {
        if (8192 <= c && c < PUNCT_LIMIT) {
            return table[(c - 8192) + 384];
        }
        if (c == 65534) {
            return 3;
        }
        if (c == 65535) {
            return 64680;
        }
        return 1;
    }

    private static long nextPair(char[] table, int c, int ce, CharSequence s16, int sIndex) {
        long result;
        int x;
        if (ce >= MIN_LONG || ce < 1024) {
            return ce;
        }
        if (ce >= 2048) {
            int index = (ce & 1023) + NUM_FAST_CHARS;
            return (table[index + 1] << 16) | table[index];
        }
        int index2 = (ce & 1023) + NUM_FAST_CHARS;
        boolean inc = false;
        if (sIndex != s16.length()) {
            int i = sIndex + 1;
            int c2 = s16.charAt(sIndex);
            if (c2 > 383) {
                if (8192 <= c2 && c2 < PUNCT_LIMIT) {
                    c2 = (c2 - 8192) + 384;
                } else {
                    if (c2 != 65534 && c2 != 65535) {
                        return 1L;
                    }
                    c2 = -1;
                }
            }
            int i2 = index2;
            char c3 = table[i2];
            do {
                i2 += c3 >> '\t';
                c3 = table[i2];
                x = c3 & 511;
            } while (x < c2);
            if (x == c2) {
                index2 = i2;
                inc = true;
            }
        }
        int length = table[index2] >> '\t';
        if (length == 1) {
            return 1L;
        }
        char c4 = table[index2 + 1];
        if (length == 2) {
            result = c4;
        } else {
            result = (table[index2 + 2] << 16) | c4;
        }
        return inc ? ~result : result;
    }

    private static int getPrimaries(int variableTop, int pair) {
        int ce = 65535 & pair;
        if (ce >= 4096) {
            return TWO_SHORT_PRIMARIES_MASK & pair;
        }
        if (ce > variableTop) {
            return TWO_LONG_PRIMARIES_MASK & pair;
        }
        if (ce >= MIN_LONG) {
            return 0;
        }
        return pair;
    }

    private static int getSecondariesFromOneShortCE(int ce) {
        int ce2 = ce & 992;
        if (ce2 < 384) {
            return ce2 + 32;
        }
        return ((ce2 + 32) << 16) | 192;
    }

    private static int getSecondaries(int variableTop, int pair) {
        if (pair <= 65535) {
            if (pair >= 4096) {
                return getSecondariesFromOneShortCE(pair);
            }
            if (pair > variableTop) {
                return 192;
            }
            if (pair >= MIN_LONG) {
                return 0;
            }
            return pair;
        }
        int ce = 65535 & pair;
        if (ce >= 4096) {
            return (TWO_SECONDARIES_MASK & pair) + 2097184;
        }
        if (ce > variableTop) {
            return TWO_COMMON_SEC_PLUS_OFFSET;
        }
        return 0;
    }

    private static int getCases(int variableTop, boolean strengthIsPrimary, int pair) {
        if (pair <= 65535) {
            if (pair >= 4096) {
                int pair2 = pair & 24;
                if (!strengthIsPrimary && (pair & 992) >= 384) {
                    return pair2 | ArabicShaping.TASHKEEL_RESIZE;
                }
                return pair2;
            }
            if (pair > variableTop) {
                return 8;
            }
            if (pair >= MIN_LONG) {
                return 0;
            }
            return pair;
        }
        int ce = 65535 & pair;
        if (ce >= 4096) {
            if (strengthIsPrimary && ((-67108864) & pair) == 0) {
                return pair & 24;
            }
            return pair & TWO_CASES_MASK;
        }
        if (ce > variableTop) {
            return TWO_LOWER_CASES;
        }
        return 0;
    }

    private static int getTertiaries(int variableTop, boolean withCaseBits, int pair) {
        int pair2;
        if (pair <= 65535) {
            if (pair < 4096) {
                if (pair > variableTop) {
                    int pair3 = (pair & 7) + 32;
                    if (withCaseBits) {
                        return pair3 | 8;
                    }
                    return pair3;
                }
                if (pair >= MIN_LONG) {
                    return 0;
                }
                return pair;
            }
            if (withCaseBits) {
                int pair4 = (pair & 31) + 32;
                if ((pair & 992) < 384) {
                    return pair4;
                }
                return 2621440 | pair4;
            }
            int pair5 = (pair & 7) + 32;
            if ((pair & 992) < 384) {
                return pair5;
            }
            return 2097152 | pair5;
        }
        int ce = 65535 & pair;
        if (ce >= 4096) {
            if (withCaseBits) {
                pair2 = pair & 2031647;
            } else {
                pair2 = pair & TWO_TERTIARIES_MASK;
            }
            return pair2 + 2097184;
        }
        if (ce > variableTop) {
            int pair6 = (pair & TWO_TERTIARIES_MASK) + 2097184;
            if (withCaseBits) {
                return pair6 | TWO_LOWER_CASES;
            }
            return pair6;
        }
        return 0;
    }

    private static int getQuaternaries(int variableTop, int pair) {
        if (pair <= 65535) {
            if (pair >= 4096) {
                if ((pair & 992) >= 384) {
                    return TWO_SHORT_PRIMARIES_MASK;
                }
                return Normalizer2Impl.MIN_NORMAL_MAYBE_YES;
            }
            if (pair > variableTop) {
                return Normalizer2Impl.MIN_NORMAL_MAYBE_YES;
            }
            if (pair >= MIN_LONG) {
                return pair & LONG_PRIMARY_MASK;
            }
            return pair;
        }
        int ce = 65535 & pair;
        if (ce > variableTop) {
            return TWO_SHORT_PRIMARIES_MASK;
        }
        return pair & TWO_LONG_PRIMARIES_MASK;
    }

    private CollationFastLatin() {
    }
}
