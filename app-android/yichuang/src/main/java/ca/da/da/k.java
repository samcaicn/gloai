package ca.da.da;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import ca.da.da.n;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MeizuOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class k implements n {

    /* renamed from: a, reason: collision with root package name */
    public b<Boolean> f412a = new a(this);

    /* compiled from: MeizuOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a extends b<Boolean> {
        public a(k kVar) {
        }

        @Override // ca.da.da.b
        public Boolean a(Object[] objArr) {
            try {
                PackageManager packageManager = ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite")).getPackageManager();
                if (packageManager != null) {
                    return Boolean.valueOf(packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null);
                }
            } catch (Exception unused) {
            }
            return false;
        }
    }

    @Override // ca.da.da.n
    public n.a a(Context context) {
        Cursor cursor;
        String string;
        try {
            cursor = ZeusProviderTransform.query(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getContentResolver(), Uri.parse("content://com.meizu.flyme.openidsdk/"), (String[]) null, (String) null, new String[]{"oaid"}, (String) null, "com.byted.broadcast.lite");
            if (cursor == null) {
                return null;
            }
            try {
                n.a aVar = new n.a();
                if (!cursor.isClosed()) {
                    cursor.moveToFirst();
                    int columnIndex = cursor.getColumnIndex("value");
                    if (columnIndex >= 0) {
                        string = cursor.getString(columnIndex);
                        aVar.f417a = string;
                        cursor.close();
                        return aVar;
                    }
                }
                string = null;
                aVar.f417a = string;
                cursor.close();
                return aVar;
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }

    @Override // ca.da.da.n
    public boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.f412a.b(context2), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }
}
