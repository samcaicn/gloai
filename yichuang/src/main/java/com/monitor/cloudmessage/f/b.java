package com.monitor.cloudmessage.f;

import android.content.Context;
import android.os.Build;
import com.monitor.cloudmessage.config.SDKCloudInitConfig;
import com.monitor.cloudmessage.h.d;
import com.monitor.cloudmessage.h.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CommandResultUploader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    private static ConcurrentHashMap<String, b> f147d = new ConcurrentHashMap<>();
    public final Map<String, Boolean> a = new HashMap();
    public volatile File b;
    public SDKCloudInitConfig c;

    public static b a(String str) {
        b bVar = (b) ZeusTransformUtils.preCheckCast(f147d.get(str), b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        f147d.put(str, bVar2);
        return bVar2;
    }

    public final Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put(com.monitor.cloudmessage.b.a.b, this.c.getAid());
        hashMap.put(com.monitor.cloudmessage.b.a.f133f, "android");
        hashMap.put(com.monitor.cloudmessage.b.a.f134g, "Android");
        hashMap.put(com.monitor.cloudmessage.b.a.j, this.c.getUpdateVersionCode());
        hashMap.put(com.monitor.cloudmessage.b.a.i, this.c.getChannel());
        String str = com.monitor.cloudmessage.b.a.h;
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        hashMap.put(str, sb.toString());
        if (this.c.getDynamicParams() != null) {
            hashMap.put(com.monitor.cloudmessage.b.a.f131d, this.c.getDynamicParams().getDid());
            hashMap.put(com.monitor.cloudmessage.b.a.f132e, this.c.getDynamicParams().getUserId());
        }
        return hashMap;
    }

    public final synchronized void a(com.monitor.cloudmessage.c.a aVar, File file, String str) {
        a.a("命令产物已生成，等待上传", aVar, this.c.getAid());
        b();
        String str2 = aVar.c;
        File file2 = new File(this.b, str2);
        if (file2.exists()) {
            file2.delete();
        }
        file.renameTo(file2);
        long a = a(file2);
        boolean z = aVar.f135d.optBoolean("wifiOnly") && a > 2097152;
        this.a.put(str2, Boolean.valueOf(z));
        if (z && !e.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            a.a("产物超过阈值，等待WiFi环境执行. fileTotalSize=".concat(String.valueOf(a)), aVar, this.c.getAid());
            return;
        }
        boolean z2 = true;
        for (File file3 : file2.listFiles(new FileFilter() { // from class: com.monitor.cloudmessage.f.b_.1
            @Override // java.io.FileFilter
            public final boolean accept(File file4) {
                return file4.isFile();
            }
        })) {
            String aid = this.c.getAid();
            String str3 = "正在上传:" + file3.getName();
            if (d.a()) {
                d.b("ApmInsight", "postFile: commandId=".concat(String.valueOf(str2)), "postFile=" + file3.getAbsolutePath(), ", uploadMessage=".concat(String.valueOf(str3)), ", fileType=".concat(String.valueOf(str)));
            }
            boolean a2 = com.monitor.cloudmessage.g.c.a.a(aid, file3, str, str2, str3, System.currentTimeMillis());
            StringBuilder sb = new StringBuilder("文件上传");
            sb.append(a2 ? "成功" : "失败");
            sb.append(":");
            sb.append(file3.getName());
            a.a(sb.toString(), aVar, this.c.getAid());
            if (!a2) {
                z2 = false;
            }
        }
        if (z2) {
            a.a(this.c.getAid(), str2, "上传成功", 2, null);
        }
    }

    public final void b() {
        if (this.b.exists()) {
            return;
        }
        this.b.mkdirs();
    }

    private static long a(File file) {
        long length;
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles == null) {
            return 0L;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                length = a(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }
}
