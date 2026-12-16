package android.app.search;

import android.annotation.SystemApi;
import android.content.Context;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class SearchUiManager {
    private final Context mContext;

    public SearchUiManager(Context context) {
        this.mContext = (Context) Objects.requireNonNull(context);
    }

    public SearchSession createSearchSession(SearchContext searchContext) {
        return new SearchSession(this.mContext, searchContext);
    }
}
