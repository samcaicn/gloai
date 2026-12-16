package com.bytedance.android.live.core.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.k;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.livesdk.utils.ak;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ABTestDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.live.a {
    private static HashSet<Class> e;

    /* renamed from: a, reason: collision with root package name */
    private LinearLayout f3510a;

    /* renamed from: b, reason: collision with root package name */
    private SettingKey f3511b;

    /* renamed from: c, reason: collision with root package name */
    private int f3512c;
    private Consumer<Integer> d;
    private k.a f;

    static {
        HashSet<Class> hashSet = new HashSet<>();
        e = hashSet;
        hashSet.add(Boolean.class);
        e.add(Boolean.TYPE);
        e.add(Integer.class);
        e.add(Integer.TYPE);
        e.add(Float.class);
        e.add(Float.TYPE);
        e.add(Long.class);
        e.add(Long.TYPE);
        e.add(Double.class);
        e.add(Double.TYPE);
        e.add(String.class);
    }

    public static a a() {
        return new a();
    }

    public a a(SettingKey settingKey) {
        this.f3511b = settingKey;
        return this;
    }

    public a a(int i) {
        this.f3512c = i;
        return this;
    }

    public a a(Consumer<Integer> consumer) {
        this.d = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        return this;
    }

    public void a(FragmentManager fragmentManager) {
        show(fragmentManager, "AbtestDialog");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_abtest_setting, "layout", "ttlive_dialog_abtest_setting"), (ViewGroup) null, "com.byted.broadcast.lite");
        this.f3510a = (LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), LinearLayout.class, "com.byted.broadcast.lite");
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$a$NxXMgZ1opT8cdabXXG9egepjmBE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.b(view);
            }
        });
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.ok, "id", "ok")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$a$SgIRQ3tSe_hUe26ws1JXTJ8tObo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        final String b2 = n.b(this.f3511b);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.use_local, "id", "use_local")), TextView.class, "com.byted.broadcast.lite");
        if (b2 == null) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_setting_use_default, "string", "ttlive_setting_use_default"));
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$a$j0CkdOTBf557mNJbLE6BOZfw-e4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.b(b2, view);
            }
        });
        final String a2 = n.a(this.f3511b);
        if (a2 != null) {
            inflate.findViewById(ZeusTransformUtils.mapRes(R.id.use_server, "id", "use_server")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$a$fdMFBy8wztb6wAMNYE-oj5_sqFc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(a2, view);
                }
            });
        } else {
            inflate.findViewById(ZeusTransformUtils.mapRes(R.id.use_server, "id", "use_server")).setVisibility(8);
        }
        ak.a(getDialog(), 1);
        Type e2 = n.e(this.f3511b);
        if (ZeusTransformUtils.instanceOf(e2, Class.class)) {
            a(n.c(this.f3511b), (Class) ZeusTransformUtils.preCheckCast(e2, Class.class, "com.byted.broadcast.lite"), this.f3510a, 1);
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a(this.f3511b, "");
        com.bytedance.android.live.core.rxutils.j.a(this.d, Integer.valueOf(this.f3512c));
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        String a2;
        try {
            Type e2 = n.e(this.f3511b);
            if (e2 == String.class) {
                a2 = (String) ZeusTransformUtils.preCheckCast(a(String.class, a(this.f3510a, n.c(this.f3511b))), String.class, "com.byted.broadcast.lite");
            } else {
                a2 = ZeusTransformUtils.instanceOf(e2, Class.class) ? ac.a(a((Class) ZeusTransformUtils.preCheckCast(e2, Class.class, "com.byted.broadcast.lite"), a(this.f3510a, n.c(this.f3511b)))) : null;
            }
            if (a(this.f3511b, a2)) {
                this.d.accept(Integer.valueOf(this.f3512c));
                dismiss();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, View view) {
        if (str == null) {
            try {
                str = ac.a(n.g(this.f3511b));
            } catch (Throwable unused) {
                if (str != null) {
                    a((View) this.f3510a, (JsonElement) new JsonPrimitive(str));
                    return;
                }
                return;
            }
        }
        if (str != null) {
            a((View) this.f3510a, new JsonParser().parse(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, View view) {
        if (str != null) {
            try {
                a((View) this.f3510a, new JsonParser().parse(str));
            } catch (Throwable unused) {
                if (str != null) {
                    a((View) this.f3510a, (JsonElement) new JsonPrimitive(str));
                }
            }
        }
    }

    private void a(String str, Class cls, LinearLayout linearLayout, int i) {
        String name;
        if (e.contains(cls)) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_abtest_content, "layout", "ttlive_dialog_abtest_content"), (ViewGroup) null, "com.byted.broadcast.lite");
            ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.key, "id", "key")), TextView.class, "com.byted.broadcast.lite")).setText(str);
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                inflate.findViewById(ZeusTransformUtils.mapRes(R.id.value, "id", "value")).setVisibility(8);
                final CheckedTextView checkedTextView = (CheckedTextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.boolValue, "id", "boolValue")), CheckedTextView.class, "com.byted.broadcast.lite");
                checkedTextView.setVisibility(0);
                checkedTextView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        checkedTextView.toggle();
                        CheckedTextView checkedTextView2 = checkedTextView;
                        checkedTextView2.setText(String.valueOf(checkedTextView2.isChecked()));
                    }
                });
            } else {
                ((EditText) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.value, "id", "value")), EditText.class, "com.byted.broadcast.lite")).setHint(cls.getSimpleName());
            }
            inflate.setTag(str);
            linearLayout.addView(inflate);
            return;
        }
        if (i > 3) {
            return;
        }
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setText(str);
        linearLayout.addView(textView);
        final LinearLayout linearLayout2 = new LinearLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        linearLayout2.setOrientation(1);
        linearLayout2.setTag(str);
        if (i > 1) {
            linearLayout2.setVisibility(8);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.leftMargin = 100;
        linearLayout.addView(linearLayout2, marginLayoutParams);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$a$6gHAbbA3vDku1jsqVw5pGr8hatg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.a(linearLayout2, view);
            }
        });
        for (Field field : cls.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                SerializedName serializedName = (SerializedName) ZeusTransformUtils.preCheckCast(field.getAnnotation(SerializedName.class), SerializedName.class, "com.byted.broadcast.lite");
                if (serializedName != null) {
                    name = serializedName.value();
                } else {
                    name = field.getName();
                }
                a(name, field.getType(), linearLayout2, i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LinearLayout linearLayout, View view) {
        if (linearLayout.getVisibility() == 0) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
    }

    private View a(ViewGroup viewGroup, Object obj) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) != null && obj == viewGroup.getChildAt(i).getTag()) {
                return viewGroup.getChildAt(i);
            }
        }
        return null;
    }

    private void a(View view, JsonElement jsonElement) {
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonPrimitive.class)) {
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.value, "id", "value"));
            if (ZeusTransformUtils.instanceOf(findViewById, TextView.class) && findViewById.getVisibility() != 8) {
                ((TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite")).setText(jsonElement.getAsString());
                return;
            }
            CheckedTextView checkedTextView = (CheckedTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.boolValue, "id", "boolValue")), CheckedTextView.class, "com.byted.broadcast.lite");
            if (checkedTextView != null) {
                checkedTextView.setChecked(jsonElement.getAsBoolean());
                checkedTextView.setText(String.valueOf(checkedTextView.isChecked()));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonObject.class)) {
            Iterator it = ((JsonObject) ZeusTransformUtils.preCheckCast(jsonElement, JsonObject.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                View findViewWithTag = view.findViewWithTag(entry.getKey());
                if (findViewWithTag != null) {
                    a(findViewWithTag, (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.Object, java.lang.String] */
    private <T> T a(Class<T> cls, View view) {
        Object name;
        T t = null;
        if (view == null) {
            return null;
        }
        if (!e.contains(cls)) {
            try {
                t = cls.newInstance();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);
                    try {
                        SerializedName serializedName = (SerializedName) ZeusTransformUtils.preCheckCast(field.getAnnotation(SerializedName.class), SerializedName.class, "com.byted.broadcast.lite");
                        if (serializedName != null) {
                            name = serializedName.value();
                        } else {
                            name = field.getName();
                        }
                        field.set(t, a(field.getType(), a((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), name)));
                    } catch (Exception unused) {
                    }
                }
            }
            return t;
        }
        ?? r1 = (T) ((EditText) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.value, "id", "value")), EditText.class, "com.byted.broadcast.lite")).getText().toString();
        if (cls == Boolean.class || cls == Boolean.TYPE) {
            try {
                return (T) Boolean.valueOf(((CheckedTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.boolValue, "id", "boolValue")), CheckedTextView.class, "com.byted.broadcast.lite")).isChecked());
            } catch (Exception unused2) {
                return (T) false;
            }
        }
        if (cls == Integer.class || cls == Integer.TYPE) {
            try {
                return (T) Integer.valueOf(Integer.parseInt(String.valueOf((Object) r1)));
            } catch (Exception unused3) {
                return (T) 0;
            }
        }
        if (cls == Long.class || cls == Long.TYPE) {
            try {
                return (T) Long.valueOf(Long.parseLong(r1));
            } catch (Exception unused4) {
                return (T) 0L;
            }
        }
        if (cls == Float.class || cls == Float.TYPE) {
            try {
                return (T) Float.valueOf(Float.parseFloat(r1));
            } catch (Exception unused5) {
                return (T) Float.valueOf(0.0f);
            }
        }
        if (cls == Double.class || cls == Double.TYPE) {
            try {
                return (T) Double.valueOf(Double.parseDouble(r1));
            } catch (Exception unused6) {
                return (T) Double.valueOf(0.0d);
            }
        }
        if (cls == String.class) {
            return r1;
        }
        return null;
    }

    private boolean a(SettingKey settingKey, String str) {
        k.a aVar = this.f;
        if (aVar != null) {
            aVar.onValueChanged(null, settingKey, str);
        }
        return n.a(settingKey, str);
    }

    public a a(k.a aVar) {
        this.f = (k.a) ZeusTransformUtils.wrapperContextForParams(aVar, k.a.class, "com.byted.broadcast.lite");
        return this;
    }
}
