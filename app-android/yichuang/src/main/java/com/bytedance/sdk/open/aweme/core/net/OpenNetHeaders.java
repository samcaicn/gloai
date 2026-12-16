package com.bytedance.sdk.open.aweme.core.net;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OpenNetHeaders {
    public static final OpenNetHeaders empty = new Builder().build();
    private List<Header> headers;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private List<Header> headers;

        public Builder() {
            this.headers = new ArrayList();
        }

        public Builder(OpenNetHeaders openNetHeaders) {
            this.headers = new ArrayList(openNetHeaders.headers);
        }

        public Builder addHeader(String str, String str2) {
            this.headers.add(new Header(str, str2));
            return this;
        }

        public Builder addHeader(Map<String, String> map) {
            Iterator it = ((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                addHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return this;
        }

        public Builder addHeaderIfNotNull(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.headers.add(new Header(str, str2));
            }
            return this;
        }

        public OpenNetHeaders build() {
            return new OpenNetHeaders(this.headers);
        }

        public List<String> getHeader(String str) {
            ArrayList arrayList = new ArrayList();
            Iterator<Header> it = this.headers.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (TextUtils.equals(header.getName().toLowerCase(), str.toLowerCase())) {
                    arrayList.add(header.value);
                }
            }
            return arrayList;
        }

        public Builder removeHeader(String str) {
            Iterator<Header> it = this.headers.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).name.toLowerCase(), str.toLowerCase())) {
                    it.remove();
                }
            }
            return this;
        }

        public Builder replaceHeader(String str, String str2) {
            removeHeader(str);
            addHeader(str, str2);
            return this;
        }

        public Builder setHeaders(List<Header> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list2 == null) {
                return this;
            }
            this.headers.clear();
            this.headers.addAll(list2);
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                return this;
            }
            this.headers.clear();
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                addHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return this;
        }

        public Builder setHeaders(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.headers.clear();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.headers.add(new Header(str, jSONObject.optString(str)));
            }
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Header {
        private String name;
        private String value;

        public Header(String str, String str2) {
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
            return super.toString() + "{name=" + this.name + ", value=" + this.value + "}";
        }
    }

    public OpenNetHeaders(List<Header> list) {
        this.headers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String firstHeaderString(String str) {
        Iterator<Header> it = this.headers.iterator();
        while (it.hasNext()) {
            Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.equals(header.getName().toLowerCase(), str.toLowerCase())) {
                return header.getValue();
            }
        }
        return null;
    }

    public long getContentLength() {
        try {
            return Long.parseLong(firstHeaderString("Content-Length"));
        } catch (Exception unused) {
            return -1L;
        }
    }

    public List<String> getCookies() {
        ArrayList arrayList = new ArrayList();
        Iterator<Header> it = this.headers.iterator();
        while (it.hasNext()) {
            Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.equals(header.getName().toLowerCase(), "Cookies".toLowerCase())) {
                arrayList.add(header.getValue());
            }
        }
        return arrayList;
    }

    public List<Header> getHeaderList() {
        return this.headers;
    }

    public String getHeaderString(String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<Header> it = this.headers.iterator();
        while (it.hasNext()) {
            Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.equals(header.getName().toLowerCase(), str.toLowerCase())) {
                sb.append(header.getValue());
                sb.append(",");
            }
        }
        if (sb.length() > 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public String getLogId() {
        return firstHeaderString("x-tt-logid");
    }

    public boolean isExist(String str) {
        Iterator<Header> it = this.headers.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName().toLowerCase(), str.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return this.headers.size();
    }

    public JSONObject toJson(boolean z) {
        String str;
        JSONObject jSONObject = new JSONObject();
        Iterator<Header> it = this.headers.iterator();
        while (it.hasNext()) {
            Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                String lowerCase = header.name.toLowerCase(Locale.getDefault());
                String optString = jSONObject.optString(lowerCase);
                if (!z || TextUtils.isEmpty(optString)) {
                    str = header.value;
                } else {
                    str = optString + "," + header.value;
                }
                jSONObject.put(lowerCase, str);
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }

    public String toString() {
        return this.headers.toString();
    }
}
