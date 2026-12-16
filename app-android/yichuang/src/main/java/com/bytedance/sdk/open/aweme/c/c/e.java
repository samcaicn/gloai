package com.bytedance.sdk.open.aweme.c.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    protected Context a;
    private File b;
    private c c;

    public e(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File a = a(context2);
        this.b = a;
        this.c = c.a(a);
    }

    private File a(Context context) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFilesDir(), "open/open.settings");
        if (file.exists()) {
            return file;
        }
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
        } catch (Exception unused) {
        }
        return file;
    }

    private boolean a(String str) {
        if (!this.c.a(200L)) {
            com.bytedance.sdk.open.aweme.f.d.c("SettingsDao", "loadSettingsModel lock failed");
            return false;
        }
        try {
            return com.bytedance.sdk.open.aweme.f.c.a(this.b.getAbsolutePath(), str, "utf-8");
        } catch (Exception unused) {
            return false;
        } finally {
            this.c.a();
        }
    }

    private String c() {
        if (!this.c.a(200L)) {
            com.bytedance.sdk.open.aweme.f.d.c("SettingsDao", "read lock failed:");
            return null;
        }
        try {
            return com.bytedance.sdk.open.aweme.f.c.b(new FileInputStream(this.b));
        } catch (Exception e) {
            com.bytedance.sdk.open.aweme.f.d.c("SettingsDao", "read", e);
            return null;
        } finally {
            this.c.a();
        }
    }

    public f a() {
        f a;
        String c = c();
        return (TextUtils.isEmpty(c) || (a = f.a(c)) == null) ? b() : a;
    }

    public boolean a(f fVar) {
        return a(fVar.a().toString());
    }

    public f b() {
        return new f(0L, "", new JSONObject(), new JSONObject(), 0L);
    }
}
