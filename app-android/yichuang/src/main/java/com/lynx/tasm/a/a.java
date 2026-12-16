package com.lynx.tasm.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LepusBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static final a a = new a();
    private static final boolean b;
    private static final Charset c;

    static {
        b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        c = Charset.forName("UTF8");
    }

    public ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        C0147a c0147a = new C0147a();
        try {
            a(c0147a, obj);
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(c0147a.size());
            allocateDirect.put(c0147a.a(), 0, c0147a.size());
            return allocateDirect;
        } catch (IllegalArgumentException e) {
            LynxEnv.e().A().a(new j(e.toString(), -3));
            return null;
        }
    }

    public Object a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            byteBuffer.order(ByteOrder.nativeOrder());
            Object d = d(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                throw new IllegalArgumentException("Message corrupted");
            }
            return d;
        } catch (IllegalArgumentException e) {
            LynxEnv.e().A().a(new j(e.toString(), -3));
            return null;
        }
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (i < 254) {
            byteArrayOutputStream.write(i);
        } else if (i <= 65535) {
            byteArrayOutputStream.write(254);
            b(byteArrayOutputStream, i);
        } else {
            byteArrayOutputStream.write(255);
            c(byteArrayOutputStream, i);
        }
    }

    public static void b(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (b) {
            byteArrayOutputStream.write(i);
            byteArrayOutputStream.write(i >>> 8);
        } else {
            byteArrayOutputStream.write(i >>> 8);
            byteArrayOutputStream.write(i);
        }
    }

    public static void c(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (b) {
            byteArrayOutputStream.write(i);
            byteArrayOutputStream.write(i >>> 8);
            byteArrayOutputStream.write(i >>> 16);
            byteArrayOutputStream.write(i >>> 24);
            return;
        }
        byteArrayOutputStream.write(i >>> 24);
        byteArrayOutputStream.write(i >>> 16);
        byteArrayOutputStream.write(i >>> 8);
        byteArrayOutputStream.write(i);
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, long j) {
        if (b) {
            byteArrayOutputStream.write((byte) j);
            byteArrayOutputStream.write((byte) (j >>> 8));
            byteArrayOutputStream.write((byte) (j >>> 16));
            byteArrayOutputStream.write((byte) (j >>> 24));
            byteArrayOutputStream.write((byte) (j >>> 32));
            byteArrayOutputStream.write((byte) (j >>> 40));
            byteArrayOutputStream.write((byte) (j >>> 48));
            byteArrayOutputStream.write((byte) (j >>> 56));
            return;
        }
        byteArrayOutputStream.write((byte) (j >>> 56));
        byteArrayOutputStream.write((byte) (j >>> 48));
        byteArrayOutputStream.write((byte) (j >>> 40));
        byteArrayOutputStream.write((byte) (j >>> 32));
        byteArrayOutputStream.write((byte) (j >>> 24));
        byteArrayOutputStream.write((byte) (j >>> 16));
        byteArrayOutputStream.write((byte) (j >>> 8));
        byteArrayOutputStream.write((byte) j);
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, double d) {
        a(byteArrayOutputStream, Double.doubleToLongBits(d));
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) {
        a(byteArrayOutputStream, bArr.length);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
    }

    public static void d(ByteArrayOutputStream byteArrayOutputStream, int i) {
        int size = byteArrayOutputStream.size() % i;
        if (size != 0) {
            for (int i2 = 0; i2 < i - size; i2++) {
                byteArrayOutputStream.write(0);
            }
        }
    }

    public void a(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        a(byteArrayOutputStream, obj, new LinkedList<>());
    }

    private void a(ByteArrayOutputStream byteArrayOutputStream, Object obj, LinkedList<Object> linkedList) {
        if (obj == null || obj.equals(null)) {
            byteArrayOutputStream.write(0);
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            byteArrayOutputStream.write(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1 : 2);
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            if (ZeusTransformUtils.instanceOf(obj, Integer.class) || ZeusTransformUtils.instanceOf(obj, Short.class) || ZeusTransformUtils.instanceOf(obj, Byte.class)) {
                byteArrayOutputStream.write(3);
                c(byteArrayOutputStream, ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                return;
            }
            if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                byteArrayOutputStream.write(4);
                a(byteArrayOutputStream, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                return;
            } else {
                if (ZeusTransformUtils.instanceOf(obj, Float.class) || ZeusTransformUtils.instanceOf(obj, Double.class)) {
                    byteArrayOutputStream.write(5);
                    d(byteArrayOutputStream, 8);
                    a(byteArrayOutputStream, ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue());
                    return;
                }
                throw new IllegalArgumentException("Unsupported Number type: " + obj.getClass());
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            byteArrayOutputStream.write(6);
            a(byteArrayOutputStream, ((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBytes(c));
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, List.class)) {
            if (!((List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty() && a(linkedList, obj)) {
                byteArrayOutputStream.write(0);
                LLog.a(new IllegalArgumentException("writeValue has cycle array!"));
                return;
            }
            linkedList.addLast(obj);
            byteArrayOutputStream.write(7);
            List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(byteArrayOutputStream, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a(byteArrayOutputStream, it.next(), linkedList);
            }
            linkedList.removeLast();
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
            if (!((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty() && a(linkedList, obj)) {
                byteArrayOutputStream.write(0);
                LLog.a(new IllegalArgumentException("writeValue has cycle dict!"));
                return;
            }
            linkedList.addLast(obj);
            byteArrayOutputStream.write(8);
            Map map = (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(byteArrayOutputStream, map.size());
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a(byteArrayOutputStream, entry.getKey(), linkedList);
                a(byteArrayOutputStream, entry.getValue(), linkedList);
            }
            linkedList.removeLast();
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jSONObject.length() > 0 && a(linkedList, obj)) {
                byteArrayOutputStream.write(0);
                LLog.a(new IllegalArgumentException("writeValue has cycle JSONObject!"));
                return;
            }
            linkedList.addLast(obj);
            byteArrayOutputStream.write(8);
            a(byteArrayOutputStream, jSONObject.length());
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a(byteArrayOutputStream, str, linkedList);
                a(byteArrayOutputStream, jSONObject.opt(str), linkedList);
            }
            linkedList.removeLast();
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
            JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (jSONArray.length() > 0 && a(linkedList, obj)) {
                byteArrayOutputStream.write(0);
                LLog.a(new IllegalArgumentException("writeValue has cycle JSONArray!"));
                return;
            }
            linkedList.addLast(obj);
            byteArrayOutputStream.write(7);
            a(byteArrayOutputStream, jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                a(byteArrayOutputStream, jSONArray.opt(i), linkedList);
            }
            linkedList.removeLast();
            return;
        }
        if (obj instanceof byte[]) {
            byteArrayOutputStream.write(9);
            a(byteArrayOutputStream, (byte[]) obj);
        } else if (ZeusTransformUtils.instanceOf(obj, TemplateData.class)) {
            ((TemplateData) ZeusTransformUtils.preCheckCast(obj, TemplateData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            byteArrayOutputStream.write(10);
            a(byteArrayOutputStream, ((TemplateData) ZeusTransformUtils.preCheckCast(obj, TemplateData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
        } else {
            throw new IllegalArgumentException("Unsupported type: " + obj.getClass() + " value: " + obj);
        }
    }

    private static boolean a(Collection<Object> collection, Object obj) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obj == null) {
            return false;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (obj == it.next()) {
                return true;
            }
        }
        return false;
    }

    public static int b(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        int i = byteBuffer.get() & 255;
        if (i < 254) {
            return i;
        }
        if (i == 254) {
            return byteBuffer.getChar();
        }
        return byteBuffer.getInt();
    }

    public static byte[] c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[b(byteBuffer)];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static void a(ByteBuffer byteBuffer, int i) {
        int position = byteBuffer.position() % i;
        if (position != 0) {
            byteBuffer.position((byteBuffer.position() + i) - position);
        }
    }

    public final Object d(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return a(byteBuffer.get(), byteBuffer);
    }

    public Object a(byte b2, ByteBuffer byteBuffer) {
        int i = 0;
        switch (b2) {
            case 0:
                return null;
            case 1:
                return true;
            case 2:
                return false;
            case 3:
                return Integer.valueOf(byteBuffer.getInt());
            case 4:
                a(byteBuffer, 8);
                return Long.valueOf(byteBuffer.getLong());
            case 5:
                a(byteBuffer, 8);
                return Double.valueOf(byteBuffer.getDouble());
            case 6:
                return new String(c(byteBuffer), c);
            case 7:
                int b3 = b(byteBuffer);
                ArrayList arrayList = new ArrayList(b3);
                while (i < b3) {
                    arrayList.add(d(byteBuffer));
                    i++;
                }
                return arrayList;
            case 8:
                int b4 = b(byteBuffer);
                HashMap hashMap = new HashMap();
                while (i < b4) {
                    hashMap.put(d(byteBuffer), d(byteBuffer));
                    i++;
                }
                return hashMap;
            default:
                throw new IllegalArgumentException("Message corrupted");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LepusBuffer.java */
    /* renamed from: com.lynx.tasm.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0147a extends ByteArrayOutputStream {
        C0147a() {
        }

        byte[] a() {
            return this.buf;
        }
    }
}
