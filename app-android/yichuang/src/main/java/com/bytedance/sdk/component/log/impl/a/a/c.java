package com.bytedance.sdk.component.log.impl.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DBMultiUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static synchronized void insert(Context context, String str, ContentValues contentValues) {
        synchronized (c.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (contentValues == null || TextUtils.isEmpty(str)) {
                return;
            }
            try {
                a.a(context2).a().insert(str, null, contentValues);
            } catch (Throwable unused) {
                com.bytedance.sdk.component.log.impl.b.c.a("insert ignore");
            }
        }
    }

    public static synchronized int delete(Context context, String str, String str2, String[] strArr) {
        synchronized (c.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                com.bytedance.sdk.component.log.impl.b.c.a("DBMultiUtils  delete start");
                return a.a(context2).a().delete(str, str2, strArr);
            } catch (Throwable unused) {
                com.bytedance.sdk.component.log.impl.b.c.a("delete ignore");
                return 0;
            }
        }
    }

    public static synchronized int update(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        synchronized (c.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (contentValues == null || TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                return a.a(context2).a().update(str, contentValues, str2, strArr);
            } catch (Throwable unused) {
                com.bytedance.sdk.component.log.impl.b.c.a("update ignore");
                return 0;
            }
        }
    }

    public static synchronized Cursor query(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        synchronized (c.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                return a.a(context2).a().query(str, strArr, str2, strArr2, null, null, str5);
            } catch (Throwable unused) {
                com.bytedance.sdk.component.log.impl.b.c.a("query ignore");
                return null;
            }
        }
    }

    public static synchronized void a(Context context, String str) {
        synchronized (c.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                a.a(context2).a().a(Uri.decode(str));
            } catch (Throwable unused) {
                com.bytedance.sdk.component.log.impl.b.c.a("execSQL ignore");
            }
        }
    }
}
