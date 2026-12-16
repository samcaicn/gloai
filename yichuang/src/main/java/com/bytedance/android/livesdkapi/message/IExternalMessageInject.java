package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.tools.pbadapter.a.b;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IExternalMessageInject {
    void injectAllMessageClz(Map<String, Class<? extends ExternalBaseMessage>> map);

    void injectMessageDecoder(Map<Class, b> map);
}
