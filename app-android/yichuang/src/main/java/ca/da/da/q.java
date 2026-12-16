package ca.da.da;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemProperties;
import ca.da.da.n;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OaidVivoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class q implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final b<Boolean> f423a = new a();

    /* compiled from: OaidVivoImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends b<Boolean> {
        @Override // ca.da.da.b
        public Boolean a(Object[] objArr) {
            return Boolean.valueOf("1".equals(q.a("persist.sys.identifierid.supported", "0")));
        }
    }

    public static boolean a() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(f423a.b(new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    @Override // ca.da.da.n
    public boolean b(Context context) {
        return ((Boolean) ZeusTransformUtils.preCheckCast(f423a.b(new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    @Override // ca.da.da.n
    public n.a a(Context context) {
        Cursor cursor;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        n.a aVar = new n.a();
        Uri parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
        String str = null;
        if (parse != null) {
            try {
                cursor = ZeusProviderTransform.query(context2.getContentResolver(), parse, (String[]) null, (String) null, (String[]) null, (String) null, "com.byted.broadcast.lite");
                if (cursor != null) {
                    try {
                        if (cursor.moveToNext()) {
                            str = cursor.getString(cursor.getColumnIndex("value"));
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            ca.da.ca.ja.r.a("", th);
                            ca.da.ca.ja.t.a(cursor);
                            aVar.f417a = str;
                            return aVar;
                        } finally {
                            ca.da.ca.ja.t.a(cursor);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
        }
        aVar.f417a = str;
        return aVar;
    }

    public static /* synthetic */ String a(String str, String str2) {
        try {
            return SystemProperties.get(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }
}
