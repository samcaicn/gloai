package com.monitor.cloudmessage.g;

import android.content.Context;
import android.text.TextUtils;
import com.monitor.cloudmessage.f.b_;
import com.monitor.cloudmessage.h.d;
import com.monitor.cloudmessage.h.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CloudMessageUploadManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    private static ArrayList<com.monitor.cloudmessage.g.b.a> a = new ArrayList<>();

    public static void a(com.monitor.cloudmessage.g.b.a aVar) {
        if (aVar.b() == null || aVar.b().b().size() == 0) {
            return;
        }
        if (!aVar.i() && (aVar.c() || System.currentTimeMillis() - aVar.h() >= 0) && e.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(aVar.p).c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            if (!aVar.d()) {
                aVar.h = aVar.b().b();
            } else if (aVar.b().b().size() == 1 || aVar.e()) {
                File file = new File((String) ZeusTransformUtils.preCheckCast(aVar.b().b().get(0), String.class, "com.byted.broadcast.lite"));
                File file2 = new File(file.getParent(), a(file.getName()));
                if (file2.exists()) {
                    file2.delete();
                }
                com.monitor.cloudmessage.h.b.a(file2.getAbsolutePath(), (String[]) aVar.b().b().toArray(new String[aVar.b().b().size()]));
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(file2.getAbsolutePath());
                aVar.h = arrayList;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it = aVar.b().b().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    File file3 = new File(str);
                    File file4 = new File(file3.getParent(), a(file3.getName()));
                    if (file4.exists()) {
                        file4.delete();
                    }
                    com.monitor.cloudmessage.h.b.a(file4.getAbsolutePath(), str);
                    arrayList2.add(file4.getAbsolutePath());
                }
                aVar.h = arrayList2;
            }
            boolean a2 = com.monitor.cloudmessage.g.c.a.a(aVar);
            if (aVar.f() && a2) {
                Iterator<String> it2 = aVar.b().b().iterator();
                while (it2.hasNext()) {
                    File file5 = new File((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"));
                    if (file5.exists()) {
                        file5.delete();
                    }
                }
            }
        }
    }

    public static void a(com.monitor.cloudmessage.g.b.b bVar) {
        if (d.a()) {
            d.b("ApmInsight", "uploadInfo=".concat(String.valueOf(bVar)));
        }
        if (TextUtils.isEmpty(bVar.j())) {
            return;
        }
        com.monitor.cloudmessage.g.c.a.a(bVar);
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return str + "-cloudMsg.zip";
        }
        return str.substring(0, lastIndexOf) + "-cloudMsg.zip";
    }
}
