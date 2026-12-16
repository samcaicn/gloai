package android.icu.impl.coll;

import android.icu.text.DateTimePatternGenerator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CollationRootElements {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int IX_COMMON_SEC_AND_TER_CE = 3;
    static final int IX_COUNT = 5;
    static final int IX_FIRST_PRIMARY_INDEX = 2;
    static final int IX_FIRST_SECONDARY_INDEX = 1;
    public static final int IX_FIRST_TERTIARY_INDEX = 0;
    static final int IX_SEC_TER_BOUNDARIES = 4;
    public static final long PRIMARY_SENTINEL = 4294967040L;
    public static final int PRIMARY_STEP_MASK = 127;
    public static final int SEC_TER_DELTA_FLAG = 128;
    private long[] elements;

    public CollationRootElements(long[] rootElements) {
        this.elements = rootElements;
    }

    public int getTertiaryBoundary() {
        return (((int) this.elements[4]) << 8) & 65280;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstTertiaryCE() {
        return this.elements[(int) this.elements[0]] & (-129);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getLastTertiaryCE() {
        return this.elements[((int) this.elements[1]) - 1] & (-129);
    }

    public int getLastCommonSecondary() {
        return (((int) this.elements[4]) >> 16) & 65280;
    }

    public int getSecondaryBoundary() {
        return (((int) this.elements[4]) >> 8) & 65280;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstSecondaryCE() {
        return this.elements[(int) this.elements[1]] & (-129);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getLastSecondaryCE() {
        return this.elements[((int) this.elements[2]) - 1] & (-129);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstPrimary() {
        return this.elements[(int) this.elements[2]];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstPrimaryCE() {
        return Collation.makeCE(getFirstPrimary());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long lastCEWithPrimaryBefore(long p) {
        long secTer;
        long p2;
        long p3;
        if (p == 0) {
            return 0L;
        }
        int index = findP(p);
        long q = this.elements[index];
        if (p == (q & PRIMARY_SENTINEL)) {
            secTer = this.elements[index - 1];
            if ((secTer & 128) == 0) {
                p2 = secTer & PRIMARY_SENTINEL;
                secTer = 83887360;
            } else {
                int index2 = index - 2;
                while (true) {
                    p3 = this.elements[index2];
                    if ((p3 & 128) == 0) {
                        break;
                    }
                    index2--;
                }
                p2 = p3 & PRIMARY_SENTINEL;
            }
        } else {
            long p4 = PRIMARY_SENTINEL & q;
            secTer = 83887360;
            while (true) {
                index++;
                long q2 = this.elements[index];
                if ((q2 & 128) == 0) {
                    break;
                }
                secTer = q2;
            }
            p2 = p4;
        }
        return (p2 << 32) | ((-129) & secTer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        return (r8 << 32) | 83887360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r8 != (r7.elements[r2] & android.icu.impl.coll.CollationRootElements.PRIMARY_SENTINEL)) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r2 = r2 + 1;
        r8 = r7.elements[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if ((128 & r8) != 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long firstCEWithPrimaryAtLeast(long r8) {
        /*
            r7 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto L7
            return r0
        L7:
            int r2 = r7.findP(r8)
            long[] r3 = r7.elements
            r3 = r3[r2]
            r5 = 4294967040(0xffffff00, double:2.1219956645E-314)
            long r3 = r3 & r5
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L27
        L19:
            long[] r3 = r7.elements
            int r2 = r2 + 1
            r8 = r3[r2]
            r3 = 128(0x80, double:6.32E-322)
            long r3 = r3 & r8
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L19
        L27:
            r0 = 32
            long r0 = r8 << r0
            r3 = 83887360(0x5000500, double:4.14458627E-316)
            long r0 = r0 | r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationRootElements.firstCEWithPrimaryAtLeast(long):long");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if (r5 == 0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        r0 = r0 - 1;
        r11 = r10.elements[r0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0025, code lost:
    
        if ((128 & r11) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        return android.icu.impl.coll.CollationRootElements.PRIMARY_SENTINEL & r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getPrimaryBefore(long r11, boolean r13) {
        /*
            r10 = this;
            int r0 = r10.findPrimary(r11)
            long[] r1 = r10.elements
            r1 = r1[r0]
            r3 = 4294967040(0xffffff00, double:2.1219956645E-314)
            long r5 = r1 & r3
            int r5 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            r6 = 0
            if (r5 != 0) goto L29
            int r5 = (int) r1
            r5 = r5 & 127(0x7f, float:1.78E-43)
            if (r5 != 0) goto L33
        L1a:
            long[] r8 = r10.elements
            int r0 = r0 + (-1)
            r11 = r8[r0]
            r8 = 128(0x80, double:6.32E-322)
            long r8 = r8 & r11
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L1a
            long r3 = r3 & r11
            return r3
        L29:
            long[] r3 = r10.elements
            int r4 = r0 + 1
            r3 = r3[r4]
            int r5 = (int) r3
            r5 = r5 & 127(0x7f, float:1.78E-43)
        L33:
            r3 = 65535(0xffff, double:3.23786E-319)
            long r3 = r3 & r11
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L40
            long r3 = android.icu.impl.coll.Collation.decTwoBytePrimaryByOneStep(r11, r13, r5)
            return r3
        L40:
            long r3 = android.icu.impl.coll.Collation.decThreeBytePrimaryByOneStep(r11, r13, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationRootElements.getPrimaryBefore(long, boolean):long");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSecondaryBefore(long p, int s) {
        int index;
        int previousSec;
        int sec;
        if (p == 0) {
            index = (int) this.elements[1];
            previousSec = 0;
            sec = (int) (this.elements[index] >> 16);
        } else {
            index = findPrimary(p) + 1;
            previousSec = 256;
            sec = ((int) getFirstSecTerForPrimary(index)) >>> 16;
        }
        while (s > sec) {
            previousSec = sec;
            sec = (int) (this.elements[index] >> 16);
            index++;
        }
        return previousSec;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTertiaryBefore(long p, int s, int t) {
        int index;
        int previousTer;
        long secTer;
        if (p == 0) {
            if (s == 0) {
                index = (int) this.elements[0];
                previousTer = 0;
            } else {
                index = (int) this.elements[1];
                previousTer = 256;
            }
            secTer = this.elements[index] & (-129);
        } else {
            index = findPrimary(p) + 1;
            previousTer = 256;
            secTer = getFirstSecTerForPrimary(index);
        }
        long st = (s << 16) | t;
        while (st > secTer) {
            if (((int) (secTer >> 16)) == s) {
                previousTer = (int) secTer;
            }
            secTer = this.elements[index] & (-129);
            index++;
        }
        return 65535 & previousTer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int findPrimary(long p) {
        int index = findP(p);
        return index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getPrimaryAfter(long p, int index, boolean isCompressible) {
        int step;
        int index2 = index + 1;
        long q = this.elements[index2];
        if ((q & 128) == 0 && (step = ((int) q) & 127) != 0) {
            if ((65535 & p) == 0) {
                return Collation.incTwoBytePrimaryByOffset(p, isCompressible, step);
            }
            return Collation.incThreeBytePrimaryByOffset(p, isCompressible, step);
        }
        while ((q & 128) != 0) {
            index2++;
            q = this.elements[index2];
        }
        return q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSecondaryAfter(int index, int s) {
        long secTer;
        int secLimit;
        if (index == 0) {
            index = (int) this.elements[1];
            secTer = this.elements[index];
            secLimit = 65536;
        } else {
            secTer = getFirstSecTerForPrimary(index + 1);
            secLimit = getSecondaryBoundary();
        }
        do {
            int sec = (int) (secTer >> 16);
            if (sec > s) {
                return sec;
            }
            index++;
            secTer = this.elements[index];
        } while ((128 & secTer) != 0);
        return secLimit;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTertiaryAfter(int index, int s, int t) {
        long secTer;
        int terLimit;
        if (index == 0) {
            if (s == 0) {
                index = (int) this.elements[0];
                terLimit = 16384;
            } else {
                index = (int) this.elements[1];
                terLimit = getTertiaryBoundary();
            }
            secTer = this.elements[index] & (-129);
        } else {
            secTer = getFirstSecTerForPrimary(index + 1);
            terLimit = getTertiaryBoundary();
        }
        long st = ((s & 4294967295L) << 16) | t;
        while (secTer <= st) {
            index++;
            long secTer2 = this.elements[index];
            if ((128 & secTer2) == 0 || (secTer2 >> 16) > s) {
                return terLimit;
            }
            secTer = secTer2 & (-129);
        }
        return ((int) secTer) & DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH;
    }

    private long getFirstSecTerForPrimary(int index) {
        long secTer = this.elements[index];
        if ((128 & secTer) == 0) {
            return 83887360L;
        }
        long secTer2 = secTer & (-129);
        if (secTer2 > 83887360) {
            return 83887360L;
        }
        return secTer2;
    }

    private int findP(long p) {
        int start = (int) this.elements[2];
        int limit = this.elements.length - 1;
        while (start + 1 < limit) {
            int i = (int) ((start + limit) / 2);
            long q = this.elements[i];
            if ((q & 128) != 0) {
                int j = i + 1;
                while (true) {
                    if (j == limit) {
                        break;
                    }
                    q = this.elements[j];
                    if ((q & 128) == 0) {
                        i = j;
                        break;
                    }
                    j++;
                }
                if ((q & 128) != 0) {
                    int j2 = i - 1;
                    while (true) {
                        if (j2 == start) {
                            break;
                        }
                        q = this.elements[j2];
                        if ((q & 128) == 0) {
                            i = j2;
                            break;
                        }
                        j2--;
                    }
                    if ((128 & q) != 0) {
                        break;
                    }
                }
            }
            if (p < (PRIMARY_SENTINEL & q)) {
                limit = i;
            } else {
                start = i;
            }
        }
        return start;
    }

    private static boolean isEndOfPrimaryRange(long q) {
        return (128 & q) == 0 && (127 & q) != 0;
    }
}
