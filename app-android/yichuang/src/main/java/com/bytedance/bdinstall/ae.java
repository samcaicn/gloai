package com.bytedance.bdinstall;

import android.util.Pair;
import java.util.List;
import java.util.Map;

/* compiled from: INetworkClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ae {
    String get(String str, Map<String, String> map) throws Exception;

    String post(String str, List<Pair<String, String>> list) throws Exception;

    String post(String str, byte[] bArr, String str2) throws Exception;

    String post(String str, byte[] bArr, Map<String, String> map) throws Exception;

    byte[] postStream(String str, byte[] bArr, Map<String, String> map) throws aq;
}
