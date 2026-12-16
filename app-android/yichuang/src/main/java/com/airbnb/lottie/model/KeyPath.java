package com.airbnb.lottie.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class KeyPath {
    private final List<String> keys;
    private KeyPathElement resolvedElement;

    public KeyPath(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    private KeyPath(KeyPath keyPath) {
        this.keys = new ArrayList(keyPath.keys);
        this.resolvedElement = keyPath.resolvedElement;
    }

    public KeyPath addKey(String str) {
        KeyPath keyPath = new KeyPath(this);
        keyPath.keys.add(str);
        return keyPath;
    }

    public KeyPath resolve(KeyPathElement keyPathElement) {
        KeyPathElement keyPathElement2 = (KeyPathElement) ZeusTransformUtils.wrapperContextForParams(keyPathElement, KeyPathElement.class, "com.byted.broadcast.lite");
        KeyPath keyPath = new KeyPath(this);
        keyPath.resolvedElement = keyPathElement2;
        return keyPath;
    }

    public KeyPathElement getResolvedElement() {
        return this.resolvedElement;
    }

    public boolean matches(String str, int i) {
        if (isContainer(str)) {
            return true;
        }
        if (i >= this.keys.size()) {
            return false;
        }
        return ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i), String.class, "com.byted.broadcast.lite")).equals(str) || ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i), String.class, "com.byted.broadcast.lite")).equals("**") || ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i), String.class, "com.byted.broadcast.lite")).equals("*");
    }

    public int incrementDepthBy(String str, int i) {
        if (isContainer(str)) {
            return 0;
        }
        if (((String) ZeusTransformUtils.preCheckCast(this.keys.get(i), String.class, "com.byted.broadcast.lite")).equals("**")) {
            return (i != this.keys.size() - 1 && ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i + 1), String.class, "com.byted.broadcast.lite")).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean fullyResolvesTo(String str, int i) {
        if (i >= this.keys.size()) {
            return false;
        }
        boolean z = i == this.keys.size() - 1;
        String str2 = (String) ZeusTransformUtils.preCheckCast(this.keys.get(i), String.class, "com.byted.broadcast.lite");
        if (!str2.equals("**")) {
            return (z || (i == this.keys.size() + (-2) && endsWithGlobstar())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i + 1), String.class, "com.byted.broadcast.lite")).equals(str)) {
            return i == this.keys.size() + (-2) || (i == this.keys.size() + (-3) && endsWithGlobstar());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.keys.size() - 1) {
            return false;
        }
        return ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i2), String.class, "com.byted.broadcast.lite")).equals(str);
    }

    public boolean propagateToChildren(String str, int i) {
        return "__container".equals(str) || i < this.keys.size() - 1 || ((String) ZeusTransformUtils.preCheckCast(this.keys.get(i), String.class, "com.byted.broadcast.lite")).equals("**");
    }

    private boolean isContainer(String str) {
        return "__container".equals(str);
    }

    private boolean endsWithGlobstar() {
        return ((String) ZeusTransformUtils.preCheckCast(this.keys.get(r0.size() - 1), String.class, "com.byted.broadcast.lite")).equals("**");
    }

    public String keysToString() {
        return this.keys.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.keys);
        sb.append(",resolved=");
        sb.append(this.resolvedElement != null);
        sb.append('}');
        return sb.toString();
    }
}
