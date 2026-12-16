package android.app.smartspace;

import android.annotation.SystemApi;
import android.content.Context;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class SmartspaceManager {
    private final Context mContext;

    public SmartspaceManager(Context context) {
        this.mContext = (Context) Objects.requireNonNull(context);
    }

    public SmartspaceSession createSmartspaceSession(SmartspaceConfig smartspaceConfig) {
        return new SmartspaceSession(this.mContext, smartspaceConfig);
    }
}
