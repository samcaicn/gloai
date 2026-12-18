package glide.d_.b.w;

import android.text.TextUtils;
import com.apm.insight.CrashInfoCallback;
import com.apm.insight.CrashType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i {
    public static void a(File file, CrashType crashType, String str) {
        try {
            if (b.w()) {
                File file2 = crashType == CrashType.ANR ? null : new File(file, "external_files");
                if (file2 == null || !file2.exists()) {
                    file.mkdirs();
                    ArrayList arrayList = new ArrayList();
                    List<CrashInfoCallback> k = q.a().k();
                    Iterator<CrashInfoCallback> it = k.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        File[] crashFileList = it.next().crashFileList(crashType);
                        if (crashFileList != null) {
                            long j = 0;
                            for (File file3 : crashFileList) {
                                if (file3.exists() && !file3.isDirectory()) {
                                    if (crashType == CrashType.ANR) {
                                        long length = file3.length();
                                        if (length <= 1048576) {
                                            long j2 = length + j;
                                            if (j2 <= 20971520) {
                                                arrayList.add(file3);
                                                j = j2;
                                            }
                                        }
                                    } else {
                                        glide.d_.b.u.i.k(file2, file3.getAbsolutePath() + "\n", true);
                                    }
                                }
                            }
                        }
                    }
                    if (crashType != CrashType.ANR || arrayList.isEmpty()) {
                        return;
                    }
                    com.apm.insight.k.f.v(glide.d_.b.n.z().getFileUploadUrl(), str, (File[]) arrayList.toArray(new File[0]));
                    for (CrashInfoCallback crashInfoCallback : k) {
                        if (crashInfoCallback != null) {
                            crashInfoCallback.onFileUpload(arrayList);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(File file, String str) {
        if (b.w()) {
            File file2 = new File(file, "external_files");
            if (file2.exists()) {
                try {
                    JSONArray v = glide.d_.b.u.i.v(file2.getAbsolutePath());
                    if (v == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    long j = 0;
                    for (int i = 0; i < v.length(); i++) {
                        String optString = v.optString(i);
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
                    com.apm.insight.k.f.v(glide.d_.b.n.z().getFileUploadUrl(), str, (File[]) arrayList.toArray(new File[0]));
                    for (CrashInfoCallback crashInfoCallback : q.a().k()) {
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
