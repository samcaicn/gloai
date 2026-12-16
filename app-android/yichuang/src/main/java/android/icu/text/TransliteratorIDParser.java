package android.icu.text;

import android.icu.impl.PatternProps;
import android.icu.impl.Utility;
import android.icu.util.CaseInsensitiveString;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class TransliteratorIDParser {
    private static final String ANY = "Any";
    private static final char CLOSE_REV = ')';
    private static final int FORWARD = 0;
    private static final char ID_DELIM = ';';
    private static final char OPEN_REV = '(';
    private static final int REVERSE = 1;
    private static final Map<CaseInsensitiveString, String> SPECIAL_INVERSES = Collections.synchronizedMap(new HashMap());
    private static final char TARGET_SEP = '-';
    private static final char VARIANT_SEP = '/';

    TransliteratorIDParser() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Specs {
        public String filter;
        public boolean sawSource;
        public String source;
        public String target;
        public String variant;

        Specs(String s, String t, String v, boolean sawS, String f) {
            this.source = s;
            this.target = t;
            this.variant = v;
            this.sawSource = sawS;
            this.filter = f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class SingleID {
        public String basicID;
        public String canonID;
        public String filter;

        SingleID(String c, String b, String f) {
            this.canonID = c;
            this.basicID = b;
            this.filter = f;
        }

        SingleID(String c, String b) {
            this(c, b, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Transliterator getInstance() {
            Transliterator t;
            if (this.basicID == null || this.basicID.length() == 0) {
                t = Transliterator.getBasicInstance("Any-Null", this.canonID);
            } else {
                t = Transliterator.getBasicInstance(this.basicID, this.canonID);
            }
            if (t != null && this.filter != null) {
                t.setFilter(new UnicodeSet(this.filter));
            }
            return t;
        }
    }

    public static SingleID parseFilterID(String id, int[] pos) {
        int start = pos[0];
        Specs specs = parseFilterID(id, pos, true);
        if (specs == null) {
            pos[0] = start;
            return null;
        }
        SingleID single = specsToID(specs, 0);
        single.filter = specs.filter;
        return single;
    }

    public static SingleID parseSingleID(String id, int[] pos, int dir) {
        SingleID single;
        int start = pos[0];
        Specs specsA = null;
        Specs specsB = null;
        boolean sawParen = false;
        int pass = 1;
        while (true) {
            if (pass > 2) {
                break;
            }
            if (pass == 2 && (specsA = parseFilterID(id, pos, true)) == null) {
                pos[0] = start;
                return null;
            }
            if (!Utility.parseChar(id, pos, OPEN_REV)) {
                pass++;
            } else {
                sawParen = true;
                if (!Utility.parseChar(id, pos, CLOSE_REV) && ((specsB = parseFilterID(id, pos, true)) == null || !Utility.parseChar(id, pos, CLOSE_REV))) {
                    pos[0] = start;
                    return null;
                }
            }
        }
        if (sawParen) {
            if (dir == 0) {
                single = specsToID(specsA, 0);
                single.canonID += OPEN_REV + specsToID(specsB, 0).canonID + CLOSE_REV;
                if (specsA != null) {
                    single.filter = specsA.filter;
                }
            } else {
                single = specsToID(specsB, 0);
                single.canonID += OPEN_REV + specsToID(specsA, 0).canonID + CLOSE_REV;
                if (specsB != null) {
                    single.filter = specsB.filter;
                }
            }
        } else {
            if (dir == 0) {
                single = specsToID(specsA, 0);
            } else {
                SingleID single2 = specsToSpecialInverse(specsA);
                if (single2 != null) {
                    single = single2;
                } else {
                    single = specsToID(specsA, 1);
                }
            }
            single.filter = specsA.filter;
        }
        return single;
    }

    public static UnicodeSet parseGlobalFilter(String str, int[] iArr, int i, int[] iArr2, StringBuffer stringBuffer) {
        UnicodeSet unicodeSet = null;
        int i2 = iArr[0];
        if (iArr2[0] == -1) {
            iArr2[0] = Utility.parseChar(str, iArr, OPEN_REV) ? 1 : 0;
        } else if (iArr2[0] == 1 && !Utility.parseChar(str, iArr, OPEN_REV)) {
            iArr[0] = i2;
            return null;
        }
        iArr[0] = PatternProps.skipWhiteSpace(str, iArr[0]);
        if (UnicodeSet.resemblesPattern(str, iArr[0])) {
            ParsePosition parsePosition = new ParsePosition(iArr[0]);
            try {
                unicodeSet = new UnicodeSet(str, parsePosition, null);
                String substring = str.substring(iArr[0], parsePosition.getIndex());
                iArr[0] = parsePosition.getIndex();
                if (iArr2[0] == 1 && !Utility.parseChar(str, iArr, CLOSE_REV)) {
                    iArr[0] = i2;
                    return null;
                }
                if (stringBuffer != null) {
                    if (i == 0) {
                        if (iArr2[0] == 1) {
                            substring = String.valueOf(OPEN_REV) + substring + CLOSE_REV;
                        }
                        stringBuffer.append(substring + ID_DELIM);
                    } else {
                        if (iArr2[0] == 0) {
                            substring = String.valueOf(OPEN_REV) + substring + CLOSE_REV;
                        }
                        stringBuffer.insert(0, substring + ID_DELIM);
                    }
                }
            } catch (IllegalArgumentException e) {
                iArr[0] = i2;
                return null;
            }
        }
        return unicodeSet;
    }

    public static boolean parseCompoundID(String id, int dir, StringBuffer canonID, List<SingleID> list, UnicodeSet[] globalFilter) {
        int[] pos = {0};
        list.clear();
        globalFilter[0] = null;
        canonID.setLength(0);
        int[] withParens = {0};
        UnicodeSet filter = parseGlobalFilter(id, pos, dir, withParens, canonID);
        if (filter != null) {
            if (!Utility.parseChar(id, pos, ID_DELIM)) {
                canonID.setLength(0);
                pos[0] = 0;
            }
            if (dir == 0) {
                globalFilter[0] = filter;
            }
        }
        boolean sawDelimiter = true;
        while (true) {
            SingleID single = parseSingleID(id, pos, dir);
            if (single == null) {
                break;
            }
            if (dir == 0) {
                list.add(single);
            } else {
                list.add(0, single);
            }
            if (!Utility.parseChar(id, pos, ID_DELIM)) {
                sawDelimiter = false;
                break;
            }
        }
        if (list.size() == 0) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            canonID.append(list.get(i).canonID);
            if (i != list.size() - 1) {
                canonID.append(ID_DELIM);
            }
        }
        if (sawDelimiter) {
            withParens[0] = 1;
            UnicodeSet filter2 = parseGlobalFilter(id, pos, dir, withParens, canonID);
            if (filter2 != null) {
                Utility.parseChar(id, pos, ID_DELIM);
                if (dir == 1) {
                    globalFilter[0] = filter2;
                }
            }
        }
        pos[0] = PatternProps.skipWhiteSpace(id, pos[0]);
        if (pos[0] != id.length()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Transliterator> instantiateList(List<SingleID> ids) {
        List<Transliterator> translits = new ArrayList<>();
        for (SingleID single : ids) {
            if (single.basicID.length() != 0) {
                Transliterator t = single.getInstance();
                if (t == null) {
                    throw new IllegalArgumentException("Illegal ID " + single.canonID);
                }
                translits.add(t);
            }
        }
        if (translits.size() == 0) {
            Transliterator t2 = Transliterator.getBasicInstance("Any-Null", null);
            if (t2 == null) {
                throw new IllegalArgumentException("Internal error; cannot instantiate Any-Null");
            }
            translits.add(t2);
        }
        return translits;
    }

    public static String[] IDtoSTV(String id) {
        String variant;
        String target;
        String source = ANY;
        int sep = id.indexOf(45);
        int var = id.indexOf(47);
        if (var < 0) {
            var = id.length();
        }
        boolean isSourcePresent = false;
        if (sep < 0) {
            target = id.substring(0, var);
            variant = id.substring(var);
        } else if (sep < var) {
            if (sep > 0) {
                source = id.substring(0, sep);
                isSourcePresent = true;
            }
            target = id.substring(sep + 1, var);
            variant = id.substring(var);
        } else {
            if (var > 0) {
                source = id.substring(0, var);
                isSourcePresent = true;
            }
            variant = id.substring(var, sep);
            target = id.substring(sep + 1);
        }
        if (variant.length() > 0) {
            variant = variant.substring(1);
        }
        return new String[]{source, target, variant, isSourcePresent ? "" : null};
    }

    public static String STVtoID(String source, String target, String variant) {
        StringBuilder id = new StringBuilder(source);
        if (id.length() == 0) {
            id.append(ANY);
        }
        id.append(TARGET_SEP).append(target);
        if (variant != null && variant.length() != 0) {
            id.append(VARIANT_SEP).append(variant);
        }
        return id.toString();
    }

    public static void registerSpecialInverse(String target, String inverseTarget, boolean bidirectional) {
        SPECIAL_INVERSES.put(new CaseInsensitiveString(target), inverseTarget);
        if (bidirectional && !target.equalsIgnoreCase(inverseTarget)) {
            SPECIAL_INVERSES.put(new CaseInsensitiveString(inverseTarget), target);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
    
        r10 = r17.charAt(r18[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0051, code lost:
    
        if (r10 != '-') goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if (r3 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        r6 = r10;
        r18[0] = r18[0] + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r10 != '/') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r4 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009e, code lost:
    
        r7 = r7 + 1;
        r6 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.icu.text.TransliteratorIDParser.Specs parseFilterID(java.lang.String r17, int[] r18, boolean r19) {
        /*
            r0 = r17
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = r18[r8]
        Lc:
            r10 = r18[r8]
            int r10 = android.icu.impl.PatternProps.skipWhiteSpace(r0, r10)
            r18[r8] = r10
            r10 = r18[r8]
            int r11 = r17.length()
            r12 = 0
            if (r10 != r11) goto L1e
            goto L6f
        L1e:
            if (r19 == 0) goto L47
            if (r5 != 0) goto L47
            r10 = r18[r8]
            boolean r10 = android.icu.text.UnicodeSet.resemblesPattern(r0, r10)
            if (r10 == 0) goto L47
            java.text.ParsePosition r10 = new java.text.ParsePosition
            r11 = r18[r8]
            r10.<init>(r11)
            android.icu.text.UnicodeSet r11 = new android.icu.text.UnicodeSet
            r11.<init>(r0, r10, r12)
            r11 = r18[r8]
            int r12 = r10.getIndex()
            java.lang.String r5 = r0.substring(r11, r12)
            int r11 = r10.getIndex()
            r18[r8] = r11
            goto Lc
        L47:
            if (r6 != 0) goto L63
            r10 = r18[r8]
            char r10 = r0.charAt(r10)
            r11 = 45
            if (r10 != r11) goto L55
            if (r3 == 0) goto L5b
        L55:
            r11 = 47
            if (r10 != r11) goto L63
            if (r4 != 0) goto L63
        L5b:
            r6 = r10
            r11 = r18[r8]
            int r11 = r11 + 1
            r18[r8] = r11
            goto Lc
        L63:
            if (r6 != 0) goto L68
            if (r7 <= 0) goto L68
            goto L6f
        L68:
            java.lang.String r10 = android.icu.impl.Utility.parseUnicodeIdentifier(r17, r18)
            if (r10 != 0) goto L94
        L6f:
            if (r1 == 0) goto L76
            if (r3 != 0) goto L75
            r3 = r1
            goto L76
        L75:
            r2 = r1
        L76:
            if (r2 != 0) goto L7d
            if (r3 != 0) goto L7d
            r18[r8] = r9
            return r12
        L7d:
            r8 = 1
            if (r2 != 0) goto L83
            java.lang.String r2 = "Any"
            r8 = 0
        L83:
            if (r3 != 0) goto L87
            java.lang.String r3 = "Any"
        L87:
            android.icu.text.TransliteratorIDParser$Specs r16 = new android.icu.text.TransliteratorIDParser$Specs
            r10 = r16
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r8
            r15 = r5
            r10.<init>(r11, r12, r13, r14, r15)
            return r16
        L94:
            switch(r6) {
                case 0: goto L9c;
                case 45: goto L9a;
                case 47: goto L98;
                default: goto L97;
            }
        L97:
            goto L9e
        L98:
            r4 = r10
            goto L9e
        L9a:
            r3 = r10
            goto L9e
        L9c:
            r1 = r10
        L9e:
            int r7 = r7 + 1
            r6 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.TransliteratorIDParser.parseFilterID(java.lang.String, int[], boolean):android.icu.text.TransliteratorIDParser$Specs");
    }

    private static SingleID specsToID(Specs specs, int dir) {
        String canonID = "";
        String basicID = "";
        String basicPrefix = "";
        if (specs != null) {
            StringBuilder buf = new StringBuilder();
            if (dir != 0) {
                buf.append(specs.target).append(TARGET_SEP).append(specs.source);
            } else {
                if (specs.sawSource) {
                    buf.append(specs.source).append(TARGET_SEP);
                } else {
                    basicPrefix = specs.source + TARGET_SEP;
                }
                buf.append(specs.target);
            }
            if (specs.variant != null) {
                buf.append(VARIANT_SEP).append(specs.variant);
            }
            basicID = basicPrefix + buf.toString();
            if (specs.filter != null) {
                buf.insert(0, specs.filter);
            }
            canonID = buf.toString();
        }
        return new SingleID(canonID, basicID);
    }

    private static SingleID specsToSpecialInverse(Specs specs) {
        String inverseTarget;
        if (!specs.source.equalsIgnoreCase(ANY) || (inverseTarget = SPECIAL_INVERSES.get(new CaseInsensitiveString(specs.target))) == null) {
            return null;
        }
        StringBuilder buf = new StringBuilder();
        if (specs.filter != null) {
            buf.append(specs.filter);
        }
        if (specs.sawSource) {
            buf.append(ANY).append(TARGET_SEP);
        }
        buf.append(inverseTarget);
        String basicID = "Any-" + inverseTarget;
        if (specs.variant != null) {
            buf.append(VARIANT_SEP).append(specs.variant);
            basicID = basicID + VARIANT_SEP + specs.variant;
        }
        return new SingleID(buf.toString(), basicID);
    }
}
