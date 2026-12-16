package com.ss.android.videoshop.a;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.ss.ttm.player.MediaFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: VideoUrlDepend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static final String a = a("/video/play/");
    private static final String b = a("/video/openapi/v1/");

    private static String a(String str) {
        return "http://ib.snssdk.com" + str;
    }

    public static String a(int i, String str, long j, String str2, long j2, String str3, Map<String, String> map) {
        String b2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (i == 0) {
            b2 = b(str);
            if (!StringUtils.isEmpty(b2)) {
                StringBuilder sb = new StringBuilder();
                sb.append(b2);
                sb.append("?");
                sb.append("play_type");
                sb.append("=1");
                if (j > 0) {
                    sb.append("&");
                    sb.append("item_id");
                    sb.append("=");
                    sb.append(String.valueOf(j));
                }
                if (!StringUtils.isEmpty(str2)) {
                    sb.append("&");
                    sb.append("category");
                    sb.append("=");
                    sb.append(str2);
                }
                if (j2 > 0) {
                    sb.append("&");
                    sb.append("ad_id");
                    sb.append("=");
                    sb.append(String.valueOf(j2));
                }
                b2 = sb.toString();
            }
        } else {
            b2 = i != 1 ? "" : a(str, str3);
        }
        if (TextUtils.isEmpty(b2)) {
            return b2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b2);
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                try {
                    sb2.append(String.format("&%s=%s", entry.getKey(), URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"), "UTF-8")));
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
            }
        }
        try {
            sb2.append(String.format("&device_type=%s", URLEncoder.encode(Build.MODEL, "UTF-8")));
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
        }
        return sb2.toString();
    }

    private static String b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("version", "1");
        hashMap.put("user", "toutiao");
        hashMap.put(MediaFormat.KEY_VIDEO, str);
        hashMap.put("vtype", "mp4");
        String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
        hashMap.put("ts", valueOf);
        TreeSet treeSet = new TreeSet(hashMap.keySet());
        StringBuilder sb = new StringBuilder();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            String str3 = (String) ZeusTransformUtils.preCheckCast(hashMap.get(str2), String.class, "com.byted.broadcast.lite");
            sb.append(str2);
            sb.append(str3);
        }
        sb.append("17601e2231500d8c3389dd5d6afd08de");
        String md5Hex = DigestUtils.md5Hex(sb.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add("1");
        arrayList.add("toutiao");
        arrayList.add(valueOf);
        arrayList.add(md5Hex);
        arrayList.add("mp4");
        arrayList.add(str);
        sb.delete(0, sb.length());
        sb.append(a);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            sb.append((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"));
            sb.append("/");
        }
        return sb.substring(0, sb.length() - 1);
    }

    private static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(b);
        sb.append("?action=GetPlayInfo&video_id=");
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append("&ptoken=");
            sb.append(str2);
        }
        return sb.toString();
    }
}
