package com.bytedance.android.live.emoji.utils;

import com.bytedance.android.live.core.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: FileRWerHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J.\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\rH\u0007J.\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\rH\u0007J*\u0010\u000f\u001a\u00020\u0010\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\tH\u0007J*\u0010\u000f\u001a\u00020\u0010\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/emoji/utils/FileRWerHelper;", "", "()V", "TAG", "", "readFileToString", "file", "Ljava/io/File;", "readSerializableList", "", "T", "Ljava/io/Serializable;", "clazz", "Ljava/lang/Class;", "fileName", "writeSerializableList", "", "data", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.f.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FileRWerHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final FileRWerHelper f4198a = new FileRWerHelper();

    private FileRWerHelper() {
    }

    @JvmStatic
    public static final String a(File file) {
        BufferedReader bufferedReader;
        l.d(file, "file");
        BufferedReader bufferedReader2 = (BufferedReader) ZeusTransformUtils.preCheckCast((Object) null, BufferedReader.class, "com.byted.broadcast.lite");
        try {
            try {
                bufferedReader = new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(new FileReader(file), Reader.class, "com.byted.broadcast.lite"));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                sb.append(readLine);
            }
            String sb2 = sb.toString();
            l.b(sb2, "sb.toString()");
            try {
                bufferedReader.close();
                return sb2;
            } catch (Exception e2) {
                a.b("FileRWerHelper", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                return sb2;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            a.b("FileRWerHelper", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception e4) {
                    a.b("FileRWerHelper", (Throwable) ZeusTransformUtils.preCheckCast(e4, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception e5) {
                    a.b("FileRWerHelper", (Throwable) ZeusTransformUtils.preCheckCast(e5, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            throw th;
        }
    }
}
