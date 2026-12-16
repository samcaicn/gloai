package com.bytedance.android.sodecompress.utils;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ApkUtils {
    public static InputStream getInputStreamFromApk(File file, String str) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
        while (entries.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) ZeusTransformUtils.preCheckCast(entries.nextElement(), ZipEntry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str.equals(zipEntry.getName())) {
                return zipFile.getInputStream(zipEntry);
            }
        }
        return null;
    }

    public static InputStream getInputStreamFromApk(Context context, String str) throws IOException {
        String packageResourcePath;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || (packageResourcePath = context2.getPackageResourcePath()) == null) {
            return null;
        }
        return getInputStreamFromApk(new File(packageResourcePath), str);
    }
}
