package glide.a0.a.w.a;

import android.text.TextUtils;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import io.netty.buffer.AbstractByteBufAllocator;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c {
    public static glide.a0.a.z.h<Integer, byte[]> b(MappedByteBuffer mappedByteBuffer, int i2, String str) {
        if (mappedByteBuffer.getInt(i2) == 67324752) {
            int i3 = mappedByteBuffer.getInt(i2 + 18);
            int i4 = mappedByteBuffer.getInt(i2 + 22);
            if (i3 == i4) {
                byte[] bArr = new byte[i4];
                int i5 = i2 + 30 + mappedByteBuffer.getShort(i2 + 26) + mappedByteBuffer.getShort(i2 + 28);
                for (int i6 = 0; i6 < i4; i6++) {
                    bArr[i6] = mappedByteBuffer.get(i5 + i6);
                }
                return new glide.a0.a.z.h<>(Integer.valueOf(i5), bArr);
            }
            throw new RuntimeException(str + " is compressed. compressSize:" + i3 + " size:" + i4);
        }
        throw new RuntimeException("Expected: 0x04034b50, got: " + mappedByteBuffer.getInt(i2) + " FileName:" + str);
    }

    public static MappedByteBuffer c(File file) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (FileNotFoundException e) {
                if (file.exists() && !file.canWrite()) {
                    int i2 = 1;
                    try {
                        i2 = file.setWritable(true, true) ? 2 : 3;
                    } catch (Throwable unused) {
                        ZeusLogger.d(ZeusLogger.TAG_INSTALL, "mappedByteBuffer error");
                    }
                    ZeusLogger.d(ZeusLogger.TAG_INSTALL, "mappedByteBuffer permission over, state:".concat(String.valueOf(i2)));
                    randomAccessFile = new RandomAccessFile(file, "rw");
                } else {
                    throw e;
                }
            }
            FileChannel channel = randomAccessFile.getChannel();
            long size = channel.size();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, size);
            byte[] bArr = new byte[AbstractByteBufAllocator.CALCULATE_THRESHOLD];
            long j2 = size / AbstractTrafficShapingHandler.DEFAULT_MAX_SIZE;
            int i3 = (int) (size % AbstractTrafficShapingHandler.DEFAULT_MAX_SIZE);
            for (int i4 = 0; i4 < j2; i4++) {
                map.get(bArr);
            }
            if (i3 > 0) {
                map.get(new byte[i3]);
            }
            map.order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.close();
            return map;
        } catch (Throwable th) {
            if (0 != 0) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    public static void d(File file, HashSet<String> hashSet, h hVar) {
        int i2;
        MappedByteBuffer c = c(file);
        int capacity = c.capacity();
        if (capacity >= 22) {
            int i3 = capacity - 22;
            int min = Math.min(i3, 65535);
            for (int i4 = 0; i4 < min; i4++) {
                i2 = i3 - i4;
                if (c.getInt(i2) == 101010256 && c.getShort(i2 + 20) == i4) {
                    break;
                }
            }
        }
        i2 = -1;
        if (i2 != -1) {
            int i5 = c.getInt(i2 + 12);
            int i6 = c.getInt(i2 + 16);
            int i7 = i5 + i6;
            while (i6 < i7) {
                if (c.getInt(i6) == 33639248) {
                    int i8 = c.getShort(i6 + 28);
                    short s2 = c.getShort(i6 + 30);
                    byte[] bArr = new byte[i8];
                    for (int i9 = 0; i9 < i8; i9++) {
                        bArr[i9] = c.get(i6 + 46 + i9);
                    }
                    String str = new String(bArr);
                    int i10 = c.getInt(i6 + 20);
                    int i11 = c.getInt(i6 + 24);
                    if (hashSet.contains(str)) {
                        if (i10 == i11) {
                            glide.a0.a.z.h<Integer, byte[]> b = b(c, c.getInt(i6 + 42), str);
                            try {
                                byte[] bArr2 = b.b;
                                if (!TextUtils.isEmpty(str) && hVar.a(str)) {
                                    if (str.equals("AndroidManifest.xml")) {
                                        k.d(bArr2, hVar);
                                    } else if ((str.endsWith(".xml") && str.startsWith("res/")) || TextUtils.equals(str, "AndroidManifest.xml")) {
                                        k.d(bArr2, hVar);
                                    } else if (str.equals("resources.arsc")) {
                                        new glide.a0.a.w.a.a(bArr2, hVar).b();
                                    }
                                }
                                for (int i12 = 0; i12 < b.b.length; i12++) {
                                    c.put(b.a.intValue() + i12, b.b[i12]);
                                }
                            } catch (Throwable th) {
                                throw new RuntimeException(th);
                            }
                        } else {
                            throw new Throwable(str + " is compressed.");
                        }
                    }
                    i6 += i8 + 46 + s2;
                } else {
                    throw new RuntimeException("Expected: 0x02014b50, got: " + c.getInt(i6));
                }
            }
            return;
        }
        throw new Throwable("endOfCentralPosition == -1");
    }

    public final int a(File file, boolean z, StringBuilder sb) {
        String byteArrayOutputStream;
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("assets/ZeusResMapping");
                if (entry == null) {
                    glide.a0.a.z.j.h(zipFile2);
                    return 200;
                }
                if (z) {
                    File file2 = new File(file.getParentFile(), "resMappingBak");
                    if (file2.exists()) {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        FileChannel channel = fileInputStream.getChannel();
                        byteArrayOutputStream = Charset.defaultCharset().newDecoder().decode(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()).asReadOnlyBuffer()).toString();
                        channel.close();
                        fileInputStream.close();
                    } else {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "resMappingBakFile is not exists. " + file2.getAbsolutePath());
                        sb.append("resMappingBakFile is not exists. ");
                        sb.append(file2.getAbsolutePath());
                        glide.a0.a.z.j.h(zipFile2);
                        return 300;
                    }
                } else {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    InputStream inputStream = zipFile2.getInputStream(entry);
                    if (inputStream != null) {
                        ReadableByteChannel newChannel = Channels.newChannel(inputStream);
                        WritableByteChannel newChannel2 = Channels.newChannel(byteArrayOutputStream2);
                        glide.a0.a.z.k.b(newChannel, newChannel2);
                        newChannel.close();
                        newChannel2.close();
                    }
                    byteArrayOutputStream = byteArrayOutputStream2.toString();
                }
                if (TextUtils.isEmpty(byteArrayOutputStream)) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "zeusResMappingContent empty, useBakFile:".concat(String.valueOf(z)));
                    sb.append("zeusResMappingContent isEmpty. useBakFile:");
                    sb.append(z);
                    glide.a0.a.z.j.h(zipFile2);
                    return 300;
                }
                JSONObject jSONObject = new JSONObject(byteArrayOutputStream);
                JSONObject jSONObject2 = new JSONObject(byteArrayOutputStream);
                JSONArray jSONArray = (JSONArray) jSONObject.get("fileNames");
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    hashSet.add((String) jSONArray.get(i2));
                }
                int[] iArr = {0};
                d(file, hashSet, new a(this, (JSONObject) jSONObject.get("resMapping"), (JSONObject) jSONObject2.get("resMapping"), iArr, hashSet));
                ZeusLogger.d(ZeusLogger.TAG_INSTALL, "modifyRes count = " + iArr[0]);
                if (glide.a0.a.z.k.c(jSONObject2.toString(), new File(file.getParentFile(), "resMappingBak"), sb)) {
                    glide.a0.a.z.j.h(zipFile2);
                    return 100;
                }
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "writeText failed." + sb.toString());
                sb.append("writeText failed.");
                glide.a0.a.z.j.h(zipFile2);
                return 300;
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                try {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "modifyRes failed. catch: " + th.getMessage(), th);
                    sb.append("modifyRes failed. catch: ");
                    sb.append(th.getMessage());
                    return 300;
                } finally {
                    if (zipFile != null) {
                        glide.a0.a.z.j.h(zipFile);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements h {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ int[] c;
        public final /* synthetic */ HashSet d;

        public a(c cVar, JSONObject jSONObject, JSONObject jSONObject2, int[] iArr, HashSet hashSet) {
            this.a = jSONObject;
            this.b = jSONObject2;
            this.c = iArr;
            this.d = hashSet;
        }

        @Override // glide.a0.a.w.a.h
        public final int a(int i2) {
            String str = "0x" + Integer.toHexString(i2);
            String str2 = (String) this.a.opt(str);
            if (str2 == null) {
                return i2;
            }
            int identifier = Zeus.getAppApplication().getResources().getIdentifier(str2.split(" ")[1], str2.split(" ")[0], Zeus.getAppApplication().getPackageName());
            if (identifier == 0) {
                identifier = Zeus.getAppApplication().getResources().getIdentifier(str2.split(" ")[1].replaceAll("_", DefaultDnsRecordDecoder.ROOT), str2.split(" ")[0], Zeus.getAppApplication().getPackageName());
            }
            if (identifier == 0) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "getIdentifier failed. resName is ".concat(String.valueOf(str2)));
                return i2;
            }
            String str3 = "0x" + Integer.toHexString(identifier);
            this.b.remove(str);
            try {
                this.b.put(str3, str2);
            } catch (Throwable th) {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "update resMappingBak failed.", th);
            }
            if (identifier != i2) {
                int[] iArr = this.c;
                iArr[0] = iArr[0] + 1;
            }
            return identifier;
        }

        @Override // glide.a0.a.w.a.h
        public final boolean a(String str) {
            return this.d.contains(str);
        }
    }
}
