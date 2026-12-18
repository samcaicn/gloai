package glide.r_.a.p;

import android.text.TextUtils;
import android.widget.EditText;

/* compiled from: EditTextCheck.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class l {
    public static boolean a(EditText editText) {
        if (TextUtils.isEmpty(editText.getText().toString())) {
            glide.w_.a.m.b.f("请输入验证码！");
            return false;
        }
        if (editText.getText().toString().length() == 4 || editText.getText().toString().length() == 6) {
            return true;
        }
        glide.w_.a.m.b.f("请输入正确的验证码！");
        return false;
    }

    public static boolean b(EditText editText) {
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            glide.w_.a.m.b.f("请输入邀请码！");
            return false;
        }
        int length = obj.length();
        if (length < 6 || length > 8) {
            glide.w_.a.m.b.e("邀请码长度6-8位，请确认是否输入正确");
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (char c : obj.toCharArray()) {
            if (!z) {
                z = Character.isLetter(c);
            }
            if (!z2) {
                z2 = Character.isDigit(c);
            }
            if (z && z2) {
                break;
            }
        }
        if (z && z2) {
            return true;
        }
        glide.w_.a.m.b.e("邀请码至少需要包含1位字母和1位数字，请确认是否输入正确");
        return false;
    }

    public static boolean c(EditText editText, boolean z) {
        if (!z) {
            return true;
        }
        if (TextUtils.isEmpty(editText.getText().toString())) {
            glide.w_.a.m.b.f("请输入邀请码！");
            return false;
        }
        if (editText.getText().toString().length() == 6) {
            return z;
        }
        glide.w_.a.m.b.f("请输入正确的邀请码！");
        return false;
    }

    public static boolean d(EditText editText) {
        if (TextUtils.isEmpty(editText.getText().toString())) {
            glide.w_.a.m.b.f("请输入手机号！");
            return false;
        }
        if (editText.getText().toString().length() == 11) {
            return true;
        }
        glide.w_.a.m.b.f("请输入正确的手机号！");
        return false;
    }
}
