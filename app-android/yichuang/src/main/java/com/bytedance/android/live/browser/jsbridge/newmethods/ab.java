package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GetContactMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ab extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private Fragment f2874a;

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public ab(Fragment fragment) {
        this.f2874a = fragment;
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        if (gVar == null || !ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            a();
            return;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 23) {
            com.bytedance.android.livesdk.ad.f.a(activity).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.ab.1
                public void a(String... strArr) {
                    ab.this.b();
                }

                public void b(String... strArr) {
                    ab.this.a();
                }
            }, new String[]{"android.permission.READ_CONTACTS"});
        } else if (com.bytedance.android.livesdk.ad.a.e.a().a(activity, "android.permission.READ_CONTACTS")) {
            b();
        } else {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        finishWithFailure();
    }

    private void a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str);
            jSONObject.put("phone", str2);
            finishWithResult(jSONObject);
        } catch (JSONException unused) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f2874a != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.PICK");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setType("vnd.android.cursor.dir/phone_v2");
            ZeusTransformUtils.startActivityForResult(this.f2874a, intent, 998, "com.byted.broadcast.lite");
            return;
        }
        a();
    }

    public void a(int i, int i2, Intent intent, Context context) {
        String str;
        String str2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i != 998 || intent == null) {
            return;
        }
        try {
            Uri data = intent.getData();
            ContentResolver contentResolver = context2.getContentResolver();
            Cursor cursor = null;
            if (data != null) {
                Cursor query = ZeusProviderTransform.query(contentResolver, data, new String[]{"display_name", "data1"}, (String) null, (String[]) null, (String) null, "com.byted.broadcast.lite");
                str2 = null;
                cursor = query;
                str = null;
            } else {
                str = null;
                str2 = null;
            }
            while (cursor.moveToNext()) {
                str2 = cursor.getString(cursor.getColumnIndex("display_name"));
                str = cursor.getString(cursor.getColumnIndex("data1"));
            }
            cursor.close();
            if (str != null) {
                str = str.replaceAll("-", " ").replaceAll(" ", "");
            }
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                a(str2, str);
            } else {
                a();
            }
        } catch (Exception unused) {
            a();
        }
    }
}
