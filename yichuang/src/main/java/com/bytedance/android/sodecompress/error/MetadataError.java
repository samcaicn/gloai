package com.bytedance.android.sodecompress.error;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.utils.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MetadataError {
    private static List<Throwable> sInitError = new ArrayList();
    public int code;
    public String msg;
    public Throwable t;

    public MetadataError() {
    }

    public MetadataError(int i, String str) {
        this.code = i;
        this.msg = str;
    }

    public MetadataError(int i, String str, Throwable th) {
        this.code = i;
        this.msg = str;
        this.t = th;
    }

    public static void addInitError(Throwable th) {
        sInitError.add(th);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("code=");
        sb.append(this.code);
        sb.append(",msg=");
        sb.append(this.msg);
        sb.append(",stacktrace=[");
        Throwable th = this.t;
        sb.append(th == null ? "null" : StringUtils.stacktrace2string(th));
        sb.append("],initError=[");
        sb.append(initErrorToString());
        sb.append("]");
        return sb.toString();
    }

    private String initErrorToString() {
        Iterator<Throwable> it = sInitError.iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = str + "\"";
            str = (str2 + StringUtils.stacktrace2string((Throwable) ZeusTransformUtils.preCheckCast(it.next(), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) + "\",";
        }
        return str;
    }
}
