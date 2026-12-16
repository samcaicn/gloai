package com.bytedance.android.live.effect.utils;

import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.depend.LiveCall;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.ss.android.ugc.effectmanager.common.a.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: EffectNetWorker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements a {

    /* renamed from: a, reason: collision with root package name */
    private IHostNetwork f4030a = (IHostNetwork) ZeusTransformUtils.preCheckCast(e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite");

    public InputStream a(com.ss.android.ugc.effectmanager.common.a aVar) {
        if (aVar == null || TextUtils.isEmpty(aVar.c())) {
            return null;
        }
        if ("GET".equals(aVar.c())) {
            return a(aVar.b(), aVar.d());
        }
        return a(aVar.b(), aVar.a(), aVar.d(), aVar.e());
    }

    private InputStream a(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (map2 != null && map2.size() > 0) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry != null) {
                    arrayList.add(new com.bytedance.android.live.base.model.e((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
                }
            }
        }
        try {
            LiveCall downloadFileStreaming = this.f4030a.downloadFileStreaming(true, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, str, arrayList, (Object) null);
            if (downloadFileStreaming != null) {
                return ((HttpResponse) ZeusTransformUtils.preCheckCast(downloadFileStreaming.execute(), HttpResponse.class, "com.byted.broadcast.lite")).getStream();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private InputStream a(String str, String str2, Map<String, String> map, Map<String, Object> map2) {
        try {
            return this.f4030a.doPost(str, str2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
