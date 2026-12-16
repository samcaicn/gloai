package p;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;
import okio.ByteString;

/* compiled from: Options.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class l extends AbstractList<ByteString> implements RandomAccess {
    public final ByteString[] a;
    public final int[] b;

    public l(ByteString[] byteStringArr, int[] iArr) {
        this.a = byteStringArr;
        this.b = iArr;
    }

    public static void a(long j2, c cVar, int i2, List<ByteString> list, int i3, int i4, List<Integer> list2) {
        int i5;
        int i6;
        int i7;
        c cVar2;
        int i8 = i3;
        if (i8 < i4) {
            for (int i9 = i8; i9 < i4; i9++) {
                if (list.get(i9).size() < i2) {
                    throw new AssertionError();
                }
            }
            ByteString byteString = list.get(i3);
            ByteString byteString2 = list.get(i4 - 1);
            int i10 = -1;
            if (i2 == byteString.size()) {
                i10 = list2.get(i8).intValue();
                i8++;
                byteString = list.get(i8);
            }
            int i11 = i8;
            if (byteString.getByte(i2) != byteString2.getByte(i2)) {
                int i12 = 1;
                for (int i13 = i11 + 1; i13 < i4; i13++) {
                    if (list.get(i13 - 1).getByte(i2) != list.get(i13).getByte(i2)) {
                        i12++;
                    }
                }
                long c = j2 + c(cVar) + 2 + (i12 * 2);
                cVar.o0(i12);
                cVar.o0(i10);
                for (int i14 = i11; i14 < i4; i14++) {
                    byte b = list.get(i14).getByte(i2);
                    if (i14 == i11 || b != list.get(i14 - 1).getByte(i2)) {
                        cVar.o0(b & 255);
                    }
                }
                c cVar3 = new c();
                int i15 = i11;
                while (i15 < i4) {
                    byte b2 = list.get(i15).getByte(i2);
                    int i16 = i15 + 1;
                    int i17 = i16;
                    while (true) {
                        if (i17 >= i4) {
                            i6 = i4;
                            break;
                        } else {
                            if (b2 != list.get(i17).getByte(i2)) {
                                i6 = i17;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (i16 == i6 && i2 + 1 == list.get(i15).size()) {
                        cVar.o0(list2.get(i15).intValue());
                        i7 = i6;
                        cVar2 = cVar3;
                    } else {
                        cVar.o0((int) ((c(cVar3) + c) * (-1)));
                        i7 = i6;
                        cVar2 = cVar3;
                        a(c, cVar3, i2 + 1, list, i15, i6, list2);
                    }
                    cVar3 = cVar2;
                    i15 = i7;
                }
                c cVar4 = cVar3;
                cVar.t(cVar4, cVar4.e0());
                return;
            }
            int i18 = 0;
            int min = Math.min(byteString.size(), byteString2.size());
            for (int i19 = i2; i19 < min && byteString.getByte(i19) == byteString2.getByte(i19); i19++) {
                i18++;
            }
            long c2 = 1 + j2 + c(cVar) + 2 + i18;
            cVar.o0(-i18);
            cVar.o0(i10);
            int i20 = i2;
            while (true) {
                i5 = i2 + i18;
                if (i20 >= i5) {
                    break;
                }
                cVar.o0(byteString.getByte(i20) & 255);
                i20++;
            }
            if (i11 + 1 == i4) {
                if (i5 == list.get(i11).size()) {
                    cVar.o0(list2.get(i11).intValue());
                    return;
                }
                throw new AssertionError();
            }
            c cVar5 = new c();
            cVar.o0((int) ((c(cVar5) + c2) * (-1)));
            a(c2, cVar5, i5, list, i11, i4, list2);
            cVar.t(cVar5, cVar5.e0());
            return;
        }
        throw new AssertionError();
    }

    public static int c(c cVar) {
        return (int) (cVar.e0() / 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p.l d(okio.ByteString... r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.l.d(okio.ByteString[]):p.l");
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i2) {
        return this.a[i2];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}
