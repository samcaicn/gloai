package com.mob.mcl.c;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e implements Serializable {
    public final int a;
    public final int b;
    public long c;
    public String d;

    public e(int i) {
        this(i, null);
    }

    public static e b(ByteBuffer byteBuffer) {
        int i;
        e c = c(byteBuffer);
        if (c != null && (i = c.a) > 0) {
            if (i > byteBuffer.remaining()) {
                return null;
            }
            byte[] bArr = new byte[c.a];
            byteBuffer.get(bArr);
            c.d = new String(bArr);
        }
        return c;
    }

    public static e c(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 1) {
            return null;
        }
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        if (i2 > 9999) {
            return null;
        }
        return new e(i, i2, byteBuffer.getLong(), null);
    }

    public byte[] a() {
        ByteBuffer allocate = ByteBuffer.allocate(b());
        allocate.put((byte) 1);
        allocate.putInt(this.a);
        allocate.putInt(this.b);
        allocate.putLong(this.c);
        String str = this.d;
        if (str != null) {
            allocate.put(str.getBytes(Charset.forName("UTF-8")));
        }
        return allocate.array();
    }

    public e(int i, String str) {
        this(str != null ? str.length() : 0, i, 0L, str);
    }

    public e(int i, int i2, long j, String str) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
    }

    public int b() {
        return this.a + 17;
    }

    public static List<e> a(ByteBuffer byteBuffer) {
        e b;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.remaining() >= 17 && (b = b(byteBuffer)) != null) {
            arrayList.add(b);
        }
        return arrayList;
    }
}
