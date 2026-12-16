package com.bytedance.bdinstall.h;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.k;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MeizuOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class h implements k {
    private com.bytedance.bdinstall.l.r<Boolean> a = new com.bytedance.bdinstall.l.r<Boolean>() { // from class: com.bytedance.bdinstall.h.h.1
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean create(Object... objArr) {
            try {
                PackageManager packageManager = ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager();
                if (packageManager != null) {
                    return Boolean.valueOf(packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null);
                }
            } catch (Exception unused) {
            }
            return false;
        }
    };

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Meizu";
    }

    @Override // com.bytedance.bdinstall.h.k
    public boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return false;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.a.get(context2), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    @Override // com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Cursor cursor;
        try {
            cursor = ZeusProviderTransform.query(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentResolver(), Uri.parse("content://com.meizu.flyme.openidsdk/"), (String[]) null, (String) null, new String[]{"oaid"}, (String) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cursor == null) {
                return null;
            }
            try {
                k.a aVar = new k.a();
                aVar.b = a(cursor);
                if (cursor != null) {
                    cursor.close();
                }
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

    private String a(Cursor cursor) {
        Cursor cursor2 = (Cursor) ZeusTransformUtils.wrapperContextForParams(cursor, Cursor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cursor2 == null || cursor2.isClosed()) {
            return null;
        }
        cursor2.moveToFirst();
        int columnIndex = cursor2.getColumnIndex("value");
        if (columnIndex >= 0) {
            return cursor2.getString(columnIndex);
        }
        return null;
    }
}
