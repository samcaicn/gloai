package com.android.ttcjpaysdk.base.h5.jsb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.h5.CJPayH5Activity;
import com.bdcaijing.tfccsmsdk.Tfcc;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.ss.android.caijing.cjpay.env.permission.a;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.c.h;
import kotlin.e.k;
import kotlin.e.n;
import kotlin.io.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.x;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u00016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J*\u0010%\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010&\u001a\u00020\u001dH\u0002J$\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010(\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010)\u001a\u00020\u0012H\u0002J \u0010*\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u0012H\u0002JF\u0010,\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010\u00122\b\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u00010\u0012J\u001c\u00103\u001a\u00020\u000b*\u00020\u000f2\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00067²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/jsb/JSBMediaUtil;", "", "()V", "JsbCode_Canceled", "", "JsbCode_Fail", "JsbCode_NoPermission", "JsbCode_Success", "TT_CJ_PAY_CHOOSE_MEDIA_FROM_ALBUM", "TT_CJ_PAY_CHOOSE_MEDIA_FROM_CAMERA", "askForPermission", "", "activity", "Landroid/app/Activity;", "bridgeContext", "Lcom/bytedance/sdk/bridge/model/IBridgeContext;", "targetPermissions", "", "", "onFinished", "Lkotlin/Function0;", "(Landroid/app/Activity;Lcom/bytedance/sdk/bridge/model/IBridgeContext;[Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "chooseMedia", "cameraType", "sourceType", "clearImageCache", "createCameraIntent", "Landroid/content/Intent;", "useFrontCamera", "", "uri", "Landroid/net/Uri;", "getCacheDir", "ctx", "Landroid/content/Context;", "getImageFromAlbum", "Lcom/android/ttcjpaysdk/base/h5/CJPayH5Activity;", "getImageFromCamera", "saveToDCIM", "getImagePath", "context", "selection", "sendChooseMediaResult", "path", "uploadMedia", "filePath", "header", "params", "publicKey", "compressLimit", "url", "error", "code", NotificationCompat.CATEGORY_MESSAGE, "TfccUtil", "base-h5_release", "file", "Ljava/io/File;"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JSBMediaUtil {
    static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new t(x.b(JSBMediaUtil.class), "file", "<v#0>")), h.class, "com.byted.broadcast.lite")};
    public static final JSBMediaUtil INSTANCE = new JSBMediaUtil();
    private static final int JsbCode_Canceled = -1;
    private static final int JsbCode_Fail = 1;
    private static final int JsbCode_NoPermission = -2;
    private static final int JsbCode_Success = 0;
    public static final int TT_CJ_PAY_CHOOSE_MEDIA_FROM_ALBUM = 9981;
    public static final int TT_CJ_PAY_CHOOSE_MEDIA_FROM_CAMERA = 3721;

    private JSBMediaUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void error(d dVar, int i, String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        b a2 = b.b.a(b.a, str, (JSONObject) null, 2, (Object) null);
        a2.a(i);
        dVar2.a(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCacheDir(Context ctx) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(ctx, Context.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        l.b(externalCacheDir, "(ctx.externalCacheDir ?: ctx.cacheDir)");
        sb.append(externalCacheDir.getPath());
        sb.append("/jsb_img_cache_");
        sb.append(context.hashCode());
        return sb.toString();
    }

    public final void clearImageCache(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        File file = new File(getCacheDir((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite")));
        if (file.exists()) {
            kotlin.io.h.d(file);
        }
    }

    public final void chooseMedia(d dVar, String str, String str2) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "bridgeContext");
        l.d(str, "cameraType");
        l.d(str2, "sourceType");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(activity, CJPayH5Activity.class)) {
            if (str2.hashCode() == 92896879 && str2.equals("album")) {
                getImageFromAlbum((CJPayH5Activity) ZeusTransformUtils.preCheckCast(activity, CJPayH5Activity.class, "com.byted.broadcast.lite"), dVar2);
                return;
            } else if (str.hashCode() == 97705513 && str.equals("front")) {
                getImageFromCamera$default(this, true, (CJPayH5Activity) ZeusTransformUtils.preCheckCast(activity, CJPayH5Activity.class, "com.byted.broadcast.lite"), dVar2, false, 8, null);
                return;
            } else {
                getImageFromCamera$default(this, false, (CJPayH5Activity) ZeusTransformUtils.preCheckCast(activity, CJPayH5Activity.class, "com.byted.broadcast.lite"), dVar2, false, 8, null);
                return;
            }
        }
        error(dVar2, 1, "wrong activity");
    }

    private final void getImageFromAlbum(CJPayH5Activity cJPayH5Activity, d dVar) {
        CJPayH5Activity cJPayH5Activity2 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        askForPermission((Activity) ZeusTransformUtils.preCheckCast(cJPayH5Activity2, Activity.class, "com.byted.broadcast.lite"), dVar2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, (Function0) ZeusTransformUtils.preCheckCast(new JSBMediaUtil$getImageFromAlbum$1(cJPayH5Activity2, dVar2), Function0.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void getImageFromCamera$default(JSBMediaUtil jSBMediaUtil, boolean z, CJPayH5Activity cJPayH5Activity, d dVar, boolean z2, int i, Object obj) {
        CJPayH5Activity cJPayH5Activity2 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if ((i & 8) != 0) {
            z2 = true;
        }
        jSBMediaUtil.getImageFromCamera(z, cJPayH5Activity2, dVar2, z2);
    }

    private final void getImageFromCamera(boolean z, CJPayH5Activity cJPayH5Activity, d dVar, boolean z2) {
        String[] strArr;
        CJPayH5Activity cJPayH5Activity2 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (z2) {
            strArr = new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"};
        } else {
            strArr = new String[]{"android.permission.CAMERA"};
        }
        askForPermission((Activity) ZeusTransformUtils.preCheckCast(cJPayH5Activity2, Activity.class, "com.byted.broadcast.lite"), dVar2, strArr, (Function0) ZeusTransformUtils.preCheckCast(new JSBMediaUtil$getImageFromCamera$1(z2, cJPayH5Activity2, z, dVar2), Function0.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ Intent createCameraIntent$default(JSBMediaUtil jSBMediaUtil, boolean z, Uri uri, int i, Object obj) {
        if ((i & 2) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite");
        }
        return jSBMediaUtil.createCameraIntent(z, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent createCameraIntent(boolean useFrontCamera, Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (uri != null) {
            intent.putExtra("output", (Parcelable) ZeusTransformUtils.preCheckCast(uri, Parcelable.class, "com.byted.broadcast.lite"));
            intent.addFlags(1);
            intent.addFlags(2);
        }
        intent.putExtra("android.intent.extras.CAMERA_FACING", useFrontCamera ? 1 : 0);
        intent.putExtra("android.intent.extras.LENS_FACING_FRONT", useFrontCamera ? 1 : 0);
        intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", useFrontCamera);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendChooseMediaResult(Activity activity, d dVar, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        File file = new File(str);
        if (!file.exists()) {
            error(dVar2, -1, "user canceled");
        } else {
            askForPermission(activity2, dVar2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, (Function0) ZeusTransformUtils.preCheckCast(new JSBMediaUtil$sendChooseMediaResult$1(str, file, dVar2), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    private final void askForPermission(Activity activity, d dVar, final String[] strArr, Function0<ab> function0) {
        boolean z;
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        final d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        final Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        JSBMediaUtil$askForPermission$1 jSBMediaUtil$askForPermission$1 = JSBMediaUtil$askForPermission$1.INSTANCE;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            if (!a.a((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), strArr[i])) {
                z = false;
                break;
            }
            i++;
        }
        if (z) {
            function02.invoke();
            return;
        }
        a a2 = a.a();
        Context context = (Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(strArr.length), Collection.class, "com.byted.broadcast.lite");
        for (String str : strArr) {
            collection.add("");
        }
        Object[] array = ((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
        if (array != null) {
            a2.requestPermissions(context, 0, strArr, (String[]) array, (a.a) ZeusTransformUtils.preCheckCast(new a.a(strArr, activity2, dVar2, function02) { // from class: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$askForPermission$4
                final /* synthetic */ Activity $activity;
                final /* synthetic */ d $bridgeContext;
                final /* synthetic */ Function0 $onFinished;
                final /* synthetic */ String[] $targetPermissions;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Activity activity3 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite");
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    Function0 function03 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
                    this.$activity = ZeusTransformUtils.wrapperContext2Activity(activity3, "com.byted.broadcast.lite");
                    this.$bridgeContext = dVar3;
                    this.$onFinished = function03;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPermissionCheckCallback(int r13, java.lang.String[] r14, int[] r15) {
                    /*
                        Method dump skipped, instructions count: 223
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$askForPermission$4.onPermissionCheckCallback(int, java.lang.String[], int[]):void");
                }
            }, a.a.class, "com.byted.broadcast.lite"));
            return;
        }
        throw new u("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ String getImagePath$default(JSBMediaUtil jSBMediaUtil, Context context, Uri uri, String str, int i, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            str = "";
        }
        return jSBMediaUtil.getImagePath(context2, uri, str);
    }

    private final String getImagePath(Context context, Uri uri, String selection) {
        int columnIndex;
        Cursor query = ZeusProviderTransform.query(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getContentResolver(), uri, (String[]) null, selection, (String[]) null, (String) null, "com.byted.broadcast.lite");
        String str = null;
        if (query != null) {
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(query, Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_data")) != -1) {
                    str = query.getString(columnIndex);
                }
                c.a(closeable, th);
            } finally {
            }
        }
        return str;
    }

    public final void uploadMedia(d dVar, String str, String str2, String str3, String str4, int i, String str5) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "bridgeContext");
        l.d(str4, "publicKey");
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            error(dVar2, 1, "activity null");
            return;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            error(dVar2, 1, "empty file path");
            return;
        }
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str5, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence2 == null || charSequence2.length() == 0) {
            error(dVar2, 1, "empty url");
        } else {
            askForPermission(activity, dVar2, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, (Function0) ZeusTransformUtils.preCheckCast(new JSBMediaUtil$uploadMedia$1(str, dVar2, i, str4, str2, str3, str5), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JSBMediaUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/jsb/JSBMediaUtil$TfccUtil;", "", "()V", "getEncStringWithTfcc", "", "error", "", "t4", "publicKey", "getEncryptDataSM", "rawData", "", "base-h5_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class TfccUtil {
        public static final TfccUtil INSTANCE = new TfccUtil();

        private TfccUtil() {
        }

        public final String getEncryptDataSM(byte[] rawData, String publicKey) {
            l.d(rawData, "rawData");
            l.d(publicKey, "publicKey");
            if (rawData.length == 0) {
                return null;
            }
            int[] iArr = {-1};
            String encodeToString = Base64.encodeToString(rawData, 2);
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(encodeToString, CharSequence.class, "com.byted.broadcast.lite"))) {
                return null;
            }
            l.b(encodeToString, "t4");
            String encStringWithTfcc = getEncStringWithTfcc(iArr, encodeToString, publicKey);
            if (encStringWithTfcc != null) {
                return encStringWithTfcc;
            }
            return null;
        }

        private final String getEncStringWithTfcc(int[] error, String t4, String publicKey) {
            String a2 = new Tfcc().a(publicKey, t4, error);
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
                return null;
            }
            l.b(a2, "encrypted");
            return new k("=").a((CharSequence) ZeusTransformUtils.preCheckCast(n.a(n.a(a2, '+', '-', false, 4, (Object) null), '/', '_', false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"), "");
        }
    }
}
