package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.d;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.widget.crop.CropFragment;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ImagePicker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ac implements com.bytedance.android.live.room.d {
    private static int h;
    private static SimpleDateFormat p;
    protected Activity a;
    protected final Resources b;
    protected final Fragment c;
    protected final String d;
    protected String e;
    protected final d.b f;
    protected d.a g;
    private final String i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final String n;
    private final Map<String, String> o;
    private ProgressDialog q;
    private Uri r;
    private IEntranceContext s;
    private long t;

    public ac(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, d.b bVar, IEntranceContext iEntranceContext) {
        this((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), fragment, str, i, i2, i3, i4, (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IEntranceContext) ZeusTransformUtils.wrapperContextForParams(iEntranceContext, IEntranceContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "");
    }

    public ac(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, d.b bVar) {
        this((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), fragment, str, i, i2, i3, i4, (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, "");
    }

    public ac(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, d.b bVar, IEntranceContext iEntranceContext, String str2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d.b bVar2 = (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IEntranceContext iEntranceContext2 = (IEntranceContext) ZeusTransformUtils.wrapperContextForParams(iEntranceContext, IEntranceContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.o = new HashMap();
        Activity wrapperContext2Activity = ZeusTransformUtils.wrapperContext2Activity(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = wrapperContext2Activity;
        this.c = fragment;
        this.f = bVar2;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.s = iEntranceContext2;
        if (wrapperContext2Activity == null && fragment != null) {
            this.a = ZeusTransformUtils.wrapperContext2Activity((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(fragment.getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.d = com.bytedance.android.live.core.utils.d.b(this.a, "head").getAbsolutePath();
        this.i = str + ".data";
        this.b = ZeusTransformUtils.getResources(this.a, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str2 == null) {
            this.n = "";
        } else {
            this.n = str2;
        }
    }

    public void c() {
        this.e = String.valueOf(System.currentTimeMillis());
        String[] stringArray = this.b.getStringArray(ZeusTransformUtils.mapRes(R.array.ttlive_account_avatar_type, "array", "ttlive_account_avatar_type"));
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a);
        builder.setItems(stringArray, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.utils.-$$Lambda$ac$YWgAQrKhdWM_s1t8Yo7OEODEAMI
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ac.this.a(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        d.b bVar;
        if (i == 0) {
            d.a aVar = this.g;
            if (aVar != null) {
                aVar.a(0);
            }
            com.bytedance.android.live.core.utils.d.a(this.a, this.c, 40003);
            return;
        }
        if (i != 1) {
            if (i == 2 && (bVar = this.f) != null) {
                bVar.a();
                return;
            }
            return;
        }
        d.a aVar2 = this.g;
        if (aVar2 != null) {
            aVar2.a(1);
        }
        com.bytedance.android.live.core.utils.d.a(this.a, this.c, 40004, this.d, d());
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0260, code lost:
    
        if (r5 == null) goto L129;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0266 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(int r10, int r11, android.content.Intent r12) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.ac.a(int, int, android.content.Intent):boolean");
    }

    private void a(Uri uri, boolean z) {
        Uri f;
        this.t = System.currentTimeMillis();
        if (uri == null) {
            com.bytedance.android.live.core.b_.a.e("ImagePicker", "startCropImageActivity:uri null");
            return;
        }
        Intent intent = new Intent("com.android.camera.action.CROP");
        if (!z) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                if (Build.VERSION.SDK_INT >= 19 && !StringUtils.isEmpty(lastPathSegment) && lastPathSegment.contains(":")) {
                    lastPathSegment = lastPathSegment.split(":")[1];
                }
                try {
                    uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(lastPathSegment));
                } catch (NumberFormatException unused) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        intent.addFlags(1);
        intent.addFlags(2);
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", "true");
        intent.putExtra("scale", true);
        intent.putExtra("aspectX", this.j);
        intent.putExtra("aspectY", this.k);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("scaleUpIfNeeded", true);
        IHostApp iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iHostApp != null && iHostApp.shouldUseScopedStorage()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(AppConstants.BUNDLE_TITLE, "avatar_crop.jpeg");
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            f = ZeusProviderTransform.insert(this.a.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.r = f;
        } else {
            f = f();
        }
        if (f != null) {
            intent.putExtra("output", f);
        }
        try {
            Fragment fragment = this.c;
            if (fragment != null) {
                ZeusTransformUtils.startActivityForResult(fragment, intent, 40002, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                ZeusTransformUtils.startActivityForResult(this.a, intent, 40002, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        } catch (Exception unused2) {
            a(ZeusTransformUtils.mapRes(R.string.ttlive_picture_cannot_find_crop_app, "string", "ttlive_picture_cannot_find_crop_app"));
        }
    }

    private void a(Uri uri) {
        a(uri, (String) null);
    }

    private void a(String str) {
        a((Uri) null, str);
    }

    private void a(Uri uri, String str) {
        this.t = System.currentTimeMillis();
        if (ZeusTransformUtils.instanceOf(this.a, FragmentActivity.class)) {
            CropFragment.a.a(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSupportFragmentManager(), uri, str, false, (this.k * 1.0f) / this.j, 85, this.l, this.m, new CropFragment.b() { // from class: com.bytedance.android.livesdk.utils.ac.1
                @Override // com.bytedance.android.livesdk.widget.crop.CropFragment.b
                public void a(File file) {
                    if (ac.this.s != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(IPerformanceManager.Params.is_live, ac.this.s.isPreviewScene() ? "1" : Room.USER_FROM_TIMELINE);
                        hashMap.put("scene", "cover_cut");
                        hashMap.put("live_type", ac.this.s.getLiveType());
                        hashMap.put(Api.KEY_DURATION, String.valueOf(System.currentTimeMillis() - ac.this.t));
                        com.bytedance.android.livesdk.log.h.a().a("livesdk_performance_anchor_bhv_monitor", hashMap, new Object[0]);
                    }
                    if (file.exists()) {
                        if (!ac.this.a(file.getAbsolutePath(), ac.this.l, ac.this.m)) {
                            com.bytedance.android.live.core.utils.d.a(ac.this.a, ac.this.c, 40003);
                        }
                        ac.this.a(file.getAbsolutePath(), (String) ZeusTransformUtils.preCheckCast(ac.this.o.remove(ac.this.e), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        com.bytedance.android.live.core.b_.a.c("ImagePicker", "startCropImageFragment:onPicked");
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.crop.CropFragment.b
                public void a(boolean z) {
                    if (z) {
                        com.bytedance.android.live.core.utils.d.a(ac.this.a, ac.this.c, 40003);
                    } else {
                        ac.this.f.a();
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.crop.CropFragment.b
                public void a(Throwable th) {
                    com.bytedance.android.live.core.b_.a.b("ImagePicker", "cropFragment callback error", th);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        d.b bVar = this.f;
        if (bVar != null) {
            bVar.a(str, str2);
        }
    }

    public void a() {
        if (this.q == null) {
            ProgressDialog progressDialog = new ProgressDialog(this.a);
            this.q = progressDialog;
            progressDialog.setMessage(this.a.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_uploading_live_cover, "string", "ttlive_live_uploading_live_cover")));
            this.q.setIndeterminate(true);
            this.q.setCancelable(true);
        }
        if (this.q.isShowing()) {
            return;
        }
        this.q.show();
    }

    public void b() {
        ProgressDialog progressDialog = this.q;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    private void a(int i) {
        Toast makeText = Toast.makeText(this.a, i, 0);
        makeText.setGravity(49, 0, 0);
        makeText.show();
    }

    public String d() {
        return h() + ".jpeg";
    }

    private Pair<Uri, String> e() {
        String str = this.d + "/" + d();
        File file = new File(str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.d);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return new Pair<>(TTLiveFileProvider.getUri(this.a, this.a.getPackageName() + ".ttlive_provider", file), str);
    }

    private Uri b(String str) {
        if (str == null) {
            str = "";
        }
        File file = new File(this.d + "/" + str);
        if (!file.exists()) {
            try {
                File file2 = new File(this.d);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    private Uri f() {
        return b(g());
    }

    private String g() {
        return this.i + "_" + this.e + this.n;
    }

    private String h() {
        return this.i + "_" + this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, int i, int i2) {
        FileInputStream fileInputStream;
        BitmapFactory.Options options;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (IOException unused) {
                }
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(fileInputStream, null, options);
        } catch (FileNotFoundException e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            com.bytedance.android.live.core.b_.a.e("ImagePicker", String.format(Locale.US, "Cover Size Check failed cause: Exception:", e));
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            h = 0;
            return true;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        if (i <= options.outWidth && i2 <= options.outHeight) {
            if (options.outWidth * options.outHeight <= 16777216) {
                fileInputStream.close();
                h = 0;
                return true;
            }
            a(ZeusTransformUtils.mapRes(R.string.ttlive_picture_too_large, "string", "ttlive_picture_too_large"));
            com.bytedance.android.live.core.b_.a.d("ImagePicker", String.format(Locale.US, "Cover Size Check failed cause: too large: MAX_IMAGE_SIZE = %d ,out = %d", 16777216, Integer.valueOf(options.outWidth * options.outHeight)));
            try {
                fileInputStream.close();
            } catch (IOException unused3) {
            }
            return false;
        }
        h++;
        a(ZeusTransformUtils.mapRes(R.string.ttlive_picture_too_small, "string", "ttlive_picture_too_small"));
        com.bytedance.android.live.core.b_.a.d("ImagePicker", String.format(Locale.US, "Cover Size Check failed cause: too small --- minWidth = %d,minHeight = %d,outWidth = %d,outHeight = %d,cropSizeSmallFailCount = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(h)));
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "minWidth", i);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "minHeight", i2);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "outWidth", options.outWidth);
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "outHeight", options.outHeight);
        com.bytedance.android.live.core.monitor.f.a("ttlive_upload_cover_small_toast", 0, jSONObject);
        try {
            fileInputStream.close();
        } catch (IOException unused4) {
        }
        return false;
    }

    private static String c(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            String attribute = new ExifInterface(str).getAttribute("DateTime");
            if (!TextUtils.isEmpty(attribute)) {
                if (p == null) {
                    p = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
                }
                return String.valueOf(p.parse(attribute).getTime());
            }
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }
        return String.valueOf(file.lastModified());
    }
}
