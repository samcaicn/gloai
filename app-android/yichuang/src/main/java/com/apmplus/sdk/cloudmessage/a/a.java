package com.apmplus.sdk.cloudmessage.a;

import android.text.TextUtils;
import com.apm.insight.log.ILog;
import com.apm.insight.log.VLog;
import com.apmplus.sdk.cloudmessage.SDKCloudManager;
import com.apmplus.sdk.cloudmessage.a.b_.a;
import com.bytedance.apm.common.utility.ToolUtils;
import com.monitor.cloudmessage.h.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;

/* compiled from: AlogActiveUploadManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {
    public static void a(long j, long j2, c cVar, String str) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        SDKCloudManager.getInstance();
        SDKCloudManager.getSDKCloud(str).getCloudMessageManager().a(new Runnable(j, j2, cVar2, str) { // from class: com.apmplus.sdk.cloudmessage.a.a_.1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f900a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f901b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f902c;
            final /* synthetic */ String d;

            {
                this.f902c = (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, "com.byted.broadcast.lite");
                this.d = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<String> list;
                long j3 = this.f900a;
                long j4 = this.f901b;
                c cVar3 = this.f902c;
                String str2 = this.d;
                VLog.flush();
                try {
                    Thread.sleep(500L);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                boolean z = false;
                if (j3 > j4) {
                    if (cVar3 != null) {
                        b.a(false, 10, null, null);
                        return;
                    }
                    return;
                }
                ILog vLog = VLog.getInstance(str2);
                if (vLog != null) {
                    list = vLog.getFilesOfAllProcesses(j3 / 1000, j4 / 1000);
                    if (d.a()) {
                        d.b("ApmInsight", new String[]{"iLog get vlog list size:" + list.size()});
                    }
                } else {
                    list = null;
                }
                if (list == null || list.size() == 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("info", "alog upload file failed,local file is null");
                        jSONObject.put("e_start_time", j3);
                        jSONObject.put("e_end_time", j4);
                        b.a(false, 4, null, jSONObject);
                        b.a("alog upload file failed,local file is null");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                com.apmplus.sdk.cloudmessage.a.a_.a aVar = new com.apmplus.sdk.cloudmessage.a.a_.a();
                aVar.f906b = str2;
                aVar.f905a = com.monitor.cloudmessage.f.b_.a(str2).c.getDynamicParams().getDid();
                String currentProcessName = ToolUtils.getCurrentProcessName();
                if (currentProcessName == null || !currentProcessName.contains(":")) {
                    currentProcessName = "main";
                }
                aVar.f907c = currentProcessName;
                aVar.d = list;
                aVar.e = new JSONObject(com.monitor.cloudmessage.f.b_.a(str2).a());
                if (!((TextUtils.isEmpty(aVar.f906b) || TextUtils.isEmpty(aVar.f905a) || TextUtils.isEmpty(aVar.f907c) || aVar.d == null || aVar.d.size() == 0) ? false : true)) {
                    if (cVar3 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("aid", aVar.f906b);
                            jSONObject3.put("did", aVar.f905a);
                            jSONObject3.put("processName", aVar.f907c);
                            jSONObject3.put("alogSize", aVar.d != null ? Integer.valueOf(aVar.d.size()) : "null");
                            jSONObject2.put("info", jSONObject3.toString());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        b.a(false, 5, null, jSONObject2);
                    }
                    b.a("upload param missed");
                    return;
                }
                b.a("alog file begin zip");
                String a2 = a.a(aVar.d);
                b.a("alog file end zip");
                a.InterfaceC0050a interfaceC0050a = new a.InterfaceC0050a(new int[]{0}, cVar3) { // from class: com.apmplus.sdk.cloudmessage.a.a_.2

                    /* renamed from: a, reason: collision with root package name */
                    final /* synthetic */ int[] f903a;

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ c f904b;

                    {
                        this.f904b = (c) ZeusTransformUtils.wrapperContextForParams(cVar3, c.class, "com.byted.broadcast.lite");
                    }

                    @Override // com.apmplus.sdk.cloudmessage.a.b_.a.InterfaceC0050a
                    public final void a(boolean z2, int i, Exception exc, JSONObject jSONObject4) {
                        b.a(b.a(z2, i, exc, jSONObject4).toString());
                        int[] iArr = this.f903a;
                        iArr[0] = iArr[0] + 1;
                        if (z2 || iArr[0] < 2) {
                        }
                    }
                };
                if (!TextUtils.isEmpty(a2)) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(a2);
                        b.a("alog file upload zip file begin");
                        z = com.apmplus.sdk.cloudmessage.a.b_.a.a(aVar.f906b, aVar.f905a, aVar.f907c, arrayList, aVar.e, interfaceC0050a);
                        if (!z) {
                            z = com.apmplus.sdk.cloudmessage.a.b_.a.a(aVar.f906b, aVar.f905a, aVar.f907c, arrayList, aVar.e, interfaceC0050a);
                        }
                    } catch (Throwable unused2) {
                    }
                    b.a("alog file upload zip file end. success:" + z + " zip file:" + a2);
                    new File(a2).delete();
                    return;
                }
                b.a("alog file upload origin file begin");
                boolean a3 = com.apmplus.sdk.cloudmessage.a.b_.a.a(aVar.f906b, aVar.f905a, aVar.f907c, aVar.d, aVar.e, interfaceC0050a);
                if (!a3) {
                    a3 = com.apmplus.sdk.cloudmessage.a.b_.a.a(aVar.f906b, aVar.f905a, aVar.f907c, aVar.d, aVar.e, interfaceC0050a);
                }
                b.a("alog file upload origin file end. success :".concat(String.valueOf(a3)));
            }
        });
    }

    static String a(List<String> list) {
        String str;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        File file = new File((String) ZeusTransformUtils.preCheckCast(list2.get(0), String.class, "com.byted.broadcast.lite"));
        String parent = file.getParent();
        String name = file.getName();
        if (TextUtils.isEmpty(name)) {
            str = "";
        } else {
            int lastIndexOf = name.lastIndexOf(".");
            if (lastIndexOf == -1) {
                str = name + ".zip";
            } else {
                str = name.substring(0, lastIndexOf) + ".zip";
            }
        }
        File file2 = new File(parent, str);
        if (file2.exists()) {
            file2.delete();
        }
        try {
            a(list2, file2.getAbsolutePath());
            return file2.getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    private static void a(List<String> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ZipOutputStream zipOutputStream = null;
        try {
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(str));
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    File file = new File((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                    a(zipOutputStream2, file, file.getName());
                }
                a(zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                a(zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void a(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Throwable unused) {
            }
        }
    }

    private static void a(ZipOutputStream zipOutputStream, File file, String str) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            zipOutputStream.putNextEntry(new ZipEntry(str + "/"));
            String str2 = str.length() == 0 ? "" : str + "/";
            for (int i = 0; i < listFiles.length; i++) {
                a(zipOutputStream, listFiles[i], str2 + listFiles[i].getName());
            }
            return;
        }
        zipOutputStream.putNextEntry(new ZipEntry(str));
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            int read = fileInputStream.read();
            if (read == -1) {
                return;
            } else {
                zipOutputStream.write(read);
            }
        }
    }
}
