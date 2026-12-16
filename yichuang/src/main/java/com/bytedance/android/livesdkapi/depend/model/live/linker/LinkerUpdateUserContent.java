package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.e;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkerUpdateUserContent {
    static String KEY_IS_BACKGROUND = "IsBackground";
    static String KEY_MC_STATUS_CHANGED = "McStatus";
    static String KEY_SILENCE_STATUS = "SilenceStatus";
    static String KEY_SONG_LIST_CHANGED = "SongListChanged";

    @SerializedName("from_open_id")
    public String fromUserId;

    @SerializedName("linked_users")
    public List<e> mLinkUsers;

    @SerializedName("to_open_id")
    public String toUserId;

    @SerializedName("update_info")
    public Map<String, String> updateInfo;

    public boolean isBackgroundStatusUpdate() {
        Map<String, String> map = this.updateInfo;
        return map != null && map.containsKey(KEY_IS_BACKGROUND);
    }

    public boolean isSilenceStatusUpdate() {
        Map<String, String> map = this.updateInfo;
        return map != null && map.containsKey(KEY_SILENCE_STATUS);
    }

    public boolean isMcStatusUpdate() {
        Map<String, String> map = this.updateInfo;
        return map != null && map.containsKey(KEY_MC_STATUS_CHANGED);
    }

    public int getMcStatus() {
        if (!this.updateInfo.containsKey(KEY_MC_STATUS_CHANGED)) {
            return -1;
        }
        String str = this.updateInfo.get(KEY_MC_STATUS_CHANGED);
        Objects.requireNonNull(str);
        return Integer.parseInt((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public boolean isSongListChanged() {
        Map<String, String> map = this.updateInfo;
        return map != null && map.containsKey(KEY_SONG_LIST_CHANGED);
    }

    public int getSilenceStatus() {
        String str;
        Map<String, String> map = this.updateInfo;
        if (map != null && (str = (String) ZeusTransformUtils.preCheckCast(map.get(KEY_SILENCE_STATUS), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && str.length() != 0) {
            if (str.equals(String.valueOf(0))) {
                return 0;
            }
            if (str.equals(String.valueOf(1))) {
                return 1;
            }
            if (str.equals(String.valueOf(2))) {
                return 2;
            }
            if (str.equals(String.valueOf(3))) {
                return 3;
            }
        }
        return -1;
    }
}
