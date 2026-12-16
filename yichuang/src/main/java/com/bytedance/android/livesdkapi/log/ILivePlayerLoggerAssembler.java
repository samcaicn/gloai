package com.bytedance.android.livesdkapi.log;

import com.bytedance.applog.server.Api;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ILivePlayerLoggerAssembler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005H&J$\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nH&J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH&¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdkapi/log/ILivePlayerLoggerAssembler;", "", "assembleBaseParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "assembleFullParams", "assembleFullParamsJson", "Lorg/json/JSONObject;", "assembleSurfaceContextParams", "", "fillBusinessParamsForStreamTrace", "", Api.KEY_V1, "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerLoggerAssembler {
    HashMap<String, String> assembleBaseParams();

    HashMap<String, String> assembleFullParams();

    JSONObject assembleFullParamsJson();

    Map<String, String> assembleSurfaceContextParams();

    void fillBusinessParamsForStreamTrace(JSONObject event);
}
