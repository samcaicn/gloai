package com.bytedance.android.openlive.utils;

import android.content.res.AssetManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: FileUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u001a\u0016\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"copyAssetFile", "", "assets", "Landroid/content/res/AssetManager;", "name", "", "targetPath", "copyToFileOrThrow", "inputStream", "Ljava/io/InputStream;", "destFile", "Ljava/io/File;", "live-host-integration-default_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FileUtilsKt {
    public static final void copyAssetFile(AssetManager assetManager, String str, String str2) {
        l.d(assetManager, "assets");
        l.d(str, "name");
        File file = new File(str2);
        if (!(file.exists() || file.mkdirs())) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("mkdir failed: " + str2).toString()), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        InputStream open = assetManager.open(str);
        if (open == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Invalid asset file " + str), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        copyToFileOrThrow(open, new File(str2, str));
    }

    public static final void copyToFileOrThrow(InputStream inputStream, File file) {
        l.d(inputStream, "inputStream");
        l.d(file, "destFile");
        if (file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[4096];
            w.b bVar = new w.b();
            while (true) {
                int read = inputStream.read(bArr);
                bVar.a = read;
                if (read < 0) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, bVar.a);
                }
            }
        } finally {
            fileOutputStream.flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (IOException unused) {
            }
            fileOutputStream.close();
        }
    }
}
