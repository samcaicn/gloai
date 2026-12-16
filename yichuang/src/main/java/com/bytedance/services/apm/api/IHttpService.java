package com.bytedance.services.apm.api;

import com.bytedance.news.common.service.manager.IService;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IHttpService extends IService {
    c doGet(String str, Map<String, String> map) throws Exception;

    c doPost(String str, byte[] bArr, Map<String, String> map) throws Exception;

    c uploadFiles(String str, List<File> list, Map<String, String> map) throws Exception;
}
