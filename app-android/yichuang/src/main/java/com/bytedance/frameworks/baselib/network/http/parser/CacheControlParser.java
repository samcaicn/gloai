package com.bytedance.frameworks.baselib.network.http.parser;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CacheControlParser {
    private static final String REGEX = "\\s*([\\w\\-]+)\\s*(=)?\\s*(\\d+|\\\\\"([^\"\\\\]*(\\\\.[^\"\\\\]*)*)+\\\\\")?\\s*";
    private static final Pattern pattern = Pattern.compile(REGEX);
    private HashMap<Directive, String> values = new HashMap<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Directive {
        MAXAGE,
        MAXSTALE,
        MINFRESH,
        NOCACHE,
        NOSTORE,
        NOTRANSFORM,
        ONLYIFCACHED,
        MUSTREVALIDATE,
        PRIVATE,
        PROXYREVALIDATE,
        PUBLIC,
        SMAXAGE,
        UNKNOWN;

        public static Directive select(String str) {
            try {
                return valueOf(str.toUpperCase().replaceAll(Constants.KEY_SEPARATOR, ""));
            } catch (Exception unused) {
                return UNKNOWN;
            }
        }

        public static Directive valueOf(String str) {
            return (Directive) ZeusTransformUtils.preCheckCast(Enum.valueOf(Directive.class, str), Directive.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public CacheControlParser(String str) {
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            Directive select = Directive.select(matcher.group(1));
            if (select != Directive.UNKNOWN) {
                this.values.put(select, matcher.group(3));
            }
        }
    }

    public String getValue(Directive directive) {
        return (String) ZeusTransformUtils.preCheckCast(this.values.get(directive), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Map<Directive, String> getValues() {
        return this.values;
    }

    public Iterator<Directive> iterator() {
        return this.values.keySet().iterator();
    }
}
