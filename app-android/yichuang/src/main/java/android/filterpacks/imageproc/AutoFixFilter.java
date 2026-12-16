package android.filterpacks.imageproc;

import android.app.admin.DevicePolicyManager;
import android.app.settings.SettingsEnums;
import android.app.slice.SliceItem;
import android.app.wearsettings.WearSettingsEnums;
import android.bluetooth.BluetoothClass;
import android.filterfw.core.Filter;
import android.filterfw.core.FilterContext;
import android.filterfw.core.Frame;
import android.filterfw.core.FrameFormat;
import android.filterfw.core.GenerateFieldPort;
import android.filterfw.core.Program;
import android.filterfw.core.ShaderProgram;
import android.filterfw.format.ImageFormat;
import com.android.internal.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class AutoFixFilter extends Filter {
    private static final int[] normal_cdf = {9, 33, 50, 64, 75, 84, 92, 99, 106, 112, 117, 122, 126, 130, 134, 138, 142, 145, 148, 150, 154, 157, 159, 162, 164, 166, 169, 170, 173, 175, 177, 179, 180, 182, 184, 186, 188, 189, 190, 192, 194, 195, 197, 198, 199, 200, 202, 203, 205, 206, 207, 208, 209, 210, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, 229, 229, 230, 231, 232, 233, 234, 235, 236, 236, 237, 238, 239, 239, 240, 240, 242, 242, 243, 244, 245, 245, 246, 247, 247, 248, 249, 249, 250, 250, 251, 252, 253, 253, 254, 255, 255, 256, 256, 257, 258, 258, 259, 259, 259, 260, 261, 262, 262, 263, 263, 264, 264, 265, 265, 266, 267, 267, 268, 268, 269, 269, 269, 270, 270, 271, 272, 272, 273, 273, 274, 274, 275, 275, 276, 276, 277, 277, 277, 278, 278, 279, 279, 279, 280, 280, 281, 282, 282, 282, 283, 283, R.styleable.Theme_accessibilityFocusedDrawable, R.styleable.Theme_accessibilityFocusedDrawable, 285, 285, 285, 286, 286, 287, 287, 288, 288, 288, 289, 289, 289, 290, 290, 290, 291, 292, 292, 292, R.styleable.Theme_autofillSaveCustomSubtitleMaxHeight, R.styleable.Theme_autofillSaveCustomSubtitleMaxHeight, 294, 294, 294, 295, 295, 296, 296, 296, R.styleable.Theme_colorAccentSecondaryVariant, R.styleable.Theme_colorAccentSecondaryVariant, R.styleable.Theme_colorAccentSecondaryVariant, 298, 298, 298, 299, 299, 299, 299, 300, 300, 301, 301, 302, 302, 302, 303, 303, 304, 304, 304, 305, 305, 305, 306, 306, 306, 307, 307, 307, R.styleable.Theme_customColorBrandA, R.styleable.Theme_customColorBrandA, R.styleable.Theme_customColorBrandA, 309, 309, 309, 309, 310, 310, 310, 310, 311, 312, 312, 312, 313, 313, 313, 314, 314, 314, 315, 315, 315, 315, 316, 316, 316, 317, 317, 317, 318, 318, 318, 319, 319, 319, 319, 319, 320, 320, 320, R.styleable.Theme_customColorOverviewBackground, R.styleable.Theme_customColorOverviewBackground, 322, 322, 322, R.styleable.Theme_customColorShadeDisabled, R.styleable.Theme_customColorShadeDisabled, R.styleable.Theme_customColorShadeDisabled, R.styleable.Theme_customColorShadeDisabled, 324, 324, 324, 325, 325, 325, 325, 326, 326, 326, 327, 327, 327, 327, 328, 328, 328, R.styleable.Theme_dialogCustomTitleDecorLayout, R.styleable.Theme_dialogCustomTitleDecorLayout, R.styleable.Theme_dialogCustomTitleDecorLayout, R.styleable.Theme_dialogCustomTitleDecorLayout, R.styleable.Theme_dialogCustomTitleDecorLayout, R.styleable.Theme_dialogTitleDecorLayout, R.styleable.Theme_dialogTitleDecorLayout, R.styleable.Theme_dialogTitleDecorLayout, R.styleable.Theme_dialogTitleDecorLayout, R.styleable.Theme_dialogTitleIconsDecorLayout, R.styleable.Theme_dialogTitleIconsDecorLayout, R.styleable.Theme_dropdownListPreferredItemHeight, R.styleable.Theme_dropdownListPreferredItemHeight, R.styleable.Theme_dropdownListPreferredItemHeight, 333, 333, 333, 333, 334, 334, 334, 334, 335, 335, 335, 336, 336, 336, 336, 337, 337, 337, 337, 338, 338, 338, 339, 339, 339, 339, 339, 339, 340, 340, 340, 340, 341, 341, 342, 342, 342, 342, 343, 343, 343, 344, 344, 344, 344, 345, 345, 345, 345, 346, 346, 346, 346, 347, 347, 347, 347, 348, 348, 348, 348, 349, 349, 349, 349, 349, 349, 350, 350, 350, 350, 351, 351, 352, 352, 352, 352, 353, 353, 353, 353, 354, 354, 354, 354, 355, 355, 355, 355, 356, 356, 356, 356, 357, 357, 357, 357, 358, 358, 358, 358, 359, 359, 359, 359, 359, 359, 359, 360, 360, 360, 360, 361, 361, 362, 362, 362, 362, 363, 363, 363, 363, 364, 364, 364, 364, 365, 365, 365, 365, 366, 366, 366, 366, 366, 367, 367, 367, 367, 368, 368, 368, 368, 369, 369, 369, 369, 369, 369, 370, 370, 370, 370, 370, 371, 371, 372, 372, 372, 372, 373, 373, 373, 373, R.styleable.Theme_materialColorPrimaryInverse, R.styleable.Theme_materialColorPrimaryInverse, R.styleable.Theme_materialColorPrimaryInverse, R.styleable.Theme_materialColorPrimaryInverse, R.styleable.Theme_materialColorPrimaryInverse, 375, 375, 375, 375, 376, 376, 376, 376, 377, 377, 377, 377, 378, 378, 378, 378, 378, 379, 379, 379, 379, 379, 379, 380, 380, 380, 380, 381, 381, 381, 382, 382, 382, 382, 383, 383, 383, 383, 384, 384, 384, 384, 385, 385, 385, 385, 385, 386, 386, 386, 386, 387, 387, 387, 387, 388, 388, 388, 388, 388, 389, 389, 389, 389, 389, 389, 390, 390, 390, 390, WearSettingsEnums.APP_DETAILS_CLEAR_DATA_MANAGED, WearSettingsEnums.APP_DETAILS_CLEAR_DATA_MANAGED, 392, 392, 392, 392, 392, 393, 393, 393, 393, 394, 394, 394, 394, 395, 395, 395, 395, 396, 396, 396, 396, 396, 397, 397, 397, 397, R.styleable.Theme_panelMenuListTheme, R.styleable.Theme_panelMenuListTheme, R.styleable.Theme_panelMenuListTheme, R.styleable.Theme_panelMenuListTheme, 399, 399, 399, 399, 399, 399, 400, 400, 400, 400, 400, 401, 401, 402, 402, 402, 402, 403, 403, 403, 403, 404, 404, 404, 404, 405, 405, 405, 405, 406, 406, 406, 406, 406, 407, 407, 407, 407, 408, 408, 408, 408, 409, 409, 409, 409, 409, 409, 410, 410, 410, 410, 411, 411, 412, 412, 412, 412, 413, 413, 413, 413, 414, 414, 414, 414, 415, 415, 415, 415, 416, 416, 416, 416, 417, 417, 417, 417, 418, 418, 418, 418, 419, 419, 419, 419, 419, 419, 420, 420, 420, 420, 421, 421, 422, 422, 422, 422, 423, 423, 423, 423, 424, 424, 424, 425, 425, 425, 425, 426, 426, 426, 426, 427, 427, 427, 427, 428, 428, 428, 429, 429, 429, 429, 429, 429, 430, 430, 430, 430, WearSettingsEnums.WATCH_LICENSE, WearSettingsEnums.WATCH_LICENSE, 432, 432, 432, WearSettingsEnums.FONT_SLIDER, WearSettingsEnums.FONT_SLIDER, WearSettingsEnums.FONT_SLIDER, WearSettingsEnums.FONT_SLIDER, WearSettingsEnums.ASSISTANT_SETTING, WearSettingsEnums.ASSISTANT_SETTING, WearSettingsEnums.ASSISTANT_SETTING, WearSettingsEnums.ACCOUNT_SETTING, WearSettingsEnums.ACCOUNT_SETTING, WearSettingsEnums.ACCOUNT_SETTING, WearSettingsEnums.ACCOUNT_SETTING, WearSettingsEnums.DIVIDER_PREFERENCE, WearSettingsEnums.DIVIDER_PREFERENCE, WearSettingsEnums.DIVIDER_PREFERENCE, WearSettingsEnums.DIVIDER_PREFERENCE, WearSettingsEnums.ENTERPRISE_SET_DEFAULT_APPS, WearSettingsEnums.ENTERPRISE_SET_DEFAULT_APPS, WearSettingsEnums.ENTERPRISE_SET_DEFAULT_APPS, WearSettingsEnums.ENTERPRISE_INSTALLED_PACKAGES, WearSettingsEnums.ENTERPRISE_INSTALLED_PACKAGES, WearSettingsEnums.ENTERPRISE_INSTALLED_PACKAGES, WearSettingsEnums.ENTERPRISE_INSTALLED_PACKAGES, WearSettingsEnums.LOCATION_ACCESS_PACKAGES, WearSettingsEnums.LOCATION_ACCESS_PACKAGES, WearSettingsEnums.LOCATION_ACCESS_PACKAGES, WearSettingsEnums.LOCATION_ACCESS_PACKAGES, WearSettingsEnums.LOCATION_ACCESS_PACKAGES, 440, 440, 440, WearSettingsEnums.CAMERA_ACCESS_PACKAGES, WearSettingsEnums.CAMERA_ACCESS_PACKAGES, WearSettingsEnums.ENTERPRISE_PRIVACY, WearSettingsEnums.ENTERPRISE_PRIVACY, WearSettingsEnums.ENTERPRISE_PRIVACY, WearSettingsEnums.ESIM_SETTINGS, WearSettingsEnums.ESIM_SETTINGS, WearSettingsEnums.ESIM_SETTINGS, WearSettingsEnums.ESIM_SETTINGS, WearSettingsEnums.ESIM_PROFILE_NICKNAME, WearSettingsEnums.ESIM_PROFILE_NICKNAME, WearSettingsEnums.ESIM_PROFILE_NICKNAME, WearSettingsEnums.MAIN_SECURITY, WearSettingsEnums.MAIN_SECURITY, WearSettingsEnums.MAIN_SECURITY, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_SWITCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_SWITCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_SWITCH, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_DIGIT, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_DIGIT, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_DIGIT, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_TERSE, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_TERSE, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_TERSE, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_TERSE, WearSettingsEnums.ACCESSIBILITY_VIBRATION_WATCH_TYPE_TERSE, 450, 450, 450, WearSettingsEnums.WEAR_BATTERY_SAVER_EXPLANATION_TEXT, WearSettingsEnums.WEAR_BATTERY_SAVER_EXPLANATION_TEXT, WearSettingsEnums.BATTERY_SAVER_SECTION_TITLE_TEXT, WearSettingsEnums.BATTERY_SAVER_SECTION_TITLE_TEXT, WearSettingsEnums.BATTERY_SAVER_SECTION_TITLE_TEXT, WearSettingsEnums.BATTERY_SAVER_EXPLANATION_TEXT, WearSettingsEnums.BATTERY_SAVER_EXPLANATION_TEXT, WearSettingsEnums.BATTERY_SAVER_EXPLANATION_TEXT, WearSettingsEnums.HIGH_BRIGHTNESS_KEY, WearSettingsEnums.HIGH_BRIGHTNESS_KEY, WearSettingsEnums.HIGH_BRIGHTNESS_KEY, WearSettingsEnums.ACCESSIBILITY_RTT, WearSettingsEnums.ACCESSIBILITY_RTT, WearSettingsEnums.ACCESSIBILITY_RTT, WearSettingsEnums.DEFAULT_APPS, WearSettingsEnums.DEFAULT_APPS, WearSettingsEnums.DEFAULT_APPS, WearSettingsEnums.DEFAULT_ASSIST, WearSettingsEnums.DEFAULT_ASSIST, WearSettingsEnums.DEFAULT_ASSIST, 458, 458, 458, 459, 459, 459, 459, WearSettingsEnums.USE_SCREENSHOT, WearSettingsEnums.USE_SCREENSHOT, WearSettingsEnums.USE_SCREENSHOT, WearSettingsEnums.USE_SCREENSHOT_SUMMARY, WearSettingsEnums.USE_SCREENSHOT_SUMMARY, WearSettingsEnums.WIRELESS_DEBUG, WearSettingsEnums.WIRELESS_DEBUG, WearSettingsEnums.WIRELESS_DEBUG, WearSettingsEnums.WIRELESS_DEBUG_TOGGLE, WearSettingsEnums.WIRELESS_DEBUG_TOGGLE, WearSettingsEnums.WIRELESS_DEBUG_TOGGLE, WearSettingsEnums.WIRELESS_DEBUG_DEVICE_NAME, WearSettingsEnums.WIRELESS_DEBUG_DEVICE_NAME, WearSettingsEnums.WIRELESS_DEBUG_IP_PORT, WearSettingsEnums.WIRELESS_DEBUG_IP_PORT, WearSettingsEnums.WIRELESS_DEBUG_IP_PORT, WearSettingsEnums.WIRELESS_DEBUG_SUMMARY, WearSettingsEnums.WIRELESS_DEBUG_SUMMARY, WearSettingsEnums.WIRELESS_DEBUG_SUMMARY, WearSettingsEnums.WIRELESS_DEBUG_PAIRING, WearSettingsEnums.WIRELESS_DEBUG_PAIRING, WearSettingsEnums.WIRELESS_DEBUG_PAIRING, WearSettingsEnums.WIRELESS_ADB_DEVICE_NAME, WearSettingsEnums.WIRELESS_ADB_DEVICE_NAME, WearSettingsEnums.WIRELESS_ADB_DEVICE_FINGERPRINT, WearSettingsEnums.WIRELESS_ADB_DEVICE_FINGERPRINT, WearSettingsEnums.WIRELESS_ADB_DEVICE_FINGERPRINT, WearSettingsEnums.WIRELESS_ADB_DEVICE_FINGERPRINT, WearSettingsEnums.USAGE_ACCESS, WearSettingsEnums.USAGE_ACCESS, WearSettingsEnums.USAGE_ACCESS, WearSettingsEnums.SMDP_ADDRESS, WearSettingsEnums.SYSTEM_STATE_OVERLAY_SETTINGS, WearSettingsEnums.SYSTEM_STATE_OVERLAY_SETTINGS, WearSettingsEnums.SYSTEM_STATE_OVERLAY_SETTINGS, WearSettingsEnums.SYSTEM_STATE_OVERLAY, WearSettingsEnums.SYSTEM_STATE_OVERLAY, WearSettingsEnums.LANGUAGE_PREFERENCE, WearSettingsEnums.LANGUAGE_PREFERENCE, WearSettingsEnums.LANGUAGE_PREFERENCE, WearSettingsEnums.FREE_MEM_OVERLAY, WearSettingsEnums.FREE_MEM_OVERLAY, WearSettingsEnums.PSS_OVERLAY, WearSettingsEnums.PSS_OVERLAY, WearSettingsEnums.PSS_OVERLAY, WearSettingsEnums.MANAGE_PERMISSIONS, WearSettingsEnums.MANAGE_PERMISSIONS, WearSettingsEnums.STEM_1, WearSettingsEnums.STEM_1, WearSettingsEnums.STEM_1, WearSettingsEnums.STEM_2, WearSettingsEnums.STEM_2, WearSettingsEnums.STEM_2, WearSettingsEnums.STEM_3, WearSettingsEnums.STEM_3, WearSettingsEnums.STEM_3, WearSettingsEnums.OEM_UNLOCK_ENABLE, WearSettingsEnums.BACKUP_SETTING, WearSettingsEnums.BACKUP_SETTING, WearSettingsEnums.ADVANCE_PERMISSIONS_INSTALL_UNKNOWN, WearSettingsEnums.ADVANCE_PERMISSIONS_INSTALL_UNKNOWN, WearSettingsEnums.WET_MODE, WearSettingsEnums.WET_MODE, WearSettingsEnums.WET_MODE, WearSettingsEnums.DIAGNOSTICS, WearSettingsEnums.DIAGNOSTICS, WearSettingsEnums.PARENTAL_CONTROLS, WearSettingsEnums.PARENTAL_CONTROLS, WearSettingsEnums.VIBRATION_SWITCH, WearSettingsEnums.VIBRATION_SWITCH, 488, 488, 488, 489, 489, 489, WearSettingsEnums.SYSTEM_TTS, WearSettingsEnums.SYSTEM_TTS, WearSettingsEnums.WEAR_POWER_ANOMALY_SERVICE, 492, 492, WearSettingsEnums.BATTERY_SAVER_AUTO_BATTERY_SAVER_ON, WearSettingsEnums.BATTERY_SAVER_AUTO_BATTERY_SAVER_ON, WearSettingsEnums.BATTERY_SAVER_AUTO_BATTERY_SAVER_OFF, WearSettingsEnums.BATTERY_SAVER_AUTO_BATTERY_SAVER_OFF, 495, 495, WearSettingsEnums.CONNECTIVITY_CONNECTED_FITNESS, WearSettingsEnums.CONNECTIVITY_CONNECTED_FITNESS, WearSettingsEnums.SOUND_MUTE_RINGER, WearSettingsEnums.SOUND_MUTE_RINGER, WearSettingsEnums.SOUND_MUTE_ALARM_WITH_RINGER_MODE, WearSettingsEnums.SOUND_MUTE_ALARM_WITH_RINGER_MODE, WearSettingsEnums.CONNECTIVITY_UWB, WearSettingsEnums.CONNECTIVITY_UWB, WearSettingsEnums.CONNECTIVITY_UWB, 500, 501, WearSettingsEnums.BLUETOOTH_LE_AUDIO, WearSettingsEnums.BLUETOOTH_LE_AUDIO, WearSettingsEnums.DISPLAY_SIZE, WearSettingsEnums.DISPLAY_SIZE, WearSettingsEnums.GOOGLE_SPARKLING_WATER, WearSettingsEnums.GOOGLE_SPARKLING_WATER, WearSettingsEnums.AUTO_BEDTIME_MODE_SETTINGS_SWITCH, WearSettingsEnums.AUTO_BEDTIME_MODE_SETTINGS_SWITCH, WearSettingsEnums.DISPLAY_SETTINGS_RESET, WearSettingsEnums.APP_DETAILS_ADVANCED_PERMISSIONS_EXACT_ALARM, WearSettingsEnums.APP_DETAILS_ADVANCED_PERMISSIONS_EXACT_ALARM, WearSettingsEnums.SOUND_NOTIFICATION_VOLUME, WearSettingsEnums.SOUND_NOTIFICATION_VOLUME, WearSettingsEnums.SOUND_RING_AND_NOTIFICATIONS_VOLUME, WearSettingsEnums.SOUND_RING_AND_NOTIFICATIONS_VOLUME, WearSettingsEnums.DEVELOPER_VERBOSE_VENDOR_LOGGING, WearSettingsEnums.DEVELOPER_VERBOSE_VENDOR_LOGGING, 511, 512, 513, 513, SettingsEnums.USER_DICTIONARY_SETTINGS, SettingsEnums.ZONE_PICKER, SettingsEnums.ZONE_PICKER, 516, 517, 517, 518, DevicePolicyManager.ORG_OWNED_PROFILE_KEYGUARD_FEATURES_PARENT_ONLY, DevicePolicyManager.ORG_OWNED_PROFILE_KEYGUARD_FEATURES_PARENT_ONLY, DevicePolicyManager.ORG_OWNED_PROFILE_KEYGUARD_FEATURES_PARENT_ONLY, BluetoothClass.Device.PHONE_CORDLESS, 521, 522, 523, BluetoothClass.Device.PHONE_SMART, BluetoothClass.Device.PHONE_SMART, 525, 526, 526, 527, 528, SettingsEnums.DIALOG_CUSTOM_LIST_CONFIRMATION, SettingsEnums.DIALOG_CUSTOM_LIST_CONFIRMATION, SettingsEnums.DIALOG_APN_EDITOR_ERROR, SettingsEnums.DIALOG_OWNER_INFO_SETTINGS, 532, SettingsEnums.DIALOG_USER_CREDENTIAL, SettingsEnums.DIALOG_REMOVE_USER, SettingsEnums.DIALOG_CONFIRM_AUTO_SYNC_CHANGE, SettingsEnums.DIALOG_CONFIRM_AUTO_SYNC_CHANGE, SettingsEnums.DIALOG_RUNNIGN_SERVICE, 537, SettingsEnums.DIALOG_BLUETOOTH_RENAME, 539, 539, SettingsEnums.DIALOG_HIGH_POWER_DETAILS, 542, SettingsEnums.DIALOG_WIFI_SCAN_MODE, 544, SettingsEnums.DIALOG_LEGACY_VPN_CONFIG, SettingsEnums.DIALOG_VPN_APP_CONFIG, SettingsEnums.DIALOG_VPN_CANNOT_CONNECT, SettingsEnums.DIALOG_VPN_REPLACE_EXISTING, SettingsEnums.DIALOG_BILLING_CYCLE, SettingsEnums.DIALOG_BILLING_CYCLE, SettingsEnums.DIALOG_BILLING_BYTE_LIMIT, SettingsEnums.DIALOG_DISABLE_NOTIFICATION_ACCESS, SettingsEnums.DIALOG_UNIFY_SOUND_SETTINGS, SettingsEnums.DIALOG_ZEN_ACCESS_GRANT, SettingsEnums.DIALOG_ZEN_ACCESS_REVOKE, SettingsEnums.DIALOG_ZEN_TIMEPICKER, SettingsEnums.DIALOG_APP_INFO_ACTION, SettingsEnums.DIALOG_VOLUME_FORGET, SettingsEnums.DIALOG_VOLUME_FORGET, SettingsEnums.DIALOG_VOLUME_INIT, SettingsEnums.DIALOG_VOLUME_UNMOUNT, SettingsEnums.DIALOG_STORAGE_CLEAR_CACHE, SettingsEnums.DIALOG_STORAGE_SYSTEM_INFO, SettingsEnums.DIALOG_STORAGE_OTHER_INFO, SettingsEnums.DIALOG_FINGERPRINT_ICON_TOUCH, SettingsEnums.DIALOG_FINGERPINT_ERROR, SettingsEnums.DIALOG_FINGERPINT_EDIT, 572, SettingsEnums.DIALOG_PROXY_SELECTOR_ERROR, SettingsEnums.DIALOG_WIFI_P2P_DISCONNECT, SettingsEnums.DIALOG_WIFI_P2P_RENAME, SettingsEnums.DIALOG_WIFI_P2P_DELETE_GROUP, SettingsEnums.DIALOG_APN_RESTORE_DEFAULT, 582, SettingsEnums.DIALOG_ACCESSIBILITY_SERVICE_ENABLE, SettingsEnums.DIALOG_ACCOUNT_SYNC_REMOVE, SettingsEnums.DIALOG_ACCOUNT_SYNC_CANNOT_ONETIME_SYNC, SettingsEnums.DIALOG_NIGHT_DISPLAY_SET_END_TIME, SettingsEnums.DIALOG_USER_EDIT, SettingsEnums.DIALOG_USER_ENABLE_CALLING_AND_SMS, SettingsEnums.DIALOG_USER_ADD, SettingsEnums.DIALOG_USER_SETUP_PROFILE, 
    SettingsEnums.DIALOG_USER_NEED_LOCKSCREEN, SettingsEnums.DIALOG_WIFI_SAVED_AP_EDIT, 604, SettingsEnums.DIALOG_DATE_PICKER, SettingsEnums.DIALOG_MANAGE_MOBILE_PLAN, 612, 615, 618, 620, 624, SettingsEnums.ENTERPRISE_PRIVACY_SETTINGS, 631, 635, 639, 644, 649, 654, 659, 666, 673, 680, 690, 700, 714};
    private final String mAutoFixShader;
    private Frame mDensityFrame;
    private int mHeight;
    private Frame mHistFrame;
    private Program mNativeProgram;

    @GenerateFieldPort(name = "scale")
    private float mScale;
    private Program mShaderProgram;
    private int mTarget;

    @GenerateFieldPort(hasDefault = true, name = "tile_size")
    private int mTileSize;
    private int mWidth;

    public AutoFixFilter(String name) {
        super(name);
        this.mTileSize = 640;
        this.mAutoFixShader = "precision mediump float;\nuniform sampler2D tex_sampler_0;\nuniform sampler2D tex_sampler_1;\nuniform sampler2D tex_sampler_2;\nuniform float scale;\nuniform float shift_scale;\nuniform float hist_offset;\nuniform float hist_scale;\nuniform float density_offset;\nuniform float density_scale;\nvarying vec2 v_texcoord;\nvoid main() {\n  const vec3 weights = vec3(0.33333, 0.33333, 0.33333);\n  vec4 color = texture2D(tex_sampler_0, v_texcoord);\n  float energy = dot(color.rgb, weights);\n  float mask_value = energy - 0.5;\n  float alpha;\n  if (mask_value > 0.0) {\n    alpha = (pow(2.0 * mask_value, 1.5) - 1.0) * scale + 1.0;\n  } else { \n    alpha = (pow(2.0 * mask_value, 2.0) - 1.0) * scale + 1.0;\n  }\n  float index = energy * hist_scale + hist_offset;\n  vec4 temp = texture2D(tex_sampler_1, vec2(index, 0.5));\n  float value = temp.g + temp.r * shift_scale;\n  index = value * density_scale + density_offset;\n  temp = texture2D(tex_sampler_2, vec2(index, 0.5));\n  value = temp.g + temp.r * shift_scale;\n  float dst_energy = energy * alpha + value * (1.0 - alpha);\n  float max_energy = energy / max(color.r, max(color.g, color.b));\n  if (dst_energy > max_energy) {\n    dst_energy = max_energy;\n  }\n  if (energy == 0.0) {\n    gl_FragColor = color;\n  } else {\n    gl_FragColor = vec4(color.rgb * dst_energy / energy, color.a);\n  }\n}\n";
        this.mWidth = 0;
        this.mHeight = 0;
        this.mTarget = 0;
    }

    @Override // android.filterfw.core.Filter
    public void setupPorts() {
        addMaskedInputPort(SliceItem.FORMAT_IMAGE, ImageFormat.create(3));
        addOutputBasedOnInput(SliceItem.FORMAT_IMAGE, SliceItem.FORMAT_IMAGE);
    }

    @Override // android.filterfw.core.Filter
    public FrameFormat getOutputFormat(String portName, FrameFormat inputFormat) {
        return inputFormat;
    }

    public void initProgram(FilterContext context, int target) {
        switch (target) {
            case 3:
                ShaderProgram shaderProgram = new ShaderProgram(context, "precision mediump float;\nuniform sampler2D tex_sampler_0;\nuniform sampler2D tex_sampler_1;\nuniform sampler2D tex_sampler_2;\nuniform float scale;\nuniform float shift_scale;\nuniform float hist_offset;\nuniform float hist_scale;\nuniform float density_offset;\nuniform float density_scale;\nvarying vec2 v_texcoord;\nvoid main() {\n  const vec3 weights = vec3(0.33333, 0.33333, 0.33333);\n  vec4 color = texture2D(tex_sampler_0, v_texcoord);\n  float energy = dot(color.rgb, weights);\n  float mask_value = energy - 0.5;\n  float alpha;\n  if (mask_value > 0.0) {\n    alpha = (pow(2.0 * mask_value, 1.5) - 1.0) * scale + 1.0;\n  } else { \n    alpha = (pow(2.0 * mask_value, 2.0) - 1.0) * scale + 1.0;\n  }\n  float index = energy * hist_scale + hist_offset;\n  vec4 temp = texture2D(tex_sampler_1, vec2(index, 0.5));\n  float value = temp.g + temp.r * shift_scale;\n  index = value * density_scale + density_offset;\n  temp = texture2D(tex_sampler_2, vec2(index, 0.5));\n  value = temp.g + temp.r * shift_scale;\n  float dst_energy = energy * alpha + value * (1.0 - alpha);\n  float max_energy = energy / max(color.r, max(color.g, color.b));\n  if (dst_energy > max_energy) {\n    dst_energy = max_energy;\n  }\n  if (energy == 0.0) {\n    gl_FragColor = color;\n  } else {\n    gl_FragColor = vec4(color.rgb * dst_energy / energy, color.a);\n  }\n}\n");
                shaderProgram.setMaximumTileSize(this.mTileSize);
                this.mShaderProgram = shaderProgram;
                this.mTarget = target;
                return;
            default:
                throw new RuntimeException("Filter Sharpen does not support frames of target " + target + "!");
        }
    }

    private void initParameters() {
        this.mShaderProgram.setHostValue("shift_scale", Float.valueOf(0.00390625f));
        this.mShaderProgram.setHostValue("hist_offset", Float.valueOf(6.527415E-4f));
        this.mShaderProgram.setHostValue("hist_scale", Float.valueOf(0.99869454f));
        this.mShaderProgram.setHostValue("density_offset", Float.valueOf(4.8828125E-4f));
        this.mShaderProgram.setHostValue("density_scale", Float.valueOf(0.99902344f));
        this.mShaderProgram.setHostValue("scale", Float.valueOf(this.mScale));
    }

    @Override // android.filterfw.core.Filter
    protected void prepare(FilterContext context) {
        int[] densityTable = new int[1024];
        for (int i = 0; i < 1024; i++) {
            long temp = (normal_cdf[i] * 65535) / SettingsEnums.APP_SPECIAL_PERMISSION_ADMIN_ALLOW;
            densityTable[i] = (int) temp;
        }
        FrameFormat densityFormat = ImageFormat.create(1024, 1, 3, 3);
        this.mDensityFrame = context.getFrameManager().newFrame(densityFormat);
        this.mDensityFrame.setInts(densityTable);
    }

    @Override // android.filterfw.core.Filter
    public void tearDown(FilterContext context) {
        if (this.mDensityFrame != null) {
            this.mDensityFrame.release();
            this.mDensityFrame = null;
        }
        if (this.mHistFrame != null) {
            this.mHistFrame.release();
            this.mHistFrame = null;
        }
    }

    @Override // android.filterfw.core.Filter
    public void fieldPortValueUpdated(String name, FilterContext context) {
        if (this.mShaderProgram != null) {
            this.mShaderProgram.setHostValue("scale", Float.valueOf(this.mScale));
        }
    }

    @Override // android.filterfw.core.Filter
    public void process(FilterContext context) {
        Frame input = pullInput(SliceItem.FORMAT_IMAGE);
        FrameFormat inputFormat = input.getFormat();
        if (this.mShaderProgram == null || inputFormat.getTarget() != this.mTarget) {
            initProgram(context, inputFormat.getTarget());
            initParameters();
        }
        if (inputFormat.getWidth() != this.mWidth || inputFormat.getHeight() != this.mHeight) {
            this.mWidth = inputFormat.getWidth();
            this.mHeight = inputFormat.getHeight();
            createHistogramFrame(context, this.mWidth, this.mHeight, input.getInts());
        }
        Frame output = context.getFrameManager().newFrame(inputFormat);
        Frame[] inputs = {input, this.mHistFrame, this.mDensityFrame};
        this.mShaderProgram.process(inputs, output);
        pushOutput(SliceItem.FORMAT_IMAGE, output);
        output.release();
    }

    private void createHistogramFrame(FilterContext context, int width, int height, int[] data) {
        int[] histArray = new int[SettingsEnums.APP_SPECIAL_PERMISSION_ADMIN_ALLOW];
        int y_border_thickness = (int) (height * 0.05f);
        int x_border_thickness = (int) (width * 0.05f);
        int pixels = (width - (x_border_thickness * 2)) * (height - (y_border_thickness * 2));
        for (int y = y_border_thickness; y < height - y_border_thickness; y++) {
            for (int x = x_border_thickness; x < width - x_border_thickness; x++) {
                int index = (y * width) + x;
                int energy = (data[index] & 255) + ((data[index] >> 8) & 255) + ((data[index] >> 16) & 255);
                histArray[energy] = histArray[energy] + 1;
            }
        }
        for (int i = 1; i < 766; i++) {
            histArray[i] = histArray[i] + histArray[i - 1];
        }
        for (int i2 = 0; i2 < 766; i2++) {
            long temp = (histArray[i2] * 65535) / pixels;
            histArray[i2] = (int) temp;
        }
        FrameFormat shaderHistFormat = ImageFormat.create(SettingsEnums.APP_SPECIAL_PERMISSION_ADMIN_ALLOW, 1, 3, 3);
        if (this.mHistFrame != null) {
            this.mHistFrame.release();
        }
        this.mHistFrame = context.getFrameManager().newFrame(shaderHistFormat);
        this.mHistFrame.setInts(histArray);
    }
}
