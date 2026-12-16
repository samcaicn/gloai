package com.bytedance.android.live.hostadapter.network.localdata;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LocalData {
    private static final String VIRTUAL_SP = "virtual_sp";
    private static SharedPreferences sSharedPreferences;
    public static Key<Boolean> KEY_LOGIN_STATUE = new Key<>("virtual_login_statue", Boolean.TYPE, false);
    public static Key<String> KEY_LOGIN_UID = new Key<>("virtual_login_uid", String.class, "");
    public static Key<String> KEY_LOGIN_SESSION_KEY = new Key<>("virtual_login_session_key", String.class, "");
    public static Key<Boolean> KEY_BOE_STATUS = new Key<>("virtual_boe_status", Boolean.TYPE, false);
    public static Key<Boolean> KEY_ENABLE_WEB_OFFLINE = new Key<>("Virtual_enable_web_offline", Boolean.TYPE, true);
    public static Key<String> KEY_LAST_ENTER_ROOM_ID = new Key<>("Virtual_last_enter_room_id", String.class, "");
    public static Key<String> KEY_LAST_ENTER_ROOM_UID = new Key<>("Virtual_last_enter_room_uid", String.class, "");
    public static Key<String> KEY_LOGIN_USER_SESSION = new Key<>("VIRTUAL_LOGIN_USER_SESSION", String.class, "");

    public static void init() {
    }

    public static SharedPreferences.Editor getEditor() {
        return getSp().edit();
    }

    public static SharedPreferences getSp() {
        if (sSharedPreferences == null) {
            sSharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(VIRTUAL_SP, 0);
        }
        return sSharedPreferences;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Key<T> {
        protected String mKeyName;
        protected T mValue;
        protected Class<T> mValueType;

        public Key(String str, Class<T> cls, T t) {
            this.mKeyName = str;
            this.mValueType = cls;
            this.mValue = t;
            initValue(cls, t);
        }

        public void setValue(T t) {
            this.mValue = t;
            SharedPreferences.Editor editor = LocalData.getEditor();
            if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
                editor.putBoolean(this.mKeyName, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            } else if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
                editor.putInt(this.mKeyName, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue());
            } else if (ZeusTransformUtils.instanceOf(t, Long.class)) {
                editor.putLong(this.mKeyName, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue());
            } else if (ZeusTransformUtils.instanceOf(t, Float.class)) {
                editor.putFloat(this.mKeyName, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue());
            } else if (ZeusTransformUtils.instanceOf(t, String.class)) {
                editor.putString(this.mKeyName, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"));
            } else {
                editor.putString(this.mKeyName, t.toString());
            }
            editor.apply();
        }

        public void initValue(Class cls, T t) {
            T t2;
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                t2 = (T) Boolean.valueOf(LocalData.getSp().getBoolean(this.mKeyName, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
            } else if (cls == Integer.class || cls == Integer.TYPE) {
                t2 = (T) Integer.valueOf(LocalData.getSp().getInt(this.mKeyName, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue()));
            } else if (cls == Long.class || cls == Long.TYPE) {
                t2 = (T) Long.valueOf(LocalData.getSp().getLong(this.mKeyName, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue()));
            } else if (cls == Float.class || cls == Float.TYPE) {
                t2 = (T) Float.valueOf(LocalData.getSp().getFloat(this.mKeyName, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue()));
            } else {
                if (cls == String.class) {
                    t2 = (T) LocalData.getSp().getString(this.mKeyName, t != null ? (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite") : null);
                } else {
                    t2 = (T) LocalData.getSp().getString(this.mKeyName, t != null ? (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite") : null);
                }
            }
            this.mValue = t2;
        }

        public T getValue() {
            return this.mValue;
        }
    }
}
