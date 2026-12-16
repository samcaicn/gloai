package e.b.b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemProperties;
import cn.sharesdk.onekeyshare.BuildConfig;
import e.b.b.o;

/* compiled from: OaidVivoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r implements o {
    public static final b<Boolean> a = new a();

    /* compiled from: OaidVivoImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends b<Boolean> {
        @Override // e.b.b.b
        public Boolean a(Object[] objArr) {
            return Boolean.valueOf("1".equals(r.c("persist.sys.identifierid.supported", "0")));
        }
    }

    public static /* synthetic */ String c(String str, String str2) {
        try {
            return SystemProperties.get(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static boolean d() {
        return a.b(new Object[0]).booleanValue();
    }

    @Override // e.b.b.o
    public o.a a(Context context) {
        Cursor cursor;
        o.a aVar = new o.a();
        Uri parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
        String str = null;
        if (parse != null) {
            try {
                cursor = context.getContentResolver().query(parse, null, null, null, null);
                if (cursor != null) {
                    try {
                        if (cursor.moveToNext()) {
                            str = cursor.getString(cursor.getColumnIndex("value"));
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            e.b.a.m.r.c(BuildConfig.FLAVOR, th);
                            e.b.a.m.t.e(cursor);
                            aVar.a = str;
                            return aVar;
                        } finally {
                            e.b.a.m.t.e(cursor);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
        }
        aVar.a = str;
        return aVar;
    }

    @Override // e.b.b.o
    public boolean b(Context context) {
        return a.b(new Object[0]).booleanValue();
    }
}
