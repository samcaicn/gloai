package android.app.ambientcontext;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface AmbientContextCallback {
    void onEvents(List<AmbientContextEvent> list);

    void onRegistrationComplete(int i);
}
