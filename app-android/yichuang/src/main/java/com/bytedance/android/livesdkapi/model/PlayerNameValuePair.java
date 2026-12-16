package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PlayerNameValuePair implements Serializable, Cloneable {
    public static final int HASH_OFFSET = 37;
    public static final int HASH_SEED = 17;
    private static final long serialVersionUID = -6437800749411518984L;
    private final String name;
    private final String value;

    public int hashCode1(int i, int i2) {
        return (i * 37) + i2;
    }

    public PlayerNameValuePair(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.name = str;
        this.value = str2;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        if (this.value == null) {
            return this.name;
        }
        StringBuilder sb = new StringBuilder(this.name.length() + 1 + this.value.length());
        sb.append(this.name);
        sb.append("=");
        sb.append(this.value);
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, PlayerNameValuePair.class)) {
            return false;
        }
        PlayerNameValuePair playerNameValuePair = (PlayerNameValuePair) ZeusTransformUtils.preCheckCast(obj, PlayerNameValuePair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.name.equals(playerNameValuePair.name) && innerEquals(this.value, playerNameValuePair.value);
    }

    public int hashCode() {
        return hashCode2(hashCode2(17, this.name), this.value);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean innerEquals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public int hashCode2(int i, Object obj) {
        return hashCode1(i, obj != null ? obj.hashCode() : 0);
    }
}
