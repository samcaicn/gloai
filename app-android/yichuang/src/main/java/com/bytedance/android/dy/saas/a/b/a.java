package com.bytedance.android.dy.saas.a.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: DefaultHostnameVerifier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1955a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f1956b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private a() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return a(str, (X509Certificate) ZeusTransformUtils.preCheckCast(((SSLSession) ZeusTransformUtils.wrapperContextForParams(sSLSession, SSLSession.class, "com.byted.broadcast.lite")).getPeerCertificates()[0], X509Certificate.class, "com.byted.broadcast.lite"));
        } catch (SSLException unused) {
            return false;
        }
    }

    private boolean a(String str, X509Certificate x509Certificate) {
        if (a(str)) {
            return b(str, x509Certificate);
        }
        return c(str, x509Certificate);
    }

    private boolean b(String str, X509Certificate x509Certificate) {
        List<String> a2 = a(x509Certificate, 7);
        int size = a2.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(a2.get(i), String.class, "com.byted.broadcast.lite"))) {
                return true;
            }
        }
        return false;
    }

    private boolean c(String str, X509Certificate x509Certificate) {
        String a2;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> a3 = a(x509Certificate, 2);
        int size = a3.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (a(lowerCase, (String) ZeusTransformUtils.preCheckCast(a3.get(i), String.class, "com.byted.broadcast.lite"))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (a2 = new b(x509Certificate.getSubjectX500Principal()).a("cn")) == null) {
            return false;
        }
        return a(lowerCase, a2);
    }

    private static boolean a(String str) {
        return f1956b.matcher(str).matches();
    }

    private static List<String> a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            Iterator<List<?>> it = subjectAlternativeNames.iterator();
            while (it.hasNext()) {
                List list = (List) ZeusTransformUtils.preCheckCast(it.next(), List.class, "com.byted.broadcast.lite");
                if (list != null && list.size() >= 2 && (num = (Integer) ZeusTransformUtils.preCheckCast(list.get(0), Integer.class, "com.byted.broadcast.lite")) != null && num.intValue() == i && (str = (String) ZeusTransformUtils.preCheckCast(list.get(1), String.class, "com.byted.broadcast.lite")) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    private boolean a(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str + '.';
            }
            if (!str2.endsWith(".")) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }
}
