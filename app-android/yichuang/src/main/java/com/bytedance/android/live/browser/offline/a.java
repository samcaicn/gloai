package com.bytedance.android.live.browser.offline;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: FileResourceInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements com.bytedance.android.livesdk.i.b.a {

    /* renamed from: a, reason: collision with root package name */
    private String f2472a = "";

    public WebResourceResponse a(Uri uri, WebView webView) {
        String str;
        if (!TextUtils.equals(uri.getScheme(), "liveresource") || !TextUtils.equals(uri.getHost(), "file") || TextUtils.isEmpty(this.f2472a)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("path");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        File file = new File(queryParameter);
        try {
            str = file.getCanonicalPath();
        } catch (IOException unused) {
            str = null;
        }
        if (TextUtils.isEmpty(str) || !str.startsWith(this.f2472a) || !file.exists()) {
            return null;
        }
        try {
            return new WebResourceResponse("", "", new FileInputStream(file));
        } catch (FileNotFoundException unused2) {
            return null;
        }
    }

    public void a(String str) {
        this.f2472a = str + File.separator;
    }
}
