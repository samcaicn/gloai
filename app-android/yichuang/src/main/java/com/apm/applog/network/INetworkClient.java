package com.apm.applog.network;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface INetworkClient {
    NetworkResponse get(String str, Map<String, String> map) throws Exception;

    NetworkResponse post(String str, byte[] bArr, Map<String, String> map) throws Exception;
}
