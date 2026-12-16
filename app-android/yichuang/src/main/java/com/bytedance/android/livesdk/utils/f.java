package com.bytedance.android.livesdk.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: AudioFocusUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private static ComponentName a = new ComponentName(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName(), a.class.getName());
    private static AudioManager b = (AudioManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService(LiveMode.SCENE_AUDIO), AudioManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static AudioManager.OnAudioFocusChangeListener c = new AudioManager.OnAudioFocusChangeListener() { // from class: com.bytedance.android.livesdk.utils.f.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            Iterator it = new HashSet(f.d).iterator();
            while (it.hasNext()) {
                ((AudioManager.OnAudioFocusChangeListener) ZeusTransformUtils.preCheckCast(it.next(), AudioManager.OnAudioFocusChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onAudioFocusChange(i);
            }
        }
    };
    private static final Set<AudioManager.OnAudioFocusChangeListener> d = new HashSet();

    public static int a() {
        int i = 0;
        try {
            i = b.requestAudioFocus(c, 3, 2);
            if (i == 1) {
                b.registerMediaButtonEventReceiver(a);
            }
        } catch (Exception unused) {
            Logger.w("AudioFocusUtil", "gainFocus error");
        }
        return i;
    }

    /* compiled from: AudioFocusUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a extends PluginBroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
        }

        private a() {
        }
    }

    private static Context c() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
