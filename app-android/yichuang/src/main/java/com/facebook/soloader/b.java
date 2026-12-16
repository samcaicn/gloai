package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import javax.annotation.Nullable;

/* compiled from: ApplicationSoSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends q {
    private Context a;
    private int b;
    private d c;

    public b(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = wrapperContext;
        if (wrapperContext == null) {
            Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context2.getApplicationInfo().nativeLibraryDir);
            this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.b = i;
        this.c = new d(new File(this.a.getApplicationInfo().nativeLibraryDir), i);
    }

    public boolean a() throws IOException {
        File file = this.c.a;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        File a = a(context);
        if (file.equals(a)) {
            return false;
        }
        Log.d("SoLoader", "Native library directory updated from " + file + " to " + a);
        int i = this.b | 1;
        this.b = i;
        d dVar = new d(a, i);
        this.c = dVar;
        dVar.a(this.b);
        this.a = ZeusTransformUtils.wrapperContext(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return true;
    }

    public Context b() {
        try {
            Context context = this.a;
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.createPackageContext(context.getPackageName(), 0), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static File a(Context context) {
        return new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.q
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return this.c.a(str, i, threadPolicy);
    }

    @Override // com.facebook.soloader.q
    @Nullable
    public File a(String str) throws IOException {
        return this.c.a(str);
    }

    @Override // com.facebook.soloader.q
    public void a(int i) throws IOException {
        this.c.a(i);
    }

    @Override // com.facebook.soloader.q
    public String toString() {
        return this.c.toString();
    }
}
