package com.bytedance.framwork.core.e.c;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.e.a.k;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.ss.android.common.util.ToolUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import org.json.JSONObject;

/* compiled from: DebugHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static MappedByteBuffer a;

    public static synchronized void a(JSONObject jSONObject) {
        synchronized (a.class) {
            try {
                synchronized (SDKMonitor.class) {
                    String curProcessName = ToolUtils.getCurProcessName((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    if (a == null) {
                        File file = new File(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFilesDir(), "sdk_" + curProcessName + "_seq_num.txt");
                        boolean exists = file.exists();
                        if (!exists) {
                            file.createNewFile();
                        }
                        MappedByteBuffer map = new RandomAccessFile(file, "rws").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, 8L);
                        a = map;
                        if (!exists) {
                            map.putLong(0, 0L);
                        }
                    }
                    long j = a.getLong(0);
                    jSONObject.put("seq_no", j);
                    jSONObject.put("process_name", curProcessName);
                    a.putLong(0, j + 1);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
