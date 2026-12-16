package com.bytedance.frameworks.baselib.network.http.impl;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SerializableHttpCookie implements Serializable {
    private static final String TAG = "SerializableHttpCookie";
    private static final long serialVersionUID = 6374381323722046732L;
    private transient HttpCookie cookie;
    private long whenCreated = System.currentTimeMillis();

    public SerializableHttpCookie(HttpCookie httpCookie) {
        this.cookie = httpCookie;
    }

    private String byteArrayToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    public static SerializableHttpCookie decode(String str) {
        String str2;
        String str3;
        try {
            return (SerializableHttpCookie) ZeusTransformUtils.preCheckCast(new ObjectInputStream(new ByteArrayInputStream(hexStringToByteArray(str))).readObject(), SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (IOException e) {
            e = e;
            str2 = TAG;
            str3 = "IOException in decodeCookie";
            Log.d(str2, str3, e);
            return null;
        } catch (ClassNotFoundException e2) {
            e = e2;
            str2 = TAG;
            str3 = "ClassNotFoundException in decodeCookie";
            Log.d(str2, str3, e);
            return null;
        }
    }

    public static int getEffectivePort(String str, int i) {
        if (i != -1) {
            return i;
        }
        if (HttpHost.DEFAULT_SCHEME_NAME.equalsIgnoreCase(str)) {
            return 80;
        }
        return "https".equalsIgnoreCase(str) ? 443 : -1;
    }

    private boolean getHttpOnly() {
        return this.cookie.getHttpOnly();
    }

    private static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        HttpCookie httpCookie = new HttpCookie((String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cookie = httpCookie;
        httpCookie.setComment((String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cookie.setCommentURL((String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cookie.setDomain((String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cookie.setMaxAge(objectInputStream.readLong());
        this.cookie.setPath((String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cookie.setPortlist((String) ZeusTransformUtils.preCheckCast(objectInputStream.readObject(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.cookie.setVersion(objectInputStream.readInt());
        this.cookie.setSecure(objectInputStream.readBoolean());
        this.cookie.setDiscard(objectInputStream.readBoolean());
        setHttpOnly(objectInputStream.readBoolean());
        this.whenCreated = objectInputStream.readLong();
    }

    private void setHttpOnly(boolean z) {
        this.cookie.setHttpOnly(z);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookie.getName());
        objectOutputStream.writeObject(this.cookie.getValue());
        objectOutputStream.writeObject(this.cookie.getComment());
        objectOutputStream.writeObject(this.cookie.getCommentURL());
        objectOutputStream.writeObject(this.cookie.getDomain());
        objectOutputStream.writeLong(this.cookie.getMaxAge());
        objectOutputStream.writeObject(this.cookie.getPath());
        objectOutputStream.writeObject(this.cookie.getPortlist());
        objectOutputStream.writeInt(this.cookie.getVersion());
        objectOutputStream.writeBoolean(this.cookie.getSecure());
        objectOutputStream.writeBoolean(this.cookie.getDiscard());
        objectOutputStream.writeBoolean(getHttpOnly());
        objectOutputStream.writeLong(this.whenCreated);
    }

    public String encode() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(this);
            return byteArrayToHexString(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            Log.d(TAG, "IOException in encodeCookie", e);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, HttpCookie.class)) {
            return this.cookie.equals(obj);
        }
        if (ZeusTransformUtils.instanceOf(obj, SerializableHttpCookie.class)) {
            return this.cookie.equals(((SerializableHttpCookie) ZeusTransformUtils.preCheckCast(obj, SerializableHttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cookie);
        }
        return false;
    }

    public HttpCookie getHttpCookie() {
        return this.cookie;
    }

    public Long getWhenCreated() {
        return Long.valueOf(this.whenCreated);
    }

    public boolean hasExpired() {
        long maxAge = this.cookie.getMaxAge();
        return maxAge != -1 && (System.currentTimeMillis() - this.whenCreated) / 1000 > maxAge;
    }

    public int hashCode() {
        return this.cookie.hashCode();
    }
}
