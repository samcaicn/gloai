package com.apm.insight.runtime;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.apm.insight.CrashInfoCallback;
import com.apm.insight.CrashType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {
    public static void a(File file, CrashType crashType, String str) {
        try {
            if (a.k()) {
                File file2 = crashType == CrashType.ANR ? null : new File(file, "external_files");
                if (file2 == null || !file2.exists()) {
                    file.mkdirs();
                    ArrayList arrayList = new ArrayList();
                    List<CrashInfoCallback> f = p.a().f();
                    Iterator<CrashInfoCallback> it = f.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        File[] crashFileList = ((CrashInfoCallback) ZeusTransformUtils.preCheckCast(it.next(), CrashInfoCallback.class, "com.byted.broadcast.lite")).crashFileList(crashType);
                        if (crashFileList != null) {
                            long j = 0;
                            for (File file3 : crashFileList) {
                                if (file3.exists() && !file3.isDirectory()) {
                                    if (crashType == CrashType.ANR) {
                                        long length = file3.length();
                                        if (length <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                                            long j2 = length + j;
                                            if (j2 <= 20971520) {
                                                arrayList.add(file3);
                                                j = j2;
                                            }
                                        }
                                    } else {
                                        com.apm.insight.l.i.a(file2, file3.getAbsolutePath() + "\n", true);
                                    }
                                }
                            }
                        }
                    }
                    if (crashType != CrashType.ANR || arrayList.isEmpty()) {
                        return;
                    }
                    com.apm.insight.k.f.c(com.apm.insight.g.i().getFileUploadUrl(), str, (File[]) arrayList.toArray(new File[0]));
                    Iterator<CrashInfoCallback> it2 = f.iterator();
                    while (it2.hasNext()) {
                        CrashInfoCallback crashInfoCallback = (CrashInfoCallback) ZeusTransformUtils.preCheckCast(it2.next(), CrashInfoCallback.class, "com.byted.broadcast.lite");
                        if (crashInfoCallback != null) {
                            crashInfoCallback.onFileUpload(arrayList);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(File file, String str) {
        if (a.k()) {
            File file2 = new File(file, "external_files");
            if (file2.exists()) {
                try {
                    JSONArray b2 = com.apm.insight.l.i.b(file2.getAbsolutePath());
                    if (b2 == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    long j = 0;
                    for (int i = 0; i < b2.length(); i++) {
                        String optString = b2.optString(i);
                        if (!TextUtils.isEmpty(optString)) {
                            File file3 = new File(optString);
                            if (file3.exists()) {
                                long length = file3.length() + j;
                                if (length <= 20971520) {
                                    arrayList.add(file3);
                                    j = length;
                                }
                            }
                        }
                    }
                    com.apm.insight.k.f.c(com.apm.insight.g.i().getFileUploadUrl(), str, (File[]) arrayList.toArray(new File[0]));
                    Iterator<CrashInfoCallback> it = p.a().f().iterator();
                    while (it.hasNext()) {
                        CrashInfoCallback crashInfoCallback = (CrashInfoCallback) ZeusTransformUtils.preCheckCast(it.next(), CrashInfoCallback.class, "com.byted.broadcast.lite");
                        if (crashInfoCallback != null) {
                            crashInfoCallback.onFileUpload(arrayList);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
