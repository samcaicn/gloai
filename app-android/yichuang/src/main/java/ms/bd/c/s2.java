package ms.bd.c;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class s2 {
    private final Context a;

    public s2(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009c, code lost:
    
        if (r1 != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a() {
        /*
            r14 = this;
            r0 = 51
            byte[] r6 = new byte[r0]
            r6 = {x00a0: FILL_ARRAY_DATA , data: [39, 58, 30, 83, 13, 41, 34, 76, 125, 44, 39, 58, 29, 9, 30, 46, 32, 25, 124, 117, 41, 38, 94, 110, 12, 23, 36, 25, 36, 106, 32, 48, 2, 8, 33, 35, 51, 24, 38, 106, 34, 60, 21, 85, 33, 35, 121, 57, 19, 74, 0} // fill-array
            r1 = 16777217(0x1000001, float:2.350989E-38)
            r2 = 0
            r3 = 0
            java.lang.String r5 = "57c370"
            java.lang.Object r1 = ms.bd.c.l.a(r1, r2, r3, r5, r6)
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            android.net.Uri r5 = android.net.Uri.parse(r1)
            android.content.Context r1 = r14.a
            android.content.ContentResolver r4 = r1.getContentResolver()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r10 = "com.byted.broadcast.lite"
            android.database.Cursor r1 = com.volcengine.zeus.transform.ZeusProviderTransform.query(r4, r5, r6, r7, r8, r9, r10)
            r2 = 0
            if (r1 == 0) goto L9c
            r4 = 1
            r5 = 0
            r6 = 2
            boolean r7 = r1.moveToNext()     // Catch: java.lang.Throwable -> L70
            if (r7 == 0) goto L9c
            r8 = 16777217(0x1000001, float:2.350989E-38)
            r9 = 0
            r10 = 0
            java.lang.String r12 = "4ec49a"
            r7 = 5
            byte[] r13 = new byte[r7]     // Catch: java.lang.Throwable -> L70
            r13[r5] = r0     // Catch: java.lang.Throwable -> L70
            r0 = 102(0x66, float:1.43E-43)
            r13[r4] = r0     // Catch: java.lang.Throwable -> L70
            r0 = 28
            r13[r6] = r0     // Catch: java.lang.Throwable -> L70
            r0 = 85
            r7 = 3
            r13[r7] = r0     // Catch: java.lang.Throwable -> L70
            r0 = 4
            r13[r0] = r7     // Catch: java.lang.Throwable -> L70
            java.lang.Object r0 = ms.bd.c.l.a(r8, r9, r10, r12, r13)     // Catch: java.lang.Throwable -> L70
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r7, r3)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L70
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L70
            r2 = r0
            goto L9c
        L70:
            r0 = 16777217(0x1000001, float:2.350989E-38)
            r7 = 0
            r8 = 0
            java.lang.String r10 = "be8693"
            byte[] r11 = new byte[r6]     // Catch: java.lang.Throwable -> L97
            r6 = 101(0x65, float:1.42E-43)
            r11[r5] = r6     // Catch: java.lang.Throwable -> L97
            r5 = 104(0x68, float:1.46E-43)
            r11[r4] = r5     // Catch: java.lang.Throwable -> L97
            r4 = r0
            r5 = r7
            r6 = r8
            r8 = r10
            r9 = r11
            java.lang.Object r0 = ms.bd.c.l.a(r4, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L97
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r3)     // Catch: java.lang.Throwable -> L97
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L97
        L93:
            r1.close()     // Catch: java.lang.Throwable -> L9f
            goto L9f
        L97:
            r0 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L9b
        L9b:
            throw r0
        L9c:
            if (r1 == 0) goto L9f
            goto L93
        L9f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.s2.a():java.lang.String");
    }
}
