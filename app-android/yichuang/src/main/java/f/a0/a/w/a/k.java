package f.a0.a.w.a;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class k {
    public static int a(g gVar) {
        return (int) gVar.a.c().d();
    }

    public static int b(byte[] bArr, int i2, int i3, h hVar) {
        if (i2 < 2130706432) {
            return i2;
        }
        int a = hVar.a(i2);
        byte[] e = e(a);
        bArr[i3] = e[0];
        bArr[i3 + 1] = e[1];
        bArr[i3 + 2] = e[2];
        bArr[i3 + 3] = e[3];
        return a;
    }

    public static void c(int i2, byte[] bArr, int[] iArr, int i3, HashMap<Integer, Integer> hashMap) {
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i5 * 5;
            int i7 = iArr[i6 + 1];
            if (hashMap.containsKey(Integer.valueOf(i7))) {
                if (i4 == -1) {
                    i4 = i5;
                }
                int i8 = (i6 * 4) + i2;
                hashMap2.put(Integer.valueOf(i5), Arrays.copyOfRange(bArr, i8, i8 + 20));
                hashMap3.put(Integer.valueOf(hashMap.get(Integer.valueOf(i7)).intValue()), Integer.valueOf(i5));
            }
        }
        ArrayList arrayList = new ArrayList(hashMap3.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) hashMap2.get(Integer.valueOf(((Integer) hashMap3.get((Integer) it.next())).intValue()));
            System.arraycopy(bArr2, 0, bArr, ((i9 + i4) * 5 * 4) + i2, bArr2.length);
            i9++;
        }
    }

    public static void d(byte[] bArr, h hVar) {
        b bVar = new b(bArr, hVar);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        bVar.a();
        bVar.e = new g(new i(new e(byteArrayInputStream)));
        do {
        } while (bVar.b() != 1);
    }

    public static byte[] e(int i2) {
        return new byte[]{(byte) (i2 >> 0), (byte) (i2 >> 8), (byte) (i2 >> 16), (byte) (i2 >> 24)};
    }
}
