package com.bytedance.android.livehostapi.foundation.flavor.douyin;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.IExoPlayer;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostPluginForDouyin extends IService, IBaseHostPlugin {
    public static final int LOAD_TYPE_HOST = 1;
    public static final int LOAD_TYPE_OTHER = 2;
    public static final int LOAD_TYPE_PLUGIN = 0;

    void check(Context context, PluginType pluginType, String str, IHostPlugin.Callback callback);

    void check(Context context, PluginType pluginType, String str, IHostPlugin.Callback callback, boolean z);

    boolean checkPluginInstalled(String str);

    IExoPlayer createExoPlayerWrapper(Context context, IExoPlayer.PlayerListener playerListener);

    boolean exoPlayerPluginReady();

    String getHostPackageName();

    int getPluginAttributeMinVersion(String str);

    boolean isFull();

    boolean loadLibrary(int i, Context context, String str, String str2, ClassLoader classLoader);

    void preload(String str);
}
