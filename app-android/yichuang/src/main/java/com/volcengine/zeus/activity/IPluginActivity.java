package com.volcengine.zeus.activity;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.volcengine.zeus.plugin.Plugin;
import glide.a0.a.c.b;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface IPluginActivity {
    void _requestPermissions(String[] strArr, int i2);

    void attachBaseContext(Context context);

    String getPluginPkgName();

    void onCreate(Bundle bundle);

    void setPluginProxyActivity(b bVar, Plugin plugin);

    void setProxyTheme2Plugin(int i2);
}
