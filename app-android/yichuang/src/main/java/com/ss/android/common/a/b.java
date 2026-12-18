package com.ss.android.common.a;

import com.ss.android.a.a.b_.e;
import com.ss.android.a.a.b_.f;
import com.ss.android.common.util.IDownloadPublisher;
import com.ss.android.common.util.IUploadPublisher;
import com.ss.android.common.util.TaskInfo;
import java.io.InputStream;
import java.util.List;
import org.apache.http.client.RedirectHandler;

/* compiled from: IHttpClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface b {
    InputStream a(String str) throws Exception;

    String a(int i, int i2, String str, List<e> list, com.ss.android.common.a.a_.a aVar, d[] dVarArr) throws Exception;

    String a(int i, int i2, String str, List<com.ss.android.a.a.b> list, boolean z, boolean z2, f fVar, boolean z3) throws Exception;

    String a(int i, int i2, String str, List<e> list, boolean z, d[] dVarArr) throws Exception;

    String a(int i, int i2, String str, byte[] bArr, String str2, String str3) throws Exception;

    String a(int i, String str, com.ss.android.common.a.a_.a aVar, IUploadPublisher<Long> iUploadPublisher, long j, d[] dVarArr) throws Exception;

    boolean a(int i, String str, String str2, String str3, String str4, IDownloadPublisher<String> iDownloadPublisher, String str5, TaskInfo taskInfo, List<e> list, String[] strArr, int[] iArr) throws Exception;

    boolean a(int i, String str, StringBuffer stringBuffer, StringBuffer stringBuffer2, StringBuffer stringBuffer3, IDownloadPublisher<String> iDownloadPublisher, String str2, TaskInfo taskInfo, List<e> list, String[] strArr, int[] iArr, RedirectHandler redirectHandler) throws Exception;

    byte[] a(int i, String str) throws Exception;
}
