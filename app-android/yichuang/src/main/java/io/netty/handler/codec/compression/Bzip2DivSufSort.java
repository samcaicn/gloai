package io.netty.handler.codec.compression;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class Bzip2DivSufSort {
    private static final int BUCKET_A_SIZE = 256;
    private static final int BUCKET_B_SIZE = 65536;
    private static final int INSERTIONSORT_THRESHOLD = 8;
    private static final int[] LOG_2_TABLE = {-1, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
    private static final int SS_BLOCKSIZE = 1024;
    private static final int STACK_SIZE = 64;
    private final int[] SA;
    private final byte[] T;

    /* renamed from: n, reason: collision with root package name */
    private final int f81842n;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class PartitionResult {
        public final int first;
        public final int last;

        public PartitionResult(int i2, int i3) {
            this.first = i2;
            this.last = i3;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class StackEntry {

        /* renamed from: a, reason: collision with root package name */
        public final int f81843a;

        /* renamed from: b, reason: collision with root package name */
        public final int f81844b;

        /* renamed from: c, reason: collision with root package name */
        public final int f81845c;

        /* renamed from: d, reason: collision with root package name */
        public final int f81846d;

        public StackEntry(int i2, int i3, int i4, int i5) {
            this.f81843a = i2;
            this.f81844b = i3;
            this.f81845c = i4;
            this.f81846d = i5;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class TRBudget {
        public int budget;
        public int chance;

        public TRBudget(int i2, int i3) {
            this.budget = i2;
            this.chance = i3;
        }

        public boolean update(int i2, int i3) {
            int i4 = this.budget - i3;
            this.budget = i4;
            if (i4 <= 0) {
                int i5 = this.chance - 1;
                this.chance = i5;
                if (i5 == 0) {
                    return false;
                }
                this.budget = i4 + i2;
            }
            return true;
        }
    }

    public Bzip2DivSufSort(byte[] bArr, int[] iArr, int i2) {
        this.T = bArr;
        this.SA = iArr;
        this.f81842n = i2;
    }

    private static int BUCKET_B(int i2, int i3) {
        return i2 | (i3 << 8);
    }

    private static int BUCKET_BSTAR(int i2, int i3) {
        return (i2 << 8) | i3;
    }

    private int constructBWT(int[] iArr, int[] iArr2) {
        byte[] bArr = this.T;
        int[] iArr3 = this.SA;
        int i2 = this.f81842n;
        int i3 = 254;
        int i4 = 0;
        int i5 = 0;
        while (i3 >= 0) {
            int i6 = i3 + 1;
            int i7 = iArr2[BUCKET_BSTAR(i3, i6)];
            int i8 = 0;
            int i9 = -1;
            for (int i10 = iArr[i6]; i7 <= i10; i10--) {
                int i11 = iArr3[i10];
                if (i11 >= 0) {
                    int i12 = i11 - 1;
                    if (i12 < 0) {
                        i12 = i2 - 1;
                    }
                    int i13 = bArr[i12] & 255;
                    if (i13 <= i3) {
                        iArr3[i10] = ~i11;
                        if (i12 > 0 && (bArr[i12 - 1] & 255) > i13) {
                            i12 = ~i12;
                        }
                        if (i9 == i13) {
                            i8--;
                            iArr3[i8] = i12;
                        } else {
                            if (i9 >= 0) {
                                iArr2[BUCKET_B(i9, i3)] = i8;
                            }
                            i8 = iArr2[BUCKET_B(i13, i3)] - 1;
                            iArr3[i8] = i12;
                            i9 = i13;
                        }
                    }
                } else {
                    iArr3[i10] = ~i11;
                }
            }
            i3--;
            i4 = i8;
            i5 = i9;
        }
        int i14 = -1;
        for (int i15 = 0; i15 < i2; i15++) {
            int i16 = iArr3[i15];
            if (i16 >= 0) {
                int i17 = i16 - 1;
                if (i17 < 0) {
                    i17 = i2 - 1;
                }
                int i18 = bArr[i17] & 255;
                if (i18 >= (bArr[i17 + 1] & 255)) {
                    if (i17 > 0 && (bArr[i17 - 1] & 255) < i18) {
                        i17 = ~i17;
                    }
                    if (i18 == i5) {
                        i4++;
                        iArr3[i4] = i17;
                    } else {
                        if (i5 != -1) {
                            iArr[i5] = i4;
                        }
                        i4 = iArr[i18] + 1;
                        iArr3[i4] = i17;
                        i5 = i18;
                    }
                }
            } else {
                i16 = ~i16;
            }
            if (i16 == 0) {
                iArr3[i15] = bArr[i2 - 1];
                i14 = i15;
            } else {
                iArr3[i15] = bArr[i16 - 1];
            }
        }
        return i14;
    }

    private static int getIDX(int i2) {
        return i2 >= 0 ? i2 : ~i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0128 -> B:54:0x00fc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void lsIntroSort(int r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.lsIntroSort(int, int, int, int, int):void");
    }

    private void lsSort(int i2, int i3, int i4) {
        int i5;
        int[] iArr = this.SA;
        int i6 = i4 + i2;
        while (true) {
            int i7 = 0;
            if ((-i3) >= iArr[0]) {
                return;
            }
            int i8 = 0;
            int i9 = 0;
            do {
                int i10 = iArr[i9];
                if (i10 < 0) {
                    i9 -= i10;
                    i8 += i10;
                } else {
                    if (i8 != 0) {
                        iArr[i9 + i8] = i8;
                        i5 = 0;
                    } else {
                        i5 = i8;
                    }
                    int i11 = iArr[i10 + i2] + 1;
                    lsIntroSort(i2, i6, i2 + i3, i9, i11);
                    i8 = i5;
                    i9 = i11;
                }
            } while (i9 < i3);
            if (i8 != 0) {
                iArr[i9 + i8] = i8;
            }
            int i12 = i6 - i2;
            if (i3 < i12) {
                do {
                    int i13 = iArr[i7];
                    if (i13 < 0) {
                        i7 -= i13;
                    } else {
                        int i14 = iArr[i13 + i2] + 1;
                        while (i7 < i14) {
                            iArr[iArr[i7] + i2] = i7;
                            i7++;
                        }
                        i7 = i14;
                    }
                } while (i7 < i3);
                return;
            }
            i6 += i12;
        }
    }

    private void lsUpdateGroup(int i2, int i3, int i4) {
        int[] iArr = this.SA;
        while (i3 < i4) {
            if (iArr[i3] >= 0) {
                int i5 = i3;
                do {
                    iArr[iArr[i5] + i2] = i5;
                    i5++;
                    if (i5 >= i4) {
                        break;
                    }
                } while (iArr[i5] >= 0);
                iArr[i3] = i3 - i5;
                if (i4 <= i5) {
                    return;
                } else {
                    i3 = i5;
                }
            }
            int i6 = i3;
            do {
                iArr[i6] = ~iArr[i6];
                i6++;
            } while (iArr[i6] < 0);
            do {
                iArr[iArr[i3] + i2] = i6;
                i3++;
            } while (i3 <= i6);
            i3 = i6 + 1;
        }
    }

    private int sortTypeBstar(int[] iArr, int[] iArr2) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        byte[] bArr = this.T;
        int[] iArr4 = this.SA;
        int i14 = this.f81842n;
        int[] iArr5 = new int[256];
        int i15 = 1;
        while (true) {
            if (i15 >= i14) {
                break;
            }
            int i16 = i15 - 1;
            if (bArr[i16] == bArr[i15]) {
                i15++;
            } else if ((bArr[i16] & 255) > (bArr[i15] & 255)) {
                z = false;
            }
        }
        z = true;
        int i17 = i14 - 1;
        int i18 = bArr[i17] & 255;
        int i19 = bArr[0] & 255;
        if (i18 < i19 || (bArr[i17] == bArr[0] && z)) {
            if (z) {
                int BUCKET_B = BUCKET_B(i18, i19);
                iArr2[BUCKET_B] = iArr2[BUCKET_B] + 1;
                i2 = i14;
            } else {
                int BUCKET_BSTAR = BUCKET_BSTAR(i18, i19);
                iArr2[BUCKET_BSTAR] = iArr2[BUCKET_BSTAR] + 1;
                i2 = i14 - 1;
                iArr4[i2] = i17;
            }
            i3 = i17 - 1;
            while (i3 >= 0) {
                int i20 = bArr[i3] & 255;
                int i21 = bArr[i3 + 1] & 255;
                if (i20 <= i21) {
                    int BUCKET_B2 = BUCKET_B(i20, i21);
                    iArr2[BUCKET_B2] = iArr2[BUCKET_B2] + 1;
                    i3--;
                }
            }
        } else {
            i2 = i14;
            i3 = i17;
        }
        while (i3 >= 0) {
            do {
                int i22 = bArr[i3] & 255;
                iArr[i22] = iArr[i22] + 1;
                i3--;
                if (i3 < 0) {
                    break;
                }
            } while ((bArr[i3] & 255) >= (bArr[i3 + 1] & 255));
            if (i3 >= 0) {
                int BUCKET_BSTAR2 = BUCKET_BSTAR(bArr[i3] & 255, bArr[i3 + 1] & 255);
                iArr2[BUCKET_BSTAR2] = iArr2[BUCKET_BSTAR2] + 1;
                i2--;
                iArr4[i2] = i3;
                while (true) {
                    i3--;
                    if (i3 >= 0 && (i12 = bArr[i3] & 255) <= (i13 = bArr[i3 + 1] & 255)) {
                        int BUCKET_B3 = BUCKET_B(i12, i13);
                        iArr2[BUCKET_B3] = iArr2[BUCKET_B3] + 1;
                    }
                }
            }
        }
        int i23 = i14 - i2;
        if (i23 == 0) {
            for (int i24 = 0; i24 < i14; i24++) {
                iArr4[i24] = i24;
            }
            return 0;
        }
        int i25 = 0;
        int i26 = -1;
        int i27 = 0;
        while (i25 < 256) {
            int i28 = iArr[i25] + i26;
            iArr[i25] = i26 + i27;
            int i29 = i28 + iArr2[BUCKET_B(i25, i25)];
            int i30 = i25 + 1;
            for (int i31 = i30; i31 < 256; i31++) {
                i27 += iArr2[BUCKET_BSTAR(i25, i31)];
                iArr2[(i25 << 8) | i31] = i27;
                i29 += iArr2[BUCKET_B(i25, i31)];
            }
            i25 = i30;
            i26 = i29;
        }
        int i32 = i14 - i23;
        for (int i33 = i23 - 2; i33 >= 0; i33--) {
            int i34 = iArr4[i32 + i33];
            int BUCKET_BSTAR3 = BUCKET_BSTAR(bArr[i34] & 255, bArr[i34 + 1] & 255);
            int i35 = iArr2[BUCKET_BSTAR3] - 1;
            iArr2[BUCKET_BSTAR3] = i35;
            iArr4[i35] = i33;
        }
        int i36 = iArr4[(i32 + i23) - 1];
        int BUCKET_BSTAR4 = BUCKET_BSTAR(bArr[i36] & 255, bArr[i36 + 1] & 255);
        int i37 = iArr2[BUCKET_BSTAR4] - 1;
        iArr2[BUCKET_BSTAR4] = i37;
        int i38 = i23 - 1;
        iArr4[i37] = i38;
        int i39 = i14 - (i23 * 2);
        if (i39 <= 256) {
            iArr3 = iArr5;
            i4 = 256;
            i5 = 0;
        } else {
            i4 = i39;
            i5 = i23;
            iArr3 = iArr4;
        }
        int i40 = i23;
        int i41 = 255;
        while (i40 > 0) {
            int i42 = i40;
            int i43 = 255;
            while (i41 < i43) {
                int i44 = iArr2[BUCKET_BSTAR(i41, i43)];
                if (1 < i42 - i44) {
                    i8 = i43;
                    i9 = i41;
                    i10 = i38;
                    i11 = i23;
                    subStringSort(i32, i44, i42, iArr3, i5, i4, 2, iArr4[i44] == i38, i14);
                } else {
                    i8 = i43;
                    i9 = i41;
                    i10 = i38;
                    i11 = i23;
                }
                i43 = i8 - 1;
                i23 = i11;
                i42 = i44;
                i41 = i9;
                i38 = i10;
            }
            i41--;
            i40 = i42;
        }
        int i45 = i38;
        int i46 = i23;
        while (i38 >= 0) {
            if (iArr4[i38] >= 0) {
                int i47 = i38;
                do {
                    iArr4[i46 + iArr4[i47]] = i47;
                    i47--;
                    if (i47 < 0) {
                        break;
                    }
                } while (iArr4[i47] >= 0);
                iArr4[i47 + 1] = i47 - i38;
                if (i47 <= 0) {
                    break;
                }
                i38 = i47;
            }
            int i48 = i38;
            do {
                int i49 = ~iArr4[i48];
                iArr4[i48] = i49;
                iArr4[i46 + i49] = i38;
                i48--;
            } while (iArr4[i48] < 0);
            iArr4[i46 + iArr4[i48]] = i38;
            i38 = i48 - 1;
        }
        trSort(i46, i46, 1);
        if ((bArr[i17] & 255) < (bArr[0] & 255) || (bArr[i17] == bArr[0] && z)) {
            if (z) {
                i6 = i46;
            } else {
                i6 = i46 - 1;
                iArr4[iArr4[i46 + i6]] = i17;
            }
            i7 = i17 - 1;
            while (i7 >= 0 && (bArr[i7] & 255) <= (bArr[i7 + 1] & 255)) {
                i7--;
            }
        } else {
            i6 = i46;
            i7 = i17;
        }
        while (i7 >= 0) {
            do {
                i7--;
                if (i7 < 0) {
                    break;
                }
            } while ((bArr[i7] & 255) >= (bArr[i7 + 1] & 255));
            if (i7 >= 0) {
                i6--;
                iArr4[iArr4[i46 + i6]] = i7;
                do {
                    i7--;
                    if (i7 >= 0) {
                    }
                } while ((bArr[i7] & 255) <= (bArr[i7 + 1] & 255));
            }
        }
        int i50 = i45;
        for (int i51 = 255; i51 >= 0; i51--) {
            for (int i52 = 255; i51 < i52; i52--) {
                int i53 = i17 - iArr2[BUCKET_B(i51, i52)];
                iArr2[BUCKET_B(i51, i52)] = i17 + 1;
                int i54 = iArr2[BUCKET_BSTAR(i51, i52)];
                i17 = i53;
                while (i54 <= i50) {
                    iArr4[i17] = iArr4[i50];
                    i17--;
                    i50--;
                }
            }
            int i55 = i17 - iArr2[BUCKET_B(i51, i51)];
            iArr2[BUCKET_B(i51, i51)] = i17 + 1;
            if (i51 < 255) {
                iArr2[BUCKET_BSTAR(i51, i51 + 1)] = i55 + 1;
            }
            i17 = iArr[i51];
        }
        return i46;
    }

    private static void ssBlockSwap(int[] iArr, int i2, int[] iArr2, int i3, int i4) {
        while (i4 > 0) {
            swapElements(iArr, i2, iArr2, i3);
            i4--;
            i2++;
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return (r1[r5] & 255) - (r1[r7] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r7 >= r3) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int ssCompare(int r5, int r6, int r7) {
        /*
            r4 = this;
            int[] r0 = r4.SA
            byte[] r1 = r4.T
            int r2 = r5 + 1
            r2 = r0[r2]
            int r2 = r2 + 2
            int r3 = r6 + 1
            r3 = r0[r3]
            int r3 = r3 + 2
            r5 = r0[r5]
            int r5 = r5 + r7
            r6 = r0[r6]
            int r7 = r7 + r6
        L16:
            if (r5 >= r2) goto L25
            if (r7 >= r3) goto L25
            r6 = r1[r5]
            r0 = r1[r7]
            if (r6 != r0) goto L25
            int r5 = r5 + 1
            int r7 = r7 + 1
            goto L16
        L25:
            if (r5 >= r2) goto L35
            if (r7 >= r3) goto L33
            r5 = r1[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r6 = r1[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r5 = r5 - r6
            goto L3a
        L33:
            r5 = 1
            goto L3a
        L35:
            if (r7 >= r3) goto L39
            r5 = -1
            goto L3a
        L39:
            r5 = 0
        L3a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompare(int, int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        return (r1[r7] & 255) - (r1[r9] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        if (r9 >= r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return (r1[r7] & 255) - (r1[r9] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r9 >= r8) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int ssCompareLast(int r6, int r7, int r8, int r9, int r10) {
        /*
            r5 = this;
            int[] r0 = r5.SA
            byte[] r1 = r5.T
            r7 = r0[r7]
            int r7 = r7 + r9
            r2 = r0[r8]
            int r9 = r9 + r2
            r2 = 1
            int r8 = r8 + r2
            r8 = r0[r8]
            int r8 = r8 + 2
        L10:
            if (r7 >= r10) goto L1f
            if (r9 >= r8) goto L1f
            r3 = r1[r7]
            r4 = r1[r9]
            if (r3 != r4) goto L1f
            int r7 = r7 + 1
            int r9 = r9 + 1
            goto L10
        L1f:
            if (r7 >= r10) goto L2e
            if (r9 >= r8) goto L2d
            r6 = r1[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = r1[r9]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r2 = r6 - r7
        L2d:
            return r2
        L2e:
            if (r9 != r8) goto L31
            return r2
        L31:
            int r7 = r7 % r10
            r6 = r0[r6]
            int r6 = r6 + 2
        L36:
            if (r7 >= r6) goto L45
            if (r9 >= r8) goto L45
            r10 = r1[r7]
            r0 = r1[r9]
            if (r10 != r0) goto L45
            int r7 = r7 + 1
            int r9 = r9 + 1
            goto L36
        L45:
            if (r7 >= r6) goto L54
            if (r9 >= r8) goto L59
            r6 = r1[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = r1[r9]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r2 = r6 - r7
            goto L59
        L54:
            if (r9 >= r8) goto L58
            r2 = -1
            goto L59
        L58:
            r2 = 0
        L59:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompareLast(int, int, int, int, int):int");
    }

    private void ssFixdown(int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i7 = iArr[i4 + i5];
        int i8 = bArr[iArr[i3 + i7] + i2] & 255;
        while (true) {
            int i9 = (i5 * 2) + 1;
            if (i9 >= i6) {
                break;
            }
            int i10 = i9 + 1;
            int i11 = bArr[iArr[iArr[i4 + i9] + i3] + i2] & 255;
            int i12 = bArr[iArr[iArr[i4 + i10] + i3] + i2] & 255;
            if (i11 < i12) {
                i9 = i10;
                i11 = i12;
            }
            if (i11 <= i8) {
                break;
            }
            iArr[i5 + i4] = iArr[i4 + i9];
            i5 = i9;
        }
        iArr[i4 + i5] = i7;
    }

    private void ssHeapSort(int i2, int i3, int i4, int i5) {
        int i6;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i7 = i5 % 2;
        if (i7 == 0) {
            int i8 = i5 - 1;
            int i9 = (i8 / 2) + i4;
            int i10 = i4 + i8;
            if ((bArr[iArr[iArr[i9] + i3] + i2] & 255) < (bArr[iArr[iArr[i10] + i3] + i2] & 255)) {
                swapElements(iArr, i10, iArr, i9);
            }
            i6 = i8;
        } else {
            i6 = i5;
        }
        for (int i11 = (i6 / 2) - 1; i11 >= 0; i11--) {
            ssFixdown(i2, i3, i4, i11, i6);
        }
        if (i7 == 0) {
            swapElements(iArr, i4, iArr, i4 + i6);
            ssFixdown(i2, i3, i4, 0, i6);
        }
        for (int i12 = i6 - 1; i12 > 0; i12--) {
            int i13 = iArr[i4];
            int i14 = i4 + i12;
            iArr[i4] = iArr[i14];
            ssFixdown(i2, i3, i4, 0, i12);
            iArr[i14] = i13;
        }
    }

    private void ssInsertionSort(int i2, int i3, int i4, int i5) {
        int ssCompare;
        int[] iArr = this.SA;
        for (int i6 = i4 - 2; i3 <= i6; i6--) {
            int i7 = iArr[i6];
            int i8 = i6 + 1;
            do {
                ssCompare = ssCompare(i2 + i7, iArr[i8] + i2, i5);
                if (ssCompare <= 0) {
                    break;
                }
                do {
                    iArr[i8 - 1] = iArr[i8];
                    i8++;
                    if (i8 >= i4) {
                        break;
                    }
                } while (iArr[i8] < 0);
            } while (i4 > i8);
            if (ssCompare == 0) {
                iArr[i8] = ~iArr[i8];
            }
            iArr[i8 - 1] = i7;
        }
    }

    private static int ssLog(int i2) {
        return (65280 & i2) != 0 ? LOG_2_TABLE[(i2 >> 8) & 255] + 8 : LOG_2_TABLE[i2 & 255];
    }

    private int ssMedian3(int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i7 = bArr[iArr[iArr[i4] + i3] + i2] & 255;
        int i8 = bArr[iArr[iArr[i5] + i3] + i2] & 255;
        int i9 = bArr[i2 + iArr[i3 + iArr[i6]]] & 255;
        if (i7 <= i8) {
            i5 = i4;
            i4 = i5;
            i8 = i7;
            i7 = i8;
        }
        return i7 > i9 ? i8 > i9 ? i5 : i6 : i4;
    }

    private int ssMedian5(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i18 = bArr[iArr[iArr[i4] + i3] + i2] & 255;
        int i19 = bArr[iArr[iArr[i5] + i3] + i2] & 255;
        int i20 = bArr[iArr[iArr[i6] + i3] + i2] & 255;
        int i21 = bArr[iArr[iArr[i7] + i3] + i2] & 255;
        int i22 = bArr[iArr[iArr[i8] + i3] + i2] & 255;
        if (i19 > i20) {
            i9 = i6;
            i10 = i19;
            i11 = i5;
        } else {
            i9 = i5;
            i10 = i20;
            i20 = i19;
            i11 = i6;
        }
        if (i21 > i22) {
            i13 = i22;
            i12 = i21;
            i15 = i7;
            i14 = i8;
        } else {
            i12 = i22;
            i13 = i21;
            i14 = i7;
            i15 = i8;
        }
        if (i20 > i13) {
            int i23 = i11;
            i11 = i15;
            i15 = i23;
            int i24 = i12;
            i12 = i10;
            i10 = i24;
        } else {
            i9 = i14;
            i20 = i13;
        }
        if (i18 > i10) {
            i16 = i18;
            i17 = i4;
        } else {
            i16 = i10;
            i10 = i18;
            i17 = i11;
            i11 = i4;
        }
        if (i10 > i20) {
            i9 = i11;
            i20 = i10;
        } else {
            i15 = i17;
            i12 = i16;
        }
        return i12 > i20 ? i9 : i15;
    }

    private void ssMerge(int i2, int i3, int i4, int i5, int[] iArr, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr2 = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i14 = i3;
        int i15 = i4;
        int i16 = i5;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int i19 = i16 - i15;
            if (i19 <= i7) {
                if (i14 >= i15 || i15 >= i16) {
                    i9 = i16;
                } else {
                    i9 = i16;
                    ssMergeBackward(i2, iArr, i6, i14, i15, i16, i8);
                }
                if ((i17 & 1) != 0) {
                    ssMergeCheckEqual(i2, i8, i14);
                }
                if ((i17 & 2) != 0) {
                    ssMergeCheckEqual(i2, i8, i9);
                }
                if (i18 == 0) {
                    return;
                }
                i18--;
                StackEntry stackEntry = stackEntryArr[i18];
                i14 = stackEntry.f81843a;
                i15 = stackEntry.f81844b;
                i16 = stackEntry.f81845c;
                i10 = stackEntry.f81846d;
            } else {
                int i20 = i16;
                int i21 = i15 - i14;
                if (i21 <= i7) {
                    if (i14 < i15) {
                        ssMergeForward(i2, iArr, i6, i14, i15, i20, i8);
                    }
                    if ((i17 & 1) != 0) {
                        ssMergeCheckEqual(i2, i8, i14);
                    }
                    if ((i17 & 2) != 0) {
                        ssMergeCheckEqual(i2, i8, i20);
                    }
                    if (i18 == 0) {
                        return;
                    }
                    i18--;
                    StackEntry stackEntry2 = stackEntryArr[i18];
                    i14 = stackEntry2.f81843a;
                    i15 = stackEntry2.f81844b;
                    i16 = stackEntry2.f81845c;
                    i10 = stackEntry2.f81846d;
                } else {
                    int min = Math.min(i21, i19);
                    int i22 = min >> 1;
                    int i23 = 0;
                    while (min > 0) {
                        if (ssCompare(getIDX(iArr2[i15 + i23 + i22]) + i2, getIDX(iArr2[((i15 - i23) - i22) - 1]) + i2, i8) < 0) {
                            i23 += i22 + 1;
                            i22 -= (min & 1) ^ 1;
                        }
                        min = i22;
                        i22 = min >> 1;
                    }
                    if (i23 > 0) {
                        int i24 = i15 - i23;
                        ssBlockSwap(iArr2, i24, iArr2, i15, i23);
                        int i25 = i15 + i23;
                        if (i25 < i20) {
                            if (iArr2[i25] < 0) {
                                i13 = i15;
                                while (iArr2[i13 - 1] < 0) {
                                    i13--;
                                }
                                iArr2[i25] = ~iArr2[i25];
                            } else {
                                i13 = i15;
                            }
                            i11 = i15;
                            while (iArr2[i11] < 0) {
                                i11++;
                            }
                            i16 = i13;
                            i12 = 1;
                        } else {
                            i11 = i15;
                            i16 = i11;
                            i12 = 0;
                        }
                        if (i16 - i14 <= i20 - i11) {
                            stackEntryArr[i18] = new StackEntry(i11, i25, i20, (i12 & 1) | (i17 & 2));
                            i17 &= 1;
                            i15 = i24;
                            i18++;
                        } else {
                            if (i16 == i15 && i15 == i11) {
                                i12 <<= 1;
                            }
                            stackEntryArr[i18] = new StackEntry(i14, i24, i16, (i17 & 1) | (i12 & 2));
                            i17 = (i17 & 2) | (i12 & 1);
                            i15 = i25;
                            i18++;
                            i14 = i11;
                            i16 = i20;
                        }
                    } else {
                        if ((i17 & 1) != 0) {
                            ssMergeCheckEqual(i2, i8, i14);
                        }
                        ssMergeCheckEqual(i2, i8, i15);
                        if ((i17 & 2) != 0) {
                            ssMergeCheckEqual(i2, i8, i20);
                        }
                        if (i18 == 0) {
                            return;
                        }
                        i18--;
                        StackEntry stackEntry3 = stackEntryArr[i18];
                        i14 = stackEntry3.f81843a;
                        i15 = stackEntry3.f81844b;
                        i16 = stackEntry3.f81845c;
                        i10 = stackEntry3.f81846d;
                    }
                }
            }
            i17 = i10;
        }
    }

    private void ssMergeBackward(int i2, int[] iArr, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int[] iArr2 = this.SA;
        int i24 = i6 - i5;
        ssBlockSwap(iArr, i3, iArr2, i5, i24);
        int i25 = (i3 + i24) - 1;
        if (iArr[i25] < 0) {
            i8 = i2 + (~iArr[i25]);
            i9 = 1;
        } else {
            i8 = i2 + iArr[i25];
            i9 = 0;
        }
        int i26 = i5 - 1;
        if (iArr2[i26] < 0) {
            i9 |= 2;
            i10 = ~iArr2[i26];
        } else {
            i10 = iArr2[i26];
        }
        int i27 = i2 + i10;
        int i28 = i6 - 1;
        int i29 = iArr2[i28];
        while (true) {
            int ssCompare = ssCompare(i8, i27, i7);
            if (ssCompare > 0) {
                if ((i9 & 1) != 0) {
                    while (true) {
                        i12 = i28 - 1;
                        iArr2[i28] = iArr[i25];
                        i13 = i25 - 1;
                        iArr[i25] = iArr2[i12];
                        if (iArr[i13] >= 0) {
                            break;
                        }
                        i25 = i13;
                        i28 = i12;
                    }
                    i9 ^= 1;
                    i25 = i13;
                    i28 = i12;
                }
                int i30 = i28 - 1;
                iArr2[i28] = iArr[i25];
                if (i25 <= i3) {
                    iArr[i25] = i29;
                    return;
                }
                int i31 = i25 - 1;
                iArr[i25] = iArr2[i30];
                if (iArr[i31] < 0) {
                    i9 |= 1;
                    i11 = ~iArr[i31];
                } else {
                    i11 = iArr[i31];
                }
                int i32 = i2 + i11;
                i25 = i31;
                i28 = i30;
                i8 = i32;
            } else if (ssCompare < 0) {
                if ((i9 & 2) != 0) {
                    while (true) {
                        i15 = i28 - 1;
                        iArr2[i28] = iArr2[i26];
                        i16 = i26 - 1;
                        iArr2[i26] = iArr2[i15];
                        if (iArr2[i16] >= 0) {
                            break;
                        }
                        i26 = i16;
                        i28 = i15;
                    }
                    i9 ^= 2;
                    i26 = i16;
                    i28 = i15;
                }
                int i33 = i28 - 1;
                iArr2[i28] = iArr2[i26];
                int i34 = i26 - 1;
                iArr2[i26] = iArr2[i33];
                if (i34 < i4) {
                    while (i3 < i25) {
                        int i35 = i33 - 1;
                        iArr2[i33] = iArr[i25];
                        iArr[i25] = iArr2[i35];
                        i33 = i35;
                        i25--;
                    }
                    iArr2[i33] = iArr[i25];
                    iArr[i25] = i29;
                    return;
                }
                if (iArr2[i34] < 0) {
                    i9 |= 2;
                    i14 = ~iArr2[i34];
                } else {
                    i14 = iArr2[i34];
                }
                i27 = i2 + i14;
                i26 = i34;
                i28 = i33;
            } else {
                if ((i9 & 1) != 0) {
                    while (true) {
                        i22 = i28 - 1;
                        iArr2[i28] = iArr[i25];
                        i23 = i25 - 1;
                        iArr[i25] = iArr2[i22];
                        if (iArr[i23] >= 0) {
                            break;
                        }
                        i25 = i23;
                        i28 = i22;
                    }
                    i9 ^= 1;
                    i25 = i23;
                    i28 = i22;
                }
                int i36 = i28 - 1;
                iArr2[i28] = ~iArr[i25];
                if (i25 <= i3) {
                    iArr[i25] = i29;
                    return;
                }
                int i37 = i25 - 1;
                iArr[i25] = iArr2[i36];
                if ((i9 & 2) != 0) {
                    while (true) {
                        i20 = i36 - 1;
                        iArr2[i36] = iArr2[i26];
                        i21 = i26 - 1;
                        iArr2[i26] = iArr2[i20];
                        if (iArr2[i21] >= 0) {
                            break;
                        }
                        i26 = i21;
                        i36 = i20;
                    }
                    i9 ^= 2;
                    i26 = i21;
                    i36 = i20;
                }
                int i38 = i36 - 1;
                iArr2[i36] = iArr2[i26];
                int i39 = i26 - 1;
                iArr2[i26] = iArr2[i38];
                if (i39 < i4) {
                    while (i3 < i37) {
                        int i40 = i38 - 1;
                        iArr2[i38] = iArr[i37];
                        iArr[i37] = iArr2[i40];
                        i38 = i40;
                        i37--;
                    }
                    iArr2[i38] = iArr[i37];
                    iArr[i37] = i29;
                    return;
                }
                if (iArr[i37] < 0) {
                    i18 = i9 | 1;
                    i17 = i2 + (~iArr[i37]);
                } else {
                    int i41 = i9;
                    i17 = i2 + iArr[i37];
                    i18 = i41;
                }
                if (iArr2[i39] < 0) {
                    i18 |= 2;
                    i19 = ~iArr2[i39];
                } else {
                    i19 = iArr2[i39];
                }
                i27 = i2 + i19;
                int i42 = i17;
                i9 = i18;
                i26 = i39;
                i8 = i42;
                i25 = i37;
                i28 = i38;
            }
        }
    }

    private void ssMergeCheckEqual(int i2, int i3, int i4) {
        int[] iArr = this.SA;
        if (iArr[i4] < 0 || ssCompare(getIDX(iArr[i4 - 1]) + i2, i2 + iArr[i4], i3) != 0) {
            return;
        }
        iArr[i4] = ~iArr[i4];
    }

    private void ssMergeForward(int i2, int[] iArr, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int[] iArr2 = this.SA;
        int i9 = i5 - i4;
        int i10 = (i3 + i9) - 1;
        ssBlockSwap(iArr, i3, iArr2, i4, i9);
        int i11 = iArr2[i4];
        while (true) {
            int ssCompare = ssCompare(iArr[i3] + i2, iArr2[i5] + i2, i7);
            if (ssCompare < 0) {
                while (true) {
                    i8 = i4 + 1;
                    iArr2[i4] = iArr[i3];
                    if (i10 <= i3) {
                        iArr[i3] = i11;
                        return;
                    }
                    int i12 = i3 + 1;
                    iArr[i3] = iArr2[i8];
                    if (iArr[i12] >= 0) {
                        i3 = i12;
                        break;
                    } else {
                        i3 = i12;
                        i4 = i8;
                    }
                }
            } else if (ssCompare > 0) {
                while (true) {
                    i8 = i4 + 1;
                    iArr2[i4] = iArr2[i5];
                    int i13 = i5 + 1;
                    iArr2[i5] = iArr2[i8];
                    if (i6 <= i13) {
                        while (i3 < i10) {
                            int i14 = i8 + 1;
                            iArr2[i8] = iArr[i3];
                            iArr[i3] = iArr2[i14];
                            i8 = i14;
                            i3++;
                        }
                        iArr2[i8] = iArr[i3];
                        iArr[i3] = i11;
                        return;
                    }
                    if (iArr2[i13] >= 0) {
                        i5 = i13;
                        break;
                    } else {
                        i5 = i13;
                        i4 = i8;
                    }
                }
            } else {
                iArr2[i5] = ~iArr2[i5];
                while (true) {
                    int i15 = i4 + 1;
                    iArr2[i4] = iArr[i3];
                    if (i10 <= i3) {
                        iArr[i3] = i11;
                        return;
                    }
                    int i16 = i3 + 1;
                    iArr[i3] = iArr2[i15];
                    if (iArr[i16] >= 0) {
                        while (true) {
                            int i17 = i15 + 1;
                            iArr2[i15] = iArr2[i5];
                            int i18 = i5 + 1;
                            iArr2[i5] = iArr2[i17];
                            if (i6 <= i18) {
                                while (i16 < i10) {
                                    int i19 = i17 + 1;
                                    iArr2[i17] = iArr[i16];
                                    iArr[i16] = iArr2[i19];
                                    i16++;
                                    i17 = i19;
                                }
                                iArr2[i17] = iArr[i16];
                                iArr[i16] = i11;
                                return;
                            }
                            if (iArr2[i18] >= 0) {
                                i5 = i18;
                                i4 = i17;
                                i3 = i16;
                                break;
                            }
                            i5 = i18;
                            i15 = i17;
                        }
                    } else {
                        i3 = i16;
                        i4 = i15;
                    }
                }
            }
            i4 = i8;
        }
    }

    private void ssMultiKeyIntroSort(int i2, int i3, int i4, int i5) {
        int ssLog;
        int i6;
        int i7;
        int i8;
        int i9;
        Bzip2DivSufSort bzip2DivSufSort = this;
        int[] iArr = bzip2DivSufSort.SA;
        byte[] bArr = bzip2DivSufSort.T;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i10 = -1;
        int i11 = i4;
        int i12 = i5;
        int ssLog2 = ssLog(i4 - i3);
        int i13 = 0;
        int i14 = 0;
        int i15 = i3;
        while (true) {
            int i16 = i11 - i15;
            if (i16 <= 8) {
                if (1 < i16) {
                    bzip2DivSufSort.ssInsertionSort(i2, i15, i11, i12);
                }
                if (i13 == 0) {
                    return;
                }
                i13--;
                StackEntry stackEntry = stackEntryArr[i13];
                int i17 = stackEntry.f81843a;
                int i18 = stackEntry.f81844b;
                int i19 = stackEntry.f81845c;
                ssLog2 = stackEntry.f81846d;
                i15 = i17;
                i11 = i18;
                i12 = i19;
            } else {
                int i20 = ssLog2 - 1;
                if (ssLog2 == 0) {
                    bzip2DivSufSort.ssHeapSort(i12, i2, i15, i16);
                }
                if (i20 < 0) {
                    int i21 = bArr[iArr[iArr[i15] + i2] + i12] & 255;
                    int i22 = i15;
                    i15++;
                    while (i15 < i11) {
                        i14 = bArr[iArr[iArr[i15] + i2] + i12] & 255;
                        if (i14 != i21) {
                            if (1 < i15 - i22) {
                                break;
                            }
                            i22 = i15;
                            i21 = i14;
                        }
                        i15++;
                    }
                    if ((bArr[(iArr[iArr[i22] + i2] + i12) - 1] & 255) < i21) {
                        i22 = bzip2DivSufSort.ssSubstringPartition(i2, i22, i15, i12);
                    }
                    int i23 = i15 - i22;
                    int i24 = i11 - i15;
                    if (i23 <= i24) {
                        if (1 < i23) {
                            stackEntryArr[i13] = new StackEntry(i15, i11, i12, i10);
                            i12++;
                            ssLog = ssLog(i23);
                            i13++;
                            int i25 = ssLog;
                            i11 = i15;
                            i15 = i22;
                            ssLog2 = i25;
                        } else {
                            ssLog2 = -1;
                        }
                    } else if (1 < i24) {
                        stackEntryArr[i13] = new StackEntry(i22, i15, i12 + 1, ssLog(i23));
                        i13++;
                        ssLog2 = -1;
                    } else {
                        i12++;
                        ssLog = ssLog(i23);
                        int i252 = ssLog;
                        i11 = i15;
                        i15 = i22;
                        ssLog2 = i252;
                    }
                } else {
                    int ssPivot = bzip2DivSufSort.ssPivot(i12, i2, i15, i11);
                    int i26 = bArr[iArr[iArr[ssPivot] + i2] + i12] & 255;
                    swapElements(iArr, i15, iArr, ssPivot);
                    int i27 = i15 + 1;
                    while (i27 < i11) {
                        i14 = bArr[iArr[iArr[i27] + i2] + i12] & 255;
                        if (i14 != i26) {
                            break;
                        } else {
                            i27++;
                        }
                    }
                    if (i27 < i11 && i14 < i26) {
                        i6 = i14;
                        i7 = i27;
                        while (true) {
                            i27++;
                            if (i27 >= i11 || (i6 = bArr[iArr[iArr[i27] + i2] + i12] & 255) > i26) {
                                break;
                            } else if (i6 == i26) {
                                swapElements(iArr, i27, iArr, i7);
                                i7++;
                            }
                        }
                    } else {
                        i6 = i14;
                        i7 = i27;
                    }
                    int i28 = i11 - 1;
                    while (i27 < i28) {
                        i6 = bArr[iArr[iArr[i28] + i2] + i12] & 255;
                        if (i6 != i26) {
                            break;
                        } else {
                            i28--;
                        }
                    }
                    if (i27 < i28 && i6 > i26) {
                        int i29 = i6;
                        int i30 = i28;
                        while (true) {
                            i28 += i10;
                            if (i27 >= i28) {
                                i8 = i30;
                                i6 = i29;
                                break;
                            }
                            int i31 = bArr[i12 + iArr[i2 + iArr[i28]]] & 255;
                            if (i31 < i26) {
                                int i32 = i30;
                                i6 = i31;
                                i8 = i32;
                                break;
                            } else {
                                if (i31 == i26) {
                                    swapElements(iArr, i28, iArr, i30);
                                    i30--;
                                }
                                i29 = i31;
                                i10 = -1;
                            }
                        }
                    } else {
                        i8 = i28;
                    }
                    while (i27 < i28) {
                        swapElements(iArr, i27, iArr, i28);
                        while (true) {
                            i27++;
                            if (i27 >= i28 || (i6 = bArr[iArr[iArr[i27] + i2] + i12] & 255) > i26) {
                                break;
                            } else if (i6 == i26) {
                                swapElements(iArr, i27, iArr, i7);
                                i7++;
                            }
                        }
                        while (true) {
                            i28--;
                            if (i27 < i28 && (i6 = bArr[iArr[iArr[i28] + i2] + i12] & 255) >= i26) {
                                if (i6 == i26) {
                                    swapElements(iArr, i28, iArr, i8);
                                    i8--;
                                }
                            }
                        }
                    }
                    if (i7 <= i8) {
                        int i33 = i27 - 1;
                        int i34 = i6;
                        int i35 = i7 - i15;
                        int i36 = i27 - i7;
                        if (i35 > i36) {
                            i35 = i36;
                        }
                        int i37 = i15;
                        int i38 = i27;
                        int i39 = i27 - i35;
                        while (i35 > 0) {
                            swapElements(iArr, i37, iArr, i39);
                            i35--;
                            i37++;
                            i39++;
                        }
                        int i40 = i8 - i33;
                        int i41 = (i11 - i8) - 1;
                        if (i40 <= i41) {
                            i41 = i40;
                        }
                        int i42 = i11 - i41;
                        int i43 = i38;
                        while (i41 > 0) {
                            swapElements(iArr, i43, iArr, i42);
                            i41--;
                            i43++;
                            i42++;
                        }
                        int i44 = i15 + i36;
                        int i45 = i11 - i40;
                        int ssSubstringPartition = i26 <= (bArr[(iArr[iArr[i44] + i2] + i12) + (-1)] & 255) ? i44 : bzip2DivSufSort.ssSubstringPartition(i2, i44, i45, i12);
                        int i46 = i44 - i15;
                        int i47 = i11 - i45;
                        if (i46 <= i47) {
                            int i48 = i45 - ssSubstringPartition;
                            if (i47 <= i48) {
                                int i49 = i13 + 1;
                                stackEntryArr[i13] = new StackEntry(ssSubstringPartition, i45, i12 + 1, ssLog(i48));
                                i13 = i49 + 1;
                                i9 = i20;
                                stackEntryArr[i49] = new StackEntry(i45, i11, i12, i9);
                            } else {
                                i9 = i20;
                                if (i46 <= i48) {
                                    int i50 = i13 + 1;
                                    stackEntryArr[i13] = new StackEntry(i45, i11, i12, i9);
                                    i13 = i50 + 1;
                                    stackEntryArr[i50] = new StackEntry(ssSubstringPartition, i45, i12 + 1, ssLog(i48));
                                } else {
                                    int i51 = i13 + 1;
                                    stackEntryArr[i13] = new StackEntry(i45, i11, i12, i9);
                                    i13 = i51 + 1;
                                    stackEntryArr[i51] = new StackEntry(i15, i44, i12, i9);
                                    i12++;
                                    i11 = i45;
                                    i10 = -1;
                                    ssLog2 = ssLog(i48);
                                    i15 = ssSubstringPartition;
                                    i14 = i34;
                                }
                            }
                            i14 = i34;
                            i11 = i44;
                            ssLog2 = i9;
                        } else {
                            int i52 = i45 - ssSubstringPartition;
                            if (i46 <= i52) {
                                int i53 = i13 + 1;
                                stackEntryArr[i13] = new StackEntry(ssSubstringPartition, i45, i12 + 1, ssLog(i52));
                                i13 = i53 + 1;
                                stackEntryArr[i53] = new StackEntry(i15, i44, i12, i20);
                            } else if (i47 <= i52) {
                                int i54 = i13 + 1;
                                stackEntryArr[i13] = new StackEntry(i15, i44, i12, i20);
                                i13 = i54 + 1;
                                stackEntryArr[i54] = new StackEntry(ssSubstringPartition, i45, i12 + 1, ssLog(i52));
                            } else {
                                int i55 = i13 + 1;
                                stackEntryArr[i13] = new StackEntry(i15, i44, i12, i20);
                                i13 = i55 + 1;
                                stackEntryArr[i55] = new StackEntry(i45, i11, i12, i20);
                                i12++;
                                i10 = -1;
                                i11 = i45;
                                i15 = ssSubstringPartition;
                                i14 = i34;
                                ssLog2 = ssLog(i52);
                                bzip2DivSufSort = this;
                            }
                            i10 = -1;
                            bzip2DivSufSort = this;
                            i14 = i34;
                            i15 = i45;
                            ssLog2 = i20;
                        }
                    } else {
                        int i56 = i6;
                        int i57 = i20 + 1;
                        if ((bArr[(iArr[iArr[i15] + i2] + i12) - 1] & 255) < i26) {
                            bzip2DivSufSort = this;
                            i15 = bzip2DivSufSort.ssSubstringPartition(i2, i15, i11, i12);
                            ssLog2 = ssLog(i11 - i15);
                        } else {
                            bzip2DivSufSort = this;
                            ssLog2 = i57;
                        }
                        i12++;
                        i14 = i56;
                    }
                    i10 = -1;
                }
            }
        }
    }

    private int ssPivot(int i2, int i3, int i4, int i5) {
        int i6 = i5 - i4;
        int i7 = i4 + (i6 / 2);
        if (i6 <= 512) {
            if (i6 <= 32) {
                return ssMedian3(i2, i3, i4, i7, i5 - 1);
            }
            int i8 = i6 >> 2;
            int i9 = i5 - 1;
            return ssMedian5(i2, i3, i4, i4 + i8, i7, i9 - i8, i9);
        }
        int i10 = i6 >> 3;
        int i11 = i10 << 1;
        int i12 = i5 - 1;
        return ssMedian3(i2, i3, ssMedian3(i2, i3, i4, i4 + i10, i4 + i11), ssMedian3(i2, i3, i7 - i10, i7, i7 + i10), ssMedian3(i2, i3, i12 - i11, i12 - i10, i12));
    }

    private int ssSubstringPartition(int i2, int i3, int i4, int i5) {
        int[] iArr = this.SA;
        int i6 = i3 - 1;
        while (true) {
            i6++;
            if (i6 >= i4 || iArr[iArr[i6] + i2] + i5 < iArr[iArr[i6] + i2 + 1] + 1) {
                do {
                    i4--;
                    if (i6 >= i4) {
                        break;
                    }
                } while (iArr[iArr[i4] + i2] + i5 < iArr[iArr[i4] + i2 + 1] + 1);
                if (i4 <= i6) {
                    break;
                }
                int i7 = ~iArr[i4];
                iArr[i4] = iArr[i6];
                iArr[i6] = i7;
            } else {
                iArr[i6] = ~iArr[i6];
            }
        }
        if (i3 < i6) {
            iArr[i3] = ~iArr[i3];
        }
        return i6;
    }

    private void subStringSort(int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7, boolean z, int i8) {
        int i9;
        int i10;
        int[] iArr2;
        int[] iArr3 = this.SA;
        int i11 = z ? i3 + 1 : i3;
        int i12 = i11;
        int i13 = 0;
        while (true) {
            int i14 = i12 + 1024;
            if (i14 >= i4) {
                break;
            }
            ssMultiKeyIntroSort(i2, i12, i14, i7);
            int i15 = i4 - i14;
            if (i15 <= i6) {
                iArr2 = iArr;
                i10 = i5;
                i9 = i6;
            } else {
                i9 = i15;
                i10 = i14;
                iArr2 = iArr3;
            }
            int i16 = i12;
            int i17 = i13;
            int i18 = 1024;
            while ((i17 & 1) != 0) {
                int i19 = i16 - i18;
                ssMerge(i2, i19, i16, i16 + i18, iArr2, i10, i9, i7);
                i18 <<= 1;
                i17 >>>= 1;
                i16 = i19;
                i14 = i14;
            }
            i13++;
            i12 = i14;
        }
        ssMultiKeyIntroSort(i2, i12, i4, i7);
        int i20 = i12;
        int i21 = 1024;
        for (int i22 = i13; i22 != 0; i22 >>= 1) {
            if ((i22 & 1) != 0) {
                int i23 = i20 - i21;
                ssMerge(i2, i23, i20, i4, iArr, i5, i6, i7);
                i20 = i23;
            }
            i21 <<= 1;
        }
        if (z) {
            int i24 = iArr3[i11 - 1];
            int i25 = 1;
            while (i11 < i4 && (iArr3[i11] < 0 || (i25 = ssCompareLast(i2, i2 + i24, i2 + iArr3[i11], i7, i8)) > 0)) {
                iArr3[i11 - 1] = iArr3[i11];
                i11++;
            }
            if (i25 == 0) {
                iArr3[i11] = ~iArr3[i11];
            }
            iArr3[i11 - 1] = i24;
        }
    }

    private static void swapElements(int[] iArr, int i2, int[] iArr2, int i3) {
        int i4 = iArr[i2];
        iArr[i2] = iArr2[i3];
        iArr2[i3] = i4;
    }

    private void trCopy(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int[] iArr = this.SA;
        int i9 = i6 - 1;
        int i10 = i5 - 1;
        while (i4 <= i10) {
            int i11 = iArr[i4] - i8;
            if (i11 < 0) {
                i11 += i3 - i2;
            }
            int i12 = i2 + i11;
            if (iArr[i12] == i9) {
                i10++;
                iArr[i10] = i11;
                iArr[i12] = i10;
            }
            i4++;
        }
        int i13 = i7 - 1;
        int i14 = i10 + 1;
        while (i14 < i6) {
            int i15 = iArr[i13] - i8;
            if (i15 < 0) {
                i15 += i3 - i2;
            }
            int i16 = i2 + i15;
            if (iArr[i16] == i9) {
                i6--;
                iArr[i6] = i15;
                iArr[i16] = i6;
            }
            i13--;
        }
    }

    private void trFixdown(int i2, int i3, int i4, int i5, int i6, int i7) {
        int[] iArr = this.SA;
        int i8 = iArr[i5 + i6];
        int trGetC = trGetC(i2, i3, i4, i8);
        while (true) {
            int i9 = (i6 * 2) + 1;
            if (i9 >= i7) {
                break;
            }
            int i10 = i9 + 1;
            int trGetC2 = trGetC(i2, i3, i4, iArr[i5 + i9]);
            int trGetC3 = trGetC(i2, i3, i4, iArr[i5 + i10]);
            if (trGetC2 < trGetC3) {
                i9 = i10;
                trGetC2 = trGetC3;
            }
            if (trGetC2 <= trGetC) {
                break;
            }
            iArr[i6 + i5] = iArr[i5 + i9];
            i6 = i9;
        }
        iArr[i5 + i6] = i8;
    }

    private int trGetC(int i2, int i3, int i4, int i5) {
        int i6 = i3 + i5;
        return i6 < i4 ? this.SA[i6] : this.SA[i2 + (((i3 - i2) + i5) % (i4 - i2))];
    }

    private void trHeapSort(int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int[] iArr = this.SA;
        int i8 = i6 % 2;
        if (i8 == 0) {
            int i9 = i6 - 1;
            int i10 = (i9 / 2) + i5;
            int i11 = i5 + i9;
            if (trGetC(i2, i3, i4, iArr[i10]) < trGetC(i2, i3, i4, iArr[i11])) {
                swapElements(iArr, i11, iArr, i10);
            }
            i7 = i9;
        } else {
            i7 = i6;
        }
        for (int i12 = (i7 / 2) - 1; i12 >= 0; i12--) {
            trFixdown(i2, i3, i4, i5, i12, i7);
        }
        if (i8 == 0) {
            swapElements(iArr, i5, iArr, i5 + i7);
            trFixdown(i2, i3, i4, i5, 0, i7);
        }
        for (int i13 = i7 - 1; i13 > 0; i13--) {
            int i14 = iArr[i5];
            int i15 = i5 + i13;
            iArr[i5] = iArr[i15];
            trFixdown(i2, i3, i4, i5, 0, i13);
            iArr[i15] = i14;
        }
    }

    private void trInsertionSort(int i2, int i3, int i4, int i5, int i6) {
        int trGetC;
        int[] iArr = this.SA;
        for (int i7 = i5 + 1; i7 < i6; i7++) {
            int i8 = iArr[i7];
            int i9 = i7 - 1;
            do {
                trGetC = trGetC(i2, i3, i4, i8) - trGetC(i2, i3, i4, iArr[i9]);
                if (trGetC >= 0) {
                    break;
                }
                do {
                    iArr[i9 + 1] = iArr[i9];
                    i9--;
                    if (i5 > i9) {
                        break;
                    }
                } while (iArr[i9] < 0);
            } while (i9 >= i5);
            if (trGetC == 0) {
                iArr[i9] = ~iArr[i9];
            }
            iArr[i9 + 1] = i8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:259:0x0152, code lost:
    
        if (r13[r7] >= 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0154, code lost:
    
        r13[r13[r7] + r22] = r7;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x015a, code lost:
    
        if (r7 >= r6) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x015e, code lost:
    
        if (r13[r7] >= 0) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0160, code lost:
    
        if (r7 >= r6) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0162, code lost:
    
        r0 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0163, code lost:
    
        r13[r0] = ~r13[r0];
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x016b, code lost:
    
        if (r13[r0] < 0) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0177, code lost:
    
        if (r13[r13[r0] + r22] == r13[r13[r0] + r8]) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0179, code lost:
    
        r1 = trLog((r0 - r7) + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0182, code lost:
    
        r4 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0184, code lost:
    
        if (r4 >= r6) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0186, code lost:
    
        r0 = r4 - 1;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0189, code lost:
    
        if (r2 >= r4) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x018b, code lost:
    
        r13[r13[r2] + r22] = r0;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0193, code lost:
    
        r2 = r6 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0197, code lost:
    
        if ((r4 - r7) > r2) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0199, code lost:
    
        r3 = r15 + 1;
        r14[r15] = new io.netty.handler.codec.compression.Bzip2DivSufSort.StackEntry(r8, r4, r6, -3);
        r6 = r8 + 1;
        r8 = r21;
        r0 = r1;
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x01ab, code lost:
    
        if (1 >= r2) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x01bd, code lost:
    
        r6 = r8 + 1;
        r8 = r21;
        r0 = r1;
        r5 = r7;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x01ad, code lost:
    
        r3 = r15 + 1;
        r14[r15] = new io.netty.handler.codec.compression.Bzip2DivSufSort.StackEntry(r8 + 1, r7, r4, r1);
        r0 = -3;
        r5 = r4;
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0181, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x01c6, code lost:
    
        if (r15 != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x01c9, code lost:
    
        r3 = r15 - 1;
        r0 = r14[r3];
        r6 = r0.f81843a;
        r5 = r0.f81844b;
        r4 = r0.f81845c;
        r0 = r0.f81846d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x01c8, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x02ee -> B:138:0x02c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void trIntroSort(int r22, int r23, int r24, int r25, int r26, io.netty.handler.codec.compression.Bzip2DivSufSort.TRBudget r27, int r28) {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.trIntroSort(int, int, int, int, int, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget, int):void");
    }

    private static int trLog(int i2) {
        return ((-65536) & i2) != 0 ? ((-16777216) & i2) != 0 ? LOG_2_TABLE[(i2 >> 24) & 255] + 24 : LOG_2_TABLE[(i2 >> 16) & 271] : (65280 & i2) != 0 ? LOG_2_TABLE[(i2 >> 8) & 255] + 8 : LOG_2_TABLE[i2 & 255];
    }

    private int trMedian3(int i2, int i3, int i4, int i5, int i6, int i7) {
        int[] iArr = this.SA;
        int trGetC = trGetC(i2, i3, i4, iArr[i5]);
        int trGetC2 = trGetC(i2, i3, i4, iArr[i6]);
        int trGetC3 = trGetC(i2, i3, i4, iArr[i7]);
        if (trGetC <= trGetC2) {
            i6 = i5;
            i5 = i6;
            trGetC2 = trGetC;
            trGetC = trGetC2;
        }
        return trGetC > trGetC3 ? trGetC2 > trGetC3 ? i6 : i7 : i5;
    }

    private int trMedian5(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int[] iArr = this.SA;
        int trGetC = trGetC(i2, i3, i4, iArr[i5]);
        int trGetC2 = trGetC(i2, i3, i4, iArr[i6]);
        int trGetC3 = trGetC(i2, i3, i4, iArr[i7]);
        int trGetC4 = trGetC(i2, i3, i4, iArr[i8]);
        int trGetC5 = trGetC(i2, i3, i4, iArr[i9]);
        if (trGetC2 > trGetC3) {
            i7 = i6;
            i6 = i7;
            trGetC3 = trGetC2;
            trGetC2 = trGetC3;
        }
        if (trGetC4 > trGetC5) {
            trGetC4 = trGetC5;
            trGetC5 = trGetC4;
        } else {
            i9 = i8;
            i8 = i9;
        }
        if (trGetC2 > trGetC4) {
            int i10 = trGetC3;
            trGetC3 = trGetC5;
            trGetC5 = i10;
            int i11 = i8;
            i8 = i7;
            i7 = i11;
        } else {
            i6 = i9;
            trGetC2 = trGetC4;
        }
        if (trGetC > trGetC3) {
            int i12 = i7;
            i7 = i5;
            i5 = i12;
            int i13 = trGetC3;
            trGetC3 = trGetC;
            trGetC = i13;
        }
        if (trGetC > trGetC2) {
            i6 = i5;
            trGetC2 = trGetC;
        } else {
            i8 = i7;
            trGetC5 = trGetC3;
        }
        return trGetC5 > trGetC2 ? i6 : i8;
    }

    private PartitionResult trPartition(int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        int trGetC;
        int trGetC2;
        int trGetC3;
        int[] iArr = this.SA;
        int i10 = 0;
        int i11 = i5;
        while (i11 < i6) {
            i10 = trGetC(i2, i3, i4, iArr[i11]);
            if (i10 != i7) {
                break;
            }
            i11++;
        }
        if (i11 < i6 && i10 < i7) {
            i8 = i11;
            while (true) {
                i11++;
                if (i11 >= i6 || (i10 = trGetC(i2, i3, i4, iArr[i11])) > i7) {
                    break;
                }
                if (i10 == i7) {
                    swapElements(iArr, i11, iArr, i8);
                    i8++;
                }
            }
        } else {
            i8 = i11;
        }
        int i12 = i6 - 1;
        while (i11 < i12) {
            i10 = trGetC(i2, i3, i4, iArr[i12]);
            if (i10 != i7) {
                break;
            }
            i12--;
        }
        if (i11 < i12 && i10 > i7) {
            i9 = i12;
            while (true) {
                i12--;
                if (i11 >= i12 || (trGetC3 = trGetC(i2, i3, i4, iArr[i12])) < i7) {
                    break;
                }
                if (trGetC3 == i7) {
                    swapElements(iArr, i12, iArr, i9);
                    i9--;
                }
            }
        } else {
            i9 = i12;
        }
        while (i11 < i12) {
            swapElements(iArr, i11, iArr, i12);
            while (true) {
                i11++;
                if (i11 >= i12 || (trGetC2 = trGetC(i2, i3, i4, iArr[i11])) > i7) {
                    break;
                }
                if (trGetC2 == i7) {
                    swapElements(iArr, i11, iArr, i8);
                    i8++;
                }
            }
            while (true) {
                i12--;
                if (i11 < i12 && (trGetC = trGetC(i2, i3, i4, iArr[i12])) >= i7) {
                    if (trGetC == i7) {
                        swapElements(iArr, i12, iArr, i9);
                        i9--;
                    }
                }
            }
        }
        if (i8 <= i9) {
            int i13 = i11 - 1;
            int i14 = i8 - i5;
            int i15 = i11 - i8;
            if (i14 > i15) {
                i14 = i15;
            }
            int i16 = i11 - i14;
            int i17 = i5;
            while (i14 > 0) {
                swapElements(iArr, i17, iArr, i16);
                i14--;
                i17++;
                i16++;
            }
            int i18 = i9 - i13;
            int i19 = (i6 - i9) - 1;
            if (i18 <= i19) {
                i19 = i18;
            }
            int i20 = i6 - i19;
            while (i19 > 0) {
                swapElements(iArr, i11, iArr, i20);
                i19--;
                i11++;
                i20++;
            }
            i5 += i15;
            i6 -= i18;
        }
        return new PartitionResult(i5, i6);
    }

    private int trPivot(int i2, int i3, int i4, int i5, int i6) {
        int i7 = i6 - i5;
        int i8 = i5 + (i7 / 2);
        if (i7 <= 512) {
            if (i7 <= 32) {
                return trMedian3(i2, i3, i4, i5, i8, i6 - 1);
            }
            int i9 = i7 >> 2;
            int i10 = i6 - 1;
            return trMedian5(i2, i3, i4, i5, i5 + i9, i8, i10 - i9, i10);
        }
        int i11 = i7 >> 3;
        int i12 = i11 << 1;
        int i13 = i6 - 1;
        return trMedian3(i2, i3, i4, trMedian3(i2, i3, i4, i5, i5 + i11, i5 + i12), trMedian3(i2, i3, i4, i8 - i11, i8, i8 + i11), trMedian3(i2, i3, i4, i13 - i12, i13 - i11, i13));
    }

    private void trSort(int i2, int i3, int i4) {
        int[] iArr = this.SA;
        if ((-i3) < iArr[0]) {
            TRBudget tRBudget = new TRBudget(i3, ((trLog(i3) * 2) / 3) + 1);
            int i5 = 0;
            do {
                int i6 = iArr[i5];
                if (i6 < 0) {
                    i5 -= i6;
                } else {
                    int i7 = iArr[i2 + i6] + 1;
                    if (1 < i7 - i5) {
                        trIntroSort(i2, i2 + i4, i2 + i3, i5, i7, tRBudget, i3);
                        if (tRBudget.chance == 0) {
                            if (i5 > 0) {
                                iArr[0] = -i5;
                            }
                            lsSort(i2, i3, i4);
                            return;
                        }
                    }
                    i5 = i7;
                }
            } while (i5 < i3);
        }
    }

    public int bwt() {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i2 = this.f81842n;
        int[] iArr2 = new int[256];
        int[] iArr3 = new int[65536];
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            iArr[0] = bArr[0];
            return 0;
        }
        if (sortTypeBstar(iArr2, iArr3) > 0) {
            return constructBWT(iArr2, iArr3);
        }
        return 0;
    }
}
