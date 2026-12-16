package com.lynx.tasm.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.exception.BytePatchException;
import com.bytedance.geckox.net.Api;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.provider.c;
import com.lynx.tasm.provider.d;
import com.lynx.tasm.provider.e;
import com.lynx.tasm.provider.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ResManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static b a;
    private LruCache<String, Integer> b = new LruCache<>(100);

    static /* synthetic */ void a(b bVar, d dVar, c cVar) {
        bVar.b(dVar, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(b bVar, String str, c cVar) {
        bVar.a(str, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void b(b bVar, String str, c cVar) {
        bVar.b(str, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private b() {
    }

    public void a(d dVar, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e eVar = new e();
        String a2 = dVar.a();
        if (TextUtils.isEmpty(a2)) {
            eVar.a("url is empty!");
            cVar2.b(eVar);
            LLog.d("lynx_ResManager", "url:" + a2 + " is empty!");
            return;
        }
        a.a().execute(new Runnable(this, a2, dVar, cVar2, eVar) { // from class: com.lynx.tasm.core.b.1
            final /* synthetic */ String a;
            final /* synthetic */ d b;
            final /* synthetic */ c c;
            final /* synthetic */ e d;
            final /* synthetic */ b e;

            {
                c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.e = this;
                this.c = cVar3;
                this.d = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((this.a.startsWith("http://") || this.a.startsWith(Api.SCHEMA_HTTPS)) && this.a.length() > 8) {
                    b.a(this.e, this.b, this.c);
                    return;
                }
                if (this.a.startsWith("asset:///") && this.a.length() > 9) {
                    b.a(this.e, this.a, this.c);
                    return;
                }
                if (this.a.startsWith("res:///") && this.a.length() > 7) {
                    b.b(this.e, this.a, this.c);
                    return;
                }
                LLog.a(new RuntimeException("illegal url:" + this.a));
                this.d.a("url is illegal:" + this.a);
                this.c.b(this.d);
            }
        });
    }

    private void b(d dVar, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        j h = LynxEnv.e().h();
        LLog.a(h != null);
        if (h == null) {
            e eVar = new e();
            eVar.a("don't have ResProvider.Can't Get Resource.");
            cVar2.b(eVar);
            return;
        }
        h.a(dVar, cVar2);
    }

    private void a(String str, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e eVar = new e();
        InputStream inputStream = null;
        try {
            try {
                inputStream = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets().open(str.substring(9));
                StringBuilder sb = new StringBuilder(inputStream.available());
                byte[] bArr = new byte[BytePatchException.ErrorCode.modifySameFile];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else {
                        sb.append(new String(bArr, 0, read));
                    }
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(sb.toString().getBytes());
                eVar.a(byteArrayInputStream);
                cVar2.a(eVar);
                byteArrayInputStream.close();
                if (inputStream == null) {
                    return;
                }
            } catch (IOException e) {
                eVar.a(e.toString());
                cVar2.b(eVar);
                if (inputStream == null) {
                    return;
                }
            }
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private void b(String str, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Integer a2 = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str.substring(7));
        e eVar = new e();
        if (a2 != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[]{a2.byteValue()});
            eVar.a(byteArrayInputStream);
            cVar2.a(eVar);
            try {
                byteArrayInputStream.close();
                return;
            } catch (IOException unused) {
                return;
            }
        }
        eVar.a("resource not found!");
        cVar2.b(eVar);
    }

    public Integer a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            String replace = str.toLowerCase().replace(Constants.KEY_SEPARATOR, "_");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.b.get(replace), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num != null) {
                return num;
            }
            int indexOf = replace.indexOf(".");
            String substring = (indexOf <= 0 || indexOf >= replace.length()) ? null : replace.substring(0, indexOf);
            if (TextUtils.isEmpty(substring)) {
                return null;
            }
            synchronized (this) {
                Integer valueOf = Integer.valueOf(ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), replace, substring, context2.getPackageName(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (valueOf.intValue() > 0) {
                    this.b.put(replace, valueOf);
                }
                return valueOf;
            }
        }
    }
}
