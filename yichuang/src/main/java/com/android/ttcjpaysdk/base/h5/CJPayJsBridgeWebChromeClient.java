package com.android.ttcjpaysdk.base.h5;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import b.b.c;
import com.bytedance.permissions.annotation.PermissionsRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayJsBridgeWebChromeClient extends WebChromeClient {
    private static final String TT_CJ_PAY_AUDIO_MIME_TYPE = "audio/*";
    private static final int TT_CJ_PAY_CHOOSE_MEDIA_FROM_ALBUM = 9981;
    private static final int TT_CJ_PAY_CHOOSE_MEDIA_FROM_CAMERA = 3721;
    private static final String TT_CJ_PAY_IMAGE_MIME_TYPE = "image/*";
    private static final String TT_CJ_PAY_MEDIA_SOURCE_KEY = "capture";
    private static final String TT_CJ_PAY_MEDIA_SOURCE_VALUE_CAMERA = "camera";
    private static final String TT_CJ_PAY_MEDIA_SOURCE_VALUE_CAMORDER = "camcorder";
    private static final String TT_CJ_PAY_MEDIA_SOURCE_VALUE_FILESYSTEM = "filesystem";
    private static final String TT_CJ_PAY_MEDIA_SOURCE_VALUE_MICROPHONE = "microphone";
    private static final int TT_CJ_PAY_PERMISSION_REQUEST_CODE = 103;
    private static final int TT_CJ_PAY_PICK_FILE_REQUEST_CODE = 2048;
    private static final String TT_CJ_PAY_VIDEO_MIME_TYPE = "video/*";
    private WeakReference<Activity> mActivityRef;
    private String mCameraFileName;
    private boolean mCaughtActivityNotFoundException;
    private ValueCallback<Uri[]> mFilePathCallback;
    private String mFinalMediaSource;
    private String mFinalMimeType;
    private ValueCallback<Uri> mUploadMessage;
    private Uri mUri;

    public CJPayJsBridgeWebChromeClient(Activity activity) {
        this.mActivityRef = new WeakReference<>((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        this.mUploadMessage = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        pickFile(str, str2);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        this.mUploadMessage = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        pickFile(str, "");
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        this.mUploadMessage = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        pickFile("", "");
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        return frameLayout;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback<Uri[]> valueCallback2 = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 21) {
            this.mFilePathCallback = valueCallback2;
            pickFile(fileChooserParams.getAcceptTypes(), "");
            return true;
        }
        return super.onShowFileChooser(webView, valueCallback2, fileChooserParams);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 2048) {
            if (i2 == 0 && this.mCaughtActivityNotFoundException) {
                this.mCaughtActivityNotFoundException = false;
                return;
            }
            if (Build.VERSION.SDK_INT >= 21 && this.mFilePathCallback != null) {
                Uri[] parseResult = WebChromeClient.FileChooserParams.parseResult(i2, intent);
                if (parseResult == null) {
                    if (this.mCameraFileName == null || this.mUri == null) {
                        this.mFilePathCallback.onReceiveValue(null);
                        this.mFilePathCallback = null;
                        this.mCaughtActivityNotFoundException = false;
                        return;
                    } else {
                        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                            ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", this.mUri));
                        }
                        parseResult = new Uri[]{this.mUri};
                    }
                }
                this.mFilePathCallback.onReceiveValue(parseResult);
                this.mFilePathCallback = null;
            } else if (this.mUploadMessage != null) {
                Uri data = (intent == null || i2 != -1) ? null : intent.getData();
                if (data == null && intent == null && i2 == -1 && this.mUri != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", this.mUri));
                }
                this.mUploadMessage.onReceiveValue(data);
                this.mUploadMessage = null;
            }
            this.mCaughtActivityNotFoundException = false;
        }
    }

    private void pickFile(String str, String str2) {
        if (str == null) {
            str = "";
        }
        pickFile(str.split(";"), str2);
    }

    private void pickFile(String[] strArr, String str) {
        try {
            String str2 = strArr[0];
            String str3 = !TextUtils.isEmpty(str) ? str : TT_CJ_PAY_MEDIA_SOURCE_VALUE_FILESYSTEM;
            if (str.equals(TT_CJ_PAY_MEDIA_SOURCE_VALUE_FILESYSTEM)) {
                for (String str4 : strArr) {
                    String[] split = str4.split("=");
                    if (split.length == 2 && TT_CJ_PAY_MEDIA_SOURCE_KEY.equals(split[0])) {
                        str3 = split[1];
                    }
                }
            }
            this.mCameraFileName = null;
            this.mUri = null;
            this.mFinalMimeType = str2;
            this.mFinalMediaSource = str3;
            if (!str2.equals(TT_CJ_PAY_IMAGE_MIME_TYPE) && !str2.equals(TT_CJ_PAY_VIDEO_MIME_TYPE) && !str2.equals(TT_CJ_PAY_AUDIO_MIME_TYPE)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    if (ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.CAMERA") == 0 && ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                        startActivity(createDefaultOpenableIntent());
                        return;
                    }
                    requestPermission();
                    return;
                }
                startActivity(createDefaultOpenableIntent());
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.CAMERA") == 0 && ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.READ_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                    onPermissionGranted(this.mFinalMimeType, this.mFinalMediaSource);
                    return;
                }
                requestPermissionWithReadStorage();
                return;
            }
            onPermissionGranted(this.mFinalMimeType, this.mFinalMediaSource);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @PermissionsRequest(forceAllPermissionsRequest = com.bytedance.android.live.base.api.BuildConfig.isDouyin, scene = "cj_jsb_pick_file")
    private void requestPermissionWithReadStorage() {
        if (Build.VERSION.SDK_INT < 23 || !ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            return;
        }
        ZeusTransformUtils.requestPermissions((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 103, "com.byted.broadcast.lite");
    }

    @PermissionsRequest(forceAllPermissionsRequest = com.bytedance.android.live.base.api.BuildConfig.isDouyin, scene = "cj_jsb_pick_file")
    private void requestPermission() {
        if (Build.VERSION.SDK_INT < 23 || !ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            return;
        }
        ZeusTransformUtils.requestPermissions((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 103, "com.byted.broadcast.lite");
    }

    private void startActivity(Intent intent) {
        WeakReference<Activity> weakReference = this.mActivityRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ZeusTransformUtils.startActivityForResult((Activity) ZeusTransformUtils.preCheckCast(this.mActivityRef.get(), Activity.class, "com.byted.broadcast.lite"), intent, 2048, "com.byted.broadcast.lite");
    }

    private Context getContext() {
        WeakReference<Activity> weakReference = this.mActivityRef;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (Context) ZeusTransformUtils.preCheckCast(this.mActivityRef.get(), Context.class, "com.byted.broadcast.lite");
    }

    private Intent createDefaultOpenableIntent() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent createChooserIntent = createChooserIntent(createCameraIntent(), createCamcorderIntent(), createSoundRecorderIntent());
        createChooserIntent.putExtra("android.intent.extra.INTENT", intent);
        return createChooserIntent;
    }

    private Intent createChooserIntent(Intent... intentArr) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intent;
    }

    private Intent createOpenableIntent(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(str);
        return intent;
    }

    private Intent createCameraIntent() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        this.mCameraFileName = System.currentTimeMillis() + ".jpg";
        this.mUri = c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.mCameraFileName);
        if (Build.VERSION.SDK_INT >= 24) {
            intent.putExtra("output", this.mUri);
            intent.addFlags(1);
            intent.addFlags(2);
        } else {
            intent.putExtra("output", this.mUri);
        }
        return intent;
    }

    private Intent createCamcorderIntent() {
        return new Intent("android.media.action.VIDEO_CAPTURE");
    }

    private Intent createSoundRecorderIntent() {
        return new Intent("android.provider.MediaStore.RECORD_SOUND");
    }

    private void onPermissionGranted(String str, String str2) {
        try {
            if (str.equals(TT_CJ_PAY_IMAGE_MIME_TYPE)) {
                if (str2.equals(TT_CJ_PAY_MEDIA_SOURCE_VALUE_CAMERA)) {
                    startActivity(createCameraIntent());
                    return;
                }
                Intent createChooserIntent = createChooserIntent(createCameraIntent());
                createChooserIntent.putExtra("android.intent.extra.INTENT", createOpenableIntent(TT_CJ_PAY_IMAGE_MIME_TYPE));
                startActivity(createChooserIntent);
                return;
            }
            if (str.equals(TT_CJ_PAY_VIDEO_MIME_TYPE)) {
                if (str2.equals(TT_CJ_PAY_MEDIA_SOURCE_VALUE_CAMORDER)) {
                    startActivity(createCamcorderIntent());
                    return;
                }
                Intent createChooserIntent2 = createChooserIntent(createCamcorderIntent());
                createChooserIntent2.putExtra("android.intent.extra.INTENT", createOpenableIntent(TT_CJ_PAY_VIDEO_MIME_TYPE));
                startActivity(createChooserIntent2);
                return;
            }
            if (str.equals(TT_CJ_PAY_AUDIO_MIME_TYPE)) {
                if (str2.equals(TT_CJ_PAY_MEDIA_SOURCE_VALUE_MICROPHONE)) {
                    startActivity(createSoundRecorderIntent());
                    return;
                }
                Intent createChooserIntent3 = createChooserIntent(createSoundRecorderIntent());
                createChooserIntent3.putExtra("android.intent.extra.INTENT", createOpenableIntent(TT_CJ_PAY_AUDIO_MIME_TYPE));
                startActivity(createChooserIntent3);
            }
        } catch (ActivityNotFoundException e) {
            try {
                this.mCaughtActivityNotFoundException = true;
                startActivity(createDefaultOpenableIntent());
            } catch (ActivityNotFoundException unused) {
                e.printStackTrace();
            }
        }
    }

    private void onPermissionDenied() {
        ValueCallback<Uri[]> valueCallback = this.mFilePathCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 103) {
            return;
        }
        if (iArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                int i3 = iArr[i2];
                String str = strArr[i2];
                if (i3 != 0) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                if (this.mFinalMimeType.equals(TT_CJ_PAY_IMAGE_MIME_TYPE) || this.mFinalMimeType.equals(TT_CJ_PAY_VIDEO_MIME_TYPE) || this.mFinalMimeType.equals(TT_CJ_PAY_AUDIO_MIME_TYPE)) {
                    onPermissionGranted(this.mFinalMimeType, this.mFinalMediaSource);
                    return;
                } else {
                    startActivity(createDefaultOpenableIntent());
                    return;
                }
            }
            onPermissionDenied();
            return;
        }
        onPermissionDenied();
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        Uri origin = permissionRequest.getOrigin();
        if (TextUtils.equals("https://api.megvii.com/", origin.toString()) || origin.getHost().contains("snssdk.com")) {
            WeakReference<Activity> weakReference = this.mActivityRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((Activity) ZeusTransformUtils.preCheckCast(this.mActivityRef.get(), Activity.class, "com.byted.broadcast.lite")).runOnUiThread(new Runnable() { // from class: com.android.ttcjpaysdk.base.h5.CJPayJsBridgeWebChromeClient.1
                @Override // java.lang.Runnable
                public void run() {
                    PermissionRequest permissionRequest2 = permissionRequest;
                    permissionRequest2.grant(permissionRequest2.getResources());
                }
            });
            return;
        }
        super.onPermissionRequest(permissionRequest);
    }
}
