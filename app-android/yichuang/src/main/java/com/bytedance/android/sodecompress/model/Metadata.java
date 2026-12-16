package com.bytedance.android.sodecompress.model;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.callback.LibraryDecompressCallback;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.utils.Md5Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Metadata {
    public Map<String, Pair<Long, String>> binaryPoint;
    public int blockNum;
    public List<Long> blockPoint;
    public List<Long> decompressEndPoint;
    public File decompressOutDir;
    public boolean decompressedThisSession;
    public boolean decompressing;
    private String libraryName;
    public String name;
    public long originLength;
    public List<Trouple<Context, String, LibraryDecompressCallback>> pendingLoad = new ArrayList();
    public int soNum;

    public String getLibraryName() {
        String str = this.libraryName;
        if (str != null) {
            return str;
        }
        String str2 = this.name;
        if (str2 != null) {
            String[] split = str2.split("/");
            if (split.length != 3) {
                return this.libraryName;
            }
            this.libraryName = split[2].replace("lib", "").replace(".so", "").replace(".xzs", "");
        }
        return this.libraryName;
    }

    public boolean checkAlreadyDecompressed(Context context, String str) {
        File file = new File(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDir("lib", 0), str);
        Iterator<Map.Entry<String, Pair<Long, String>>> it = this.binaryPoint.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            File file2 = new File(file, getLibWithAbi((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            if (!file2.exists()) {
                Log.w("Metadata", "file " + file2 + " is not exist!");
                return false;
            }
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(entry.getValue(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String md5 = Md5Utils.getMd5(file2);
            if (pair != null && !((String) ZeusTransformUtils.preCheckCast(pair.getSecond(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals(md5)) {
                Log.w("Metadata", "file " + file2 + " is not march md5!original file md5 = " + md5 + ", verify file md5 = " + ((String) ZeusTransformUtils.preCheckCast(pair.getSecond(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                file2.delete();
                return false;
            }
        }
        return true;
    }

    private String getLibWithAbi(String str) {
        String[] split = str.split("/");
        if (split.length != 3) {
            return "";
        }
        return split[1] + "/" + split[2];
    }

    public String getNameWithoutSuffix() {
        int indexOf = this.name.indexOf(".");
        String str = this.name;
        return indexOf != -1 ? str.substring(0, indexOf) : str;
    }
}
