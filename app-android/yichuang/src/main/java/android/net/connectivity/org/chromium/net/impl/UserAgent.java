package android.net.connectivity.org.chromium.net.impl;

import android.os.Build;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class UserAgent {
    private UserAgent() {
    }

    public static String getDefault() {
        return UserAgentsHolder.DEFAULT_USER_AGENT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getDefaultQuicUserAgentId() {
        return UserAgentsHolder.DEFAULT_QUIC_USER_AGENT;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private static class UserAgentsHolder {
        static final String DEFAULT_USER_AGENT = createDefaultUserAgent();
        static final String DEFAULT_QUIC_USER_AGENT = createDefaultQuicUserAgent();

        private UserAgentsHolder() {
        }

        private static String createDefaultQuicUserAgent() {
            StringBuilder builder = new StringBuilder();
            builder.append("AndroidHttpClient");
            appendCronetVersion(builder);
            return builder.toString();
        }

        private static String createDefaultUserAgent() {
            StringBuilder builder = new StringBuilder();
            builder.append("AndroidHttpClient");
            builder.append(" (Linux; U; Android ");
            builder.append(Build.VERSION.RELEASE);
            builder.append("; ");
            builder.append(Locale.getDefault().toString());
            String model = Build.MODEL;
            if (model.length() > 0) {
                builder.append("; ");
                builder.append(model);
            }
            String id = Build.ID;
            if (id.length() > 0) {
                builder.append("; Build/");
                builder.append(id);
            }
            builder.append(";");
            appendCronetVersion(builder);
            builder.append(')');
            return builder.toString();
        }

        private static void appendCronetVersion(StringBuilder builder) {
            builder.append(" Cronet/");
            builder.append(ImplVersion.getCronetVersion());
        }
    }
}
