package com.oplus.favorite;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusFavoriteCallback {
    Handler createWorkHandler(Context context, String str, int i);

    boolean isSettingOn(Context context);

    void onFavoriteFinished(Context context, OplusFavoriteResult oplusFavoriteResult);

    void onFavoriteStart(Context context, OplusFavoriteResult oplusFavoriteResult);

    void onLoadFinished(Context context, boolean z, boolean z2, ArrayList<String> arrayList);
}
