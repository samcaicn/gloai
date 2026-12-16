package com.android.ttcjpaysdk.base;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Stack;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SourceManager {
    private static Stack<String> sources = new Stack<>();

    public static void setSource(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int search = search(str);
        if (search == -1) {
            push(str);
        } else if (search > 1) {
            while (!str.equals(peek()) && !isEmpty()) {
                pop();
            }
        }
    }

    public static String getSource() {
        if (sources.size() <= 1) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(sources.get(r0.size() - 2), String.class, "com.byted.broadcast.lite");
    }

    private static int search(String str) {
        return sources.search(str);
    }

    private static String pop() {
        if (sources.isEmpty()) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(sources.pop(), String.class, "com.byted.broadcast.lite");
    }

    private static String peek() {
        if (sources.isEmpty()) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(sources.peek(), String.class, "com.byted.broadcast.lite");
    }

    private static void push(String str) {
        sources.push(str);
    }

    public static boolean isEmpty() {
        return sources.isEmpty();
    }

    public static void release() {
        sources.clear();
    }
}
