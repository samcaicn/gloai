package com.bytedance.framwork.core.e.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LogFile.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private int a;
    private int b;
    private File c;
    private List<c> d;

    public b(int i, int i2, List<c> list) {
        List<c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = i;
        this.b = i2;
        this.d = list2;
    }

    public int a() {
        return this.b;
    }

    public List<c> b() {
        return this.d;
    }

    public File c() {
        return this.c;
    }

    public static b a(ByteBuffer byteBuffer) {
        try {
            if (byteBuffer.getInt() != 1095781686) {
                return null;
            }
            byteBuffer.getInt();
            int i = byteBuffer.getInt();
            int i2 = byteBuffer.getInt();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = byteBuffer.getInt();
                i3 += i5;
                if (i3 > i2) {
                    com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "construct LogFile failed.");
                    return null;
                }
                long j = byteBuffer.getLong();
                long j2 = byteBuffer.getLong();
                byte[] bArr = new byte[i5];
                byteBuffer.get(bArr);
                arrayList.add(new c(bArr, j, j2));
            }
            return new b(i, i2, arrayList);
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "construct LogFile failed.", th);
            return null;
        }
    }

    public static b a(File file) {
        try {
            byte[] a = com.bytedance.a.a.b.a(file);
            if (a != null) {
                b a2 = a(ByteBuffer.wrap(a));
                if (a2 != null) {
                    a2.c = file;
                } else {
                    com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "fromMemory bytes is null");
                }
                return a2;
            }
            com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "fromFile bytes is null");
            return null;
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "fromFile", th);
            return null;
        }
    }

    public String toString() {
        return "LogFile{totalCount=" + this.a + ", totalBytes=" + this.b + ", source=" + this.c + ", logList=" + this.d + '}';
    }
}
