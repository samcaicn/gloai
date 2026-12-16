package com.android.webview.chromium;

import WV.AbstractC0721ah;
import WV.AbstractC0883dB;
import WV.AbstractC1148hH;
import WV.AbstractC1268j9;
import WV.AbstractC1284jP;
import WV.AbstractC1337kE;
import WV.AbstractC1410lN;
import WV.AbstractC1489mc;
import WV.AbstractC1663pK;
import WV.C0109Ef;
import WV.C0563Vs;
import WV.C0589Ws;
import WV.C0818cB;
import WV.C1213iH;
import WV.C1299je;
import WV.C1323k00;
import WV.C1425lc;
import WV.EO;
import WV.R7;
import WV.SO;
import WV.SZ;
import WV.TZ;
import WV.UZ;
import WV.WZ;
import WV.YV;
import WV.ZO;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.PacProcessor;
import android.webkit.ServiceWorkerController;
import android.webkit.TokenBindingService;
import android.webkit.TracingController;
import android.webkit.ValueCallback;
import android.webkit.WebIconDatabase;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import android.webkit.WebViewDelegate;
import android.webkit.WebViewFactoryProvider;
import android.webkit.WebViewProvider;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.chromium.android_webview.AwContentsStatics;
import org.chromium.base.BuildInfo;
import org.chromium.base.PathUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WebViewChromiumFactoryProvider implements WebViewFactoryProvider {
    public static boolean k;
    public static boolean l;
    public static final Object m = new Object();
    public static WebViewChromiumFactoryProvider n;
    public final WZ a = new WZ();
    public final N b;
    public final SharedPreferences c;
    public final WebViewDelegate d;
    public final boolean e;
    public WebViewFactoryProvider.Statics f;
    public final boolean g;
    public EO h;
    public final TZ i;
    public final UZ j;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b2 A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02bd A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c6 A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02d8 A[Catch: all -> 0x03e3, TRY_LEAVE, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b1 A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b5 A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f1 A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fa A[Catch: all -> 0x03e3, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0249 A[Catch: all -> 0x03e3, TRY_LEAVE, TryCatch #1 {all -> 0x03e3, blocks: (B:3:0x002d, B:6:0x0036, B:8:0x0046, B:10:0x0049, B:11:0x0061, B:14:0x006b, B:16:0x007a, B:17:0x0087, B:25:0x008e, B:27:0x008f, B:29:0x0099, B:34:0x00b1, B:35:0x00d5, B:38:0x00dd, B:41:0x00fe, B:185:0x0108, B:44:0x012a, B:46:0x0138, B:48:0x013e, B:183:0x0147, B:49:0x0152, B:54:0x015d, B:55:0x016e, B:56:0x016f, B:59:0x0188, B:61:0x019b, B:62:0x01a0, B:64:0x01d3, B:65:0x01d8, B:67:0x01de, B:72:0x01f1, B:75:0x01fa, B:83:0x0210, B:86:0x0217, B:87:0x021c, B:88:0x0221, B:89:0x0225, B:90:0x0229, B:91:0x022e, B:92:0x0232, B:93:0x0237, B:94:0x023a, B:96:0x0249, B:99:0x0264, B:100:0x027c, B:109:0x02ab, B:111:0x02b2, B:112:0x02b9, B:114:0x02bd, B:116:0x02c6, B:117:0x02ce, B:119:0x02d8, B:121:0x0321, B:123:0x0325, B:124:0x032a, B:125:0x035f, B:140:0x03b0, B:145:0x031a, B:146:0x03b1, B:147:0x03b8, B:148:0x02b5, B:166:0x03c8, B:171:0x0270, B:172:0x027a, B:179:0x03cd, B:187:0x0123, B:192:0x03d2, B:199:0x03d7, B:210:0x00c1, B:214:0x00c3, B:216:0x00d1, B:217:0x03d8, B:222:0x03dd, B:225:0x004c, B:227:0x005c, B:228:0x005f, B:233:0x03e2, B:127:0x0360, B:129:0x0364, B:130:0x0366, B:136:0x03a7, B:137:0x03ae, B:98:0x024d, B:102:0x0288, B:105:0x0298, B:108:0x02a5, B:153:0x03bf, B:160:0x03c4, B:58:0x0179, B:19:0x0088, B:20:0x008a, B:40:0x00e4, B:37:0x00da, B:142:0x02e9, B:13:0x0066, B:5:0x0032), top: B:2:0x002d, inners: #2, #4, #5, #6, #14, #15, #17, #18, #20, #21, #23, #24, #26 }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [WV.TZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [WV.UZ, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WebViewChromiumFactoryProvider(android.webkit.WebViewDelegate r19) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromiumFactoryProvider.<init>(android.webkit.WebViewDelegate):void");
    }

    public static void c(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    c(file2);
                }
                if (!file2.delete()) {
                    Log.w("cr_WVCFactoryProvider", "Failed to delete ".concat(String.valueOf(file2)));
                }
            }
        }
    }

    public static WebViewChromiumFactoryProvider create(WebViewDelegate webViewDelegate) {
        return new WebViewChromiumFactoryProvider(webViewDelegate);
    }

    public static WebViewChromiumFactoryProvider e() {
        WebViewChromiumFactoryProvider webViewChromiumFactoryProvider;
        synchronized (m) {
            try {
                webViewChromiumFactoryProvider = n;
                if (webViewChromiumFactoryProvider == null) {
                    throw new RuntimeException("WebViewChromiumFactoryProvider has not been set!");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return webViewChromiumFactoryProvider;
    }

    public static void f(int i) {
        AbstractC1663pK.h(i, 8, "Android.WebView.NonAppUid");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r1 >= 866001861) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean i(WV.C1299je r7) {
        /*
            java.lang.String r0 = r7.getPackageName()
            int r1 = WV.AbstractC1468mH.c(r0)
            android.content.pm.ApplicationInfo r7 = r7.getApplicationInfo()
            int r7 = r7.targetSdkVersion
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L13
            goto L4e
        L13:
            java.lang.String r2 = "com.lge.email"
            boolean r2 = r2.equals(r0)
            r4 = 1
            if (r2 == 0) goto L29
            r2 = 24
            if (r7 <= r2) goto L21
            goto L4e
        L21:
            r2 = 67502100(0x4060014, float:1.575166E-36)
            if (r1 <= r2) goto L27
            goto L4e
        L27:
            r2 = r4
            goto L2a
        L29:
            r2 = r3
        L2a:
            java.lang.String r5 = "com.yahoo.mobile.client.android.mail"
            boolean r5 = r0.startsWith(r5)
            r6 = 23
            if (r5 == 0) goto L3e
            if (r7 <= r6) goto L37
            goto L4e
        L37:
            r2 = 1315850(0x14140a, float:1.843899E-39)
            if (r1 <= r2) goto L3d
            goto L4e
        L3d:
            r2 = r4
        L3e:
            java.lang.String r5 = "com.htc.android.mail"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L4f
            if (r7 <= r6) goto L49
            goto L4e
        L49:
            r2 = 866001861(0x339e23c5, float:7.363955E-8)
            if (r1 < r2) goto L50
        L4e:
            return r3
        L4f:
            r4 = r2
        L50:
            if (r4 == 0) goto L75
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Disabling thread check in WebView. APK name: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", versionCode: "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", targetSdkVersion: "
            r2.append(r0)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.lang.String r0 = "cr_WVCFactoryProvider"
            android.util.Log.w(r0, r7)
        L75:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromiumFactoryProvider.i(WV.je):boolean");
    }

    public static boolean j(Context context) {
        if (!C0109Ef.d.c("webview-use-separate-resource-context")) {
            if (Build.VERSION.SDK_INT >= 35) {
                return false;
            }
            if (AbstractC0883dB.a == null) {
                AbstractC0883dB.a = new C0818cB(context);
            }
            Boolean bool = AbstractC0883dB.a().b;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!"com.aurora.launcher".equals(context.getPackageName()) && !"com.qiku.android.launcher3".equals(context.getPackageName())) {
                return k;
            }
            return true;
        }
        return true;
    }

    public static boolean preloadInZygote() {
        System.loadLibrary(AbstractC1337kE.a[0]);
        return true;
    }

    public final void a(Runnable runnable) {
        this.a.a(runnable);
    }

    public void addWebViewAssetPath(Context context) {
        this.d.addWebViewAssetPath(context);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.jP, WV.k00] */
    public final C1323k00 b(WebView webView, C1299je c1299je) {
        AbstractC1410lN.a("WebViewChromiumFactoryProvider.insideCreateWebViewContentsClientAdapter");
        try {
            ?? abstractC1284jP = new AbstractC1284jP(webView, this.d, c1299je);
            AbstractC1410lN.a("WebView.APICallback.WebViewClient.constructor");
            try {
                abstractC1284jP.p = new O(abstractC1284jP);
                Trace.endSection();
                Trace.endSection();
                return abstractC1284jP;
            } finally {
            }
        } finally {
        }
    }

    public PacProcessor createPacProcessor() {
        return new C1213iH();
    }

    public WebViewProvider createWebView(WebView webView, WebView.PrivateAccess privateAccess) {
        return new WebViewChromium(this, webView, privateAccess, this.e);
    }

    public final void d(PackageInfo packageInfo) {
        AbstractC1410lN.a("WebViewChromiumFactoryProvider.deleteContentsOnPackageDowngrade");
        try {
            int i = this.c.getInt("lastVersionCodeUsed", 0);
            int i2 = packageInfo.versionCode;
            if (i2 / 100000 < i / 100000) {
                String b = PathUtils.b(0);
                Log.i("cr_WVCFactoryProvider", "WebView package downgraded from " + i + " to " + i2 + "; deleting contents of " + b);
                c(new File(b));
            }
            if (i != i2) {
                this.c.edit().putInt("lastVersionCodeUsed", i2).apply();
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public final Object g(Callable callable) {
        return this.a.c(new FutureTask(callable));
    }

    public CookieManager getCookieManager() {
        C2344a c2344a;
        N n2 = this.b;
        synchronized (n2.g) {
            try {
                if (n2.a == null) {
                    n2.a = new C2344a(R7.a);
                }
                c2344a = n2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2344a;
    }

    public GeolocationPermissions getGeolocationPermissions() {
        C2345b c2345b;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_GEOLOCATION_PERMISSIONS", null);
        try {
            SO.e(11);
            N n2 = this.b;
            synchronized (n2.g) {
                try {
                    if (n2.d == null) {
                        n2.b(4, true);
                    }
                    c2345b = n2.d.b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i != null) {
                i.close();
            }
            return c2345b;
        } catch (Throwable th2) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    public TZ getInitInfo() {
        return this.i;
    }

    public PacProcessor getPacProcessor() {
        int i = C1213iH.b;
        return AbstractC1148hH.a;
    }

    public ServiceWorkerController getServiceWorkerController() {
        synchronized (this.b.g) {
            try {
                if (this.h == null) {
                    this.h = new EO(this.b.e());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.h;
    }

    public WebViewFactoryProvider.Statics getStatics() {
        synchronized (this.b.g) {
            try {
                final SO f = this.b.f();
                if (this.f == null) {
                    this.f = new WebViewFactoryProvider.Statics(this) { // from class: com.android.webview.chromium.WebViewChromiumFactoryProvider.1
                        final /* synthetic */ WebViewChromiumFactoryProvider this$0;

                        {
                            this.this$0 = this;
                        }

                        public void clearClientCertPreferences(final Runnable runnable) {
                            f.getClass();
                            TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_CLIENT_CERT_PREFERENCES", null);
                            try {
                                SO.e(3);
                                PostTask.d(7, new Runnable() { // from class: WV.PO
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (AwContentsStatics.a == null) {
                                            AwContentsStatics.a = new C0160Ge();
                                        }
                                        C0160Ge c0160Ge = AwContentsStatics.a;
                                        c0160Ge.a.clear();
                                        c0160Ge.b.clear();
                                        J.N.VO(1, runnable);
                                    }
                                });
                                if (i != null) {
                                    i.close();
                                }
                            } catch (Throwable th) {
                                if (i != null) {
                                    try {
                                        i.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        }

                        public void enableSlowWholeDocumentDraw() {
                            f.getClass();
                            TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ENABLE_SLOW_WHOLE_DOCUMENT_DRAW", null);
                            try {
                                SO.e(4);
                                WebViewChromium.l = true;
                                if (i != null) {
                                    i.close();
                                }
                            } catch (Throwable th) {
                                if (i != null) {
                                    try {
                                        i.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        }

                        public String findAddress(String str) {
                            f.getClass();
                            TraceEvent i = TraceEvent.i("WebView.APICall.Framework.FIND_ADDRESS", null);
                            try {
                                SO.e(0);
                                String a = AwContentsStatics.a(str);
                                if (i != null) {
                                    i.close();
                                }
                                return a;
                            } catch (Throwable th) {
                                if (i != null) {
                                    try {
                                        i.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.lang.Runnable] */
                        public void freeMemoryForTests() {
                            f.getClass();
                            if (ActivityManager.isRunningInTestHarness()) {
                                PostTask.c(7, new Object());
                            }
                        }

                        public String getDefaultUserAgent(Context context) {
                            f.getClass();
                            TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_DEFAULT_USER_AGENT", null);
                            try {
                                SO.e(1);
                                String str = AbstractC1268j9.a;
                                if (i != null) {
                                    i.close();
                                }
                                return str;
                            } catch (Throwable th) {
                                if (i != null) {
                                    try {
                                        i.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        }

                        public Uri getSafeBrowsingPrivacyPolicyUrl() {
                            f.getClass();
                            return SO.a();
                        }

                        public String getVariationsHeader() {
                            f.getClass();
                            return SO.b();
                        }

                        public void initSafeBrowsing(Context context, ValueCallback valueCallback) {
                            SO so = f;
                            C1425lc a = AbstractC1489mc.a(valueCallback);
                            so.getClass();
                            SO.c(context, a);
                        }

                        public boolean isMultiProcessEnabled() {
                            f.getClass();
                            return SO.d();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0023 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #1 {all -> 0x002f, blocks: (B:3:0x000d, B:14:0x001b, B:16:0x0023), top: B:2:0x000d }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public android.net.Uri[] parseFileChooserResult(int r3, android.content.Intent r4) {
                            /*
                                r2 = this;
                                WV.SO r2 = r2
                                r2.getClass()
                                java.lang.String r2 = "WebView.APICall.Framework.PARSE_RESULT"
                                r0 = 0
                                org.chromium.base.TraceEvent r2 = org.chromium.base.TraceEvent.i(r2, r0)
                                r1 = 6
                                WV.SO.e(r1)     // Catch: java.lang.Throwable -> L2f
                                java.util.regex.Pattern r1 = WV.AbstractC1073g7.d     // Catch: java.lang.Throwable -> L2f
                                if (r3 != 0) goto L15
                                goto L29
                            L15:
                                if (r4 == 0) goto L20
                                r1 = -1
                                if (r3 == r1) goto L1b
                                goto L20
                            L1b:
                                android.net.Uri r3 = r4.getData()     // Catch: java.lang.Throwable -> L2f
                                goto L21
                            L20:
                                r3 = r0
                            L21:
                                if (r3 == 0) goto L29
                                r4 = 1
                                android.net.Uri[] r0 = new android.net.Uri[r4]     // Catch: java.lang.Throwable -> L2f
                                r4 = 0
                                r0[r4] = r3     // Catch: java.lang.Throwable -> L2f
                            L29:
                                if (r2 == 0) goto L2e
                                r2.close()
                            L2e:
                                return r0
                            L2f:
                                r3 = move-exception
                                if (r2 == 0) goto L35
                                r2.close()     // Catch: java.lang.Throwable -> L35
                            L35:
                                throw r3
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromiumFactoryProvider.AnonymousClass1.parseFileChooserResult(int, android.content.Intent):android.net.Uri[]");
                        }

                        public void setSafeBrowsingWhitelist(List list, ValueCallback valueCallback) {
                            SO so = f;
                            C1425lc a = AbstractC1489mc.a(valueCallback);
                            so.getClass();
                            SO.f(list, a);
                        }

                        public void setWebContentsDebuggingEnabled(boolean z) {
                            boolean z2;
                            SO so = f;
                            so.getClass();
                            TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_WEB_CONTENTS_DEBUGGING_ENABLED", null);
                            try {
                                SO.e(2);
                                if (!BuildInfo.a() && (2 & AbstractC0721ah.a.getApplicationInfo().flags) == 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    if (i != null) {
                                        i.close();
                                    }
                                } else {
                                    so.g(z);
                                    if (i != null) {
                                        i.close();
                                    }
                                }
                            } catch (Throwable th) {
                                if (i != null) {
                                    try {
                                        i.close();
                                    } catch (Throwable unused) {
                                    }
                                }
                                throw th;
                            }
                        }
                    };
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f;
    }

    public TokenBindingService getTokenBindingService() {
        return null;
    }

    public TracingController getTracingController() {
        synchronized (this.b.g) {
            try {
                this.b.b(9, true);
                UZ uz = this.j;
                if (uz.a == null) {
                    N n2 = this.b;
                    uz.a = new YV(new ZO(n2.k.a, n2.d()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.j.a;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.webkit.WebIconDatabase, com.android.webview.chromium.c] */
    public WebIconDatabase getWebIconDatabase() {
        C2346c c2346c;
        N n2 = this.b;
        synchronized (n2.g) {
            try {
                n2.b(6, true);
                WebViewChromium.recordWebViewApiCall(224);
                if (n2.b == null) {
                    n2.b = new WebIconDatabase();
                }
                c2346c = n2.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2346c;
    }

    public WebStorage getWebStorage() {
        C2350g c2350g;
        N n2 = this.b;
        synchronized (n2.g) {
            try {
                if (n2.d == null) {
                    n2.b(7, true);
                }
                c2350g = n2.d.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2350g;
    }

    public ClassLoader getWebViewClassLoader() {
        return new SZ(WebViewChromiumFactoryProvider.class.getClassLoader());
    }

    public WebViewDatabase getWebViewDatabase(Context context) {
        WebViewDatabaseAdapter webViewDatabaseAdapter;
        N n2 = this.b;
        synchronized (n2.g) {
            try {
                n2.b(8, true);
                if (n2.c == null) {
                    WebViewChromiumFactoryProvider webViewChromiumFactoryProvider = n2.k;
                    C0589Ws c0589Ws = new C0589Ws();
                    new C0563Vs(c0589Ws, context).start();
                    n2.c = new WebViewDatabaseAdapter(webViewChromiumFactoryProvider, c0589Ws, n2.d.a);
                }
                webViewDatabaseAdapter = n2.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return webViewDatabaseAdapter;
    }

    public final void h(Runnable runnable) {
        WZ wz = this.a;
        wz.getClass();
        wz.c(new FutureTask(runnable, null));
    }

    public boolean isSafeModeEnabled() {
        return this.g;
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return false;
    }

    public final void m(boolean z) {
        AbstractC1410lN.a("WebViewChromiumFactoryProvider.startYourEngines");
        try {
            this.b.j(z);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public boolean shouldEnableChips() {
        return false;
    }
}
