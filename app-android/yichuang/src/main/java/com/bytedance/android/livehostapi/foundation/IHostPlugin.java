package com.bytedance.android.livehostapi.foundation;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.IExoPlayer;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostPlugin extends IService, IBaseHostPlugin {
    public static final String ENTER_FROM = "enter_from";
    public static final String ENTER_FROM_LINKMIC_TYPE = "interact";
    public static final int LOAD_TYPE_HOST = 1;
    public static final int LOAD_TYPE_OTHER = 2;
    public static final int LOAD_TYPE_PLUGIN = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Callback {
        void onCancel(String str);

        void onSuccess(String str);
    }

    void check(Context context, PluginType pluginType, String str, Callback callback);

    void check(Context context, PluginType pluginType, String str, Callback callback, boolean z);

    boolean checkPluginInstalled(String str);

    IExoPlayer createExoPlayerWrapper(Context context, IExoPlayer.PlayerListener playerListener);

    boolean exoPlayerPluginReady();

    String getHostModeFilePath();

    String getHostPackageName();

    int getPluginAttributeMinVersion(String str);

    boolean isFull();

    boolean loadLibrary(int i, Context context, String str, String str2, ClassLoader classLoader);

    void preload(String str);
}
