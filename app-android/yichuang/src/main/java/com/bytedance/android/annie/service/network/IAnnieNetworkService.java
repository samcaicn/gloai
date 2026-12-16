package com.bytedance.android.annie.service.network;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.bytedance.android.annie.service.IAnnieService;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IAnnieNetworkService extends IAnnieService {
    InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2);

    c<f> downloadFile(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) throws IOException;

    c<f> downloadFileStreaming(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) throws IOException;

    c<f> get(String str, List<Pair<String, String>> list) throws IOException;

    c<f> get(String str, List<Pair<String, String>> list, Boolean bool) throws IOException;

    Map<String, String> getCommonParams();

    String getHostDomain();

    String getNetworkAccessType();

    void handleFetchError(View view, String str, String str2, Throwable th);

    void handleStatusCodeInterception(JsonObject jsonObject, Context context);

    c<f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr) throws IOException;

    c<f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr, Boolean bool) throws IOException;

    c<f> uploadFile(int i, String str, List<Pair<String, String>> list, String str2, byte[] bArr, long j, String str3) throws IOException;
}
