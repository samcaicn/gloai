package com.mob.commons.b;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.text.TextUtils;
import com.mob.commons.C0244r;
import com.mob.commons.b.h;
import com.mob.tools.MobLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class p extends h {
    private a c;
    private String d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a extends ContentObserver {
        private int a;
        private p b;

        public a(p pVar, int i) {
            super(null);
            this.a = i;
            this.b = pVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            p pVar = this.b;
            if (pVar != null) {
                pVar.a(z, this.a);
            }
        }
    }

    public p(Context context) {
        super(context);
        this.c = null;
        this.d = "100215079";
        if (!TextUtils.isEmpty(C0244r.j)) {
            this.d = C0244r.j;
        }
        MobLog.getInstance().d("oamt vivo appid: " + this.d, new Object[0]);
    }

    private void c(int i) {
        if (i == 0 && this.c == null) {
            this.c = new a(this, 0);
            this.a.getContentResolver().registerContentObserver(Uri.parse(b(0)), true, this.c);
        }
    }

    @Override // com.mob.commons.b.h
    public h.b b() {
        h.b bVar = new h.b();
        bVar.a = a(0);
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004d, code lost:
    
        if (r0 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003b, code lost:
    
        if (r0 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(int r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.b(r9)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.net.Uri r3 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L44
            android.content.Context r0 = r8.a     // Catch: java.lang.Throwable -> L44
            android.content.ContentResolver r2 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L44
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L3b
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L3b
            java.lang.String r2 = "005$ff)fiBfi]h"
            java.lang.String r2 = com.mob.commons.l.a(r2)     // Catch: java.lang.Throwable -> L39
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L39
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L35
            r0.close()     // Catch: java.lang.Throwable -> L35
        L35:
            r8.c(r9)     // Catch: java.lang.Throwable -> L38
        L38:
            return r1
        L39:
            r2 = move-exception
            goto L46
        L3b:
            if (r0 == 0) goto L40
        L3d:
            r0.close()     // Catch: java.lang.Throwable -> L40
        L40:
            r8.c(r9)     // Catch: java.lang.Throwable -> L50
            goto L50
        L44:
            r2 = move-exception
            r0 = r1
        L46:
            com.mob.tools.log.NLog r3 = com.mob.tools.MobLog.getInstance()     // Catch: java.lang.Throwable -> L51
            r3.d(r2)     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L40
            goto L3d
        L50:
            return r1
        L51:
            r1 = move-exception
            if (r0 == 0) goto L57
            r0.close()     // Catch: java.lang.Throwable -> L57
        L57:
            r8.c(r9)     // Catch: java.lang.Throwable -> L5a
        L5a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.b.p.a(int):java.lang.String");
    }

    private String b(int i) {
        if (i == 0) {
            return com.mob.commons.l.a("051eBfm,gkhgkmnneIfmfhfnfffkfffmfnfffhhkfnggfeinflfmfffkfe:h^fl2n3ggfe=hgk)fkghfk@h!flggfe4n1ijhfgghn");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i) {
        try {
            String a2 = a(i);
            if (i == 0) {
                a(a2);
            }
        } catch (Throwable unused) {
        }
    }
}
